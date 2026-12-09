// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the money of a refund note stands: <code>not_started</code>, no refund was made (the note
 * was issued without <code>refund</code>, or its refund was refused); <code>pending</code>, on its
 * way through the payment provider; <code>succeeded</code>, all of <code>refunded</code> given
 * back; <code>failed</code>, the provider refused it. A provider's webhook moves it from <code>
 * pending</code>; <code>refund.*</code> webhooks follow each step.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RefundStatus implements ToQueryParam {
    /** The value {@code "not_started"}. */
    public static final RefundStatus NOT_STARTED =
            new RefundStatus("not_started", Value.NOT_STARTED);

    /** The value {@code "pending"}. */
    public static final RefundStatus PENDING = new RefundStatus("pending", Value.PENDING);

    /** The value {@code "succeeded"}. */
    public static final RefundStatus SUCCEEDED = new RefundStatus("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final RefundStatus FAILED = new RefundStatus("failed", Value.FAILED);

    private static final Map<String, RefundStatus> constants =
            Map.ofEntries(
                    Map.entry("not_started", NOT_STARTED),
                    Map.entry("pending", PENDING),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED));

    private final String value;
    private final Value variant;

    private RefundStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RefundStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RefundStatus of(String value) {
        RefundStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RefundStatus(value, Value._UNKNOWN);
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
                    "unknown RefundStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RefundStatus && Objects.equals(value, ((RefundStatus) o).value);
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
        /** The {@code NOT_STARTED} constant. */
        NOT_STARTED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_STARTED} constant. */
        NOT_STARTED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
