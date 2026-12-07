// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Which subscriptions promotional credit pays: any of the <code>customer</code>'s, or only the
 * <code>subscription</code> it is given on, ending with it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CreditScope implements ToQueryParam {
    /** The value {@code "customer"}. */
    public static final CreditScope CUSTOMER = new CreditScope("customer", Value.CUSTOMER);

    /** The value {@code "subscription"}. */
    public static final CreditScope SUBSCRIPTION =
            new CreditScope("subscription", Value.SUBSCRIPTION);

    private static final Map<String, CreditScope> constants =
            Map.ofEntries(Map.entry("customer", CUSTOMER), Map.entry("subscription", SUBSCRIPTION));

    private final String value;
    private final Value variant;

    private CreditScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CreditScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CreditScope of(String value) {
        CreditScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CreditScope(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown CreditScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CreditScope && Objects.equals(value, ((CreditScope) o).value);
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
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
