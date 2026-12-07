// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The VIES check of the VAT number: <code>pending</code> (not checked yet), <code>valid</code>,
 * <code>invalid</code>, or <code>unavailable</code> (VIES could not answer).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class VatNumberStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final VatNumberStatus PENDING = new VatNumberStatus("pending", Value.PENDING);

    /** The value {@code "valid"}. */
    public static final VatNumberStatus VALID = new VatNumberStatus("valid", Value.VALID);

    /** The value {@code "invalid"}. */
    public static final VatNumberStatus INVALID = new VatNumberStatus("invalid", Value.INVALID);

    /** The value {@code "unavailable"}. */
    public static final VatNumberStatus UNAVAILABLE =
            new VatNumberStatus("unavailable", Value.UNAVAILABLE);

    private static final Map<String, VatNumberStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("valid", VALID),
                    Map.entry("invalid", INVALID),
                    Map.entry("unavailable", UNAVAILABLE));

    private final String value;
    private final Value variant;

    private VatNumberStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown VatNumberStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static VatNumberStatus of(String value) {
        VatNumberStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new VatNumberStatus(value, Value._UNKNOWN);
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
                    "unknown VatNumberStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof VatNumberStatus && Objects.equals(value, ((VatNumberStatus) o).value);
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
        /** The {@code VALID} constant. */
        VALID,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code VALID} constant. */
        VALID,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code UNAVAILABLE} constant. */
        UNAVAILABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
