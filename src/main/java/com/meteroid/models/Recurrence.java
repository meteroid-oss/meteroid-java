// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Whether a charge bills each period (<code>recurring</code>) or once, on the first invoice (<code>
 * one_time</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Recurrence implements ToQueryParam {
    /** The value {@code "recurring"}. */
    public static final Recurrence RECURRING = new Recurrence("recurring", Value.RECURRING);

    /** The value {@code "one_time"}. */
    public static final Recurrence ONE_TIME = new Recurrence("one_time", Value.ONE_TIME);

    private static final Map<String, Recurrence> constants =
            Map.ofEntries(Map.entry("recurring", RECURRING), Map.entry("one_time", ONE_TIME));

    private final String value;
    private final Value variant;

    private Recurrence(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Recurrence holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Recurrence of(String value) {
        Recurrence constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Recurrence(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Recurrence: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Recurrence && Objects.equals(value, ((Recurrence) o).value);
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
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
