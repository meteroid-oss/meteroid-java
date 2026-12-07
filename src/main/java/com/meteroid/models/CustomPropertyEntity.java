// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The resource a definition applies to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CustomPropertyEntity implements ToQueryParam {
    /** The value {@code "customer"}. */
    public static final CustomPropertyEntity CUSTOMER =
            new CustomPropertyEntity("customer", Value.CUSTOMER);

    /** The value {@code "subscription"}. */
    public static final CustomPropertyEntity SUBSCRIPTION =
            new CustomPropertyEntity("subscription", Value.SUBSCRIPTION);

    /** The value {@code "invoice"}. */
    public static final CustomPropertyEntity INVOICE =
            new CustomPropertyEntity("invoice", Value.INVOICE);

    /** The value {@code "credit_note"}. */
    public static final CustomPropertyEntity CREDIT_NOTE =
            new CustomPropertyEntity("credit_note", Value.CREDIT_NOTE);

    /** The value {@code "quote"}. */
    public static final CustomPropertyEntity QUOTE = new CustomPropertyEntity("quote", Value.QUOTE);

    /** The value {@code "feature"}. */
    public static final CustomPropertyEntity FEATURE =
            new CustomPropertyEntity("feature", Value.FEATURE);

    private static final Map<String, CustomPropertyEntity> constants =
            Map.ofEntries(
                    Map.entry("customer", CUSTOMER),
                    Map.entry("subscription", SUBSCRIPTION),
                    Map.entry("invoice", INVOICE),
                    Map.entry("credit_note", CREDIT_NOTE),
                    Map.entry("quote", QUOTE),
                    Map.entry("feature", FEATURE));

    private final String value;
    private final Value variant;

    private CustomPropertyEntity(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CustomPropertyEntity holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CustomPropertyEntity of(String value) {
        CustomPropertyEntity constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CustomPropertyEntity(value, Value._UNKNOWN);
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
                    "unknown CustomPropertyEntity: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CustomPropertyEntity
                && Objects.equals(value, ((CustomPropertyEntity) o).value);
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
        SUBSCRIPTION,
        /** The {@code INVOICE} constant. */
        INVOICE,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code FEATURE} constant. */
        FEATURE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** The {@code INVOICE} constant. */
        INVOICE,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
