// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a period's usage is rounded once divided by <code>factor</code>: <code>up</code>, <code>down
 * </code>, <code>nearest</code> (halves away from zero), <code>nearest_half</code> (to the nearest
 * 0.5), <code>nearest_decile</code> (to the nearest 0.1), or <code>none</code> (kept as divided).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Rounding implements ToQueryParam {
    /** The value {@code "up"}. */
    public static final Rounding UP = new Rounding("up", Value.UP);

    /** The value {@code "down"}. */
    public static final Rounding DOWN = new Rounding("down", Value.DOWN);

    /** The value {@code "nearest"}. */
    public static final Rounding NEAREST = new Rounding("nearest", Value.NEAREST);

    /** The value {@code "nearest_half"}. */
    public static final Rounding NEAREST_HALF = new Rounding("nearest_half", Value.NEAREST_HALF);

    /** The value {@code "nearest_decile"}. */
    public static final Rounding NEAREST_DECILE =
            new Rounding("nearest_decile", Value.NEAREST_DECILE);

    /** The value {@code "none"}. */
    public static final Rounding NONE = new Rounding("none", Value.NONE);

    private static final Map<String, Rounding> constants =
            Map.ofEntries(
                    Map.entry("up", UP),
                    Map.entry("down", DOWN),
                    Map.entry("nearest", NEAREST),
                    Map.entry("nearest_half", NEAREST_HALF),
                    Map.entry("nearest_decile", NEAREST_DECILE),
                    Map.entry("none", NONE));

    private final String value;
    private final Value variant;

    private Rounding(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Rounding holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Rounding of(String value) {
        Rounding constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Rounding(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Rounding: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Rounding && Objects.equals(value, ((Rounding) o).value);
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
        /** The {@code UP} constant. */
        UP,
        /** The {@code DOWN} constant. */
        DOWN,
        /** The {@code NEAREST} constant. */
        NEAREST,
        /** The {@code NEAREST_HALF} constant. */
        NEAREST_HALF,
        /** The {@code NEAREST_DECILE} constant. */
        NEAREST_DECILE,
        /** The {@code NONE} constant. */
        NONE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UP} constant. */
        UP,
        /** The {@code DOWN} constant. */
        DOWN,
        /** The {@code NEAREST} constant. */
        NEAREST,
        /** The {@code NEAREST_HALF} constant. */
        NEAREST_HALF,
        /** The {@code NEAREST_DECILE} constant. */
        NEAREST_DECILE,
        /** The {@code NONE} constant. */
        NONE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
