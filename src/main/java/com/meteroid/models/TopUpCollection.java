// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a top-up is paid: <code>charge</code> a saved payment method now, or <code>send_invoice
 * </code> and grant the credit once it is paid.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TopUpCollection implements ToQueryParam {
    /** The value {@code "charge"}. */
    public static final TopUpCollection CHARGE = new TopUpCollection("charge", Value.CHARGE);

    /** The value {@code "send_invoice"}. */
    public static final TopUpCollection SEND_INVOICE =
            new TopUpCollection("send_invoice", Value.SEND_INVOICE);

    private static final Map<String, TopUpCollection> constants =
            Map.ofEntries(Map.entry("charge", CHARGE), Map.entry("send_invoice", SEND_INVOICE));

    private final String value;
    private final Value variant;

    private TopUpCollection(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TopUpCollection holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TopUpCollection of(String value) {
        TopUpCollection constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TopUpCollection(value, Value._UNKNOWN);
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
                    "unknown TopUpCollection: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TopUpCollection && Objects.equals(value, ((TopUpCollection) o).value);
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
        /** The {@code CHARGE} constant. */
        CHARGE,
        /** The {@code SEND_INVOICE} constant. */
        SEND_INVOICE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CHARGE} constant. */
        CHARGE,
        /** The {@code SEND_INVOICE} constant. */
        SEND_INVOICE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
