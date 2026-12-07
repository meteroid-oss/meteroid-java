// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * <code>sales_led</code> for a subscription a person sold (its reasons say how), else <code>
 * self_serve</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutSegment implements ToQueryParam {
    /** The value {@code "self_serve"}. */
    public static final RolloutSegment SELF_SERVE =
            new RolloutSegment("self_serve", Value.SELF_SERVE);

    /** The value {@code "sales_led"}. */
    public static final RolloutSegment SALES_LED = new RolloutSegment("sales_led", Value.SALES_LED);

    private static final Map<String, RolloutSegment> constants =
            Map.ofEntries(Map.entry("self_serve", SELF_SERVE), Map.entry("sales_led", SALES_LED));

    private final String value;
    private final Value variant;

    private RolloutSegment(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutSegment holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutSegment of(String value) {
        RolloutSegment constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutSegment(value, Value._UNKNOWN);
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
                    "unknown RolloutSegment: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutSegment && Objects.equals(value, ((RolloutSegment) o).value);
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
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SALES_LED} constant. */
        SALES_LED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SALES_LED} constant. */
        SALES_LED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
