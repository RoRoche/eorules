import assert from 'node:assert/strict'
import { execFileSync } from 'node:child_process'
import { existsSync, mkdtempSync, readFileSync, rmSync, writeFileSync } from 'node:fs'
import { tmpdir } from 'node:os'
import { join } from 'node:path'
import test from 'node:test'
import { checks, staged } from './lint-staged.mjs'

test('routes mixed files once and skips deleted documents', () => {
  assert.deepEqual(checks(['a b.md', 'removed.md', '.github/x.yml', 'other'], path => path !== 'removed.md'), [
    ['npx', '--no-install', 'markdownlint', './a b.md'],
    ['npx', '--no-install', 'textlint', './a b.md'],
    ['uv', 'run', '--frozen', 'yamllint', './.github/x.yml']
  ])
})

test('expands checks for changed configuration', () => {
  assert.deepEqual(checks(['.textlintrc.json', '.yamllint', 'Makefile', 'package.json', 'mise.toml'], () => true), [
    ['npm', 'ci', '--dry-run', '--ignore-scripts', '--no-audit', '--no-fund'],
    ['mise', 'tasks', 'ls'],
    ['npx', '--no-install', 'textlint', '**/*.md'],
    ['uv', 'run', '--frozen', 'yamllint', '.'],
    ['uv', 'run', '--frozen', 'mbake', 'format', '--config', '.mbake.toml', '--check', 'Makefile'],
    ['uv', 'run', '--frozen', 'mbake', 'validate', '--config', '.mbake.toml', 'Makefile']
  ])
})

test('groups Maven goals and limits test changes to test checks', () => {
  const main = 'eorules-rules/src/main/java/Example.java'
  const unit = 'eorules-rules/src/test/java/ExampleTest.java'
  const java = ['mvn', '-B', '-ntp', '-pl', 'eorules-rules', '-am', '-Dsort.skip=true']
  const goals = [
    'license:check', 'test-compile', 'qulice:check',
    '-Dyoushallnotpass.offline=true', 'youshallnotpass:youshallnotpass'
  ]
  assert.deepEqual([
    checks([main, unit], () => true),
    checks([unit], () => true),
    checks(['pom.xml', main], () => false)
  ], [
    [[...java, ...goals, 'spotbugs:check']],
    [[...java, ...goals]],
    [[
      'mvn', '-B', '-ntp', '-Dsort.verifyFail=stop', '-Dsort.verifyFailOn=strict',
      'sortpom:verify', 'clean', ...goals, 'spotbugs:check'
    ]]
  ])
})

test('ignores unrelated files and fixture POMs', () => {
  assert.deepEqual(checks(['.gitignore', 'src/it/named-diagram/pom.xml']), [])
})

test('checks the index and restores local edits after success and failure', async t => {
  for (const key of ['GIT_DIR', 'GIT_WORK_TREE', 'GIT_INDEX_FILE', 'GIT_COMMON_DIR']) delete process.env[key]
  const original = process.cwd()
  const dir = mkdtempSync(join(tmpdir(), 'hook-'))
  t.after(() => {
    process.chdir(original)
    rmSync(dir, { recursive: true, force: true })
  })
  process.chdir(dir)
  const git = (...args) => execFileSync('git', ['-c', 'core.hooksPath=/dev/null', ...args], { encoding: 'utf8' })
  git('init', '-q')
  writeFileSync('old.md', 'original')
  git('add', 'old.md')
  git('-c', 'user.name=Test', '-c', 'user.email=test@example.org', 'commit', '--no-gpg-sign', '-qm', 'initial')
  git('mv', 'old.md', 'new name.md')
  writeFileSync('new name.md', 'local')
  writeFileSync('other.md', 'untracked')
  const seen = []
  for (const fail of [false, true]) {
    const ok = await staged(command => {
      seen.push([command.at(-1), readFileSync('new name.md', 'utf8'), existsSync('other.md')])
      if (fail) throw new Error('simulated lint failure')
    })
    seen.push([ok, git('show', ':new name.md'), readFileSync('new name.md', 'utf8'), readFileSync('other.md', 'utf8')])
  }
  assert.deepEqual(seen, [
    ['./new name.md', 'original', false],
    ['./new name.md', 'original', false],
    [true, 'original', 'local', 'untracked'],
    ['./new name.md', 'original', false],
    [false, 'original', 'local', 'untracked']
  ])
})

test('selects one module and its prerequisites or the full reactor', () => {
  const annotations = 'eorules-annotations/pom.xml'
  const rules = 'eorules-rules/pom.xml'
  assert.deepEqual([[annotations], [annotations, rules], ['pom.xml']].map(paths =>
    checks(paths)[0].slice(3, 6)
  ), [
    ['-pl', 'eorules-annotations', '-am'],
    ['-Dsort.verifyFail=stop', '-Dsort.verifyFailOn=strict', 'sortpom:verify'],
    ['-Dsort.verifyFail=stop', '-Dsort.verifyFailOn=strict', 'sortpom:verify']
  ])
})
