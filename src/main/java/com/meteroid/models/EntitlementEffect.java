// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a row combines with the value of the owners before it: the feature's defaults, then the plan
 * and its version, the subscription, its add-ons and the customer's overrides, in that order.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EntitlementEffect implements ToQueryParam {
    /** The value {@code "set"}. */
    public static final EntitlementEffect SET = new EntitlementEffect("set", Value.SET);

    /** The value {@code "add"}. */
    public static final EntitlementEffect ADD = new EntitlementEffect("add", Value.ADD);

    /** The value {@code "raise_to"}. */
    public static final EntitlementEffect RAISE_TO =
            new EntitlementEffect("raise_to", Value.RAISE_TO);

    /** The value {@code "cap_at"}. */
    public static final EntitlementEffect CAP_AT = new EntitlementEffect("cap_at", Value.CAP_AT);

    private static final Map<String, EntitlementEffect> constants =
            Map.ofEntries(
                    Map.entry("set", SET),
                    Map.entry("add", ADD),
                    Map.entry("raise_to", RAISE_TO),
                    Map.entry("cap_at", CAP_AT));

    private final String value;
    private final Value variant;

    private EntitlementEffect(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EntitlementEffect holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EntitlementEffect of(String value) {
        EntitlementEffect constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EntitlementEffect(value, Value._UNKNOWN);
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
                    "unknown EntitlementEffect: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EntitlementEffect
                && Objects.equals(value, ((EntitlementEffect) o).value);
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
        /** The {@code SET} constant. */
        SET,
        /** The {@code ADD} constant. */
        ADD,
        /** The {@code RAISE_TO} constant. */
        RAISE_TO,
        /** The {@code CAP_AT} constant. */
        CAP_AT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SET} constant. */
        SET,
        /** The {@code ADD} constant. */
        ADD,
        /** The {@code RAISE_TO} constant. */
        RAISE_TO,
        /** The {@code CAP_AT} constant. */
        CAP_AT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
