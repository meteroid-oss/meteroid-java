// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * When the seats an increase adds are in force: <code>immediate</code> at once, their prorated
 * invoice issued beside them as the subscription's invoicing says; <code>on_payment</code> once the
 * invoice billing them is paid, the change <code>pending_payment</code> until then (an increase
 * billing nothing applies at once).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SeatActivation implements ToQueryParam {
    /** The value {@code "immediate"}. */
    public static final SeatActivation IMMEDIATE = new SeatActivation("immediate", Value.IMMEDIATE);

    /** The value {@code "on_payment"}. */
    public static final SeatActivation ON_PAYMENT =
            new SeatActivation("on_payment", Value.ON_PAYMENT);

    private static final Map<String, SeatActivation> constants =
            Map.ofEntries(Map.entry("immediate", IMMEDIATE), Map.entry("on_payment", ON_PAYMENT));

    private final String value;
    private final Value variant;

    private SeatActivation(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SeatActivation holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SeatActivation of(String value) {
        SeatActivation constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SeatActivation(value, Value._UNKNOWN);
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
                    "unknown SeatActivation: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SeatActivation && Objects.equals(value, ((SeatActivation) o).value);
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
        /** The {@code IMMEDIATE} constant. */
        IMMEDIATE,
        /** The {@code ON_PAYMENT} constant. */
        ON_PAYMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code IMMEDIATE} constant. */
        IMMEDIATE,
        /** The {@code ON_PAYMENT} constant. */
        ON_PAYMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
