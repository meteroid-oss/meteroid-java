// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * A part of a preview that could not be priced, left out of it: <code>invoice</code> the invoice
 * the change issues; <code>credit_note</code> the credit note it issues; <code>next_invoice</code>
 * the renewal under it; <code>subscription_after</code> the subscription it leaves, which then
 * reads the new charges on the subscription as it stands, its MRR possibly left out.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PreviewPart implements ToQueryParam {
    /** The value {@code "invoice"}. */
    public static final PreviewPart INVOICE = new PreviewPart("invoice", Value.INVOICE);

    /** The value {@code "credit_note"}. */
    public static final PreviewPart CREDIT_NOTE = new PreviewPart("credit_note", Value.CREDIT_NOTE);

    /** The value {@code "next_invoice"}. */
    public static final PreviewPart NEXT_INVOICE =
            new PreviewPart("next_invoice", Value.NEXT_INVOICE);

    /** The value {@code "subscription_after"}. */
    public static final PreviewPart SUBSCRIPTION_AFTER =
            new PreviewPart("subscription_after", Value.SUBSCRIPTION_AFTER);

    private static final Map<String, PreviewPart> constants =
            Map.ofEntries(
                    Map.entry("invoice", INVOICE),
                    Map.entry("credit_note", CREDIT_NOTE),
                    Map.entry("next_invoice", NEXT_INVOICE),
                    Map.entry("subscription_after", SUBSCRIPTION_AFTER));

    private final String value;
    private final Value variant;

    private PreviewPart(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PreviewPart holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PreviewPart of(String value) {
        PreviewPart constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PreviewPart(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown PreviewPart: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PreviewPart && Objects.equals(value, ((PreviewPart) o).value);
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
        /** The {@code INVOICE} constant. */
        INVOICE,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code NEXT_INVOICE} constant. */
        NEXT_INVOICE,
        /** The {@code SUBSCRIPTION_AFTER} constant. */
        SUBSCRIPTION_AFTER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INVOICE} constant. */
        INVOICE,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code NEXT_INVOICE} constant. */
        NEXT_INVOICE,
        /** The {@code SUBSCRIPTION_AFTER} constant. */
        SUBSCRIPTION_AFTER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
