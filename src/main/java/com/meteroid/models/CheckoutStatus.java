// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a checkout stands: <code>created</code> waiting for the customer; <code>awaiting_payment
 * </code> paid and being confirmed, or failed and open to a retry; <code>completed</code> paid, its
 * subscription created; <code>expired</code> past its <code>expires_at</code> unpaid; <code>
 * cancelled</code> cancelled before it was paid.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CheckoutStatus implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final CheckoutStatus CREATED = new CheckoutStatus("created", Value.CREATED);

    /** The value {@code "awaiting_payment"}. */
    public static final CheckoutStatus AWAITING_PAYMENT =
            new CheckoutStatus("awaiting_payment", Value.AWAITING_PAYMENT);

    /** The value {@code "completed"}. */
    public static final CheckoutStatus COMPLETED = new CheckoutStatus("completed", Value.COMPLETED);

    /** The value {@code "expired"}. */
    public static final CheckoutStatus EXPIRED = new CheckoutStatus("expired", Value.EXPIRED);

    /** The value {@code "cancelled"}. */
    public static final CheckoutStatus CANCELLED = new CheckoutStatus("cancelled", Value.CANCELLED);

    private static final Map<String, CheckoutStatus> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("awaiting_payment", AWAITING_PAYMENT),
                    Map.entry("completed", COMPLETED),
                    Map.entry("expired", EXPIRED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private CheckoutStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CheckoutStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CheckoutStatus of(String value) {
        CheckoutStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CheckoutStatus(value, Value._UNKNOWN);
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
                    "unknown CheckoutStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CheckoutStatus && Objects.equals(value, ((CheckoutStatus) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code COMPLETED} constant. */
        COMPLETED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
