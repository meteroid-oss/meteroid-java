// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How the customer was acquired.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AcquisitionMotion implements ToQueryParam {
    /** The value {@code "self_serve"}. */
    public static final AcquisitionMotion SELF_SERVE =
            new AcquisitionMotion("self_serve", Value.SELF_SERVE);

    /** The value {@code "sales"}. */
    public static final AcquisitionMotion SALES = new AcquisitionMotion("sales", Value.SALES);

    /** The value {@code "partner"}. */
    public static final AcquisitionMotion PARTNER = new AcquisitionMotion("partner", Value.PARTNER);

    private static final Map<String, AcquisitionMotion> constants =
            Map.ofEntries(
                    Map.entry("self_serve", SELF_SERVE),
                    Map.entry("sales", SALES),
                    Map.entry("partner", PARTNER));

    private final String value;
    private final Value variant;

    private AcquisitionMotion(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AcquisitionMotion holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AcquisitionMotion of(String value) {
        AcquisitionMotion constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AcquisitionMotion(value, Value._UNKNOWN);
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
                    "unknown AcquisitionMotion: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AcquisitionMotion
                && Objects.equals(value, ((AcquisitionMotion) o).value);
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
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SALES} constant. */
        SALES,
        /** The {@code PARTNER} constant. */
        PARTNER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SELF_SERVE} constant. */
        SELF_SERVE,
        /** The {@code SALES} constant. */
        SALES,
        /** The {@code PARTNER} constant. */
        PARTNER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
