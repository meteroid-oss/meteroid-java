// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a refund note's money goes back: <code>payment_method</code>, refunded by the payment
 * provider on the payment it was collected by; <code>external</code>, given back outside Meteroid
 * (a transfer), recorded as done.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RefundMethod implements ToQueryParam {
    /** The value {@code "payment_method"}. */
    public static final RefundMethod PAYMENT_METHOD =
            new RefundMethod("payment_method", Value.PAYMENT_METHOD);

    /** The value {@code "external"}. */
    public static final RefundMethod EXTERNAL = new RefundMethod("external", Value.EXTERNAL);

    private static final Map<String, RefundMethod> constants =
            Map.ofEntries(
                    Map.entry("payment_method", PAYMENT_METHOD), Map.entry("external", EXTERNAL));

    private final String value;
    private final Value variant;

    private RefundMethod(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RefundMethod holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RefundMethod of(String value) {
        RefundMethod constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RefundMethod(value, Value._UNKNOWN);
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
                    "unknown RefundMethod: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RefundMethod && Objects.equals(value, ((RefundMethod) o).value);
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
        /** The {@code PAYMENT_METHOD} constant. */
        PAYMENT_METHOD,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PAYMENT_METHOD} constant. */
        PAYMENT_METHOD,
        /** The {@code EXTERNAL} constant. */
        EXTERNAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
