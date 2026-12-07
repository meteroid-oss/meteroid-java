// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a payment method is.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PaymentMethodType implements ToQueryParam {
    /** The value {@code "card"}. */
    public static final PaymentMethodType CARD = new PaymentMethodType("card", Value.CARD);

    /** The value {@code "transfer"}. */
    public static final PaymentMethodType TRANSFER =
            new PaymentMethodType("transfer", Value.TRANSFER);

    /** The value {@code "direct_debit_sepa"}. */
    public static final PaymentMethodType DIRECT_DEBIT_SEPA =
            new PaymentMethodType("direct_debit_sepa", Value.DIRECT_DEBIT_SEPA);

    /** The value {@code "direct_debit_ach"}. */
    public static final PaymentMethodType DIRECT_DEBIT_ACH =
            new PaymentMethodType("direct_debit_ach", Value.DIRECT_DEBIT_ACH);

    /** The value {@code "direct_debit_bacs"}. */
    public static final PaymentMethodType DIRECT_DEBIT_BACS =
            new PaymentMethodType("direct_debit_bacs", Value.DIRECT_DEBIT_BACS);

    /** The value {@code "other"}. */
    public static final PaymentMethodType OTHER = new PaymentMethodType("other", Value.OTHER);

    private static final Map<String, PaymentMethodType> constants =
            Map.ofEntries(
                    Map.entry("card", CARD),
                    Map.entry("transfer", TRANSFER),
                    Map.entry("direct_debit_sepa", DIRECT_DEBIT_SEPA),
                    Map.entry("direct_debit_ach", DIRECT_DEBIT_ACH),
                    Map.entry("direct_debit_bacs", DIRECT_DEBIT_BACS),
                    Map.entry("other", OTHER));

    private final String value;
    private final Value variant;

    private PaymentMethodType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PaymentMethodType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PaymentMethodType of(String value) {
        PaymentMethodType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PaymentMethodType(value, Value._UNKNOWN);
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
                    "unknown PaymentMethodType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PaymentMethodType
                && Objects.equals(value, ((PaymentMethodType) o).value);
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
        /** The {@code CARD} constant. */
        CARD,
        /** The {@code TRANSFER} constant. */
        TRANSFER,
        /** The {@code DIRECT_DEBIT_SEPA} constant. */
        DIRECT_DEBIT_SEPA,
        /** The {@code DIRECT_DEBIT_ACH} constant. */
        DIRECT_DEBIT_ACH,
        /** The {@code DIRECT_DEBIT_BACS} constant. */
        DIRECT_DEBIT_BACS,
        /** The {@code OTHER} constant. */
        OTHER
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CARD} constant. */
        CARD,
        /** The {@code TRANSFER} constant. */
        TRANSFER,
        /** The {@code DIRECT_DEBIT_SEPA} constant. */
        DIRECT_DEBIT_SEPA,
        /** The {@code DIRECT_DEBIT_ACH} constant. */
        DIRECT_DEBIT_ACH,
        /** The {@code DIRECT_DEBIT_BACS} constant. */
        DIRECT_DEBIT_BACS,
        /** The {@code OTHER} constant. */
        OTHER,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
