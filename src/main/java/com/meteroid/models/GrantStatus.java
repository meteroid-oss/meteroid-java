// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a grant is: <code>pending</code> until its <code>effective_at</code>, then <code>active
 * </code>, <code>depleted</code> once spent, or <code>expired</code> once lapsed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GrantStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final GrantStatus PENDING = new GrantStatus("pending", Value.PENDING);

    /** The value {@code "active"}. */
    public static final GrantStatus ACTIVE = new GrantStatus("active", Value.ACTIVE);

    /** The value {@code "depleted"}. */
    public static final GrantStatus DEPLETED = new GrantStatus("depleted", Value.DEPLETED);

    /** The value {@code "expired"}. */
    public static final GrantStatus EXPIRED = new GrantStatus("expired", Value.EXPIRED);

    private static final Map<String, GrantStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("active", ACTIVE),
                    Map.entry("depleted", DEPLETED),
                    Map.entry("expired", EXPIRED));

    private final String value;
    private final Value variant;

    private GrantStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GrantStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GrantStatus of(String value) {
        GrantStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GrantStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown GrantStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GrantStatus && Objects.equals(value, ((GrantStatus) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DEPLETED} constant. */
        DEPLETED,
        /** The {@code EXPIRED} constant. */
        EXPIRED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DEPLETED} constant. */
        DEPLETED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
