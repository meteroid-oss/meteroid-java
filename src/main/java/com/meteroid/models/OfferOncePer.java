// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Whom an offer is given once: once per <code>offer</code>, per <code>plan</code>, per <code>
 * product_family</code> (a customer's subscriptions to any plan of the family), or <code>unlimited
 * </code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferOncePer implements ToQueryParam {
    /** The value {@code "offer"}. */
    public static final OfferOncePer OFFER = new OfferOncePer("offer", Value.OFFER);

    /** The value {@code "plan"}. */
    public static final OfferOncePer PLAN = new OfferOncePer("plan", Value.PLAN);

    /** The value {@code "product_family"}. */
    public static final OfferOncePer PRODUCT_FAMILY =
            new OfferOncePer("product_family", Value.PRODUCT_FAMILY);

    /** The value {@code "unlimited"}. */
    public static final OfferOncePer UNLIMITED = new OfferOncePer("unlimited", Value.UNLIMITED);

    private static final Map<String, OfferOncePer> constants =
            Map.ofEntries(
                    Map.entry("offer", OFFER),
                    Map.entry("plan", PLAN),
                    Map.entry("product_family", PRODUCT_FAMILY),
                    Map.entry("unlimited", UNLIMITED));

    private final String value;
    private final Value variant;

    private OfferOncePer(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferOncePer holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferOncePer of(String value) {
        OfferOncePer constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferOncePer(value, Value._UNKNOWN);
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
                    "unknown OfferOncePer: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferOncePer && Objects.equals(value, ((OfferOncePer) o).value);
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
        /** The {@code OFFER} constant. */
        OFFER,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PRODUCT_FAMILY} constant. */
        PRODUCT_FAMILY,
        /** The {@code UNLIMITED} constant. */
        UNLIMITED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OFFER} constant. */
        OFFER,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code PRODUCT_FAMILY} constant. */
        PRODUCT_FAMILY,
        /** The {@code UNLIMITED} constant. */
        UNLIMITED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
