// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a payment is: <code>ready</code>, to be sent to the provider; <code>pending</code>, waiting
 * for the provider; <code>settled</code>; <code>cancelled</code>; <code>failed</code>; <code>
 * refunded</code>, settled then wholly clawed back (a refund, a chargeback, a lost dispute).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PaymentState implements ToQueryParam {
    /** The value {@code "ready"}. */
    public static final PaymentState READY = new PaymentState("ready", Value.READY);

    /** The value {@code "pending"}. */
    public static final PaymentState PENDING = new PaymentState("pending", Value.PENDING);

    /** The value {@code "settled"}. */
    public static final PaymentState SETTLED = new PaymentState("settled", Value.SETTLED);

    /** The value {@code "cancelled"}. */
    public static final PaymentState CANCELLED = new PaymentState("cancelled", Value.CANCELLED);

    /** The value {@code "failed"}. */
    public static final PaymentState FAILED = new PaymentState("failed", Value.FAILED);

    /** The value {@code "refunded"}. */
    public static final PaymentState REFUNDED = new PaymentState("refunded", Value.REFUNDED);

    private static final Map<String, PaymentState> constants =
            Map.ofEntries(
                    Map.entry("ready", READY),
                    Map.entry("pending", PENDING),
                    Map.entry("settled", SETTLED),
                    Map.entry("cancelled", CANCELLED),
                    Map.entry("failed", FAILED),
                    Map.entry("refunded", REFUNDED));

    private final String value;
    private final Value variant;

    private PaymentState(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PaymentState holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PaymentState of(String value) {
        PaymentState constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PaymentState(value, Value._UNKNOWN);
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
                    "unknown PaymentState: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PaymentState && Objects.equals(value, ((PaymentState) o).value);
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
        /** The {@code READY} constant. */
        READY,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SETTLED} constant. */
        SETTLED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REFUNDED} constant. */
        REFUNDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READY} constant. */
        READY,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SETTLED} constant. */
        SETTLED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code REFUNDED} constant. */
        REFUNDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
