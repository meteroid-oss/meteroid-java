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
public final class PolicyResets implements ToQueryParam {
    /** The value {@code "BILLING_CYCLE"}. */
    public static final PolicyResets BILLING_CYCLE =
            new PolicyResets("BILLING_CYCLE", Value.BILLING_CYCLE);

    /** The value {@code "CALENDAR"}. */
    public static final PolicyResets CALENDAR = new PolicyResets("CALENDAR", Value.CALENDAR);

    /** The value {@code "FIXED"}. */
    public static final PolicyResets FIXED = new PolicyResets("FIXED", Value.FIXED);

    /** The value {@code "SLIDING"}. */
    public static final PolicyResets SLIDING = new PolicyResets("SLIDING", Value.SLIDING);

    /** The value {@code "NEVER"}. */
    public static final PolicyResets NEVER = new PolicyResets("NEVER", Value.NEVER);

    private static final Map<String, PolicyResets> constants =
            Map.ofEntries(
                    Map.entry("BILLING_CYCLE", BILLING_CYCLE),
                    Map.entry("CALENDAR", CALENDAR),
                    Map.entry("FIXED", FIXED),
                    Map.entry("SLIDING", SLIDING),
                    Map.entry("NEVER", NEVER));

    private final String value;
    private final Value variant;

    private PolicyResets(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PolicyResets holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PolicyResets of(String value) {
        PolicyResets constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PolicyResets(value, Value._UNKNOWN);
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
                    "unknown PolicyResets: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PolicyResets && Objects.equals(value, ((PolicyResets) o).value);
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
        /** The {@code BILLING_CYCLE} constant. */
        BILLING_CYCLE,
        /** The {@code CALENDAR} constant. */
        CALENDAR,
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code SLIDING} constant. */
        SLIDING,
        /** The {@code NEVER} constant. */
        NEVER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BILLING_CYCLE} constant. */
        BILLING_CYCLE,
        /** The {@code CALENDAR} constant. */
        CALENDAR,
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code SLIDING} constant. */
        SLIDING,
        /** The {@code NEVER} constant. */
        NEVER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
