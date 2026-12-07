// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a timeline entry is of.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TimelineOwnerType implements ToQueryParam {
    /** The value {@code "phase"}. */
    public static final TimelineOwnerType PHASE = new TimelineOwnerType("phase", Value.PHASE);

    /** The value {@code "item"}. */
    public static final TimelineOwnerType ITEM = new TimelineOwnerType("item", Value.ITEM);

    /** The value {@code "renewal"}. */
    public static final TimelineOwnerType RENEWAL = new TimelineOwnerType("renewal", Value.RENEWAL);

    private static final Map<String, TimelineOwnerType> constants =
            Map.ofEntries(
                    Map.entry("phase", PHASE),
                    Map.entry("item", ITEM),
                    Map.entry("renewal", RENEWAL));

    private final String value;
    private final Value variant;

    private TimelineOwnerType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TimelineOwnerType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TimelineOwnerType of(String value) {
        TimelineOwnerType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TimelineOwnerType(value, Value._UNKNOWN);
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
                    "unknown TimelineOwnerType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TimelineOwnerType
                && Objects.equals(value, ((TimelineOwnerType) o).value);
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
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code ITEM} constant. */
        ITEM,
        /** The {@code RENEWAL} constant. */
        RENEWAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PHASE} constant. */
        PHASE,
        /** The {@code ITEM} constant. */
        ITEM,
        /** The {@code RENEWAL} constant. */
        RENEWAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
