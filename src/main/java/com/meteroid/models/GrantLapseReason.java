// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a grant's credit lapsed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GrantLapseReason implements ToQueryParam {
    /** The value {@code "expired"}. */
    public static final GrantLapseReason EXPIRED = new GrantLapseReason("expired", Value.EXPIRED);

    /** The value {@code "subscription_ended"}. */
    public static final GrantLapseReason SUBSCRIPTION_ENDED =
            new GrantLapseReason("subscription_ended", Value.SUBSCRIPTION_ENDED);

    private static final Map<String, GrantLapseReason> constants =
            Map.ofEntries(
                    Map.entry("expired", EXPIRED),
                    Map.entry("subscription_ended", SUBSCRIPTION_ENDED));

    private final String value;
    private final Value variant;

    private GrantLapseReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GrantLapseReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GrantLapseReason of(String value) {
        GrantLapseReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GrantLapseReason(value, Value._UNKNOWN);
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
                    "unknown GrantLapseReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GrantLapseReason && Objects.equals(value, ((GrantLapseReason) o).value);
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
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
