// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a change does to an entry of the timeline.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TimelineChangeEffect implements ToQueryParam {
    /** The value {@code "kept"}. */
    public static final TimelineChangeEffect KEPT = new TimelineChangeEffect("kept", Value.KEPT);

    /** The value {@code "inactive"}. */
    public static final TimelineChangeEffect INACTIVE =
            new TimelineChangeEffect("inactive", Value.INACTIVE);

    /** The value {@code "prorated"}. */
    public static final TimelineChangeEffect PRORATED =
            new TimelineChangeEffect("prorated", Value.PRORATED);

    /** The value {@code "dropped"}. */
    public static final TimelineChangeEffect DROPPED =
            new TimelineChangeEffect("dropped", Value.DROPPED);

    /** The value {@code "switch_replaced"}. */
    public static final TimelineChangeEffect SWITCH_REPLACED =
            new TimelineChangeEffect("switch_replaced", Value.SWITCH_REPLACED);

    private static final Map<String, TimelineChangeEffect> constants =
            Map.ofEntries(
                    Map.entry("kept", KEPT),
                    Map.entry("inactive", INACTIVE),
                    Map.entry("prorated", PRORATED),
                    Map.entry("dropped", DROPPED),
                    Map.entry("switch_replaced", SWITCH_REPLACED));

    private final String value;
    private final Value variant;

    private TimelineChangeEffect(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TimelineChangeEffect holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TimelineChangeEffect of(String value) {
        TimelineChangeEffect constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TimelineChangeEffect(value, Value._UNKNOWN);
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
                    "unknown TimelineChangeEffect: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TimelineChangeEffect
                && Objects.equals(value, ((TimelineChangeEffect) o).value);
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
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code INACTIVE} constant. */
        INACTIVE,
        /** The {@code PRORATED} constant. */
        PRORATED,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** The {@code SWITCH_REPLACED} constant. */
        SWITCH_REPLACED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code INACTIVE} constant. */
        INACTIVE,
        /** The {@code PRORATED} constant. */
        PRORATED,
        /** The {@code DROPPED} constant. */
        DROPPED,
        /** The {@code SWITCH_REPLACED} constant. */
        SWITCH_REPLACED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
