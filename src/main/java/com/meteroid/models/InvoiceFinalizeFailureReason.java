// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a draft could not be issued.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class InvoiceFinalizeFailureReason implements ToQueryParam {
    /** The value {@code "usage"}. */
    public static final InvoiceFinalizeFailureReason USAGE =
            new InvoiceFinalizeFailureReason("usage", Value.USAGE);

    /** The value {@code "tax"}. */
    public static final InvoiceFinalizeFailureReason TAX =
            new InvoiceFinalizeFailureReason("tax", Value.TAX);

    /** The value {@code "credit"}. */
    public static final InvoiceFinalizeFailureReason CREDIT =
            new InvoiceFinalizeFailureReason("credit", Value.CREDIT);

    /** The value {@code "unrated"}. */
    public static final InvoiceFinalizeFailureReason UNRATED =
            new InvoiceFinalizeFailureReason("unrated", Value.UNRATED);

    /** The value {@code "other"}. */
    public static final InvoiceFinalizeFailureReason OTHER =
            new InvoiceFinalizeFailureReason("other", Value.OTHER);

    private static final Map<String, InvoiceFinalizeFailureReason> constants =
            Map.ofEntries(
                    Map.entry("usage", USAGE),
                    Map.entry("tax", TAX),
                    Map.entry("credit", CREDIT),
                    Map.entry("unrated", UNRATED),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private InvoiceFinalizeFailureReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown InvoiceFinalizeFailureReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static InvoiceFinalizeFailureReason of(String value) {
        InvoiceFinalizeFailureReason constant =
                constants.get(Objects.requireNonNull(value, "value"));
        return constant != null
                ? constant
                : new InvoiceFinalizeFailureReason(value, Value._UNKNOWN);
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
                    "unknown InvoiceFinalizeFailureReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof InvoiceFinalizeFailureReason
                && Objects.equals(value, ((InvoiceFinalizeFailureReason) o).value);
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
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code TAX} constant. */
        TAX,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** The {@code UNRATED} constant. */
        UNRATED,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code TAX} constant. */
        TAX,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** The {@code UNRATED} constant. */
        UNRATED,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
