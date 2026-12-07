// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * A value feature's type: a <code>number</code>, a <code>text</code>, one of a <code>select</code>
 * 's options, or <code>json</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FeatureValueType implements ToQueryParam {
    /** The value {@code "number"}. */
    public static final FeatureValueType NUMBER = new FeatureValueType("number", Value.NUMBER);

    /** The value {@code "text"}. */
    public static final FeatureValueType TEXT = new FeatureValueType("text", Value.TEXT);

    /** The value {@code "select"}. */
    public static final FeatureValueType SELECT = new FeatureValueType("select", Value.SELECT);

    /** The value {@code "json"}. */
    public static final FeatureValueType JSON = new FeatureValueType("json", Value.JSON);

    private static final Map<String, FeatureValueType> constants =
            Map.ofEntries(
                    Map.entry("number", NUMBER),
                    Map.entry("text", TEXT),
                    Map.entry("select", SELECT),
                    Map.entry("json", JSON));

    private final String value;
    private final Value variant;

    private FeatureValueType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FeatureValueType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FeatureValueType of(String value) {
        FeatureValueType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FeatureValueType(value, Value._UNKNOWN);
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
                    "unknown FeatureValueType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FeatureValueType && Objects.equals(value, ((FeatureValueType) o).value);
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
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code JSON} constant. */
        JSON
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code SELECT} constant. */
        SELECT,
        /** The {@code JSON} constant. */
        JSON,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
