// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Who set a spend limit: you, or the customer from the portal (or you on their behalf).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WebhookOutSpendLimitSetBy implements ToQueryParam {
    /** The value {@code "tenant"}. */
    public static final WebhookOutSpendLimitSetBy TENANT =
            new WebhookOutSpendLimitSetBy("tenant", Value.TENANT);

    /** The value {@code "customer"}. */
    public static final WebhookOutSpendLimitSetBy CUSTOMER =
            new WebhookOutSpendLimitSetBy("customer", Value.CUSTOMER);

    private static final Map<String, WebhookOutSpendLimitSetBy> constants =
            Map.ofEntries(Map.entry("tenant", TENANT), Map.entry("customer", CUSTOMER));

    private final String value;
    private final Value variant;

    private WebhookOutSpendLimitSetBy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WebhookOutSpendLimitSetBy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WebhookOutSpendLimitSetBy of(String value) {
        WebhookOutSpendLimitSetBy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WebhookOutSpendLimitSetBy(value, Value._UNKNOWN);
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
                    "unknown WebhookOutSpendLimitSetBy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WebhookOutSpendLimitSetBy
                && Objects.equals(value, ((WebhookOutSpendLimitSetBy) o).value);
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
        /** The {@code TENANT} constant. */
        TENANT,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TENANT} constant. */
        TENANT,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
