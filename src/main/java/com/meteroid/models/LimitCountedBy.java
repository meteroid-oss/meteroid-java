// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What counts a limit's usage.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LimitCountedBy implements ToQueryParam {
    /** The value {@code "events"}. */
    public static final LimitCountedBy EVENTS = new LimitCountedBy("events", Value.EVENTS);

    /** The value {@code "app"}. */
    public static final LimitCountedBy APP = new LimitCountedBy("app", Value.APP);

    /** The value {@code "credits"}. */
    public static final LimitCountedBy CREDITS = new LimitCountedBy("credits", Value.CREDITS);

    private static final Map<String, LimitCountedBy> constants =
            Map.ofEntries(
                    Map.entry("events", EVENTS),
                    Map.entry("app", APP),
                    Map.entry("credits", CREDITS));

    private final String value;
    private final Value variant;

    private LimitCountedBy(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LimitCountedBy holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LimitCountedBy of(String value) {
        LimitCountedBy constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LimitCountedBy(value, Value._UNKNOWN);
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
                    "unknown LimitCountedBy: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LimitCountedBy && Objects.equals(value, ((LimitCountedBy) o).value);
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
        /** The {@code EVENTS} constant. */
        EVENTS,
        /** The {@code APP} constant. */
        APP,
        /** The {@code CREDITS} constant. */
        CREDITS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code EVENTS} constant. */
        EVENTS,
        /** The {@code APP} constant. */
        APP,
        /** The {@code CREDITS} constant. */
        CREDITS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
