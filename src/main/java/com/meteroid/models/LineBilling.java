// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How the charge a line bills recurs: <code>recurring</code>, a fee every period (a rate, seats, a
 * usage level's fee); <code>usage</code>, what the period's usage billed (a level's overage);
 * <code>one_time</code>, billed once.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LineBilling implements ToQueryParam {
    /** The value {@code "recurring"}. */
    public static final LineBilling RECURRING = new LineBilling("recurring", Value.RECURRING);

    /** The value {@code "usage"}. */
    public static final LineBilling USAGE = new LineBilling("usage", Value.USAGE);

    /** The value {@code "one_time"}. */
    public static final LineBilling ONE_TIME = new LineBilling("one_time", Value.ONE_TIME);

    private static final Map<String, LineBilling> constants =
            Map.ofEntries(
                    Map.entry("recurring", RECURRING),
                    Map.entry("usage", USAGE),
                    Map.entry("one_time", ONE_TIME));

    private final String value;
    private final Value variant;

    private LineBilling(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LineBilling holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LineBilling of(String value) {
        LineBilling constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LineBilling(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown LineBilling: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LineBilling && Objects.equals(value, ((LineBilling) o).value);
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
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
