// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How an offer came to the subscription: <code>plan</code> its plan's start offer; <code>catalog
 * </code> a catalog offer named for it; <code>coupon</code> a coupon's code; <code>retention</code>
 * the cancel flow; <code>quote</code> the quote it was converted from.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferGrantSourceType implements ToQueryParam {
    /** The value {@code "plan"}. */
    public static final OfferGrantSourceType PLAN = new OfferGrantSourceType("plan", Value.PLAN);

    /** The value {@code "catalog"}. */
    public static final OfferGrantSourceType CATALOG =
            new OfferGrantSourceType("catalog", Value.CATALOG);

    /** The value {@code "coupon"}. */
    public static final OfferGrantSourceType COUPON =
            new OfferGrantSourceType("coupon", Value.COUPON);

    /** The value {@code "retention"}. */
    public static final OfferGrantSourceType RETENTION =
            new OfferGrantSourceType("retention", Value.RETENTION);

    /** The value {@code "quote"}. */
    public static final OfferGrantSourceType QUOTE = new OfferGrantSourceType("quote", Value.QUOTE);

    /** The value {@code "phase"}. */
    public static final OfferGrantSourceType PHASE = new OfferGrantSourceType("phase", Value.PHASE);

    private static final Map<String, OfferGrantSourceType> constants =
            Map.ofEntries(
                    Map.entry("plan", PLAN),
                    Map.entry("catalog", CATALOG),
                    Map.entry("coupon", COUPON),
                    Map.entry("retention", RETENTION),
                    Map.entry("quote", QUOTE),
                    Map.entry("phase", PHASE));

    private final String value;
    private final Value variant;

    private OfferGrantSourceType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferGrantSourceType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferGrantSourceType of(String value) {
        OfferGrantSourceType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferGrantSourceType(value, Value._UNKNOWN);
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
                    "unknown OfferGrantSourceType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferGrantSourceType
                && Objects.equals(value, ((OfferGrantSourceType) o).value);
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
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code RETENTION} constant. */
        RETENTION,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code PHASE} constant. */
        PHASE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code CATALOG} constant. */
        CATALOG,
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code RETENTION} constant. */
        RETENTION,
        /** The {@code QUOTE} constant. */
        QUOTE,
        /** The {@code PHASE} constant. */
        PHASE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
