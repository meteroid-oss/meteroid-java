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
public final class EntitlementCheckReasonType implements ToQueryParam {
    /** The value {@code "denied"}. */
    public static final EntitlementCheckReasonType DENIED =
            new EntitlementCheckReasonType("denied", Value.DENIED);

    /** The value {@code "misconfigured"}. */
    public static final EntitlementCheckReasonType MISCONFIGURED =
            new EntitlementCheckReasonType("misconfigured", Value.MISCONFIGURED);

    /** The value {@code "unavailable"}. */
    public static final EntitlementCheckReasonType UNAVAILABLE =
            new EntitlementCheckReasonType("unavailable", Value.UNAVAILABLE);

    private static final Map<String, EntitlementCheckReasonType> constants =
            Map.ofEntries(
                    Map.entry("denied", DENIED),
                    Map.entry("misconfigured", MISCONFIGURED),
                    Map.entry("unavailable", UNAVAILABLE));

    private final String value;
    private final Value variant;

    private EntitlementCheckReasonType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EntitlementCheckReasonType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EntitlementCheckReasonType of(String value) {
        EntitlementCheckReasonType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EntitlementCheckReasonType(value, Value._UNKNOWN);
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
                    "unknown EntitlementCheckReasonType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EntitlementCheckReasonType
                && Objects.equals(value, ((EntitlementCheckReasonType) o).value);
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
        /** The {@code DENIED} constant. */
        DENIED,
        /** The {@code MISCONFIGURED} constant. */
        MISCONFIGURED,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DENIED} constant. */
        DENIED,
        /** The {@code MISCONFIGURED} constant. */
        MISCONFIGURED,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
