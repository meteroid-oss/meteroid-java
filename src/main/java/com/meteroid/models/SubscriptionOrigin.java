// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What created a subscription, on a <code>subscription.created</code> it was not asked for alone.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SubscriptionOrigin implements ToQueryParam {
    /** The value {@code "signup_plan_backfill"}. */
    public static final SubscriptionOrigin SIGNUP_PLAN_BACKFILL =
            new SubscriptionOrigin("signup_plan_backfill", Value.SIGNUP_PLAN_BACKFILL);

    private static final Map<String, SubscriptionOrigin> constants =
            Map.ofEntries(Map.entry("signup_plan_backfill", SIGNUP_PLAN_BACKFILL));

    private final String value;
    private final Value variant;

    private SubscriptionOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SubscriptionOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SubscriptionOrigin of(String value) {
        SubscriptionOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SubscriptionOrigin(value, Value._UNKNOWN);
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
                    "unknown SubscriptionOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SubscriptionOrigin
                && Objects.equals(value, ((SubscriptionOrigin) o).value);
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
        /** The {@code SIGNUP_PLAN_BACKFILL} constant. */
        SIGNUP_PLAN_BACKFILL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SIGNUP_PLAN_BACKFILL} constant. */
        SIGNUP_PLAN_BACKFILL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
