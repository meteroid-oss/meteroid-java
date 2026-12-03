// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a grant ended.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class OfferGrantEndReason implements ToQueryParam {
    /** The value {@code "WITHDRAWN"}. */
    public static final OfferGrantEndReason WITHDRAWN =
            new OfferGrantEndReason("WITHDRAWN", Value.WITHDRAWN);

    /** The value {@code "SUBSCRIPTION_ENDED"}. */
    public static final OfferGrantEndReason SUBSCRIPTION_ENDED =
            new OfferGrantEndReason("SUBSCRIPTION_ENDED", Value.SUBSCRIPTION_ENDED);

    /** The value {@code "WINDOW_ENDED"}. */
    public static final OfferGrantEndReason WINDOW_ENDED =
            new OfferGrantEndReason("WINDOW_ENDED", Value.WINDOW_ENDED);

    /** The value {@code "REVOKED"}. */
    public static final OfferGrantEndReason REVOKED =
            new OfferGrantEndReason("REVOKED", Value.REVOKED);

    /** The value {@code "PLAN_CHANGED"}. */
    public static final OfferGrantEndReason PLAN_CHANGED =
            new OfferGrantEndReason("PLAN_CHANGED", Value.PLAN_CHANGED);

    private static final Map<String, OfferGrantEndReason> constants =
            Map.ofEntries(
                    Map.entry("WITHDRAWN", WITHDRAWN),
                    Map.entry("SUBSCRIPTION_ENDED", SUBSCRIPTION_ENDED),
                    Map.entry("WINDOW_ENDED", WINDOW_ENDED),
                    Map.entry("REVOKED", REVOKED),
                    Map.entry("PLAN_CHANGED", PLAN_CHANGED));

    private final String value;
    private final Value variant;

    private OfferGrantEndReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown OfferGrantEndReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static OfferGrantEndReason of(String value) {
        OfferGrantEndReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new OfferGrantEndReason(value, Value._UNKNOWN);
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
                    "unknown OfferGrantEndReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof OfferGrantEndReason
                && Objects.equals(value, ((OfferGrantEndReason) o).value);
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
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED,
        /** The {@code WINDOW_ENDED} constant. */
        WINDOW_ENDED,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** The {@code PLAN_CHANGED} constant. */
        PLAN_CHANGED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED,
        /** The {@code WINDOW_ENDED} constant. */
        WINDOW_ENDED,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** The {@code PLAN_CHANGED} constant. */
        PLAN_CHANGED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
