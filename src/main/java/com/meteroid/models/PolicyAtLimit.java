// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * <code>DENY</code>: a check past the limit plus <code>grace_pct</code> answers refused, advice
 * your app enforces: usage it still sends is ingested and billed. <code>ALLOW_AND_BILL</code>:
 * never refused, and bills nothing itself: only a price on the metric does, from its own included
 * units. <code>DENY_NEW</code>: limits your app counts.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PolicyAtLimit implements ToQueryParam {
    /** The value {@code "DENY"}. */
    public static final PolicyAtLimit DENY = new PolicyAtLimit("DENY", Value.DENY);

    /** The value {@code "ALLOW_AND_BILL"}. */
    public static final PolicyAtLimit ALLOW_AND_BILL =
            new PolicyAtLimit("ALLOW_AND_BILL", Value.ALLOW_AND_BILL);

    /** The value {@code "DENY_NEW"}. */
    public static final PolicyAtLimit DENY_NEW = new PolicyAtLimit("DENY_NEW", Value.DENY_NEW);

    private static final Map<String, PolicyAtLimit> constants =
            Map.ofEntries(
                    Map.entry("DENY", DENY),
                    Map.entry("ALLOW_AND_BILL", ALLOW_AND_BILL),
                    Map.entry("DENY_NEW", DENY_NEW));

    private final String value;
    private final Value variant;

    private PolicyAtLimit(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PolicyAtLimit holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PolicyAtLimit of(String value) {
        PolicyAtLimit constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PolicyAtLimit(value, Value._UNKNOWN);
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
                    "unknown PolicyAtLimit: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PolicyAtLimit && Objects.equals(value, ((PolicyAtLimit) o).value);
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
        /** The {@code DENY} constant. */
        DENY,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL,
        /** The {@code DENY_NEW} constant. */
        DENY_NEW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DENY} constant. */
        DENY,
        /** The {@code ALLOW_AND_BILL} constant. */
        ALLOW_AND_BILL,
        /** The {@code DENY_NEW} constant. */
        DENY_NEW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
