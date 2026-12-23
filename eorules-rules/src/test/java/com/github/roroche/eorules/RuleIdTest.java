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

import org.hamcrest.MatcherAssert;
import org.hamcrest.core.IsEqual;
import org.junit.jupiter.api.Test;

/**
 * Tests for stable {@link RuleId} descriptions.
 *
 * @since 0.0.3
 */
@SuppressWarnings({"allpublic", "JTCOP.RuleAssertionMessage"})
final class RuleIdTest {

    @Test
    void tagsClassFinalityRuleDescription() {
        MatcherAssert.assertThat(
            "Class finality rule must expose a stable identifier",
            new ClassesAreAbstractOrFinalRule().getDescription(),
            new IsEqual<>(RuleId.CLASS_FINALITY.description())
        );
    }

    @Test
    void tagsNoStaticRuleDescription() {
        MatcherAssert.assertThat(
            "No-static rule must expose a stable identifier",
            new ClassesShouldHaveNoStaticMethodsRule().getDescription(),
            new IsEqual<>(RuleId.NO_STATIC_METHODS.description())
        );
    }

    @Test
    void tagsNoAccessorsRuleDescription() {
        MatcherAssert.assertThat(
            "No-accessors rule must expose a stable identifier",
            new ClassesShouldNotHaveGettersOrSettersRule().getDescription(),
            new IsEqual<>(RuleId.NO_ACCESSORS.description())
        );
    }

    @Test
    void tagsNoPrivateMethodsRuleDescription() {
        MatcherAssert.assertThat(
            "No-private-methods rule must expose a stable identifier",
            new ClassesShouldNotHavePrivateMethodsRule().getDescription(),
            new IsEqual<>(RuleId.NO_PRIVATES.description())
        );
    }

    @Test
    void tagsFieldsFinalRuleDescription() {
        MatcherAssert.assertThat(
            "Fields-final rule must expose a stable identifier",
            new FieldsShouldBeFinalRule().getDescription(),
            new IsEqual<>(RuleId.FIELDS_FINAL.description())
        );
    }

    @Test
    void tagsPublicContractsRuleDescription() {
        MatcherAssert.assertThat(
            "Public-contracts rule must expose a stable identifier",
            new PublicMethodsDeclaredInInterfacesRule().getDescription(),
            new IsEqual<>(RuleId.PUBLIC_CONTRACTS.description())
        );
    }

    @Test
    void exposesSuppressionKey() {
        MatcherAssert.assertThat(
            "Rule identifier must expose the expected suppression key",
            RuleId.NO_PRIVATES.suppression(),
            new IsEqual<>(SuppressEoRule.NO_PRIVATES)
        );
    }
}
