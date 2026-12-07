// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * A sales-led subscription's review by its owner: <code>pending</code>, <code>accepted</code>,
 * <code>adjusted</code> (its prices or date), <code>kept</code> where it is; <code>none</code> when
 * it needs none.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutReview implements ToQueryParam {
    /** The value {@code "none"}. */
    public static final RolloutReview NONE = new RolloutReview("none", Value.NONE);

    /** The value {@code "pending"}. */
    public static final RolloutReview PENDING = new RolloutReview("pending", Value.PENDING);

    /** The value {@code "accepted"}. */
    public static final RolloutReview ACCEPTED = new RolloutReview("accepted", Value.ACCEPTED);

    /** The value {@code "adjusted"}. */
    public static final RolloutReview ADJUSTED = new RolloutReview("adjusted", Value.ADJUSTED);

    /** The value {@code "kept"}. */
    public static final RolloutReview KEPT = new RolloutReview("kept", Value.KEPT);

    private static final Map<String, RolloutReview> constants =
            Map.ofEntries(
                    Map.entry("none", NONE),
                    Map.entry("pending", PENDING),
                    Map.entry("accepted", ACCEPTED),
                    Map.entry("adjusted", ADJUSTED),
                    Map.entry("kept", KEPT));

    private final String value;
    private final Value variant;

    private RolloutReview(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutReview holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutReview of(String value) {
        RolloutReview constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutReview(value, Value._UNKNOWN);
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
                    "unknown RolloutReview: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutReview && Objects.equals(value, ((RolloutReview) o).value);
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
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code ADJUSTED} constant. */
        ADJUSTED,
        /** The {@code KEPT} constant. */
        KEPT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NONE} constant. */
        NONE,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code ADJUSTED} constant. */
        ADJUSTED,
        /** The {@code KEPT} constant. */
        KEPT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
