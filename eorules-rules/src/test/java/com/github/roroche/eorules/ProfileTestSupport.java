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

import com.tngtech.archunit.lang.ArchRule;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

/**
 * Shared helpers for profile tests.
 *
 * @since 0.0.3
 */
@SuppressWarnings({"allpublic", "allfinal", "staticfree"})
final class ProfileTestSupport {

    /**
     * Utility class.
     */
    private ProfileTestSupport() {
    }

    /**
     * Stable rule descriptions in one profile.
     *
     * @param profile Profile to inspect
     * @return Description set
     */
    static Set<String> descriptions(final RuleProfile profile) {
        return StreamSupport.stream(profile.rules().spliterator(), false)
            .map(ArchRule::getDescription)
            .collect(Collectors.toSet());
    }

    /**
     * Rule count in one profile.
     *
     * @param profile Profile to inspect
     * @return Rule count
     */
    static int count(final RuleProfile profile) {
        return (int) StreamSupport.stream(profile.rules().spliterator(), false).count();
    }
}
