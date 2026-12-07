// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Who issued it, and why: <code>manual</code>, an operator's goodwill credit; <code>correction
 * </code>, an operator correcting what was billed; <code>amendment</code>, <code>plan_change</code>
 * and <code>cancellation</code>, Meteroid for a subscription change it settled; <code>late_pack
 * </code>, a credit pack billed late, given back; <code>unapplied_change</code>, a scheduled change
 * that did not apply, given back; <code>void</code>, its invoice voided.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CreditNoteOrigin implements ToQueryParam {
    /** The value {@code "manual"}. */
    public static final CreditNoteOrigin MANUAL = new CreditNoteOrigin("manual", Value.MANUAL);

    /** The value {@code "amendment"}. */
    public static final CreditNoteOrigin AMENDMENT =
            new CreditNoteOrigin("amendment", Value.AMENDMENT);

    /** The value {@code "plan_change"}. */
    public static final CreditNoteOrigin PLAN_CHANGE =
            new CreditNoteOrigin("plan_change", Value.PLAN_CHANGE);

    /** The value {@code "cancellation"}. */
    public static final CreditNoteOrigin CANCELLATION =
            new CreditNoteOrigin("cancellation", Value.CANCELLATION);

    /** The value {@code "late_pack"}. */
    public static final CreditNoteOrigin LATE_PACK =
            new CreditNoteOrigin("late_pack", Value.LATE_PACK);

    /** The value {@code "unapplied_change"}. */
    public static final CreditNoteOrigin UNAPPLIED_CHANGE =
            new CreditNoteOrigin("unapplied_change", Value.UNAPPLIED_CHANGE);

    /** The value {@code "void"}. */
    public static final CreditNoteOrigin VOID = new CreditNoteOrigin("void", Value.VOID);

    /** The value {@code "correction"}. */
    public static final CreditNoteOrigin CORRECTION =
            new CreditNoteOrigin("correction", Value.CORRECTION);

    private static final Map<String, CreditNoteOrigin> constants =
            Map.ofEntries(
                    Map.entry("manual", MANUAL),
                    Map.entry("amendment", AMENDMENT),
                    Map.entry("plan_change", PLAN_CHANGE),
                    Map.entry("cancellation", CANCELLATION),
                    Map.entry("late_pack", LATE_PACK),
                    Map.entry("unapplied_change", UNAPPLIED_CHANGE),
                    Map.entry("void", VOID),
                    Map.entry("correction", CORRECTION));

    private final String value;
    private final Value variant;

    private CreditNoteOrigin(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CreditNoteOrigin holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CreditNoteOrigin of(String value) {
        CreditNoteOrigin constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CreditNoteOrigin(value, Value._UNKNOWN);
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
                    "unknown CreditNoteOrigin: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CreditNoteOrigin && Objects.equals(value, ((CreditNoteOrigin) o).value);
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
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION,
        /** The {@code LATE_PACK} constant. */
        LATE_PACK,
        /** The {@code UNAPPLIED_CHANGE} constant. */
        UNAPPLIED_CHANGE,
        /** The {@code VOID} constant. */
        VOID,
        /** The {@code CORRECTION} constant. */
        CORRECTION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MANUAL} constant. */
        MANUAL,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION,
        /** The {@code LATE_PACK} constant. */
        LATE_PACK,
        /** The {@code UNAPPLIED_CHANGE} constant. */
        UNAPPLIED_CHANGE,
        /** The {@code VOID} constant. */
        VOID,
        /** The {@code CORRECTION} constant. */
        CORRECTION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
