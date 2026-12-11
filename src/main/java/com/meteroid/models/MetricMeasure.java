// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a metric's usage is: a quantity, or an amount of money in the subscription's currency. The
 * portal and pricing pages show money as amounts; a percentage or a price from events bills the sum
 * as an amount either way.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class MetricMeasure implements ToQueryParam {
    /** The value {@code "quantity"}. */
    public static final MetricMeasure QUANTITY = new MetricMeasure("quantity", Value.QUANTITY);

    /** The value {@code "money"}. */
    public static final MetricMeasure MONEY = new MetricMeasure("money", Value.MONEY);

    private static final Map<String, MetricMeasure> constants =
            Map.ofEntries(Map.entry("quantity", QUANTITY), Map.entry("money", MONEY));

    private final String value;
    private final Value variant;

    private MetricMeasure(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown MetricMeasure holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static MetricMeasure of(String value) {
        MetricMeasure constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new MetricMeasure(value, Value._UNKNOWN);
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
                    "unknown MetricMeasure: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof MetricMeasure && Objects.equals(value, ((MetricMeasure) o).value);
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
        /** The {@code QUANTITY} constant. */
        QUANTITY,
        /** The {@code MONEY} constant. */
        MONEY
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code QUANTITY} constant. */
        QUANTITY,
        /** The {@code MONEY} constant. */
        MONEY,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
