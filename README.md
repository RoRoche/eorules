# eorules

Set of custom ArchUnit rules to ensure [Elegant Objects](https://www.elegantobjects.org/) principles respect.

`eorules` helps you design and craft code that respect strong object-oriented programming paradigm.

[![Build Status](https://github.com/RoRoche/eorules/actions/workflows/build-java.yml/badge.svg)](https://github.com/RoRoche/eorules/actions)
[![Python CI](https://github.com/RoRoche/eorules/actions/workflows/python.yml/badge.svg)](https://github.com/RoRoche/eorules/actions/workflows/python.yml)
![Nodes.js CI](https://github.com/RoRoche/eorules/actions/workflows/build-npm.yml/badge.svg)

![EO principles respected here](https://www.elegantobjects.org/badge.svg)
[![DevOps By Rultor.com](https://www.rultor.com/b/RoRoche/eorules)](https://www.rultor.com/p/RoRoche/eorules)
![We recommend IntelliJ IDEA](https://www.elegantobjects.org/intellij-idea.svg)

[![PDD status](https://www.0pdd.com/svg?name=RoRoche/eorules)](https://www.0pdd.com/p?name=RoRoche/eorules)

[![codecov](https://codecov.io/github/RoRoche/eorules/graph/badge.svg?branch=main)](https://app.codecov.io/github/RoRoche/eorules)
[![Mutation testing badge](https://img.shields.io/endpoint?style=flat&url=https%3A%2F%2Fbadge-api.stryker-mutator.io%2Fgithub.com%2FRoRoche%2Feorules%2Fmain)](https://dashboard.stryker-mutator.io/reports/github.com/RoRoche/eorules/main)

[![Hits-of-Code](https://hitsofcode.com/github/RoRoche/eorules?branch=main)](https://hitsofcode.com/github/RoRoche/eorules/view?branch=main)

[![Bugs](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=bugs)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Code Smells](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=code_smells)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Duplicated Lines (%)](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=duplicated_lines_density)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Lines of Code](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=ncloc)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Reliability Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=reliability_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Security Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=security_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Technical Debt](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=sqale_index)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Maintainability Rating](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=sqale_rating)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)
[![Vulnerabilities](https://sonarcloud.io/api/project_badges/measure?project=RoRoche_eorules&metric=vulnerabilities)](https://sonarcloud.io/summary/new_code?id=RoRoche_eorules)

![nullfree status](https://youshallnotpass.dev/nullfree/RoRoche/eorules)
![staticfree status](https://youshallnotpass.dev/staticfree/RoRoche/eorules)
![allfinal status](https://youshallnotpass.dev/allfinal/RoRoche/eorules)
![allpublic status](https://youshallnotpass.dev/allpublic/RoRoche/eorules)
![setterfree status](https://youshallnotpass.dev/setterfree/RoRoche/eorules)
![nomultiplereturn status](https://youshallnotpass.dev/nomultiplereturn/RoRoche/eorules)

[![Maven Central](https://img.shields.io/maven-central/v/com.github.roroche/eorules.svg?label=Maven%20Central)](https://search.maven.org/artifact/com.github.roroche/eorules)
[![Javadoc](https://javadoc.io/badge2/com.github.roroche/eorules/javadoc.svg)](https://javadoc.io/doc/com.github.roroche/eorules)

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](https://github.com/RoRoche/eorules/blob/main/LICENSE)

## ✨ Features

- Check that [classes are abstract or final](https://www.yegor256.com/2014/11/20/seven-virtues-of-good-object.html#7-his-class-is-either-final-or-abstract)
- Check that [classes have no static methods](https://www.yegor256.com/2017/02/07/private-method-is-new-class.html)
- Check that [classes have no getters and no setters](https://www.yegor256.com/2014/09/16/getters-and-setters-are-evil.html)
- Check that [classes have no private methods](https://www.yegor256.com/2017/02/07/private-method-is-new-class.html)
- Check that [fields are final](https://www.yegor256.com/2014/11/20/seven-virtues-of-good-object.html#4-he-is-immutable)
- Check that [public methods are defined in interface](https://www.yegor256.com/2014/11/20/seven-virtues-of-good-object.html#2-he-works-by-contracts)

## 📥 Installation

`eorules` ships as two Maven artifacts:

- `eorules-annotations`: lightweight annotations for production code. It has no ArchUnit dependency.
- `eorules`: the ArchUnit rules implementation. Keep it on the test classpath.

Add both dependencies to your project:

```xml
<dependency>
    <groupId>com.github.roroche</groupId>
    <artifactId>eorules-annotations</artifactId>
    <version>${latest.version}</version>
</dependency>
```

```xml
<dependency>
    <groupId>com.github.roroche</groupId>
    <artifactId>eorules</artifactId>
    <version>${latest.version}</version>
    <scope>test</scope>
</dependency>
```

This keeps application code free to use suppression annotations without making the ArchUnit
implementation a production dependency.

## 🚀 Usage

```java
class ArchitectureTest {

    private final JavaClasses classes = new ClassFileImporter()
        .withImportOption(ImportOption.Predefined.DO_NOT_INCLUDE_TESTS)
        .importPackages("com.example");

    @Test
    void checksClassesAreAbstractOrFinal() {
        new ClassesAreAbstractOrFinalRule().check(this.classes);
    }

    @Test
    void checksThereAreNoStaticMethods() {
        new ClassesShouldHaveNoStaticMethodsRule().check(this.classes);
    }

    @Test
    void checksClassesDoNotHaveGettersOrSetters() {
        new ClassesShouldNotHaveGettersOrSettersRule().check(this.classes);
    }

    @Test
    void checksClassesDoNotHavePrivateMethods() {
        new ClassesShouldNotHavePrivateMethodsRule().check(this.classes);
    }

    @Test
    void checksFieldsAreFinal() {
        new FieldsShouldBeFinalRule().check(this.classes);
    }

    @Test
    void checksPublicMethodsAreDeclaredInInterfaces() {
        new PublicMethodsDeclaredInInterfacesRule().check(this.classes);
    }
}
```

## 🧭 Rule profiles

`eorules` now provides predefined profiles so a team can start from one ArchUnit rule object.

### Strict profile

```java
import com.github.roroche.eorules.ProfileRule;
import com.github.roroche.eorules.StrictProfile;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.example")
class ArchitectureTest {

    @ArchTest
    static final ArchRule elegantObjects =
        new ProfileRule(new StrictProfile());
}
```

### Recommended profile

```java
import com.github.roroche.eorules.ProfileRule;
import com.github.roroche.eorules.RecommendedProfile;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.example")
class ArchitectureTest {

    @ArchTest
    static final ArchRule elegantObjects =
        new ProfileRule(new RecommendedProfile());
}
```

### Immutable customization

```java
import com.github.roroche.eorules.ClassesShouldNotHavePrivateMethodsRule;
import com.github.roroche.eorules.ProfileEnvelope;
import com.github.roroche.eorules.RecommendedProfile;
import com.github.roroche.eorules.RuleId;
import com.github.roroche.eorules.StrictProfile;

final ProfileEnvelope enriched = new RecommendedProfile()
    .with(new ClassesShouldNotHavePrivateMethodsRule());

final ProfileEnvelope softened = new StrictProfile()
    .without(RuleId.NO_PRIVATES);
```

### Baseline for legacy projects

Wrap a profile in `BaselinedProfile` to accept historical violations while blocking new ones.

```java
import com.github.roroche.eorules.BaselinedProfile;
import com.github.roroche.eorules.ProfileRule;
import com.github.roroche.eorules.StrictProfile;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(packages = "com.example")
class ArchitectureTest {

    @ArchTest
    static final ArchRule elegantObjects =
        new ProfileRule(new BaselinedProfile(new StrictProfile()));
}
```

Initialize the freeze store once:

```bash
mvn test -Darchunit.freeze.store.default.allowStoreCreation=true
```

Recommended `src/test/resources/archunit.properties`:

```properties
freeze.store.default.path=architecture-baseline
freeze.store.default.allowStoreCreation=false
freeze.store.default.allowStoreUpdate=true
freeze.refreeze=false
```

`RuleId` values (`EO001` ... `EO007`) stay stable, and each rule description includes one.
That keeps baseline storage consistent across profile composition and long-lived refactors.

## 🧩 Modules

The Maven reactor contains:

```text
eorules
├── eorules-annotations
└── eorules-rules
```

The `eorules-rules` module keeps the existing `com.github.roroche:eorules` artifactId for
backward compatibility. Existing rule classes such as `ClassesAreAbstractOrFinalRule` remain
in the `com.github.roroche.eorules` package.

## 🔕 Suppression

Use `@SuppressEoRule` to suppress one specific rule on a class or member.

```java
import com.github.roroche.eorules.SuppressEoRule;

@SuppressEoRule("no-private-methods")
public final class Example {
    private void helper() {
        // Suppressed only for the no-private-methods rule.
    }
}
```

Member-level suppression works where the rule checks a member:

```java
import com.github.roroche.eorules.SuppressEoRule;

public final class Example {
    @SuppressEoRule("no-getters-or-setters")
    public String getName() {
        return "name";
    }
}
```

Suppress rule keys on the same element:

```java
import com.github.roroche.eorules.SuppressEoRule;

@SuppressEoRule({
    "no-static-methods",
    "public-methods-in-interfaces"
})
public final class Example {
    public static void action() {
    }

    public void print() {
    }
}
```

A member has suppression when either the member itself or its declaring class declares the matching
rule key. Each key suppresses its corresponding rule.

Supported suppression keys:

| Key | Rule |
| --- | --- |
| `classes-abstract-or-final` | `ClassesAreAbstractOrFinalRule` |
| `no-static-methods` | `ClassesShouldHaveNoStaticMethodsRule` |
| `no-getters-or-setters` | `ClassesShouldNotHaveGettersOrSettersRule` |
| `no-private-methods` | `ClassesShouldNotHavePrivateMethodsRule` |
| `fields-final` | `FieldsShouldBeFinalRule` |
| `public-methods-in-interfaces` | `PublicMethodsDeclaredInInterfacesRule` |

The keys are also exposed as constants on `SuppressEoRule`, for example
`SuppressEoRule.NO_PRIVATES`.

`@ExcludeFromArchUnit` remains available for backward compatibility, but prefer `@SuppressEoRule`.
One local exception should not disable every eorules check for a class.

## 🏭 Production-ready contribution style

When extending this repository (new rule, predicate, or condition), keep the test and collection
style aligned with Elegant Objects:

- Write tests with one assertion per test method (single-statement unit tests).
- Build collections with Cactoos types such as `new ListOf<>(...)`, not `List.of(...)`.
- Keep `youshallnotpass` checks green and preserve 100 percent coverage plus 100 percent mutation score.

Example test style (single assertion):

```java
@Test
void reportsPrivateMethodViolation() {
    MatcherAssert.assertThat(
        "Private-method rule should report a private method",
        new ClassesShouldNotHavePrivateMethodsRule().evaluate(
            new ClassFileImporter().importClasses(PrivateMethodSample.class)
        ),
        new HasViolationCount(1)
    );
}
```

Example collection style with Cactoos:

```java
import org.cactoos.list.ListOf;

final List<String> keys = new ListOf<>(
    SuppressEoRule.NO_PRIVATES,
    SuppressEoRule.NO_ACCESSORS
);
```

## 🤝 Contributing

Contributions are welcome!

If you'd like to report a bug, suggest a feature, or submit a pull request, please read our
👉 **[Contributing Guide](CONTRIBUTING.md)**

It contains everything you need to know about:

- Development setup
- Coding standards
- Commit conventions
- Pull request process
- Quality requirements

Thank you for helping improve `eorules` 🚀

## ⭐ Star History

<a href="https://www.star-history.com/?repos=RoRoche%2Feorules&type=date&legend=top-left">
 <picture>
   <source media="(prefers-color-scheme: dark)" srcset="https://api.star-history.com/chart?repos=RoRoche/eorules&type=date&theme=dark&legend=top-left&sealed_token=vKMj3BQLkDtEcevejGz9e43WiXFZqYIEyd1Sz-ScfSvPXiyQBpT-2su1bueWC6PENkANyTJa3Ge2nmxD1SWALxmamQyMS77tTG8DOur2DXmSdf2LUWH2Ew" />
   <source media="(prefers-color-scheme: light)" srcset="https://api.star-history.com/chart?repos=RoRoche/eorules&type=date&legend=top-left&sealed_token=vKMj3BQLkDtEcevejGz9e43WiXFZqYIEyd1Sz-ScfSvPXiyQBpT-2su1bueWC6PENkANyTJa3Ge2nmxD1SWALxmamQyMS77tTG8DOur2DXmSdf2LUWH2Ew" />
   <img alt="Star History Chart" src="https://api.star-history.com/chart?repos=RoRoche/eorules&type=date&legend=top-left&sealed_token=vKMj3BQLkDtEcevejGz9e43WiXFZqYIEyd1Sz-ScfSvPXiyQBpT-2su1bueWC6PENkANyTJa3Ge2nmxD1SWALxmamQyMS77tTG8DOur2DXmSdf2LUWH2Ew" />
 </picture>
</a>

## 📄 License

Distributed under the MIT License. See [LICENSE](LICENSE) for more information.
