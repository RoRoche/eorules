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
import com.tngtech.archunit.lang.CompositeArchRule;
import java.util.Iterator;
import org.cactoos.Scalar;

/**
 * Builds one composite ArchUnit rule from a profile.
 *
 * @since 0.0.3
 */
final class CompositeProfileRule implements Scalar<ArchRule> {

    /**
     * Source profile.
     */
    private final RuleProfile profile;

    /**
     * Ctor.
     *
     * @param profile Source profile
     */
    CompositeProfileRule(final RuleProfile profile) {
        this.profile = profile;
    }

    @SuppressWarnings("allfinal")
    @Override
    public ArchRule value() {
        final Iterator<ArchRule> rules = this.profile.rules().iterator();
        if (!rules.hasNext()) {
            throw new IllegalArgumentException("Profile must contain at least one rule");
        }
        CompositeArchRule composite = CompositeArchRule.of(rules.next());
        while (rules.hasNext()) {
            composite = composite.and(rules.next());
        }
        return composite;
    }
}
