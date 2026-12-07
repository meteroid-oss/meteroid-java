// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a tax applies at no rate: <code>reverse_charge</code>, the tax is due by the customer; <code>
 * tax_exempt</code>, the customer is exempt; <code>not_registered</code>, no tax applied and no
 * reason is known (no country, tax resolved outside Meteroid…); <code>export</code>, sold outside
 * the seller's territory; <code>no_vat_territory</code>, taxable where VAT does not apply in the
 * seller's own territory.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TaxExemption implements ToQueryParam {
    /** The value {@code "reverse_charge"}. */
    public static final TaxExemption REVERSE_CHARGE =
            new TaxExemption("reverse_charge", Value.REVERSE_CHARGE);

    /** The value {@code "tax_exempt"}. */
    public static final TaxExemption TAX_EXEMPT = new TaxExemption("tax_exempt", Value.TAX_EXEMPT);

    /** The value {@code "not_registered"}. */
    public static final TaxExemption NOT_REGISTERED =
            new TaxExemption("not_registered", Value.NOT_REGISTERED);

    /** The value {@code "export"}. */
    public static final TaxExemption EXPORT = new TaxExemption("export", Value.EXPORT);

    /** The value {@code "no_vat_territory"}. */
    public static final TaxExemption NO_VAT_TERRITORY =
            new TaxExemption("no_vat_territory", Value.NO_VAT_TERRITORY);

    private static final Map<String, TaxExemption> constants =
            Map.ofEntries(
                    Map.entry("reverse_charge", REVERSE_CHARGE),
                    Map.entry("tax_exempt", TAX_EXEMPT),
                    Map.entry("not_registered", NOT_REGISTERED),
                    Map.entry("export", EXPORT),
                    Map.entry("no_vat_territory", NO_VAT_TERRITORY));

    private final String value;
    private final Value variant;

    private TaxExemption(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TaxExemption holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TaxExemption of(String value) {
        TaxExemption constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TaxExemption(value, Value._UNKNOWN);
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
                    "unknown TaxExemption: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TaxExemption && Objects.equals(value, ((TaxExemption) o).value);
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
        /** The {@code REVERSE_CHARGE} constant. */
        REVERSE_CHARGE,
        /** The {@code TAX_EXEMPT} constant. */
        TAX_EXEMPT,
        /** The {@code NOT_REGISTERED} constant. */
        NOT_REGISTERED,
        /** The {@code EXPORT} constant. */
        EXPORT,
        /** The {@code NO_VAT_TERRITORY} constant. */
        NO_VAT_TERRITORY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REVERSE_CHARGE} constant. */
        REVERSE_CHARGE,
        /** The {@code TAX_EXEMPT} constant. */
        TAX_EXEMPT,
        /** The {@code NOT_REGISTERED} constant. */
        NOT_REGISTERED,
        /** The {@code EXPORT} constant. */
        EXPORT,
        /** The {@code NO_VAT_TERRITORY} constant. */
        NO_VAT_TERRITORY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
