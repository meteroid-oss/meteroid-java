// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the credit came from. <code>purchase</code> covers top-ups and paid credit packs; <code>
 * adjustment</code> is returned by a negative or voided invoice; <code>migrated</code> is the
 * balance from before credit grants; <code>overpayment</code> is money collected above an invoice's
 * amount.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GrantSource implements ToQueryParam {
    /** The value {@code "manual"}. */
    public static final GrantSource MANUAL = new GrantSource("manual", Value.MANUAL);

    /** The value {@code "purchase"}. */
    public static final GrantSource PURCHASE = new GrantSource("purchase", Value.PURCHASE);

    /** The value {@code "plan"}. */
    public static final GrantSource PLAN = new GrantSource("plan", Value.PLAN);

    /** The value {@code "credit_note"}. */
    public static final GrantSource CREDIT_NOTE = new GrantSource("credit_note", Value.CREDIT_NOTE);

    /** The value {@code "adjustment"}. */
    public static final GrantSource ADJUSTMENT = new GrantSource("adjustment", Value.ADJUSTMENT);

    /** The value {@code "migrated"}. */
    public static final GrantSource MIGRATED = new GrantSource("migrated", Value.MIGRATED);

    /** The value {@code "rollover"}. */
    public static final GrantSource ROLLOVER = new GrantSource("rollover", Value.ROLLOVER);

    /** The value {@code "coupon"}. */
    public static final GrantSource COUPON = new GrantSource("coupon", Value.COUPON);

    /** The value {@code "overpayment"}. */
    public static final GrantSource OVERPAYMENT = new GrantSource("overpayment", Value.OVERPAYMENT);

    private static final Map<String, GrantSource> constants =
            Map.ofEntries(
                    Map.entry("manual", MANUAL),
                    Map.entry("purchase", PURCHASE),
                    Map.entry("plan", PLAN),
                    Map.entry("credit_note", CREDIT_NOTE),
                    Map.entry("adjustment", ADJUSTMENT),
                    Map.entry("migrated", MIGRATED),
                    Map.entry("rollover", ROLLOVER),
                    Map.entry("coupon", COUPON),
                    Map.entry("overpayment", OVERPAYMENT));

    private final String value;
    private final Value variant;

    private GrantSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GrantSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GrantSource of(String value) {
        GrantSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GrantSource(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown GrantSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GrantSource && Objects.equals(value, ((GrantSource) o).value);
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
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code PURCHASE} constant. */
        PURCHASE,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code ADJUSTMENT} constant. */
        ADJUSTMENT,
        /** The {@code MIGRATED} constant. */
        MIGRATED,
        /** The {@code ROLLOVER} constant. */
        ROLLOVER,
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code OVERPAYMENT} constant. */
        OVERPAYMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code PURCHASE} constant. */
        PURCHASE,
        /** The {@code PLAN} constant. */
        PLAN,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code ADJUSTMENT} constant. */
        ADJUSTMENT,
        /** The {@code MIGRATED} constant. */
        MIGRATED,
        /** The {@code ROLLOVER} constant. */
        ROLLOVER,
        /** The {@code COUPON} constant. */
        COUPON,
        /** The {@code OVERPAYMENT} constant. */
        OVERPAYMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
