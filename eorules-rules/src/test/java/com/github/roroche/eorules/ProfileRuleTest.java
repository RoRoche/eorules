/*
 * MIT License
 *
 * Copyright (c) 2026 Romain Rochegude
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.github.roroche.eorules;

import com.github.roroche.eorules.examples.invalid.ClassWithPrivateMethod;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.hamcrest.core.IsEqual;
import org.hamcrest.core.IsNot;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link ProfileRule}.
 *
 * @since 0.0.3
 */
@SuppressWarnings({"allpublic", "JTCOP.RuleAssertionMessage"})
final class ProfileRuleTest {

    @Test
    void buildsOneCompositeArchRule() {
        MatcherAssert.assertThat(
            "ProfileRule description must be exposed by the composed rule",
            new ProfileRule(new StrictProfile()).getDescription(),
            new IsNot<>(Matchers.emptyString())
        );
    }

    @Test
    void rejectsEmptyProfiles() {
        final RuleProfile empty = new CustomProfile();
        MatcherAssert.assertThat(
            "ProfileRule must reject an empty profile",
            Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> new ProfileRule(empty)
            ).getMessage(),
            new IsEqual<>("Profile must contain at least one rule")
        );
    }

    @Test
    void evaluatesAllRulesFromProfile() {
        MatcherAssert.assertThat(
            "ProfileRule must evaluate every rule from the profile",
            new ProfileRule(
                new CustomProfile(
                    new ClassesAreAbstractOrFinalRule(),
                    new ClassesShouldNotHavePrivateMethodsRule()
                )
            ).evaluate(
                new ClassFileImporter().importClasses(ClassWithPrivateMethod.class)
            ).hasViolation(),
            new IsEqual<>(true)
        );
    }
}
