// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a subscription's trial stands: <code>active</code> running; <code>converted</code> billing
 * started; <code>cancelled</code> the subscription ended with it; <code>switched</code> it moved
 * plan; <code>awaiting_payment</code> converted without a payment method, billing waiting for its
 * opening invoice's payment; <code>awaiting_decision</code> ended with nothing billed until it is
 * decided.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TrialStatus implements ToQueryParam {
    /** The value {@code "active"}. */
    public static final TrialStatus ACTIVE = new TrialStatus("active", Value.ACTIVE);

    /** The value {@code "converted"}. */
    public static final TrialStatus CONVERTED = new TrialStatus("converted", Value.CONVERTED);

    /** The value {@code "cancelled"}. */
    public static final TrialStatus CANCELLED = new TrialStatus("cancelled", Value.CANCELLED);

    /** The value {@code "switched"}. */
    public static final TrialStatus SWITCHED = new TrialStatus("switched", Value.SWITCHED);

    /** The value {@code "awaiting_payment"}. */
    public static final TrialStatus AWAITING_PAYMENT =
            new TrialStatus("awaiting_payment", Value.AWAITING_PAYMENT);

    /** The value {@code "awaiting_decision"}. */
    public static final TrialStatus AWAITING_DECISION =
            new TrialStatus("awaiting_decision", Value.AWAITING_DECISION);

    private static final Map<String, TrialStatus> constants =
            Map.ofEntries(
                    Map.entry("active", ACTIVE),
                    Map.entry("converted", CONVERTED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("switched", SWITCHED),
                    Map.entry("awaiting_payment", AWAITING_PAYMENT),
                    Map.entry("awaiting_decision", AWAITING_DECISION));

    private final String value;
    private final Value variant;

    private TrialStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TrialStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TrialStatus of(String value) {
        TrialStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TrialStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown TrialStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TrialStatus && Objects.equals(value, ((TrialStatus) o).value);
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
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code CONVERTED} constant. */
        CONVERTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code SWITCHED} constant. */
        SWITCHED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code CONVERTED} constant. */
        CONVERTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code SWITCHED} constant. */
        SWITCHED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
