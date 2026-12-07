// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a customer leaving is offered to stay: <code>coupon</code>, a discount; <code>plan_change
 * </code>, another plan; <code>catalog_offer</code>, an offer of the catalog; <code>contact</code>,
 * a call from the team.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RetentionOfferKindInput implements ToQueryParam {
    /** The value {@code "coupon"}. */
    public static final RetentionOfferKindInput COUPON =
            new RetentionOfferKindInput("coupon", Value.COUPON);

    /** The value {@code "plan_change"}. */
    public static final RetentionOfferKindInput PLAN_CHANGE =
            new RetentionOfferKindInput("plan_change", Value.PLAN_CHANGE);

    /** The value {@code "contact"}. */
    public static final RetentionOfferKindInput CONTACT =
            new RetentionOfferKindInput("contact", Value.CONTACT);

    /** The value {@code "catalog_offer"}. */
    public static final RetentionOfferKindInput CATALOG_OFFER =
            new RetentionOfferKindInput("catalog_offer", Value.CATALOG_OFFER);

    private static final Map<String, RetentionOfferKindInput> constants =
            Map.ofEntries(
                    Map.entry("coupon", COUPON),
                    Map.entry("plan_change", PLAN_CHANGE),
                    Map.entry("contact", CONTACT),
                    Map.entry("catalog_offer", CATALOG_OFFER));

    private final String value;
    private final Value variant;

    private RetentionOfferKindInput(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RetentionOfferKindInput holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RetentionOfferKindInput of(String value) {
        RetentionOfferKindInput constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RetentionOfferKindInput(value, Value._UNKNOWN);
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
                    "unknown RetentionOfferKindInput: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RetentionOfferKindInput
                && Objects.equals(value, ((RetentionOfferKindInput) o).value);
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
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CONTACT} constant. */
        CONTACT,
        /** The {@code CATALOG_OFFER} constant. */
        CATALOG_OFFER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CONTACT} constant. */
        CONTACT,
        /** The {@code CATALOG_OFFER} constant. */
        CATALOG_OFFER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
