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
public final class DiscardReason implements ToQueryParam {
    /** The value {@code "REPLACED_BY_HIGHER_TIER"}. */
    public static final DiscardReason REPLACED_BY_HIGHER_TIER =
            new DiscardReason("REPLACED_BY_HIGHER_TIER", Value.REPLACED_BY_HIGHER_TIER);

    /** The value {@code "LOST_WITHIN_TIER"}. */
    public static final DiscardReason LOST_WITHIN_TIER =
            new DiscardReason("LOST_WITHIN_TIER", Value.LOST_WITHIN_TIER);

    /** The value {@code "NO_EFFECT"}. */
    public static final DiscardReason NO_EFFECT = new DiscardReason("NO_EFFECT", Value.NO_EFFECT);

    /** The value {@code "NO_BASE_ON_LEVEL"}. */
    public static final DiscardReason NO_BASE_ON_LEVEL =
            new DiscardReason("NO_BASE_ON_LEVEL", Value.NO_BASE_ON_LEVEL);

    /** The value {@code "EFFECT_NOT_ALLOWED"}. */
    public static final DiscardReason EFFECT_NOT_ALLOWED =
            new DiscardReason("EFFECT_NOT_ALLOWED", Value.EFFECT_NOT_ALLOWED);

    /** The value {@code "CONDITION_NOT_MET"}. */
    public static final DiscardReason CONDITION_NOT_MET =
            new DiscardReason("CONDITION_NOT_MET", Value.CONDITION_NOT_MET);

    /** The value {@code "NOT_IN_EFFECT"}. */
    public static final DiscardReason NOT_IN_EFFECT =
            new DiscardReason("NOT_IN_EFFECT", Value.NOT_IN_EFFECT);

    private static final Map<String, DiscardReason> constants =
            Map.ofEntries(
                    Map.entry("REPLACED_BY_HIGHER_TIER", REPLACED_BY_HIGHER_TIER),
                    Map.entry("LOST_WITHIN_TIER", LOST_WITHIN_TIER),
                    Map.entry("NO_EFFECT", NO_EFFECT),
                    Map.entry("NO_BASE_ON_LEVEL", NO_BASE_ON_LEVEL),
                    Map.entry("EFFECT_NOT_ALLOWED", EFFECT_NOT_ALLOWED),
                    Map.entry("CONDITION_NOT_MET", CONDITION_NOT_MET),
                    Map.entry("NOT_IN_EFFECT", NOT_IN_EFFECT));

    private final String value;
    private final Value variant;

    private DiscardReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DiscardReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DiscardReason of(String value) {
        DiscardReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DiscardReason(value, Value._UNKNOWN);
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
                    "unknown DiscardReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DiscardReason && Objects.equals(value, ((DiscardReason) o).value);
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
        /** The {@code REPLACED_BY_HIGHER_TIER} constant. */
        REPLACED_BY_HIGHER_TIER,
        /** The {@code LOST_WITHIN_TIER} constant. */
        LOST_WITHIN_TIER,
        /** The {@code NO_EFFECT} constant. */
        NO_EFFECT,
        /** The {@code NO_BASE_ON_LEVEL} constant. */
        NO_BASE_ON_LEVEL,
        /** The {@code EFFECT_NOT_ALLOWED} constant. */
        EFFECT_NOT_ALLOWED,
        /** The {@code CONDITION_NOT_MET} constant. */
        CONDITION_NOT_MET,
        /** The {@code NOT_IN_EFFECT} constant. */
        NOT_IN_EFFECT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REPLACED_BY_HIGHER_TIER} constant. */
        REPLACED_BY_HIGHER_TIER,
        /** The {@code LOST_WITHIN_TIER} constant. */
        LOST_WITHIN_TIER,
        /** The {@code NO_EFFECT} constant. */
        NO_EFFECT,
        /** The {@code NO_BASE_ON_LEVEL} constant. */
        NO_BASE_ON_LEVEL,
        /** The {@code EFFECT_NOT_ALLOWED} constant. */
        EFFECT_NOT_ALLOWED,
        /** The {@code CONDITION_NOT_MET} constant. */
        CONDITION_NOT_MET,
        /** The {@code NOT_IN_EFFECT} constant. */
        NOT_IN_EFFECT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
