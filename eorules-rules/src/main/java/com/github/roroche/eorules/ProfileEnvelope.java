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
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.cactoos.list.ListOf;

/**
 * Base immutable implementation for rule profiles.
 *
 * @since 0.0.4
 */
@SuppressWarnings("allfinal")
public abstract class ProfileEnvelope implements RuleProfile {

    /**
     * Rules of this profile.
     */
    private final List<ArchRule> profile;

    protected ProfileEnvelope(final Iterable<ArchRule> profile) {
        this.profile = new ListOf<>(profile);
    }

    @Override
    public final Iterable<ArchRule> rules() {
        return new ListOf<>(this.profile);
    }

    @Override
    public final ProfileEnvelope with(final ArchRule rule) {
        final List<ArchRule> extended = new ArrayList<>(this.profile);
        extended.add(rule);
        return new CustomProfile(extended);
    }

    @Override
    public final ProfileEnvelope without(final RuleId id) {
        return new CustomProfile(
            this.profile.stream()
                .filter((final ArchRule rule) -> !id.matches(rule))
                .collect(Collectors.toList())
        );
    }
}
