// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class RolloutSegmentReason implements ToQueryParam {
    /** The value {@code "quote"}. */
    public static final RolloutSegmentReason QUOTE = new RolloutSegmentReason("quote", Value.QUOTE);

    /** The value {@code "operator"}. */
    public static final RolloutSegmentReason OPERATOR =
            new RolloutSegmentReason("operator", Value.OPERATOR);

    /** The value {@code "sales_led_plan"}. */
    public static final RolloutSegmentReason SALES_LED_PLAN =
            new RolloutSegmentReason("sales_led_plan", Value.SALES_LED_PLAN);

    /** The value {@code "contract"}. */
    public static final RolloutSegmentReason CONTRACT =
            new RolloutSegmentReason("contract", Value.CONTRACT);

    /** The value {@code "negotiated"}. */
    public static final RolloutSegmentReason NEGOTIATED =
            new RolloutSegmentReason("negotiated", Value.NEGOTIATED);

    /** The value {@code "owner"}. */
    public static final RolloutSegmentReason OWNER = new RolloutSegmentReason("owner", Value.OWNER);

    private static final Map<String, RolloutSegmentReason> constants =
            Map.ofEntries(
                    Map.entry("quote", QUOTE),
                    Map.entry("operator", OPERATOR),
                    Map.entry("sales_led_plan", SALES_LED_PLAN),
                    Map.entry("contract", CONTRACT),
                    Map.entry("negotiated", NEGOTIATED),
                    Map.entry("owner", OWNER));

    private final String value;
    private final Value variant;

    private RolloutSegmentReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutSegmentReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutSegmentReason of(String value) {
        RolloutSegmentReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutSegmentReason(value, Value._UNKNOWN);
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
                    "unknown RolloutSegmentReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutSegmentReason
                && Objects.equals(value, ((RolloutSegmentReason) o).value);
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
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code OPERATOR} constant. */
        OPERATOR,
        /** The {@code SALES_LED_PLAN} constant. */
        SALES_LED_PLAN,
        /** The {@code CONTRACT} constant. */
        CONTRACT,
        /** The {@code NEGOTIATED} constant. */
        NEGOTIATED,
        /** The {@code OWNER} constant. */
        OWNER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code OPERATOR} constant. */
        OPERATOR,
        /** The {@code SALES_LED_PLAN} constant. */
        SALES_LED_PLAN,
        /** The {@code CONTRACT} constant. */
        CONTRACT,
        /** The {@code NEGOTIATED} constant. */
        NEGOTIATED,
        /** The {@code OWNER} constant. */
        OWNER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
