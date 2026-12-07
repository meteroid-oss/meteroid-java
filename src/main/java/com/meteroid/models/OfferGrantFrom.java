// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a grant's window counts from: <code>start</code> the subscription's start, its trial's first
 * day when it has one; <code>billing_start</code> when billing starts, a free trial's end.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferGrantFrom implements ToQueryParam {
    /** The value {@code "start"}. */
    public static final OfferGrantFrom START = new OfferGrantFrom("start", Value.START);

    /** The value {@code "billing_start"}. */
    public static final OfferGrantFrom BILLING_START =
            new OfferGrantFrom("billing_start", Value.BILLING_START);

    private static final Map<String, OfferGrantFrom> constants =
            Map.ofEntries(Map.entry("start", START), Map.entry("billing_start", BILLING_START));

    private final String value;
    private final Value variant;

    private OfferGrantFrom(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferGrantFrom holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferGrantFrom of(String value) {
        OfferGrantFrom constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferGrantFrom(value, Value._UNKNOWN);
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
                    "unknown OfferGrantFrom: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferGrantFrom && Objects.equals(value, ((OfferGrantFrom) o).value);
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
        /** The {@code START} constant. */
        START,
        /** The {@code BILLING_START} constant. */
        BILLING_START
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code START} constant. */
        START,
        /** The {@code BILLING_START} constant. */
        BILLING_START,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
