// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a delivery is in its retry cycle.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DeliveryStatus implements ToQueryParam {
    /** The value {@code "pending"}. */
    public static final DeliveryStatus PENDING = new DeliveryStatus("pending", Value.PENDING);

    /** The value {@code "in_flight"}. */
    public static final DeliveryStatus IN_FLIGHT = new DeliveryStatus("in_flight", Value.IN_FLIGHT);

    /** The value {@code "succeeded"}. */
    public static final DeliveryStatus SUCCEEDED = new DeliveryStatus("succeeded", Value.SUCCEEDED);

    /** The value {@code "failed"}. */
    public static final DeliveryStatus FAILED = new DeliveryStatus("failed", Value.FAILED);

    /** The value {@code "cancelled"}. */
    public static final DeliveryStatus CANCELLED = new DeliveryStatus("cancelled", Value.CANCELLED);

    private static final Map<String, DeliveryStatus> constants =
            Map.ofEntries(
                    Map.entry("pending", PENDING),
                    Map.entry("in_flight", IN_FLIGHT),
                    Map.entry("succeeded", SUCCEEDED),
                    Map.entry("failed", FAILED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private DeliveryStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DeliveryStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DeliveryStatus of(String value) {
        DeliveryStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DeliveryStatus(value, Value._UNKNOWN);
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
                    "unknown DeliveryStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DeliveryStatus && Objects.equals(value, ((DeliveryStatus) o).value);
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
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code IN_FLIGHT} constant. */
        IN_FLIGHT,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code IN_FLIGHT} constant. */
        IN_FLIGHT,
        /** The {@code SUCCEEDED} constant. */
        SUCCEEDED,
        /** The {@code FAILED} constant. */
        FAILED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
