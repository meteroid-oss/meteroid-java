// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a quote's charge comes from: <code>plan</code> its plan's (its price the plan's, overridden
 * or discounted); <code>add_on</code> an add-on's; <code>added</code> added to this quote beside
 * its plan.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class QuoteChargeOrigin implements ToQueryParam {
    /** The value {@code "plan"}. */
    public static final QuoteChargeOrigin PLAN = new QuoteChargeOrigin("plan", Value.PLAN);

    /** The value {@code "add_on"}. */
    public static final QuoteChargeOrigin ADD_ON = new QuoteChargeOrigin("add_on", Value.ADD_ON);

    /** The value {@code "added"}. */
    public static final QuoteChargeOrigin ADDED = new QuoteChargeOrigin("added", Value.ADDED);

    private static final Map<String, QuoteChargeOrigin> constants =
            Map.ofEntries(
                    Map.entry("plan", PLAN),
                    Map.entry("add_on", ADD_ON),
                    Map.entry("added", ADDED));

    private final String value;
    private final Value variant;

    private QuoteChargeOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QuoteChargeOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QuoteChargeOrigin of(String value) {
        QuoteChargeOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QuoteChargeOrigin(value, Value._UNKNOWN);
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
                    "unknown QuoteChargeOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QuoteChargeOrigin
                && Objects.equals(value, ((QuoteChargeOrigin) o).value);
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
        /** The {@code ADDED} constant. */
        ADDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code ADDED} constant. */
        ADDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
