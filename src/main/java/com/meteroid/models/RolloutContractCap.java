// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a contract's increase is capped by: <code>contract_uplift</code> (its term's own, none
 * without one) or <code>rollout_cap</code> (<code>cap_percent</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutContractCap implements ToQueryParam {
    /** The value {@code "contract_uplift"}. */
    public static final RolloutContractCap CONTRACT_UPLIFT =
            new RolloutContractCap("contract_uplift", Value.CONTRACT_UPLIFT);

    /** The value {@code "rollout_cap"}. */
    public static final RolloutContractCap ROLLOUT_CAP =
            new RolloutContractCap("rollout_cap", Value.ROLLOUT_CAP);

    private static final Map<String, RolloutContractCap> constants =
            Map.ofEntries(
                    Map.entry("contract_uplift", CONTRACT_UPLIFT),
                    Map.entry("rollout_cap", ROLLOUT_CAP));

    private final String value;
    private final Value variant;

    private RolloutContractCap(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutContractCap holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutContractCap of(String value) {
        RolloutContractCap constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutContractCap(value, Value._UNKNOWN);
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
                    "unknown RolloutContractCap: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutContractCap
                && Objects.equals(value, ((RolloutContractCap) o).value);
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
        /** The {@code CONTRACT_UPLIFT} constant. */
        CONTRACT_UPLIFT,
        /** The {@code ROLLOUT_CAP} constant. */
        ROLLOUT_CAP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CONTRACT_UPLIFT} constant. */
        CONTRACT_UPLIFT,
        /** The {@code ROLLOUT_CAP} constant. */
        ROLLOUT_CAP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
