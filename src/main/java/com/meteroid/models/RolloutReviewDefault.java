// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What an owner's silence decides at the review deadline: <code>keep</code> where it is, or <code>
 * accept</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutReviewDefault implements ToQueryParam {
    /** The value {@code "keep"}. */
    public static final RolloutReviewDefault KEEP = new RolloutReviewDefault("keep", Value.KEEP);

    /** The value {@code "accept"}. */
    public static final RolloutReviewDefault ACCEPT =
            new RolloutReviewDefault("accept", Value.ACCEPT);

    private static final Map<String, RolloutReviewDefault> constants =
            Map.ofEntries(Map.entry("keep", KEEP), Map.entry("accept", ACCEPT));

    private final String value;
    private final Value variant;

    private RolloutReviewDefault(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutReviewDefault holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutReviewDefault of(String value) {
        RolloutReviewDefault constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutReviewDefault(value, Value._UNKNOWN);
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
                    "unknown RolloutReviewDefault: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutReviewDefault
                && Objects.equals(value, ((RolloutReviewDefault) o).value);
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
        /** The {@code KEEP} constant. */
        KEEP,
        /** The {@code ACCEPT} constant. */
        ACCEPT
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code KEEP} constant. */
        KEEP,
        /** The {@code ACCEPT} constant. */
        ACCEPT,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
