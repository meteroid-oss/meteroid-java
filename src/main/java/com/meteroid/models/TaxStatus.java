// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How the customer's invoices are taxed: normally, not at all (with an <code>exemption_reason
 * </code>), or with the tax due by the customer (reverse charge). <code>taxable</code>: taxed at
 * the rates that apply (the default); <code>exempt</code>: no tax, the <code>exemption_reason
 * </code> printed; <code>reverse_charge</code>: no tax charged, the customer accounts for it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TaxStatus implements ToQueryParam {
    /** The value {@code "taxable"}. */
    public static final TaxStatus TAXABLE = new TaxStatus("taxable", Value.TAXABLE);

    /** The value {@code "exempt"}. */
    public static final TaxStatus EXEMPT = new TaxStatus("exempt", Value.EXEMPT);

    /** The value {@code "reverse_charge"}. */
    public static final TaxStatus REVERSE_CHARGE =
            new TaxStatus("reverse_charge", Value.REVERSE_CHARGE);

    private static final Map<String, TaxStatus> constants =
            Map.ofEntries(
                    Map.entry("taxable", TAXABLE),
                    Map.entry("exempt", EXEMPT),
                    Map.entry("reverse_charge", REVERSE_CHARGE));

    private final String value;
    private final Value variant;

    private TaxStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TaxStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TaxStatus of(String value) {
        TaxStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TaxStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown TaxStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TaxStatus && Objects.equals(value, ((TaxStatus) o).value);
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
        /** The {@code TAXABLE} constant. */
        TAXABLE,
        /** The {@code EXEMPT} constant. */
        EXEMPT,
        /** The {@code REVERSE_CHARGE} constant. */
        REVERSE_CHARGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TAXABLE} constant. */
        TAXABLE,
        /** The {@code EXEMPT} constant. */
        EXEMPT,
        /** The {@code REVERSE_CHARGE} constant. */
        REVERSE_CHARGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
