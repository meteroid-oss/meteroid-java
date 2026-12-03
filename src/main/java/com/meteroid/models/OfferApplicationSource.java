// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How an offer came to a subscription.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferApplicationSource implements ToQueryParam {
    /** The value {@code "PLAN"}. */
    public static final OfferApplicationSource PLAN =
            new OfferApplicationSource("PLAN", Value.PLAN);

    /** The value {@code "CATALOG"}. */
    public static final OfferApplicationSource CATALOG =
            new OfferApplicationSource("CATALOG", Value.CATALOG);

    /** The value {@code "COUPON"}. */
    public static final OfferApplicationSource COUPON =
            new OfferApplicationSource("COUPON", Value.COUPON);

    /** The value {@code "RETENTION"}. */
    public static final OfferApplicationSource RETENTION =
            new OfferApplicationSource("RETENTION", Value.RETENTION);

    /** The value {@code "QUOTE"}. */
    public static final OfferApplicationSource QUOTE =
            new OfferApplicationSource("QUOTE", Value.QUOTE);

    private static final Map<String, OfferApplicationSource> constants =
            Map.ofEntries(
                    Map.entry("PLAN", PLAN),
                    Map.entry("CATALOG", CATALOG),
                    Map.entry("COUPON", COUPON),
                    Map.entry("RETENTION", RETENTION),
                    Map.entry("QUOTE", QUOTE));

    private final String value;
    private final Value variant;

    private OfferApplicationSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferApplicationSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferApplicationSource of(String value) {
        OfferApplicationSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferApplicationSource(value, Value._UNKNOWN);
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
                    "unknown OfferApplicationSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferApplicationSource
                && Objects.equals(value, ((OfferApplicationSource) o).value);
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
        QUOTE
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
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
