// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How events write amounts of money: in whole units (<code>19.99</code>), or in the minor unit of
 * the subscription's currency, whatever its number of decimals (<code>1999</code> is 19.99 USD,
 * 1999 JPY or 1.999 BHD).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AmountsIn implements ToQueryParam {
    /** The value {@code "whole_units"}. */
    public static final AmountsIn WHOLE_UNITS = new AmountsIn("whole_units", Value.WHOLE_UNITS);

    /** The value {@code "minor_units"}. */
    public static final AmountsIn MINOR_UNITS = new AmountsIn("minor_units", Value.MINOR_UNITS);

    private static final Map<String, AmountsIn> constants =
            Map.ofEntries(
                    Map.entry("whole_units", WHOLE_UNITS), Map.entry("minor_units", MINOR_UNITS));

    private final String value;
    private final Value variant;

    private AmountsIn(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AmountsIn holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AmountsIn of(String value) {
        AmountsIn constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AmountsIn(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown AmountsIn: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AmountsIn && Objects.equals(value, ((AmountsIn) o).value);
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
        /** The {@code WHOLE_UNITS} constant. */
        WHOLE_UNITS,
        /** The {@code MINOR_UNITS} constant. */
        MINOR_UNITS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WHOLE_UNITS} constant. */
        WHOLE_UNITS,
        /** The {@code MINOR_UNITS} constant. */
        MINOR_UNITS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
