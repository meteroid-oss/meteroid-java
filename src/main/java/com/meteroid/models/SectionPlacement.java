// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a section reads on the document: <code>before_pricing</code> or <code>after_pricing</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SectionPlacement implements ToQueryParam {
    /** The value {@code "before_pricing"}. */
    public static final SectionPlacement BEFORE_PRICING =
            new SectionPlacement("before_pricing", Value.BEFORE_PRICING);

    /** The value {@code "after_pricing"}. */
    public static final SectionPlacement AFTER_PRICING =
            new SectionPlacement("after_pricing", Value.AFTER_PRICING);

    private static final Map<String, SectionPlacement> constants =
            Map.ofEntries(
                    Map.entry("before_pricing", BEFORE_PRICING),
                    Map.entry("after_pricing", AFTER_PRICING));

    private final String value;
    private final Value variant;

    private SectionPlacement(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SectionPlacement holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SectionPlacement of(String value) {
        SectionPlacement constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SectionPlacement(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws com.meteroid.exceptions.InvalidDataException when this version of the SDK does not
     *     know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown SectionPlacement: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SectionPlacement && Objects.equals(value, ((SectionPlacement) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code BEFORE_PRICING} constant. */
        BEFORE_PRICING,
        /** The {@code AFTER_PRICING} constant. */
        AFTER_PRICING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BEFORE_PRICING} constant. */
        BEFORE_PRICING,
        /** The {@code AFTER_PRICING} constant. */
        AFTER_PRICING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
