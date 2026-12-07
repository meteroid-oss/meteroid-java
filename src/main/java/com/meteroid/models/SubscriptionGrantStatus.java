// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a subscription's grant stands: <code>scheduled</code> its window, or the subscription, has
 * not started; <code>active</code>; <code>ended</code> its window is over, it was ended early, or
 * it ended with the subscription; <code>withdrawn</code> the subscription never started.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SubscriptionGrantStatus implements ToQueryParam {
    /** The value {@code "scheduled"}. */
    public static final SubscriptionGrantStatus SCHEDULED =
            new SubscriptionGrantStatus("scheduled", Value.SCHEDULED);

    /** The value {@code "active"}. */
    public static final SubscriptionGrantStatus ACTIVE =
            new SubscriptionGrantStatus("active", Value.ACTIVE);

    /** The value {@code "ended"}. */
    public static final SubscriptionGrantStatus ENDED =
            new SubscriptionGrantStatus("ended", Value.ENDED);

    /** The value {@code "withdrawn"}. */
    public static final SubscriptionGrantStatus WITHDRAWN =
            new SubscriptionGrantStatus("withdrawn", Value.WITHDRAWN);

    private static final Map<String, SubscriptionGrantStatus> constants =
            Map.ofEntries(
                    Map.entry("scheduled", SCHEDULED),
                    Map.entry("active", ACTIVE),
                    Map.entry("ended", ENDED),
                    Map.entry("withdrawn", WITHDRAWN));

    private final String value;
    private final Value variant;

    private SubscriptionGrantStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SubscriptionGrantStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SubscriptionGrantStatus of(String value) {
        SubscriptionGrantStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SubscriptionGrantStatus(value, Value._UNKNOWN);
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
                    "unknown SubscriptionGrantStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SubscriptionGrantStatus
                && Objects.equals(value, ((SubscriptionGrantStatus) o).value);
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
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code ENDED} constant. */
        ENDED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code ENDED} constant. */
        ENDED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
