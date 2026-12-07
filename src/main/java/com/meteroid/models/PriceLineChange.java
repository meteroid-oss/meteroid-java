// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a rollout does to one of a subscription's prices.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PriceLineChange implements ToQueryParam {
    /** The value {@code "repriced"}. */
    public static final PriceLineChange REPRICED = new PriceLineChange("repriced", Value.REPRICED);

    /** The value {@code "kept"}. */
    public static final PriceLineChange KEPT = new PriceLineChange("kept", Value.KEPT);

    /** The value {@code "added"}. */
    public static final PriceLineChange ADDED = new PriceLineChange("added", Value.ADDED);

    /** The value {@code "removed"}. */
    public static final PriceLineChange REMOVED = new PriceLineChange("removed", Value.REMOVED);

    private static final Map<String, PriceLineChange> constants =
            Map.ofEntries(
                    Map.entry("repriced", REPRICED),
                    Map.entry("kept", KEPT),
                    Map.entry("added", ADDED),
                    Map.entry("removed", REMOVED));

    private final String value;
    private final Value variant;

    private PriceLineChange(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PriceLineChange holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PriceLineChange of(String value) {
        PriceLineChange constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PriceLineChange(value, Value._UNKNOWN);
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
                    "unknown PriceLineChange: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PriceLineChange && Objects.equals(value, ((PriceLineChange) o).value);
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
        /** The {@code REPRICED} constant. */
        REPRICED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code REMOVED} constant. */
        REMOVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REPRICED} constant. */
        REPRICED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** The {@code ADDED} constant. */
        ADDED,
        /** The {@code REMOVED} constant. */
        REMOVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
