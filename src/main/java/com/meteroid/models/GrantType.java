// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * <code>paid</code> credit was bought and applies after tax, like a payment; <code>promotional
 * </code> credit was given and applies before tax, like a discount.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GrantType implements ToQueryParam {
    /** The value {@code "paid"}. */
    public static final GrantType PAID = new GrantType("paid", Value.PAID);

    /** The value {@code "promotional"}. */
    public static final GrantType PROMOTIONAL = new GrantType("promotional", Value.PROMOTIONAL);

    private static final Map<String, GrantType> constants =
            Map.ofEntries(Map.entry("paid", PAID), Map.entry("promotional", PROMOTIONAL));

    private final String value;
    private final Value variant;

    private GrantType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GrantType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GrantType of(String value) {
        GrantType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GrantType(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown GrantType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GrantType && Objects.equals(value, ((GrantType) o).value);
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
        /** The {@code PAID} constant. */
        PAID,
        /** The {@code PROMOTIONAL} constant. */
        PROMOTIONAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PAID} constant. */
        PAID,
        /** The {@code PROMOTIONAL} constant. */
        PROMOTIONAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
