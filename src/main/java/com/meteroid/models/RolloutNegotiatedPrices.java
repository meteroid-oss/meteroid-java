// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a negotiated price moves: <code>keep_discount</code> (the target's price less the discount
 * held), <code>keep</code> (the same amount), <code>list</code> (the target's price).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutNegotiatedPrices implements ToQueryParam {
    /** The value {@code "keep_discount"}. */
    public static final RolloutNegotiatedPrices KEEP_DISCOUNT =
            new RolloutNegotiatedPrices("keep_discount", Value.KEEP_DISCOUNT);

    /** The value {@code "keep"}. */
    public static final RolloutNegotiatedPrices KEEP =
            new RolloutNegotiatedPrices("keep", Value.KEEP);

    /** The value {@code "list"}. */
    public static final RolloutNegotiatedPrices LIST =
            new RolloutNegotiatedPrices("list", Value.LIST);

    private static final Map<String, RolloutNegotiatedPrices> constants =
            Map.ofEntries(
                    Map.entry("keep_discount", KEEP_DISCOUNT),
                    Map.entry("keep", KEEP),
                    Map.entry("list", LIST));

    private final String value;
    private final Value variant;

    private RolloutNegotiatedPrices(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutNegotiatedPrices holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutNegotiatedPrices of(String value) {
        RolloutNegotiatedPrices constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutNegotiatedPrices(value, Value._UNKNOWN);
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
                    "unknown RolloutNegotiatedPrices: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutNegotiatedPrices
                && Objects.equals(value, ((RolloutNegotiatedPrices) o).value);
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
        /** The {@code KEEP_DISCOUNT} constant. */
        KEEP_DISCOUNT,
        /** The {@code KEEP} constant. */
        KEEP,
        /** The {@code LIST} constant. */
        LIST
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code KEEP_DISCOUNT} constant. */
        KEEP_DISCOUNT,
        /** The {@code KEEP} constant. */
        KEEP,
        /** The {@code LIST} constant. */
        LIST,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
