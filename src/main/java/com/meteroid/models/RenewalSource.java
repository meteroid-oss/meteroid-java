// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What dates a renewal: the contract term, an annual or semiannual period, an end date, or a
 * scheduled cancellation.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RenewalSource implements ToQueryParam {
    /** The value {@code "term"}. */
    public static final RenewalSource TERM = new RenewalSource("term", Value.TERM);

    /** The value {@code "period"}. */
    public static final RenewalSource PERIOD = new RenewalSource("period", Value.PERIOD);

    /** The value {@code "end_date"}. */
    public static final RenewalSource END_DATE = new RenewalSource("end_date", Value.END_DATE);

    /** The value {@code "cancellation"}. */
    public static final RenewalSource CANCELLATION =
            new RenewalSource("cancellation", Value.CANCELLATION);

    private static final Map<String, RenewalSource> constants =
            Map.ofEntries(
                    Map.entry("term", TERM),
                    Map.entry("period", PERIOD),
                    Map.entry("end_date", END_DATE),
                    Map.entry("cancellation", CANCELLATION));

    private final String value;
    private final Value variant;

    private RenewalSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RenewalSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RenewalSource of(String value) {
        RenewalSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RenewalSource(value, Value._UNKNOWN);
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
                    "unknown RenewalSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RenewalSource && Objects.equals(value, ((RenewalSource) o).value);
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
        /** The {@code TERM} constant. */
        TERM,
        /** The {@code PERIOD} constant. */
        PERIOD,
        /** The {@code END_DATE} constant. */
        END_DATE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TERM} constant. */
        TERM,
        /** The {@code PERIOD} constant. */
        PERIOD,
        /** The {@code END_DATE} constant. */
        END_DATE,
        /** The {@code CANCELLATION} constant. */
        CANCELLATION,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
