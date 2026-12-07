// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class RolloutKind implements ToQueryParam {
    /** The value {@code "version_move"}. */
    public static final RolloutKind VERSION_MOVE =
            new RolloutKind("version_move", Value.VERSION_MOVE);

    /** The value {@code "plan_move"}. */
    public static final RolloutKind PLAN_MOVE = new RolloutKind("plan_move", Value.PLAN_MOVE);

    /** The value {@code "indexation"}. */
    public static final RolloutKind INDEXATION = new RolloutKind("indexation", Value.INDEXATION);

    private static final Map<String, RolloutKind> constants =
            Map.ofEntries(
                    Map.entry("version_move", VERSION_MOVE),
                    Map.entry("plan_move", PLAN_MOVE),
                    Map.entry("indexation", INDEXATION));

    private final String value;
    private final Value variant;

    private RolloutKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutKind of(String value) {
        RolloutKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown RolloutKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutKind && Objects.equals(value, ((RolloutKind) o).value);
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
        /** The {@code VERSION_MOVE} constant. */
        VERSION_MOVE,
        /** The {@code PLAN_MOVE} constant. */
        PLAN_MOVE,
        /** The {@code INDEXATION} constant. */
        INDEXATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code VERSION_MOVE} constant. */
        VERSION_MOVE,
        /** The {@code PLAN_MOVE} constant. */
        PLAN_MOVE,
        /** The {@code INDEXATION} constant. */
        INDEXATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
