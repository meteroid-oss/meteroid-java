// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a charge bills for, as the plan editor names it: a fixed fee (every period or once), seats,
 * usage (its levels and included amounts too), or a credit pack.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CouponChargeKind implements ToQueryParam {
    /** The value {@code "fixed"}. */
    public static final CouponChargeKind FIXED = new CouponChargeKind("fixed", Value.FIXED);

    /** The value {@code "seats"}. */
    public static final CouponChargeKind SEATS = new CouponChargeKind("seats", Value.SEATS);

    /** The value {@code "usage"}. */
    public static final CouponChargeKind USAGE = new CouponChargeKind("usage", Value.USAGE);

    /** The value {@code "credit"}. */
    public static final CouponChargeKind CREDIT = new CouponChargeKind("credit", Value.CREDIT);

    private static final Map<String, CouponChargeKind> constants =
            Map.ofEntries(
                    Map.entry("fixed", FIXED),
                    Map.entry("seats", SEATS),
                    Map.entry("usage", USAGE),
                    Map.entry("credit", CREDIT));

    private final String value;
    private final Value variant;

    private CouponChargeKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CouponChargeKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CouponChargeKind of(String value) {
        CouponChargeKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CouponChargeKind(value, Value._UNKNOWN);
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
                    "unknown CouponChargeKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CouponChargeKind && Objects.equals(value, ((CouponChargeKind) o).value);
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
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code SEATS} constant. */
        SEATS,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code CREDIT} constant. */
        CREDIT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FIXED} constant. */
        FIXED,
        /** The {@code SEATS} constant. */
        SEATS,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
