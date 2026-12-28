# Copilot instructions for `eorules`

## Build, test, and lint commands

Use the Mise tasks first; CI uses the same tasks and lifecycle.

```bash
# one-time local setup
mise trust
mise install
mise run setup

# full checks
mise run lint
mise run test
mise run check
mise exec -- mvn youshallnotpass:youshallnotpass
```

Targeted commands:

```bash
# Java-only quality checks (SortPom, license headers, Qulice, JTCOP, SpotBugs)
mise run lint:java

# Markdown + branch + YAML/Makefile checks
mise run lint:node
mise run lint:python

# run one test class (module-scoped)
mise exec -- mvn -pl eorules-rules -Dtest=ClassesShouldNotHavePrivateMethodsRuleTest test

# run one test method
mise exec -- mvn -pl eorules-rules -Dtest=ClassesShouldNotHavePrivateMethodsRuleTest#checksClassWithPrivateMethod test
```

Git hooks:

- `.husky/pre-commit` runs `mise run lint:staged`.
- `.husky/commit-msg` runs commitlint and requires an issue reference such as `See #123`.

## High-level architecture

This is a Maven multi-module reactor:

- `eorules-annotations`: lightweight runtime annotations (`@SuppressEoRule`, `@ExcludeFromArchUnit` legacy).
- `eorules-rules` (artifactId `eorules`): ArchUnit rule implementations.

Rule implementation flow in `eorules-rules`:

1. Public rule classes (for example `ClassesShouldNotHavePrivateMethodsRule`) extend `ArchRuleEnvelope`.
2. Each rule delegates to one custom `ArchCondition` in `conditions/`.
3. Conditions compose reusable predicates/collections from `conditions/predicates` and `conditions/collections`.
4. `conditions/messages` defines violation text.
5. `conditions/suppression/IsSuppressed` handles suppression and checks `@SuppressEoRule` on both member and owning class.

Tests rely on ArchUnit imports plus fixture classes under `src/test/java/.../examples` and dedicated predicate fixtures.

## Key conventions in this repository

- Keep package namespace under `com.github.roroche` unless you also update NullAway’s `AnnotatedPackages` compiler arg in root `pom.xml`.
- New rules should follow the existing layering: `...Rule` -> `ArchCondition` -> predicate/message helpers, not monolithic condition code.
- If a rule is suppressible, wire suppression through `@SuppressEoRule` keys from the annotation constants (avoid ad-hoc string literals).
- Write tests in the EO style from <https://www.yegor256.com/2017/05/17/single-statement-unit-tests.html>: one assertion per test method, no Arrange/Act/Assert template blocks.
- When building collections, do not use `List.of(...)`; use Cactoos collections such as `new ListOf<>(...)` to stay consistent with the project style.
- Keep the MIT header and Javadoc style in Java files (`license-maven-plugin`, Qulice, and JTCOP enforce this).
- Respect the `youshallnotpass` checks in all production and test code.
- Keep these rule families green: `nullfree` / `staticfree` / `allfinal` / `allpublic` / `setterfree` / `nomultiplereturn`.
- Quality gates are strict by design: keep code coverage at 100 percent and mutation score at 100 percent; `mvn clean verify` is the CI baseline.
- Follow validated branch naming (`feature|fix|hotfix|release|doc/<issue>/<kebab-case>` or `main` / `renovate/*`), and make commit messages reference a GitHub issue.
