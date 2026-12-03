// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a grant gives.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferGrantType implements ToQueryParam {
    /** The value {@code "DISCOUNT"}. */
    public static final OfferGrantType DISCOUNT = new OfferGrantType("DISCOUNT", Value.DISCOUNT);

    /** The value {@code "CREDIT"}. */
    public static final OfferGrantType CREDIT = new OfferGrantType("CREDIT", Value.CREDIT);

    /** The value {@code "ENTITLEMENT"}. */
    public static final OfferGrantType ENTITLEMENT =
            new OfferGrantType("ENTITLEMENT", Value.ENTITLEMENT);

    /** The value {@code "ADD_ON"}. */
    public static final OfferGrantType ADD_ON = new OfferGrantType("ADD_ON", Value.ADD_ON);

    private static final Map<String, OfferGrantType> constants =
            Map.ofEntries(
                    Map.entry("DISCOUNT", DISCOUNT),
                    Map.entry("CREDIT", CREDIT),
                    Map.entry("ENTITLEMENT", ENTITLEMENT),
                    Map.entry("ADD_ON", ADD_ON));

    private final String value;
    private final Value variant;

    private OfferGrantType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferGrantType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferGrantType of(String value) {
        OfferGrantType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferGrantType(value, Value._UNKNOWN);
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
                    "unknown OfferGrantType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferGrantType && Objects.equals(value, ((OfferGrantType) o).value);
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
        /** The {@code DISCOUNT} constant. */
        DISCOUNT,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** The {@code ENTITLEMENT} constant. */
        ENTITLEMENT,
        /** The {@code ADD_ON} constant. */
        ADD_ON
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DISCOUNT} constant. */
        DISCOUNT,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** The {@code ENTITLEMENT} constant. */
        ENTITLEMENT,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
