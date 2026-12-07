// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a property's value is: <code>text</code>, <code>number</code>, <code>boolean</code>, <code>
 * date</code> (<code>YYYY-MM-DD</code>), <code>datetime</code> (RFC 3339), <code>single_select
 * </code> (one of <code>config.options</code>), <code>multi_select</code> (some of them), <code>
 * json</code> (any JSON value), <code>url</code> or <code>email</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CustomPropertyType implements ToQueryParam {
    /** The value {@code "text"}. */
    public static final CustomPropertyType TEXT = new CustomPropertyType("text", Value.TEXT);

    /** The value {@code "number"}. */
    public static final CustomPropertyType NUMBER = new CustomPropertyType("number", Value.NUMBER);

    /** The value {@code "boolean"}. */
    public static final CustomPropertyType BOOLEAN =
            new CustomPropertyType("boolean", Value.BOOLEAN);

    /** The value {@code "date"}. */
    public static final CustomPropertyType DATE = new CustomPropertyType("date", Value.DATE);

    /** The value {@code "datetime"}. */
    public static final CustomPropertyType DATETIME =
            new CustomPropertyType("datetime", Value.DATETIME);

    /** The value {@code "single_select"}. */
    public static final CustomPropertyType SINGLE_SELECT =
            new CustomPropertyType("single_select", Value.SINGLE_SELECT);

    /** The value {@code "multi_select"}. */
    public static final CustomPropertyType MULTI_SELECT =
            new CustomPropertyType("multi_select", Value.MULTI_SELECT);

    /** The value {@code "json"}. */
    public static final CustomPropertyType JSON = new CustomPropertyType("json", Value.JSON);

    /** The value {@code "url"}. */
    public static final CustomPropertyType URL = new CustomPropertyType("url", Value.URL);

    /** The value {@code "email"}. */
    public static final CustomPropertyType EMAIL = new CustomPropertyType("email", Value.EMAIL);

    private static final Map<String, CustomPropertyType> constants =
            Map.ofEntries(
                    Map.entry("text", TEXT),
                    Map.entry("number", NUMBER),
                    Map.entry("boolean", BOOLEAN),
                    Map.entry("date", DATE),
                    Map.entry("datetime", DATETIME),
                    Map.entry("single_select", SINGLE_SELECT),
                    Map.entry("multi_select", MULTI_SELECT),
                    Map.entry("json", JSON),
                    Map.entry("url", URL),
                    Map.entry("email", EMAIL));

    private final String value;
    private final Value variant;

    private CustomPropertyType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CustomPropertyType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CustomPropertyType of(String value) {
        CustomPropertyType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CustomPropertyType(value, Value._UNKNOWN);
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
                    "unknown CustomPropertyType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CustomPropertyType
                && Objects.equals(value, ((CustomPropertyType) o).value);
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
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code DATETIME} constant. */
        DATETIME,
        /** The {@code SINGLE_SELECT} constant. */
        SINGLE_SELECT,
        /** The {@code MULTI_SELECT} constant. */
        MULTI_SELECT,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code URL} constant. */
        URL,
        /** The {@code EMAIL} constant. */
        EMAIL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code TEXT} constant. */
        TEXT,
        /** The {@code NUMBER} constant. */
        NUMBER,
        /** The {@code BOOLEAN} constant. */
        BOOLEAN,
        /** The {@code DATE} constant. */
        DATE,
        /** The {@code DATETIME} constant. */
        DATETIME,
        /** The {@code SINGLE_SELECT} constant. */
        SINGLE_SELECT,
        /** The {@code MULTI_SELECT} constant. */
        MULTI_SELECT,
        /** The {@code JSON} constant. */
        JSON,
        /** The {@code URL} constant. */
        URL,
        /** The {@code EMAIL} constant. */
        EMAIL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
