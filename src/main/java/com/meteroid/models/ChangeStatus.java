// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a change made stands: <code>applied</code> in force; <code>scheduled</code> waiting for
 * <code>effective_date</code> (see the subscription's <code>schedule</code>); <code>pending_payment
 * </code> waiting for the payment of <code>awaiting_payment</code>, the invoice billing it, and
 * applied once that invoice is paid; <code>checkout_required</code> not made yet, made once the
 * customer pays <code>checkout</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ChangeStatus implements ToQueryParam {
    /** The value {@code "applied"}. */
    public static final ChangeStatus APPLIED = new ChangeStatus("applied", Value.APPLIED);

    /** The value {@code "scheduled"}. */
    public static final ChangeStatus SCHEDULED = new ChangeStatus("scheduled", Value.SCHEDULED);

    /** The value {@code "pending_payment"}. */
    public static final ChangeStatus PENDING_PAYMENT =
            new ChangeStatus("pending_payment", Value.PENDING_PAYMENT);

    /** The value {@code "checkout_required"}. */
    public static final ChangeStatus CHECKOUT_REQUIRED =
            new ChangeStatus("checkout_required", Value.CHECKOUT_REQUIRED);

    private static final Map<String, ChangeStatus> constants =
            Map.ofEntries(
                    Map.entry("applied", APPLIED),
                    Map.entry("scheduled", SCHEDULED),
                    Map.entry("pending_payment", PENDING_PAYMENT),
                    Map.entry("checkout_required", CHECKOUT_REQUIRED));

    private final String value;
    private final Value variant;

    private ChangeStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ChangeStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ChangeStatus of(String value) {
        ChangeStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ChangeStatus(value, Value._UNKNOWN);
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
                    "unknown ChangeStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ChangeStatus && Objects.equals(value, ((ChangeStatus) o).value);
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
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code PENDING_PAYMENT} constant. */
        PENDING_PAYMENT,
        /** The {@code CHECKOUT_REQUIRED} constant. */
        CHECKOUT_REQUIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code APPLIED} constant. */
        APPLIED,
        /** The {@code SCHEDULED} constant. */
        SCHEDULED,
        /** The {@code PENDING_PAYMENT} constant. */
        PENDING_PAYMENT,
        /** The {@code CHECKOUT_REQUIRED} constant. */
        CHECKOUT_REQUIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
