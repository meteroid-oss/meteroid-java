// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The group a grant is shown in: <code>included</code> (credit a plan includes, renewed with it),
 * <code>prepaid</code> (credit bought), <code>bonus</code> (credit given) or <code>account_balance
 * </code> (the customer's money that pays any invoice: credit notes, returned invoices, the balance
 * from before grants).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class GrantKind implements ToQueryParam {
    /** The value {@code "included"}. */
    public static final GrantKind INCLUDED = new GrantKind("included", Value.INCLUDED);

    /** The value {@code "prepaid"}. */
    public static final GrantKind PREPAID = new GrantKind("prepaid", Value.PREPAID);

    /** The value {@code "bonus"}. */
    public static final GrantKind BONUS = new GrantKind("bonus", Value.BONUS);

    /** The value {@code "account_balance"}. */
    public static final GrantKind ACCOUNT_BALANCE =
            new GrantKind("account_balance", Value.ACCOUNT_BALANCE);

    private static final Map<String, GrantKind> constants =
            Map.ofEntries(
                    Map.entry("included", INCLUDED),
                    Map.entry("prepaid", PREPAID),
                    Map.entry("bonus", BONUS),
                    Map.entry("account_balance", ACCOUNT_BALANCE));

    private final String value;
    private final Value variant;

    private GrantKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown GrantKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static GrantKind of(String value) {
        GrantKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new GrantKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown GrantKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof GrantKind && Objects.equals(value, ((GrantKind) o).value);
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
        /** The {@code INCLUDED} constant. */
        INCLUDED,
        /** The {@code PREPAID} constant. */
        PREPAID,
        /** The {@code BONUS} constant. */
        BONUS,
        /** The {@code ACCOUNT_BALANCE} constant. */
        ACCOUNT_BALANCE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code INCLUDED} constant. */
        INCLUDED,
        /** The {@code PREPAID} constant. */
        PREPAID,
        /** The {@code BONUS} constant. */
        BONUS,
        /** The {@code ACCOUNT_BALANCE} constant. */
        ACCOUNT_BALANCE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
