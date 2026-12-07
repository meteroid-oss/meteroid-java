// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a subscription of a rollout stands: <code>preparing</code> its proposal, <code>ready</code>
 * to be written, <code>left_out</code> or <code>blocked</code> with why, <code>written</code> on
 * it, <code>applied</code>, <code>changed</code> since scheduled, <code>withdrawn</code>, <code>
 * superseded</code>, or <code>failed</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutSubscriptionStatus implements ToQueryParam {
    /** The value {@code "preparing"}. */
    public static final RolloutSubscriptionStatus PREPARING =
            new RolloutSubscriptionStatus("preparing", Value.PREPARING);

    /** The value {@code "ready"}. */
    public static final RolloutSubscriptionStatus READY =
            new RolloutSubscriptionStatus("ready", Value.READY);

    /** The value {@code "left_out"}. */
    public static final RolloutSubscriptionStatus LEFT_OUT =
            new RolloutSubscriptionStatus("left_out", Value.LEFT_OUT);

    /** The value {@code "blocked"}. */
    public static final RolloutSubscriptionStatus BLOCKED =
            new RolloutSubscriptionStatus("blocked", Value.BLOCKED);

    /** The value {@code "written"}. */
    public static final RolloutSubscriptionStatus WRITTEN =
            new RolloutSubscriptionStatus("written", Value.WRITTEN);

    /** The value {@code "applied"}. */
    public static final RolloutSubscriptionStatus APPLIED =
            new RolloutSubscriptionStatus("applied", Value.APPLIED);

    /** The value {@code "changed"}. */
    public static final RolloutSubscriptionStatus CHANGED =
            new RolloutSubscriptionStatus("changed", Value.CHANGED);

    /** The value {@code "withdrawn"}. */
    public static final RolloutSubscriptionStatus WITHDRAWN =
            new RolloutSubscriptionStatus("withdrawn", Value.WITHDRAWN);

    /** The value {@code "superseded"}. */
    public static final RolloutSubscriptionStatus SUPERSEDED =
            new RolloutSubscriptionStatus("superseded", Value.SUPERSEDED);

    /** The value {@code "failed"}. */
    public static final RolloutSubscriptionStatus FAILED =
            new RolloutSubscriptionStatus("failed", Value.FAILED);

    private static final Map<String, RolloutSubscriptionStatus> constants =
            Map.ofEntries(
                    Map.entry("preparing", PREPARING),
                    Map.entry("ready", READY),
                    Map.entry("left_out", LEFT_OUT),
                    Map.entry("blocked", BLOCKED),
                    Map.entry("written", WRITTEN),
                    Map.entry("applied", APPLIED),
                    Map.entry("changed", CHANGED),
                    Map.entry("withdrawn", WITHDRAWN),
                    Map.entry("superseded", SUPERSEDED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private RolloutSubscriptionStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutSubscriptionStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutSubscriptionStatus of(String value) {
        RolloutSubscriptionStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutSubscriptionStatus(value, Value._UNKNOWN);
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
                    "unknown RolloutSubscriptionStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutSubscriptionStatus
                && Objects.equals(value, ((RolloutSubscriptionStatus) o).value);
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
        /** The {@code PREPARING} constant. */
        PREPARING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code LEFT_OUT} constant. */
        LEFT_OUT,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code WRITTEN} constant. */
        WRITTEN,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code CHANGED} constant. */
        CHANGED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code SUPERSEDED} constant. */
        SUPERSEDED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PREPARING} constant. */
        PREPARING,
        /** The {@code READY} constant. */
        READY,
        /** The {@code LEFT_OUT} constant. */
        LEFT_OUT,
        /** The {@code BLOCKED} constant. */
        BLOCKED,
        /** The {@code WRITTEN} constant. */
        WRITTEN,
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code CHANGED} constant. */
        CHANGED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code SUPERSEDED} constant. */
        SUPERSEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
