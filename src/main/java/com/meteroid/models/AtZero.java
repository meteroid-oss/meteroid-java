// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What usage priced in a credit unit does once the customer's credit in it runs out, in the words
 * of a feature's <code>at_limit</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AtZero implements ToQueryParam {
    /** The value {@code "deny_new"}. */
    public static final AtZero DENY_NEW = new AtZero("deny_new", Value.DENY_NEW);

    /** The value {@code "allow_and_bill"}. */
    public static final AtZero ALLOW_AND_BILL = new AtZero("allow_and_bill", Value.ALLOW_AND_BILL);

    private static final Map<String, AtZero> constants =
            Map.ofEntries(
                    Map.entry("deny_new", DENY_NEW), Map.entry("allow_and_bill", ALLOW_AND_BILL));

    private final String value;
    private final Value variant;

    private AtZero(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AtZero holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AtZero of(String value) {
        AtZero constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AtZero(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown AtZero: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AtZero && Objects.equals(value, ((AtZero) o).value);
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
        /** The {@code DENY_NEW} constant. */
        DENY_NEW,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DENY_NEW} constant. */
        DENY_NEW,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
