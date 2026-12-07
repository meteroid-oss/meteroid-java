// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a row changed nothing.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DiscardReason implements ToQueryParam {
    /** The value {@code "replaced_by_higher_tier"}. */
    public static final DiscardReason REPLACED_BY_HIGHER_TIER =
            new DiscardReason("replaced_by_higher_tier", Value.REPLACED_BY_HIGHER_TIER);

    /** The value {@code "lost_within_tier"}. */
    public static final DiscardReason LOST_WITHIN_TIER =
            new DiscardReason("lost_within_tier", Value.LOST_WITHIN_TIER);

    /** The value {@code "no_effect"}. */
    public static final DiscardReason NO_EFFECT = new DiscardReason("no_effect", Value.NO_EFFECT);

    /** The value {@code "no_base_on_level"}. */
    public static final DiscardReason NO_BASE_ON_LEVEL =
            new DiscardReason("no_base_on_level", Value.NO_BASE_ON_LEVEL);

    /** The value {@code "effect_not_allowed"}. */
    public static final DiscardReason EFFECT_NOT_ALLOWED =
            new DiscardReason("effect_not_allowed", Value.EFFECT_NOT_ALLOWED);

    /** The value {@code "condition_not_met"}. */
    public static final DiscardReason CONDITION_NOT_MET =
            new DiscardReason("condition_not_met", Value.CONDITION_NOT_MET);

    /** The value {@code "not_in_effect"}. */
    public static final DiscardReason NOT_IN_EFFECT =
            new DiscardReason("not_in_effect", Value.NOT_IN_EFFECT);

    private static final Map<String, DiscardReason> constants =
            Map.ofEntries(
                    Map.entry("replaced_by_higher_tier", REPLACED_BY_HIGHER_TIER),
                    Map.entry("lost_within_tier", LOST_WITHIN_TIER),
                    Map.entry("no_effect", NO_EFFECT),
                    Map.entry("no_base_on_level", NO_BASE_ON_LEVEL),
                    Map.entry("effect_not_allowed", EFFECT_NOT_ALLOWED),
                    Map.entry("condition_not_met", CONDITION_NOT_MET),
                    Map.entry("not_in_effect", NOT_IN_EFFECT));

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
