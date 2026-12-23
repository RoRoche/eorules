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

/**
 * Stable identifiers for eorules checks.
 *
 * @since 0.0.3
 */
@SuppressWarnings({"allpublic", "allfinal", "staticfree"})
public final class RuleId {

    /**
     * Classes are abstract or final.
     */
    public static final RuleId CLASS_FINALITY = new RuleId(
        "EO001",
        SuppressEoRule.CLASS_FINALITY,
        "classes should be abstract or final"
    );

    /**
     * Classes have no static methods.
     */
    public static final RuleId NO_STATIC_METHODS = new RuleId(
        "EO002",
        SuppressEoRule.NO_STATIC_METHODS,
        "classes should not have static methods"
    );

    /**
     * Classes have no getters or setters.
     */
    public static final RuleId NO_ACCESSORS = new RuleId(
        "EO003",
        SuppressEoRule.NO_ACCESSORS,
        "classes should not have getters or setters"
    );

    /**
     * Classes have no private methods.
     */
    public static final RuleId NO_PRIVATES = new RuleId(
        "EO004",
        SuppressEoRule.NO_PRIVATES,
        "classes should not have private methods"
    );

    /**
     * Fields are final.
     */
    public static final RuleId FIELDS_FINAL = new RuleId(
        "EO005",
        SuppressEoRule.FIELDS_FINAL,
        "fields should be final"
    );

    /**
     * Public methods are declared in interfaces.
     */
    public static final RuleId PUBLIC_CONTRACTS = new RuleId(
        "EO007",
        SuppressEoRule.PUBLIC_CONTRACTS,
        "public methods should be declared in interfaces"
    );

    /**
     * Stable code.
     */
    private final String code;

    /**
     * Suppression key.
     */
    private final String suppression;

    /**
     * Human description.
     */
    private final String rule;

    private RuleId(
        final String code,
        final String suppression,
        final String rule
    ) {
        this.code = code;
        this.suppression = suppression;
        this.rule = rule;
    }

    /**
     * Stable rule description for ArchUnit store.
     *
     * @return Stable description
     */
    String description() {
        return String.format("%s %s", this.code, this.rule);
    }

    /**
     * Suppression key bound to this identifier.
     *
     * @return Suppression key
     */
    String suppression() {
        return this.suppression;
    }

    /**
     * Matches one rule by its stable description.
     *
     * @param archrule Rule to compare
     * @return Matching status
     */
    boolean matches(final ArchRule archrule) {
        return this.description().equals(archrule.getDescription());
    }
}
