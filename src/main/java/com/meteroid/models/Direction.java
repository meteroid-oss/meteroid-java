// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Which way a change goes: <code>downgrade</code> when any part of it gets less (a cheaper fee,
 * less credit, a shorter cadence, fewer seats, a lower level; a cancellation is one); <code>upgrade
 * </code> when a part gets more and none less; <code>lateral</code> when none changes either way.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Direction implements ToQueryParam {
    /** The value {@code "upgrade"}. */
    public static final Direction UPGRADE = new Direction("upgrade", Value.UPGRADE);

    /** The value {@code "downgrade"}. */
    public static final Direction DOWNGRADE = new Direction("downgrade", Value.DOWNGRADE);

    /** The value {@code "lateral"}. */
    public static final Direction LATERAL = new Direction("lateral", Value.LATERAL);

    private static final Map<String, Direction> constants =
            Map.ofEntries(
                    Map.entry("upgrade", UPGRADE),
                    Map.entry("downgrade", DOWNGRADE),
                    Map.entry("lateral", LATERAL));

    private final String value;
    private final Value variant;

    private Direction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Direction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Direction of(String value) {
        Direction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Direction(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Direction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Direction && Objects.equals(value, ((Direction) o).value);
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
        /** The {@code UPGRADE} constant. */
        UPGRADE,
        /** The {@code DOWNGRADE} constant. */
        DOWNGRADE,
        /** The {@code LATERAL} constant. */
        LATERAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code UPGRADE} constant. */
        UPGRADE,
        /** The {@code DOWNGRADE} constant. */
        DOWNGRADE,
        /** The {@code LATERAL} constant. */
        LATERAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
