// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a customer's usage does once the credit it can use runs out, in the words of a feature's
 * <code>at_limit</code>: what each subscription's plan says, or for this customer always refused at
 * zero or always invoiced past it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class UsageAtZero implements ToQueryParam {
    /** The value {@code "follow_plan"}. */
    public static final UsageAtZero FOLLOW_PLAN = new UsageAtZero("follow_plan", Value.FOLLOW_PLAN);

    /** The value {@code "deny_new"}. */
    public static final UsageAtZero DENY_NEW = new UsageAtZero("deny_new", Value.DENY_NEW);

    /** The value {@code "allow_and_bill"}. */
    public static final UsageAtZero ALLOW_AND_BILL =
            new UsageAtZero("allow_and_bill", Value.ALLOW_AND_BILL);

    private static final Map<String, UsageAtZero> constants =
            Map.ofEntries(
                    Map.entry("follow_plan", FOLLOW_PLAN),
                    Map.entry("deny_new", DENY_NEW),
                    Map.entry("allow_and_bill", ALLOW_AND_BILL));

    private final String value;
    private final Value variant;

    private UsageAtZero(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown UsageAtZero holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static UsageAtZero of(String value) {
        UsageAtZero constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new UsageAtZero(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown UsageAtZero: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof UsageAtZero && Objects.equals(value, ((UsageAtZero) o).value);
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
        /** The {@code FOLLOW_PLAN} constant. */
        FOLLOW_PLAN,
        /** The {@code DENY_NEW} constant. */
        DENY_NEW,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FOLLOW_PLAN} constant. */
        FOLLOW_PLAN,
        /** The {@code DENY_NEW} constant. */
        DENY_NEW,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
