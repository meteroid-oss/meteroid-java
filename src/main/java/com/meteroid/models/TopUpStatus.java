// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a top-up stands: <code>succeeded</code> (paid, the credit granted), <code>pending</code>
 * (the charge is settling), <code>requires_customer_action</code> (the customer authenticates or
 * pays at <code>checkout_url</code>) or <code>awaiting_payment</code> (the invoice is issued; the
 * credit is granted once it is paid).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TopUpStatus implements ToQueryParam {
    /** The value {@code "succeeded"}. */
    public static final TopUpStatus SUCCEEDED = new TopUpStatus("succeeded", Value.SUCCEEDED);

    /** The value {@code "pending"}. */
    public static final TopUpStatus PENDING = new TopUpStatus("pending", Value.PENDING);

    /** The value {@code "requires_customer_action"}. */
    public static final TopUpStatus REQUIRES_CUSTOMER_ACTION =
            new TopUpStatus("requires_customer_action", Value.REQUIRES_CUSTOMER_ACTION);

    /** The value {@code "awaiting_payment"}. */
    public static final TopUpStatus AWAITING_PAYMENT =
            new TopUpStatus("awaiting_payment", Value.AWAITING_PAYMENT);

    private static final Map<String, TopUpStatus> constants =
            Map.ofEntries(
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("pending", PENDING),
                    Map.entry("requires_customer_action", REQUIRES_CUSTOMER_ACTION),
                    Map.entry("awaiting_payment", AWAITING_PAYMENT));

    private final String value;
    private final Value variant;

    private TopUpStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TopUpStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TopUpStatus of(String value) {
        TopUpStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TopUpStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown TopUpStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TopUpStatus && Objects.equals(value, ((TopUpStatus) o).value);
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
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code REQUIRES_CUSTOMER_ACTION} constant. */
        REQUIRES_CUSTOMER_ACTION,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code REQUIRES_CUSTOMER_ACTION} constant. */
        REQUIRES_CUSTOMER_ACTION,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
