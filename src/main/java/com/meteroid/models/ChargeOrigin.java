// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a charge of the subscription comes from: <code>plan</code> a charge of its plan, its price
 * the plan's or overridden for this subscription; <code>add_on</code> one of its add-ons; <code>
 * amendment</code> added to this subscription beside its plan, at its creation or by an amendment.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChargeOrigin implements ToQueryParam {
    /** The value {@code "plan"}. */
    public static final ChargeOrigin PLAN = new ChargeOrigin("plan", Value.PLAN);

    /** The value {@code "add_on"}. */
    public static final ChargeOrigin ADD_ON = new ChargeOrigin("add_on", Value.ADD_ON);

    /** The value {@code "amendment"}. */
    public static final ChargeOrigin AMENDMENT = new ChargeOrigin("amendment", Value.AMENDMENT);

    private static final Map<String, ChargeOrigin> constants =
            Map.ofEntries(
                    Map.entry("plan", PLAN),
                    Map.entry("add_on", ADD_ON),
                    Map.entry("amendment", AMENDMENT));

    private final String value;
    private final Value variant;

    private ChargeOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChargeOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChargeOrigin of(String value) {
        ChargeOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChargeOrigin(value, Value._UNKNOWN);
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
                    "unknown ChargeOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChargeOrigin && Objects.equals(value, ((ChargeOrigin) o).value);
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
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
