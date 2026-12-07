// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a row belongs to, which gives the order rows apply in.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OwnerType implements ToQueryParam {
    /** The value {@code "feature"}. */
    public static final OwnerType FEATURE = new OwnerType("feature", Value.FEATURE);

    /** The value {@code "feature_everyone"}. */
    public static final OwnerType FEATURE_EVERYONE =
            new OwnerType("feature_everyone", Value.FEATURE_EVERYONE);

    /** The value {@code "plan"}. */
    public static final OwnerType PLAN = new OwnerType("plan", Value.PLAN);

    /** The value {@code "plan_version"}. */
    public static final OwnerType PLAN_VERSION = new OwnerType("plan_version", Value.PLAN_VERSION);

    /** The value {@code "add_on"}. */
    public static final OwnerType ADD_ON = new OwnerType("add_on", Value.ADD_ON);

    /** The value {@code "subscription"}. */
    public static final OwnerType SUBSCRIPTION = new OwnerType("subscription", Value.SUBSCRIPTION);

    /** The value {@code "quote"}. */
    public static final OwnerType QUOTE = new OwnerType("quote", Value.QUOTE);

    /** The value {@code "customer"}. */
    public static final OwnerType CUSTOMER = new OwnerType("customer", Value.CUSTOMER);

    private static final Map<String, OwnerType> constants =
            Map.ofEntries(
                    Map.entry("feature", FEATURE),
                    Map.entry("feature_everyone", FEATURE_EVERYONE),
                    Map.entry("plan", PLAN),
                    Map.entry("plan_version", PLAN_VERSION),
                    Map.entry("add_on", ADD_ON),
                    Map.entry("subscription", SUBSCRIPTION),
                    Map.entry("quote", QUOTE),
                    Map.entry("customer", CUSTOMER));

    private final String value;
    private final Value variant;

    private OwnerType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OwnerType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OwnerType of(String value) {
        OwnerType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OwnerType(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown OwnerType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OwnerType && Objects.equals(value, ((OwnerType) o).value);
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
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code FEATURE_EVERYONE} constant. */
        FEATURE_EVERYONE,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PLAN_VERSION} constant. */
        PLAN_VERSION,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FEATURE} constant. */
        FEATURE,
        /** The {@code FEATURE_EVERYONE} constant. */
        FEATURE_EVERYONE,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PLAN_VERSION} constant. */
        PLAN_VERSION,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
