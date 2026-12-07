// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a card's rates are in: <code>money</code> (the default), a rate per currency on each key;
 * <code>credit_unit</code>, rates in the card's <code>credit_unit</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DenominationInput implements ToQueryParam {
    /** The value {@code "money"}. */
    public static final DenominationInput MONEY = new DenominationInput("money", Value.MONEY);

    /** The value {@code "credit_unit"}. */
    public static final DenominationInput CREDIT_UNIT =
            new DenominationInput("credit_unit", Value.CREDIT_UNIT);

    private static final Map<String, DenominationInput> constants =
            Map.ofEntries(Map.entry("money", MONEY), Map.entry("credit_unit", CREDIT_UNIT));

    private final String value;
    private final Value variant;

    private DenominationInput(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DenominationInput holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DenominationInput of(String value) {
        DenominationInput constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DenominationInput(value, Value._UNKNOWN);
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
                    "unknown DenominationInput: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DenominationInput
                && Objects.equals(value, ((DenominationInput) o).value);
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
        /** The {@code MONEY} constant. */
        MONEY,
        /** The {@code CREDIT_UNIT} constant. */
        CREDIT_UNIT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MONEY} constant. */
        MONEY,
        /** The {@code CREDIT_UNIT} constant. */
        CREDIT_UNIT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
