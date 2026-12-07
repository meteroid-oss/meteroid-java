// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Whether sign-up, checkout and the pricing page ask for a payment method to start the trial:
 * <code>required</code> or <code>optional</code>. A subscription's activation decides for itself.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TrialPaymentMethod implements ToQueryParam {
    /** The value {@code "required"}. */
    public static final TrialPaymentMethod REQUIRED =
            new TrialPaymentMethod("required", Value.REQUIRED);

    /** The value {@code "optional"}. */
    public static final TrialPaymentMethod OPTIONAL =
            new TrialPaymentMethod("optional", Value.OPTIONAL);

    private static final Map<String, TrialPaymentMethod> constants =
            Map.ofEntries(Map.entry("required", REQUIRED), Map.entry("optional", OPTIONAL));

    private final String value;
    private final Value variant;

    private TrialPaymentMethod(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TrialPaymentMethod holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TrialPaymentMethod of(String value) {
        TrialPaymentMethod constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TrialPaymentMethod(value, Value._UNKNOWN);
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
                    "unknown TrialPaymentMethod: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TrialPaymentMethod
                && Objects.equals(value, ((TrialPaymentMethod) o).value);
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
        /** The {@code REQUIRED} constant. */
        REQUIRED,
        /** The {@code OPTIONAL} constant. */
        OPTIONAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REQUIRED} constant. */
        REQUIRED,
        /** The {@code OPTIONAL} constant. */
        OPTIONAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
