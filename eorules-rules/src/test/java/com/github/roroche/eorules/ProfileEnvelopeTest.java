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
 * Tests for immutable profile customizations.
 *
 * @since 0.0.4
 */
@SuppressWarnings({"allpublic", "JTCOP.RuleAssertionMessage"})
final class ProfileEnvelopeTest {

    @Test
    void addsOneRuleWith() {
        MatcherAssert.assertThat(
            "with() must append one extra rule",
            ProfileTestSupport.count(
                new RecommendedProfile().with(new ClassesShouldNotHavePrivateMethodsRule())
            ),
            new IsEqual<>(4)
        );
    }

    @Test
    void keepsOriginUnchangedWith() {
        MatcherAssert.assertThat(
            "with() must not mutate the source profile",
            ProfileTestSupport.count(new RecommendedProfile()),
            new IsEqual<>(3)
        );
    }

    @Test
    void removesOneRuleByIdWithout() {
        MatcherAssert.assertThat(
            "without() must remove one matching stable rule identifier",
            ProfileTestSupport.count(
                new StrictProfile().without(RuleId.NO_PRIVATES)
            ),
            new IsEqual<>(5)
        );
    }

    @Test
    void keepsOriginUnchangedWithout() {
        MatcherAssert.assertThat(
            "without() must not mutate the source profile",
            ProfileTestSupport.count(new StrictProfile()),
            new IsEqual<>(6)
        );
    }
}
