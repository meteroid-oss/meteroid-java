// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What the next invoice settles besides renewing the period: <code>ends</code>, the subscription's
 * final invoice (cancelled, or reaching its end date); <code>plan_change</code>, a scheduled plan
 * change takes effect on its date; <code>amendment</code>, a scheduled amendment does.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class UpcomingInvoiceChange implements ToQueryParam {
    /** The value {@code "ends"}. */
    public static final UpcomingInvoiceChange ENDS = new UpcomingInvoiceChange("ends", Value.ENDS);

    /** The value {@code "plan_change"}. */
    public static final UpcomingInvoiceChange PLAN_CHANGE =
            new UpcomingInvoiceChange("plan_change", Value.PLAN_CHANGE);

    /** The value {@code "amendment"}. */
    public static final UpcomingInvoiceChange AMENDMENT =
            new UpcomingInvoiceChange("amendment", Value.AMENDMENT);

    private static final Map<String, UpcomingInvoiceChange> constants =
            Map.ofEntries(
                    Map.entry("ends", ENDS),
                    Map.entry("plan_change", PLAN_CHANGE),
                    Map.entry("amendment", AMENDMENT));

    private final String value;
    private final Value variant;

    private UpcomingInvoiceChange(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown UpcomingInvoiceChange holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UpcomingInvoiceChange of(String value) {
        UpcomingInvoiceChange constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new UpcomingInvoiceChange(value, Value._UNKNOWN);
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
                    "unknown UpcomingInvoiceChange: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UpcomingInvoiceChange
                && Objects.equals(value, ((UpcomingInvoiceChange) o).value);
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
        /** The {@code ENDS} constant. */
        ENDS,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENDS} constant. */
        ENDS,
        /** The {@code PLAN_CHANGE} constant. */
        PLAN_CHANGE,
        /** The {@code AMENDMENT} constant. */
        AMENDMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
