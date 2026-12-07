// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a document a change issues is: <code>invoice</code> the prorated charges, issued when the
 * change applies; <code>credit_note</code> the unused time given back, issued when it applies, its
 * amounts negative; <code>next_invoice</code> the next renewal, under the change.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DocumentType implements ToQueryParam {
    /** The value {@code "invoice"}. */
    public static final DocumentType INVOICE = new DocumentType("invoice", Value.INVOICE);

    /** The value {@code "credit_note"}. */
    public static final DocumentType CREDIT_NOTE =
            new DocumentType("credit_note", Value.CREDIT_NOTE);

    /** The value {@code "next_invoice"}. */
    public static final DocumentType NEXT_INVOICE =
            new DocumentType("next_invoice", Value.NEXT_INVOICE);

    private static final Map<String, DocumentType> constants =
            Map.ofEntries(
                    Map.entry("invoice", INVOICE),
                    Map.entry("credit_note", CREDIT_NOTE),
                    Map.entry("next_invoice", NEXT_INVOICE));

    private final String value;
    private final Value variant;

    private DocumentType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DocumentType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DocumentType of(String value) {
        DocumentType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DocumentType(value, Value._UNKNOWN);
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
                    "unknown DocumentType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DocumentType && Objects.equals(value, ((DocumentType) o).value);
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
        NEXT_INVOICE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INVOICE} constant. */
        INVOICE,
        /** The {@code CREDIT_NOTE} constant. */
        CREDIT_NOTE,
        /** The {@code NEXT_INVOICE} constant. */
        NEXT_INVOICE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
