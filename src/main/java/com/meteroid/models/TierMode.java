// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a tiered price reads its tiers: <code>graduated</code>, each unit at the price of the tier it
 * falls in; <code>volume</code>, every unit at the price of the tier the whole quantity falls in.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TierMode implements ToQueryParam {
    /** The value {@code "graduated"}. */
    public static final TierMode GRADUATED = new TierMode("graduated", Value.GRADUATED);

    /** The value {@code "volume"}. */
    public static final TierMode VOLUME = new TierMode("volume", Value.VOLUME);

    private static final Map<String, TierMode> constants =
            Map.ofEntries(Map.entry("graduated", GRADUATED), Map.entry("volume", VOLUME));

    private final String value;
    private final Value variant;

    private TierMode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TierMode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TierMode of(String value) {
        TierMode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TierMode(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown TierMode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TierMode && Objects.equals(value, ((TierMode) o).value);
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
        /** The {@code GRADUATED} constant. */
        GRADUATED,
        /** The {@code VOLUME} constant. */
        VOLUME
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code GRADUATED} constant. */
        GRADUATED,
        /** The {@code VOLUME} constant. */
        VOLUME,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
