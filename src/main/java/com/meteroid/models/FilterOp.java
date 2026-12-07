// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a filter compares an event's property with its <code>values</code>: <code>equal</code> and
 * <code>in</code> keep an event whose property is one of them, <code>not_equal</code> and <code>
 * not_in</code> one whose property is none of them.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FilterOp implements ToQueryParam {
    /** The value {@code "equal"}. */
    public static final FilterOp EQUAL = new FilterOp("equal", Value.EQUAL);

    /** The value {@code "not_equal"}. */
    public static final FilterOp NOT_EQUAL = new FilterOp("not_equal", Value.NOT_EQUAL);

    /** The value {@code "in"}. */
    public static final FilterOp IN = new FilterOp("in", Value.IN);

    /** The value {@code "not_in"}. */
    public static final FilterOp NOT_IN = new FilterOp("not_in", Value.NOT_IN);

    private static final Map<String, FilterOp> constants =
            Map.ofEntries(
                    Map.entry("equal", EQUAL),
                    Map.entry("not_equal", NOT_EQUAL),
                    Map.entry("in", IN),
                    Map.entry("not_in", NOT_IN));

    private final String value;
    private final Value variant;

    private FilterOp(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FilterOp holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FilterOp of(String value) {
        FilterOp constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FilterOp(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown FilterOp: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FilterOp && Objects.equals(value, ((FilterOp) o).value);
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
        /** The {@code EQUAL} constant. */
        EQUAL,
        /** The {@code NOT_EQUAL} constant. */
        NOT_EQUAL,
        /** The {@code IN} constant. */
        IN,
        /** The {@code NOT_IN} constant. */
        NOT_IN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EQUAL} constant. */
        EQUAL,
        /** The {@code NOT_EQUAL} constant. */
        NOT_EQUAL,
        /** The {@code IN} constant. */
        IN,
        /** The {@code NOT_IN} constant. */
        NOT_IN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
