// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How often a price bills: <code>monthly</code>, <code>quarterly</code>, <code>semiannual</code>
 * (every 6 months) or <code>annual</code>. Usage and one-time prices read their usage or fee
 * whatever it is.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Cadence implements ToQueryParam {
    /** The value {@code "monthly"}. */
    public static final Cadence MONTHLY = new Cadence("monthly", Value.MONTHLY);

    /** The value {@code "quarterly"}. */
    public static final Cadence QUARTERLY = new Cadence("quarterly", Value.QUARTERLY);

    /** The value {@code "semiannual"}. */
    public static final Cadence SEMIANNUAL = new Cadence("semiannual", Value.SEMIANNUAL);

    /** The value {@code "annual"}. */
    public static final Cadence ANNUAL = new Cadence("annual", Value.ANNUAL);

    private static final Map<String, Cadence> constants =
            Map.ofEntries(
                    Map.entry("monthly", MONTHLY),
                    Map.entry("quarterly", QUARTERLY),
                    Map.entry("semiannual", SEMIANNUAL),
                    Map.entry("annual", ANNUAL));

    private final String value;
    private final Value variant;

    private Cadence(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Cadence holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Cadence of(String value) {
        Cadence constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Cadence(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Cadence: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Cadence && Objects.equals(value, ((Cadence) o).value);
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
        /** The {@code MONTHLY} constant. */
        MONTHLY,
        /** The {@code QUARTERLY} constant. */
        QUARTERLY,
        /** The {@code SEMIANNUAL} constant. */
        SEMIANNUAL,
        /** The {@code ANNUAL} constant. */
        ANNUAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MONTHLY} constant. */
        MONTHLY,
        /** The {@code QUARTERLY} constant. */
        QUARTERLY,
        /** The {@code SEMIANNUAL} constant. */
        SEMIANNUAL,
        /** The {@code ANNUAL} constant. */
        ANNUAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
