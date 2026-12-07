// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why an invoice was issued: <code>recurring</code>, a period of a subscription; <code>one_off
 * </code>, by hand or for a purchase; <code>adjustment</code>, what a subscription change billed at
 * once (prorated seats, a plan or level change…); <code>usage_threshold</code>, usage billed early,
 * past its threshold; <code>final</code>, what a subscription ended at once consumed after its
 * period's own invoice.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvoiceType implements ToQueryParam {
    /** The value {@code "recurring"}. */
    public static final InvoiceType RECURRING = new InvoiceType("recurring", Value.RECURRING);

    /** The value {@code "one_off"}. */
    public static final InvoiceType ONE_OFF = new InvoiceType("one_off", Value.ONE_OFF);

    /** The value {@code "adjustment"}. */
    public static final InvoiceType ADJUSTMENT = new InvoiceType("adjustment", Value.ADJUSTMENT);

    /** The value {@code "usage_threshold"}. */
    public static final InvoiceType USAGE_THRESHOLD =
            new InvoiceType("usage_threshold", Value.USAGE_THRESHOLD);

    /** The value {@code "final"}. */
    public static final InvoiceType FINAL = new InvoiceType("final", Value.FINAL);

    private static final Map<String, InvoiceType> constants =
            Map.ofEntries(
                    Map.entry("recurring", RECURRING),
                    Map.entry("one_off", ONE_OFF),
                    Map.entry("adjustment", ADJUSTMENT),
                    Map.entry("usage_threshold", USAGE_THRESHOLD),
                    Map.entry("final", FINAL));

    private final String value;
    private final Value variant;

    private InvoiceType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvoiceType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvoiceType of(String value) {
        InvoiceType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new InvoiceType(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown InvoiceType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvoiceType && Objects.equals(value, ((InvoiceType) o).value);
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
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code ONE_OFF} constant. */
        ONE_OFF,
        /** The {@code ADJUSTMENT} constant. */
        ADJUSTMENT,
        /** The {@code USAGE_THRESHOLD} constant. */
        USAGE_THRESHOLD,
        /** The {@code FINAL} constant. */
        FINAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code ONE_OFF} constant. */
        ONE_OFF,
        /** The {@code ADJUSTMENT} constant. */
        ADJUSTMENT,
        /** The {@code USAGE_THRESHOLD} constant. */
        USAGE_THRESHOLD,
        /** The {@code FINAL} constant. */
        FINAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
