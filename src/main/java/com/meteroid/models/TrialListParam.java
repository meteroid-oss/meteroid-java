// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The trials a list narrows to.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TrialListParam implements ToQueryParam {
    /** The value {@code "ending"}. */
    public static final TrialListParam ENDING = new TrialListParam("ending", Value.ENDING);

    /** The value {@code "awaiting_decision"}. */
    public static final TrialListParam AWAITING_DECISION =
            new TrialListParam("awaiting_decision", Value.AWAITING_DECISION);

    /** The value {@code "awaiting_payment"}. */
    public static final TrialListParam AWAITING_PAYMENT =
            new TrialListParam("awaiting_payment", Value.AWAITING_PAYMENT);

    private static final Map<String, TrialListParam> constants =
            Map.ofEntries(
                    Map.entry("ending", ENDING),
                    Map.entry("awaiting_decision", AWAITING_DECISION),
                    Map.entry("awaiting_payment", AWAITING_PAYMENT));

    private final String value;
    private final Value variant;

    private TrialListParam(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TrialListParam holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TrialListParam of(String value) {
        TrialListParam constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TrialListParam(value, Value._UNKNOWN);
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
                    "unknown TrialListParam: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TrialListParam && Objects.equals(value, ((TrialListParam) o).value);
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
        /** The {@code ENDING} constant. */
        ENDING,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ENDING} constant. */
        ENDING,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
