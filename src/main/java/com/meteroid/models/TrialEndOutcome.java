// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a trial ended.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TrialEndOutcome implements ToQueryParam {
    /** The value {@code "CONVERTED"}. */
    public static final TrialEndOutcome CONVERTED =
            new TrialEndOutcome("CONVERTED", Value.CONVERTED);

    /** The value {@code "CANCELLED"}. */
    public static final TrialEndOutcome CANCELLED =
            new TrialEndOutcome("CANCELLED", Value.CANCELLED);

    /** The value {@code "SWITCHED"}. */
    public static final TrialEndOutcome SWITCHED = new TrialEndOutcome("SWITCHED", Value.SWITCHED);

    /** The value {@code "AWAITING_PAYMENT"}. */
    public static final TrialEndOutcome AWAITING_PAYMENT =
            new TrialEndOutcome("AWAITING_PAYMENT", Value.AWAITING_PAYMENT);

    /** The value {@code "AWAITING_DECISION"}. */
    public static final TrialEndOutcome AWAITING_DECISION =
            new TrialEndOutcome("AWAITING_DECISION", Value.AWAITING_DECISION);

    private static final Map<String, TrialEndOutcome> constants =
            Map.ofEntries(
                    Map.entry("CONVERTED", CONVERTED),
                    Map.entry("CANCELLED", CANCELLED),
                    Map.entry("SWITCHED", SWITCHED),
                    Map.entry("AWAITING_PAYMENT", AWAITING_PAYMENT),
                    Map.entry("AWAITING_DECISION", AWAITING_DECISION));

    private final String value;
    private final Value variant;

    private TrialEndOutcome(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TrialEndOutcome holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TrialEndOutcome of(String value) {
        TrialEndOutcome constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TrialEndOutcome(value, Value._UNKNOWN);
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
                    "unknown TrialEndOutcome: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TrialEndOutcome && Objects.equals(value, ((TrialEndOutcome) o).value);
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
        /** The {@code CONVERTED} constant. */
        CONVERTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code SWITCHED} constant. */
        SWITCHED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONVERTED} constant. */
        CONVERTED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** The {@code SWITCHED} constant. */
        SWITCHED,
        /** The {@code AWAITING_PAYMENT} constant. */
        AWAITING_PAYMENT,
        /** The {@code AWAITING_DECISION} constant. */
        AWAITING_DECISION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
