// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a row sits in the order rows apply in, first to last: the feature's defaults for everyone,
 * its defaults where held, the plan, the plan version, the subscription, its add-ons, the
 * customer's override, and an override for one resource.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EntitlementTier implements ToQueryParam {
    /** The value {@code "default_for_everyone"}. */
    public static final EntitlementTier DEFAULT_FOR_EVERYONE =
            new EntitlementTier("default_for_everyone", Value.DEFAULT_FOR_EVERYONE);

    /** The value {@code "default"}. */
    public static final EntitlementTier DEFAULT = new EntitlementTier("default", Value.DEFAULT);

    /** The value {@code "plan"}. */
    public static final EntitlementTier PLAN = new EntitlementTier("plan", Value.PLAN);

    /** The value {@code "plan_version"}. */
    public static final EntitlementTier PLAN_VERSION =
            new EntitlementTier("plan_version", Value.PLAN_VERSION);

    /** The value {@code "subscription"}. */
    public static final EntitlementTier SUBSCRIPTION =
            new EntitlementTier("subscription", Value.SUBSCRIPTION);

    /** The value {@code "add_on"}. */
    public static final EntitlementTier ADD_ON = new EntitlementTier("add_on", Value.ADD_ON);

    /** The value {@code "customer_override"}. */
    public static final EntitlementTier CUSTOMER_OVERRIDE =
            new EntitlementTier("customer_override", Value.CUSTOMER_OVERRIDE);

    /** The value {@code "override_for_resource"}. */
    public static final EntitlementTier OVERRIDE_FOR_RESOURCE =
            new EntitlementTier("override_for_resource", Value.OVERRIDE_FOR_RESOURCE);

    private static final Map<String, EntitlementTier> constants =
            Map.ofEntries(
                    Map.entry("default_for_everyone", DEFAULT_FOR_EVERYONE),
                    Map.entry("default", DEFAULT),
                    Map.entry("plan", PLAN),
                    Map.entry("plan_version", PLAN_VERSION),
                    Map.entry("subscription", SUBSCRIPTION),
                    Map.entry("add_on", ADD_ON),
                    Map.entry("customer_override", CUSTOMER_OVERRIDE),
                    Map.entry("override_for_resource", OVERRIDE_FOR_RESOURCE));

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
        /** The {@code DEFAULT_FOR_EVERYONE} constant. */
        DEFAULT_FOR_EVERYONE,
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
        /** The {@code CUSTOMER_OVERRIDE} constant. */
        CUSTOMER_OVERRIDE,
        /** The {@code OVERRIDE_FOR_RESOURCE} constant. */
        OVERRIDE_FOR_RESOURCE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DEFAULT_FOR_EVERYONE} constant. */
        DEFAULT_FOR_EVERYONE,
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
        /** The {@code CUSTOMER_OVERRIDE} constant. */
        CUSTOMER_OVERRIDE,
        /** The {@code OVERRIDE_FOR_RESOURCE} constant. */
        OVERRIDE_FOR_RESOURCE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
