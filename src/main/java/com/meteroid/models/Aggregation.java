// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a period's events are aggregated into its usage: <code>count</code> counts them; <code>sum
 * </code>, <code>mean</code>, <code>min</code> and <code>max</code> read the numeric <code>
 * aggregation_key</code> property; <code>latest</code> takes the value of the last event; <code>
 * count_distinct</code> counts the distinct values of <code>aggregation_key</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Aggregation implements ToQueryParam {
    /** The value {@code "count"}. */
    public static final Aggregation COUNT = new Aggregation("count", Value.COUNT);

    /** The value {@code "latest"}. */
    public static final Aggregation LATEST = new Aggregation("latest", Value.LATEST);

    /** The value {@code "max"}. */
    public static final Aggregation MAX = new Aggregation("max", Value.MAX);

    /** The value {@code "min"}. */
    public static final Aggregation MIN = new Aggregation("min", Value.MIN);

    /** The value {@code "mean"}. */
    public static final Aggregation MEAN = new Aggregation("mean", Value.MEAN);

    /** The value {@code "sum"}. */
    public static final Aggregation SUM = new Aggregation("sum", Value.SUM);

    /** The value {@code "count_distinct"}. */
    public static final Aggregation COUNT_DISTINCT =
            new Aggregation("count_distinct", Value.COUNT_DISTINCT);

    private static final Map<String, Aggregation> constants =
            Map.ofEntries(
                    Map.entry("count", COUNT),
                    Map.entry("latest", LATEST),
                    Map.entry("max", MAX),
                    Map.entry("min", MIN),
                    Map.entry("mean", MEAN),
                    Map.entry("sum", SUM),
                    Map.entry("count_distinct", COUNT_DISTINCT));

    private final String value;
    private final Value variant;

    private Aggregation(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Aggregation holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Aggregation of(String value) {
        Aggregation constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Aggregation(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Aggregation: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Aggregation && Objects.equals(value, ((Aggregation) o).value);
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
        /** The {@code COUNT} constant. */
        COUNT,
        /** The {@code LATEST} constant. */
        LATEST,
        /** The {@code MAX} constant. */
        MAX,
        /** The {@code MIN} constant. */
        MIN,
        /** The {@code MEAN} constant. */
        MEAN,
        /** The {@code SUM} constant. */
        SUM,
        /** The {@code COUNT_DISTINCT} constant. */
        COUNT_DISTINCT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code COUNT} constant. */
        COUNT,
        /** The {@code LATEST} constant. */
        LATEST,
        /** The {@code MAX} constant. */
        MAX,
        /** The {@code MIN} constant. */
        MIN,
        /** The {@code MEAN} constant. */
        MEAN,
        /** The {@code SUM} constant. */
        SUM,
        /** The {@code COUNT_DISTINCT} constant. */
        COUNT_DISTINCT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
