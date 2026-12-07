// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a value applies: for the customer as a whole (across all its resources), or for each
 * resource of <code>resource_type</code> (per site).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LevelKind implements ToQueryParam {
    /** The value {@code "customer"}. */
    public static final LevelKind CUSTOMER = new LevelKind("customer", Value.CUSTOMER);

    /** The value {@code "resource_type"}. */
    public static final LevelKind RESOURCE_TYPE =
            new LevelKind("resource_type", Value.RESOURCE_TYPE);

    private static final Map<String, LevelKind> constants =
            Map.ofEntries(
                    Map.entry("customer", CUSTOMER), Map.entry("resource_type", RESOURCE_TYPE));

    private final String value;
    private final Value variant;

    private LevelKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LevelKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LevelKind of(String value) {
        LevelKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LevelKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown LevelKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LevelKind && Objects.equals(value, ((LevelKind) o).value);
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
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code RESOURCE_TYPE} constant. */
        RESOURCE_TYPE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code RESOURCE_TYPE} constant. */
        RESOURCE_TYPE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
