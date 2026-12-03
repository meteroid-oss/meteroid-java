// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class EntitlementTier implements ToQueryParam {
    /** The value {@code "DEFAULT"}. */
    public static final EntitlementTier DEFAULT = new EntitlementTier("DEFAULT", Value.DEFAULT);

    /** The value {@code "PLAN"}. */
    public static final EntitlementTier PLAN = new EntitlementTier("PLAN", Value.PLAN);

    /** The value {@code "PLAN_VERSION"}. */
    public static final EntitlementTier PLAN_VERSION =
            new EntitlementTier("PLAN_VERSION", Value.PLAN_VERSION);

    /** The value {@code "SUBSCRIPTION"}. */
    public static final EntitlementTier SUBSCRIPTION =
            new EntitlementTier("SUBSCRIPTION", Value.SUBSCRIPTION);

    /** The value {@code "ADD_ON"}. */
    public static final EntitlementTier ADD_ON = new EntitlementTier("ADD_ON", Value.ADD_ON);

    /** The value {@code "CUSTOMER"}. */
    public static final EntitlementTier CUSTOMER = new EntitlementTier("CUSTOMER", Value.CUSTOMER);

    /** The value {@code "RESOURCE_OVERRIDE"}. */
    public static final EntitlementTier RESOURCE_OVERRIDE =
            new EntitlementTier("RESOURCE_OVERRIDE", Value.RESOURCE_OVERRIDE);

    private static final Map<String, EntitlementTier> constants =
            Map.ofEntries(
                    Map.entry("DEFAULT", DEFAULT),
                    Map.entry("PLAN", PLAN),
                    Map.entry("PLAN_VERSION", PLAN_VERSION),
                    Map.entry("SUBSCRIPTION", SUBSCRIPTION),
                    Map.entry("ADD_ON", ADD_ON),
                    Map.entry("CUSTOMER", CUSTOMER),
                    Map.entry("RESOURCE_OVERRIDE", RESOURCE_OVERRIDE));

    private final String value;
    private final Value variant;

    private EntitlementTier(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EntitlementTier holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EntitlementTier of(String value) {
        EntitlementTier constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EntitlementTier(value, Value._UNKNOWN);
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
                    "unknown EntitlementTier: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EntitlementTier && Objects.equals(value, ((EntitlementTier) o).value);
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
        /** The {@code DEFAULT} constant. */
        DEFAULT,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PLAN_VERSION} constant. */
        PLAN_VERSION,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code RESOURCE_OVERRIDE} constant. */
        RESOURCE_OVERRIDE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DEFAULT} constant. */
        DEFAULT,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PLAN_VERSION} constant. */
        PLAN_VERSION,
        /** The {@code SUBSCRIPTION} constant. */
        SUBSCRIPTION,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code RESOURCE_OVERRIDE} constant. */
        RESOURCE_OVERRIDE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
