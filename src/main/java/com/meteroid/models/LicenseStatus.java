// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a license is: <code>pending</code>, issued and waiting for an installation to activate it
 * with its activation code; <code>active</code>, in force; <code>revoked</code>, no longer renewed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LicenseStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final LicenseStatus PENDING = new LicenseStatus("pending", Value.PENDING);

    /** The value {@code "active"}. */
    public static final LicenseStatus ACTIVE = new LicenseStatus("active", Value.ACTIVE);

    /** The value {@code "revoked"}. */
    public static final LicenseStatus REVOKED = new LicenseStatus("revoked", Value.REVOKED);

    private static final Map<String, LicenseStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("active", ACTIVE),
                    Map.entry("revoked", REVOKED));

    private final String value;
    private final Value variant;

    private LicenseStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LicenseStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LicenseStatus of(String value) {
        LicenseStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LicenseStatus(value, Value._UNKNOWN);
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
                    "unknown LicenseStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LicenseStatus && Objects.equals(value, ((LicenseStatus) o).value);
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
        /** The {@code REVOKED} constant. */
        REVOKED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code REVOKED} constant. */
        REVOKED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
