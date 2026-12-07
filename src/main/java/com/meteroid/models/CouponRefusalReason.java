// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a <code>not_redeemable</code> or <code>not_applicable</code> refusal is about: <code>
 * not_yet_valid</code>, <code>expired</code>, <code>archived</code> (the coupon or its offer),
 * <code>disabled</code>, <code>limit_reached</code>; <code>plan</code>, <code>add_ons</code>,
 * <code>currency</code> (credit in another), <code>no_amount_in</code> (a fixed amount missing in
 * the currency), <code>trial</code> (an offer with a trial on a running subscription), <code>
 * ends_before</code> (the subscription ends before its discounts would start).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CouponRefusalReason implements ToQueryParam {
    /** The value {@code "not_yet_valid"}. */
    public static final CouponRefusalReason NOT_YET_VALID =
            new CouponRefusalReason("not_yet_valid", Value.NOT_YET_VALID);

    /** The value {@code "expired"}. */
    public static final CouponRefusalReason EXPIRED =
            new CouponRefusalReason("expired", Value.EXPIRED);

    /** The value {@code "archived"}. */
    public static final CouponRefusalReason ARCHIVED =
            new CouponRefusalReason("archived", Value.ARCHIVED);

    /** The value {@code "disabled"}. */
    public static final CouponRefusalReason DISABLED =
            new CouponRefusalReason("disabled", Value.DISABLED);

    /** The value {@code "limit_reached"}. */
    public static final CouponRefusalReason LIMIT_REACHED =
            new CouponRefusalReason("limit_reached", Value.LIMIT_REACHED);

    /** The value {@code "plan"}. */
    public static final CouponRefusalReason PLAN = new CouponRefusalReason("plan", Value.PLAN);

    /** The value {@code "add_ons"}. */
    public static final CouponRefusalReason ADD_ONS =
            new CouponRefusalReason("add_ons", Value.ADD_ONS);

    /** The value {@code "currency"}. */
    public static final CouponRefusalReason CURRENCY =
            new CouponRefusalReason("currency", Value.CURRENCY);

    /** The value {@code "no_amount_in"}. */
    public static final CouponRefusalReason NO_AMOUNT_IN =
            new CouponRefusalReason("no_amount_in", Value.NO_AMOUNT_IN);

    /** The value {@code "trial"}. */
    public static final CouponRefusalReason TRIAL = new CouponRefusalReason("trial", Value.TRIAL);

    /** The value {@code "ends_before"}. */
    public static final CouponRefusalReason ENDS_BEFORE =
            new CouponRefusalReason("ends_before", Value.ENDS_BEFORE);

    private static final Map<String, CouponRefusalReason> constants =
            Map.ofEntries(
                    Map.entry("not_yet_valid", NOT_YET_VALID),
                    Map.entry("expired", EXPIRED),
                    Map.entry("archived", ARCHIVED),
                    Map.entry("disabled", DISABLED),
                    Map.entry("limit_reached", LIMIT_REACHED),
                    Map.entry("plan", PLAN),
                    Map.entry("add_ons", ADD_ONS),
                    Map.entry("currency", CURRENCY),
                    Map.entry("no_amount_in", NO_AMOUNT_IN),
                    Map.entry("trial", TRIAL),
                    Map.entry("ends_before", ENDS_BEFORE));

    private final String value;
    private final Value variant;

    private CouponRefusalReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CouponRefusalReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CouponRefusalReason of(String value) {
        CouponRefusalReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CouponRefusalReason(value, Value._UNKNOWN);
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
                    "unknown CouponRefusalReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CouponRefusalReason
                && Objects.equals(value, ((CouponRefusalReason) o).value);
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
        /** The {@code NOT_YET_VALID} constant. */
        NOT_YET_VALID,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code ADD_ONS} constant. */
        ADD_ONS,
        /** The {@code CURRENCY} constant. */
        CURRENCY,
        /** The {@code NO_AMOUNT_IN} constant. */
        NO_AMOUNT_IN,
        /** The {@code TRIAL} constant. */
        TRIAL,
        /** The {@code ENDS_BEFORE} constant. */
        ENDS_BEFORE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_YET_VALID} constant. */
        NOT_YET_VALID,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code ADD_ONS} constant. */
        ADD_ONS,
        /** The {@code CURRENCY} constant. */
        CURRENCY,
        /** The {@code NO_AMOUNT_IN} constant. */
        NO_AMOUNT_IN,
        /** The {@code TRIAL} constant. */
        TRIAL,
        /** The {@code ENDS_BEFORE} constant. */
        ENDS_BEFORE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
