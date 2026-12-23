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

import org.cactoos.set.SetOf;
import org.hamcrest.MatcherAssert;
import org.hamcrest.core.IsEqual;
import org.junit.jupiter.api.Test;

/**
 * Tests for {@link StrictProfile}.
 *
 * @since 0.0.3
 */
@SuppressWarnings({"allpublic", "JTCOP.RuleAssertionMessage"})
final class StrictProfileTest {

    @Test
    void containsAllCurrentRules() {
        MatcherAssert.assertThat(
            "Strict profile must expose all stable rule identifiers",
            ProfileTestSupport.descriptions(new StrictProfile()),
            new IsEqual<>(
                new SetOf<>(
                    RuleId.CLASS_FINALITY.description(),
                    RuleId.NO_STATIC_METHODS.description(),
                    RuleId.NO_ACCESSORS.description(),
                    RuleId.NO_PRIVATES.description(),
                    RuleId.FIELDS_FINAL.description(),
                    RuleId.PUBLIC_CONTRACTS.description()
                )
            )
        );
    }

    @Test
    void exposesSixRules() {
        MatcherAssert.assertThat(
            "Strict profile must contain every supported rule",
            ProfileTestSupport.count(new StrictProfile()),
            new IsEqual<>(6)
        );
    }
}
