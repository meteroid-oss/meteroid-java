// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What an expiry counts in: <code>days</code>, <code>months</code>, or <code>billing_period</code>
 * (at the end of the period invoiced, without a <code>value</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExpiryUnit implements ToQueryParam {
    /** The value {@code "days"}. */
    public static final ExpiryUnit DAYS = new ExpiryUnit("days", Value.DAYS);

    /** The value {@code "months"}. */
    public static final ExpiryUnit MONTHS = new ExpiryUnit("months", Value.MONTHS);

    /** The value {@code "billing_period"}. */
    public static final ExpiryUnit BILLING_PERIOD =
            new ExpiryUnit("billing_period", Value.BILLING_PERIOD);

    private static final Map<String, ExpiryUnit> constants =
            Map.ofEntries(
                    Map.entry("days", DAYS),
                    Map.entry("months", MONTHS),
                    Map.entry("billing_period", BILLING_PERIOD));

    private final String value;
    private final Value variant;

    private ExpiryUnit(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExpiryUnit holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExpiryUnit of(String value) {
        ExpiryUnit constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExpiryUnit(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown ExpiryUnit: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExpiryUnit && Objects.equals(value, ((ExpiryUnit) o).value);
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
        /** The {@code DAYS} constant. */
        DAYS,
        /** The {@code MONTHS} constant. */
        MONTHS,
        /** The {@code BILLING_PERIOD} constant. */
        BILLING_PERIOD
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DAYS} constant. */
        DAYS,
        /** The {@code MONTHS} constant. */
        MONTHS,
        /** The {@code BILLING_PERIOD} constant. */
        BILLING_PERIOD,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
