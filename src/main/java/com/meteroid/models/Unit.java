// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * A unit of time.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Unit implements ToQueryParam {
    /** The value {@code "hour"}. */
    public static final Unit HOUR = new Unit("hour", Value.HOUR);

    /** The value {@code "day"}. */
    public static final Unit DAY = new Unit("day", Value.DAY);

    /** The value {@code "week"}. */
    public static final Unit WEEK = new Unit("week", Value.WEEK);

    /** The value {@code "month"}. */
    public static final Unit MONTH = new Unit("month", Value.MONTH);

    /** The value {@code "year"}. */
    public static final Unit YEAR = new Unit("year", Value.YEAR);

    private static final Map<String, Unit> constants =
            Map.ofEntries(
                    Map.entry("hour", HOUR),
                    Map.entry("day", DAY),
                    Map.entry("week", WEEK),
                    Map.entry("month", MONTH),
                    Map.entry("year", YEAR));

    private final String value;
    private final Value variant;

    private Unit(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Unit holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Unit of(String value) {
        Unit constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Unit(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Unit: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Unit && Objects.equals(value, ((Unit) o).value);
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
        /** The {@code HOUR} constant. */
        HOUR,
        /** The {@code DAY} constant. */
        DAY,
        /** The {@code WEEK} constant. */
        WEEK,
        /** The {@code MONTH} constant. */
        MONTH,
        /** The {@code YEAR} constant. */
        YEAR
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HOUR} constant. */
        HOUR,
        /** The {@code DAY} constant. */
        DAY,
        /** The {@code WEEK} constant. */
        WEEK,
        /** The {@code MONTH} constant. */
        MONTH,
        /** The {@code YEAR} constant. */
        YEAR,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
