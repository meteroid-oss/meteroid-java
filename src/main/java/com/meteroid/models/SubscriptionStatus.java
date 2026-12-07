// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the subscription is in its life: <code>pending_activation</code> before its start, or
 * waiting for its checkout or a manual activation; <code>trial_active</code> in its trial; <code>
 * active</code> billing; <code>trial_expired</code> a free trial ended without the checkout that
 * starts billing; <code>cancelled</code> ended by a cancellation; <code>aborted</code> cancelled
 * before it was ever active; <code>completed</code> ended on its end date.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SubscriptionStatus implements ToQueryParam {
    /** The value {@code "pending_activation"}. */
    public static final SubscriptionStatus PENDING_ACTIVATION =
            new SubscriptionStatus("pending_activation", Value.PENDING_ACTIVATION);

    /** The value {@code "trial_active"}. */
    public static final SubscriptionStatus TRIAL_ACTIVE =
            new SubscriptionStatus("trial_active", Value.TRIAL_ACTIVE);

    /** The value {@code "active"}. */
    public static final SubscriptionStatus ACTIVE = new SubscriptionStatus("active", Value.ACTIVE);

    /** The value {@code "trial_expired"}. */
    public static final SubscriptionStatus TRIAL_EXPIRED =
            new SubscriptionStatus("trial_expired", Value.TRIAL_EXPIRED);

    /** The value {@code "cancelled"}. */
    public static final SubscriptionStatus CANCELLED =
            new SubscriptionStatus("cancelled", Value.CANCELLED);

    /** The value {@code "aborted"}. */
    public static final SubscriptionStatus ABORTED =
            new SubscriptionStatus("aborted", Value.ABORTED);

    /** The value {@code "completed"}. */
    public static final SubscriptionStatus COMPLETED =
            new SubscriptionStatus("completed", Value.COMPLETED);

    private static final Map<String, SubscriptionStatus> constants =
            Map.ofEntries(
                    Map.entry("pending_activation", PENDING_ACTIVATION),
                    Map.entry("trial_active", TRIAL_ACTIVE),
                    Map.entry("active", ACTIVE),
                    Map.entry("trial_expired", TRIAL_EXPIRED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("aborted", ABORTED),
                    Map.entry("completed", COMPLETED));

    private final String value;
    private final Value variant;

    private SubscriptionStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SubscriptionStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SubscriptionStatus of(String value) {
        SubscriptionStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SubscriptionStatus(value, Value._UNKNOWN);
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
                    "unknown SubscriptionStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SubscriptionStatus
                && Objects.equals(value, ((SubscriptionStatus) o).value);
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
        /** The {@code PENDING_ACTIVATION} constant. */
        PENDING_ACTIVATION,
        /** The {@code TRIAL_ACTIVE} constant. */
        TRIAL_ACTIVE,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code TRIAL_EXPIRED} constant. */
        TRIAL_EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code ABORTED} constant. */
        ABORTED,
        /** The {@code COMPLETED} constant. */
        COMPLETED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING_ACTIVATION} constant. */
        PENDING_ACTIVATION,
        /** The {@code TRIAL_ACTIVE} constant. */
        TRIAL_ACTIVE,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code TRIAL_EXPIRED} constant. */
        TRIAL_EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code ABORTED} constant. */
        ABORTED,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
