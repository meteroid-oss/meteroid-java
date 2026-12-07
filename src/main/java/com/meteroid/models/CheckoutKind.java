// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What the checkout buys: <code>self_serve</code> a new subscription, created when it is paid (
 * <code>POST /checkout-sessions</code>); <code>subscription_activation</code> the activation of a
 * subscription waiting for its checkout; <code>plan_change</code> a plan change of a subscription,
 * from the customer portal or a plan change asking <code>checkout</code>; <code>add_on_purchase
 * </code> an add-on bought for a subscription, from the customer portal.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CheckoutKind implements ToQueryParam {
    /** The value {@code "self_serve"}. */
    public static final CheckoutKind SELF_SERVE = new CheckoutKind("self_serve", Value.SELF_SERVE);

    /** The value {@code "subscription_activation"}. */
    public static final CheckoutKind SUBSCRIPTION_ACTIVATION =
            new CheckoutKind("subscription_activation", Value.SUBSCRIPTION_ACTIVATION);

    /** The value {@code "plan_change"}. */
    public static final CheckoutKind PLAN_CHANGE =
            new CheckoutKind("plan_change", Value.PLAN_CHANGE);

    /** The value {@code "add_on_purchase"}. */
    public static final CheckoutKind ADD_ON_PURCHASE =
            new CheckoutKind("add_on_purchase", Value.ADD_ON_PURCHASE);

    private static final Map<String, CheckoutKind> constants =
            Map.ofEntries(
                    Map.entry("self_serve", SELF_SERVE),
                    Map.entry("subscription_activation", SUBSCRIPTION_ACTIVATION),
                    Map.entry("plan_change", PLAN_CHANGE),
                    Map.entry("add_on_purchase", ADD_ON_PURCHASE));

    private final String value;
    private final Value variant;

    private CheckoutKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CheckoutKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CheckoutKind of(String value) {
        CheckoutKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CheckoutKind(value, Value._UNKNOWN);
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
                    "unknown CheckoutKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CheckoutKind && Objects.equals(value, ((CheckoutKind) o).value);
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
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SUBSCRIPTION_ACTIVATION} constant. */
        SUBSCRIPTION_ACTIVATION,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code ADD_ON_PURCHASE} constant. */
        ADD_ON_PURCHASE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SUBSCRIPTION_ACTIVATION} constant. */
        SUBSCRIPTION_ACTIVATION,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code ADD_ON_PURCHASE} constant. */
        ADD_ON_PURCHASE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
