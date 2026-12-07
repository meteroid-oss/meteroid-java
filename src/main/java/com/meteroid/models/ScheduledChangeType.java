// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a scheduled change does: <code>plan_change</code> moves the subscription to another plan,
 * option or version; <code>cancellation</code> ends it; <code>amendment</code> adds or removes
 * charges and add-ons.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ScheduledChangeType implements ToQueryParam {
    /** The value {@code "plan_change"}. */
    public static final ScheduledChangeType PLAN_CHANGE =
            new ScheduledChangeType("plan_change", Value.PLAN_CHANGE);

    /** The value {@code "cancellation"}. */
    public static final ScheduledChangeType CANCELLATION =
            new ScheduledChangeType("cancellation", Value.CANCELLATION);

    /** The value {@code "amendment"}. */
    public static final ScheduledChangeType AMENDMENT =
            new ScheduledChangeType("amendment", Value.AMENDMENT);

    /** The value {@code "phase"}. */
    public static final ScheduledChangeType PHASE = new ScheduledChangeType("phase", Value.PHASE);

    private static final Map<String, ScheduledChangeType> constants =
            Map.ofEntries(
                    Map.entry("plan_change", PLAN_CHANGE),
                    Map.entry("cancellation", CANCELLATION),
                    Map.entry("amendment", AMENDMENT),
                    Map.entry("phase", PHASE));

    private final String value;
    private final Value variant;

    private ScheduledChangeType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ScheduledChangeType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ScheduledChangeType of(String value) {
        ScheduledChangeType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ScheduledChangeType(value, Value._UNKNOWN);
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
                    "unknown ScheduledChangeType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ScheduledChangeType
                && Objects.equals(value, ((ScheduledChangeType) o).value);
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
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** The {@code PHASE} constant. */
        PHASE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** The {@code PHASE} constant. */
        PHASE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
