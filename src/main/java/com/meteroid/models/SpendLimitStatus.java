// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the spend stands against the limit.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SpendLimitStatus implements ToQueryParam {
    /** The value {@code "measuring"}. */
    public static final SpendLimitStatus MEASURING =
            new SpendLimitStatus("measuring", Value.MEASURING);

    /** The value {@code "ok"}. */
    public static final SpendLimitStatus OK = new SpendLimitStatus("ok", Value.OK);

    /** The value {@code "warning"}. */
    public static final SpendLimitStatus WARNING = new SpendLimitStatus("warning", Value.WARNING);

    /** The value {@code "reached"}. */
    public static final SpendLimitStatus REACHED = new SpendLimitStatus("reached", Value.REACHED);

    /** The value {@code "inactive"}. */
    public static final SpendLimitStatus INACTIVE =
            new SpendLimitStatus("inactive", Value.INACTIVE);

    private static final Map<String, SpendLimitStatus> constants =
            Map.ofEntries(
                    Map.entry("measuring", MEASURING),
                    Map.entry("ok", OK),
                    Map.entry("warning", WARNING),
                    Map.entry("reached", REACHED),
                    Map.entry("inactive", INACTIVE));

    private final String value;
    private final Value variant;

    private SpendLimitStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SpendLimitStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SpendLimitStatus of(String value) {
        SpendLimitStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SpendLimitStatus(value, Value._UNKNOWN);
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
                    "unknown SpendLimitStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SpendLimitStatus && Objects.equals(value, ((SpendLimitStatus) o).value);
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
        /** The {@code MEASURING} constant. */
        MEASURING,
        /** The {@code OK} constant. */
        OK,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code REACHED} constant. */
        REACHED,
        /** The {@code INACTIVE} constant. */
        INACTIVE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code MEASURING} constant. */
        MEASURING,
        /** The {@code OK} constant. */
        OK,
        /** The {@code WARNING} constant. */
        WARNING,
        /** The {@code REACHED} constant. */
        REACHED,
        /** The {@code INACTIVE} constant. */
        INACTIVE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
