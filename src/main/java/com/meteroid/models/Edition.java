// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The software serving the API.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Edition implements ToQueryParam {
    /** The value {@code "oss"}. */
    public static final Edition OSS = new Edition("oss", Value.OSS);

    /** The value {@code "enterprise"}. */
    public static final Edition ENTERPRISE = new Edition("enterprise", Value.ENTERPRISE);

    /** The value {@code "cloud"}. */
    public static final Edition CLOUD = new Edition("cloud", Value.CLOUD);

    private static final Map<String, Edition> constants =
            Map.ofEntries(
                    Map.entry("oss", OSS),
                    Map.entry("enterprise", ENTERPRISE),
                    Map.entry("cloud", CLOUD));

    private final String value;
    private final Value variant;

    private Edition(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Edition holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Edition of(String value) {
        Edition constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Edition(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Edition: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Edition && Objects.equals(value, ((Edition) o).value);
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
        /** The {@code OSS} constant. */
        OSS,
        /** The {@code ENTERPRISE} constant. */
        ENTERPRISE,
        /** The {@code CLOUD} constant. */
        CLOUD
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code OSS} constant. */
        OSS,
        /** The {@code ENTERPRISE} constant. */
        ENTERPRISE,
        /** The {@code CLOUD} constant. */
        CLOUD,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
