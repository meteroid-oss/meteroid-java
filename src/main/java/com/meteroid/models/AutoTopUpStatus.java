// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Whether automatic top-up charges: <code>active</code> charges at the threshold; <code>disabled
 * </code> is turned off, its terms kept; <code>suspended</code> stopped after failed or reversed
 * payments, a price increase or a change of the customer's currency, or until the customer confirms
 * terms an operator changed.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class AutoTopUpStatus implements ToQueryParam {
    /** The value {@code "active"}. */
    public static final AutoTopUpStatus ACTIVE = new AutoTopUpStatus("active", Value.ACTIVE);

    /** The value {@code "disabled"}. */
    public static final AutoTopUpStatus DISABLED = new AutoTopUpStatus("disabled", Value.DISABLED);

    /** The value {@code "suspended"}. */
    public static final AutoTopUpStatus SUSPENDED =
            new AutoTopUpStatus("suspended", Value.SUSPENDED);

    private static final Map<String, AutoTopUpStatus> constants =
            Map.ofEntries(
                    Map.entry("active", ACTIVE),
                    Map.entry("disabled", DISABLED),
                    Map.entry("suspended", SUSPENDED));

    private final String value;
    private final Value variant;

    private AutoTopUpStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown AutoTopUpStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static AutoTopUpStatus of(String value) {
        AutoTopUpStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new AutoTopUpStatus(value, Value._UNKNOWN);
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
                    "unknown AutoTopUpStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof AutoTopUpStatus && Objects.equals(value, ((AutoTopUpStatus) o).value);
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
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code DISABLED} constant. */
        DISABLED,
        /** The {@code SUSPENDED} constant. */
        SUSPENDED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
