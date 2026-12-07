// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a license stands on the process that answered.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LicenseCondition implements ToQueryParam {
    /** The value {@code "licensed"}. */
    public static final LicenseCondition LICENSED =
            new LicenseCondition("licensed", Value.LICENSED);

    /** The value {@code "unlicensed"}. */
    public static final LicenseCondition UNLICENSED =
            new LicenseCondition("unlicensed", Value.UNLICENSED);

    /** The value {@code "expired"}. */
    public static final LicenseCondition EXPIRED = new LicenseCondition("expired", Value.EXPIRED);

    /** The value {@code "withdrawn"}. */
    public static final LicenseCondition WITHDRAWN =
            new LicenseCondition("withdrawn", Value.WITHDRAWN);

    /** The value {@code "rejected"}. */
    public static final LicenseCondition REJECTED =
            new LicenseCondition("rejected", Value.REJECTED);

    private static final Map<String, LicenseCondition> constants =
            Map.ofEntries(
                    Map.entry("licensed", LICENSED),
                    Map.entry("unlicensed", UNLICENSED),
                    Map.entry("expired", EXPIRED),
                    Map.entry("withdrawn", WITHDRAWN),
                    Map.entry("rejected", REJECTED));

    private final String value;
    private final Value variant;

    private LicenseCondition(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LicenseCondition holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LicenseCondition of(String value) {
        LicenseCondition constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LicenseCondition(value, Value._UNKNOWN);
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
                    "unknown LicenseCondition: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LicenseCondition && Objects.equals(value, ((LicenseCondition) o).value);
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
        /** The {@code LICENSED} constant. */
        LICENSED,
        /** The {@code UNLICENSED} constant. */
        UNLICENSED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code REJECTED} constant. */
        REJECTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code LICENSED} constant. */
        LICENSED,
        /** The {@code UNLICENSED} constant. */
        UNLICENSED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code WITHDRAWN} constant. */
        WITHDRAWN,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
