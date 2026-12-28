import { execFileSync } from 'node:child_process'
import { existsSync } from 'node:fs'
import lintStaged from 'lint-staged'

export function checks(paths, exists = existsSync) {
  const commands = []
  const changed = pattern => paths.some(path => pattern.test(path))
  const files = pattern => paths.filter(path => pattern.test(path) && exists(path))
    .map(path => './' + path)

  if (changed(/^(package(-lock)?\.json|\.npmrc)$/)) {
    commands.push(['npm', 'ci', '--dry-run', '--ignore-scripts', '--no-audit', '--no-fund'])
  }
  if (paths.includes('mise.toml')) commands.push(['mise', 'tasks', 'ls'])

  const markdown = files(/\.md$/i)
  for (const tool of ['markdownlint', 'textlint']) {
    const targets = paths.some(path => path.startsWith('.' + tool)) ? ['**/*.md'] : markdown
    if (targets.length) commands.push(['npx', '--no-install', tool, ...targets])
  }
  const python = changed(/^(pyproject\.toml|uv\.lock)$/)
  const yaml = python || paths.includes('.yamllint') ? ['.'] : files(/\.ya?ml$/i)
  const uv = ['uv', 'run', '--frozen']
  if (yaml.length) commands.push([...uv, 'yamllint', ...yaml])
  if ((python || changed(/^(Makefile|\.mbake\.toml)$/)) && exists('Makefile')) {
    commands.push([...uv, 'mbake', 'format', '--config', '.mbake.toml', '--check', 'Makefile'])
    commands.push([...uv, 'mbake', 'validate', '--config', '.mbake.toml', 'Makefile'])
  }

  const modules = ['eorules-annotations', 'eorules-rules']
  const affected = modules.filter(module => paths.some(path =>
    path === module + '/pom.xml' || path.startsWith(module + '/src/')
  ))
  const pom = paths.includes('pom.xml') || affected.some(module => paths.includes(module + '/pom.xml'))
  const shared = changed(/^(LICENSE|spotbugs-exclude\.xml|\.mvn\/)/)
  const sources = paths.filter(path => affected.some(module => path.startsWith(module + '/src/')))
  if (pom || shared || sources.length) {
    const maven = ['mvn', '-B', '-ntp']
    if (!shared && !paths.includes('pom.xml') && affected.length === 1) {
      maven.push('-pl', affected[0], '-am')
    }
    if (pom) maven.push('-Dsort.verifyFail=stop', '-Dsort.verifyFailOn=strict', 'sortpom:verify')
    else maven.push('-Dsort.skip=true')
    if (sources.some(path => !exists(path))) maven.push('clean')
    // test-compile includes JTCOP during validation.
    maven.push('license:check', 'test-compile', 'qulice:check')
    maven.push('-Dyoushallnotpass.offline=true', 'youshallnotpass:youshallnotpass')
    if (pom || shared || sources.some(path => path.includes('src/main/'))) {
      maven.push('spotbugs:check')
    }
    commands.push(maven)
  }
  return commands
}

export function staged(run) {
  return lintStaged({
    relative: true,
    quiet: !import.meta.main,
    diff: '--cached --no-renames',
    diffFilter: 'ACDMRT',
    maxArgLength: Infinity,
    stash: true,
    hideAll: true,
    failOnChanges: true,
    revert: true,
    config: {
      '*': {
        title: 'Check staged changes',
        task(paths) {
          for (const command of checks(paths)) run(command)
        }
      }
    }
  })
}

if (import.meta.main) {
  const success = await staged(([program, ...args]) => {
    console.log('Running', program, ...args)
    execFileSync(program, args, { stdio: 'inherit' })
  })
  if (!success) process.exitCode = 1
}
