// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a code is refused: <code>not_found</code> no live coupon has it; <code>ambiguous</code>
 * several match it, none exactly; <code>not_redeemable</code> not now (see <code>reason</code>);
 * <code>already_redeemed</code> the customer already redeemed it, or had its offer; <code>
 * already_applied</code> its offer is already the subscription's; <code>not_eligible</code> the
 * customer is outside its eligibility; <code>not_applicable</code> not for this purchase (see
 * <code>reason</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CouponRefusalCode implements ToQueryParam {
    /** The value {@code "not_found"}. */
    public static final CouponRefusalCode NOT_FOUND =
            new CouponRefusalCode("not_found", Value.NOT_FOUND);

    /** The value {@code "ambiguous"}. */
    public static final CouponRefusalCode AMBIGUOUS =
            new CouponRefusalCode("ambiguous", Value.AMBIGUOUS);

    /** The value {@code "not_redeemable"}. */
    public static final CouponRefusalCode NOT_REDEEMABLE =
            new CouponRefusalCode("not_redeemable", Value.NOT_REDEEMABLE);

    /** The value {@code "already_redeemed"}. */
    public static final CouponRefusalCode ALREADY_REDEEMED =
            new CouponRefusalCode("already_redeemed", Value.ALREADY_REDEEMED);

    /** The value {@code "already_applied"}. */
    public static final CouponRefusalCode ALREADY_APPLIED =
            new CouponRefusalCode("already_applied", Value.ALREADY_APPLIED);

    /** The value {@code "not_eligible"}. */
    public static final CouponRefusalCode NOT_ELIGIBLE =
            new CouponRefusalCode("not_eligible", Value.NOT_ELIGIBLE);

    /** The value {@code "not_applicable"}. */
    public static final CouponRefusalCode NOT_APPLICABLE =
            new CouponRefusalCode("not_applicable", Value.NOT_APPLICABLE);

    private static final Map<String, CouponRefusalCode> constants =
            Map.ofEntries(
                    Map.entry("not_found", NOT_FOUND),
                    Map.entry("ambiguous", AMBIGUOUS),
                    Map.entry("not_redeemable", NOT_REDEEMABLE),
                    Map.entry("already_redeemed", ALREADY_REDEEMED),
                    Map.entry("already_applied", ALREADY_APPLIED),
                    Map.entry("not_eligible", NOT_ELIGIBLE),
                    Map.entry("not_applicable", NOT_APPLICABLE));

    private final String value;
    private final Value variant;

    private CouponRefusalCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CouponRefusalCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CouponRefusalCode of(String value) {
        CouponRefusalCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CouponRefusalCode(value, Value._UNKNOWN);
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
                    "unknown CouponRefusalCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CouponRefusalCode
                && Objects.equals(value, ((CouponRefusalCode) o).value);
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
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code AMBIGUOUS} constant. */
        AMBIGUOUS,
        /** The {@code NOT_REDEEMABLE} constant. */
        NOT_REDEEMABLE,
        /** The {@code ALREADY_REDEEMED} constant. */
        ALREADY_REDEEMED,
        /** The {@code ALREADY_APPLIED} constant. */
        ALREADY_APPLIED,
        /** The {@code NOT_ELIGIBLE} constant. */
        NOT_ELIGIBLE,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code AMBIGUOUS} constant. */
        AMBIGUOUS,
        /** The {@code NOT_REDEEMABLE} constant. */
        NOT_REDEEMABLE,
        /** The {@code ALREADY_REDEEMED} constant. */
        ALREADY_REDEEMED,
        /** The {@code ALREADY_APPLIED} constant. */
        ALREADY_APPLIED,
        /** The {@code NOT_ELIGIBLE} constant. */
        NOT_ELIGIBLE,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
