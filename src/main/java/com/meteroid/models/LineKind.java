// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a line bills: <code>charge</code>, what a charge billed; <code>minimum_shortfall</code>,
 * what brings the period up to the subscription's minimum; <code>credit</code>, credit sold, which
 * paying the document funds.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LineKind implements ToQueryParam {
    /** The value {@code "charge"}. */
    public static final LineKind CHARGE = new LineKind("charge", Value.CHARGE);

    /** The value {@code "minimum_shortfall"}. */
    public static final LineKind MINIMUM_SHORTFALL =
            new LineKind("minimum_shortfall", Value.MINIMUM_SHORTFALL);

    /** The value {@code "credit"}. */
    public static final LineKind CREDIT = new LineKind("credit", Value.CREDIT);

    private static final Map<String, LineKind> constants =
            Map.ofEntries(
                    Map.entry("charge", CHARGE),
                    Map.entry("minimum_shortfall", MINIMUM_SHORTFALL),
                    Map.entry("credit", CREDIT));

    private final String value;
    private final Value variant;

    private LineKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LineKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LineKind of(String value) {
        LineKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LineKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown LineKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LineKind && Objects.equals(value, ((LineKind) o).value);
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
        /** The {@code CHARGE} constant. */
        CHARGE,
        /** The {@code MINIMUM_SHORTFALL} constant. */
        MINIMUM_SHORTFALL,
        /** The {@code CREDIT} constant. */
        CREDIT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CHARGE} constant. */
        CHARGE,
        /** The {@code MINIMUM_SHORTFALL} constant. */
        MINIMUM_SHORTFALL,
        /** The {@code CREDIT} constant. */
        CREDIT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
