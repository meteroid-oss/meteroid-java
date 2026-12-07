// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * When it moves: <code>at_renewal</code>, <code>term_end</code> (a contract, by its renewal),
 * <code>ramp</code> (half of each price change on a renewal, all of it on the next), <code>delayed
 * </code> (over the shock line), <code>pay_less</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RolloutTrack implements ToQueryParam {
    /** The value {@code "at_renewal"}. */
    public static final RolloutTrack AT_RENEWAL = new RolloutTrack("at_renewal", Value.AT_RENEWAL);

    /** The value {@code "term_end"}. */
    public static final RolloutTrack TERM_END = new RolloutTrack("term_end", Value.TERM_END);

    /** The value {@code "ramp"}. */
    public static final RolloutTrack RAMP = new RolloutTrack("ramp", Value.RAMP);

    /** The value {@code "delayed"}. */
    public static final RolloutTrack DELAYED = new RolloutTrack("delayed", Value.DELAYED);

    /** The value {@code "pay_less"}. */
    public static final RolloutTrack PAY_LESS = new RolloutTrack("pay_less", Value.PAY_LESS);

    private static final Map<String, RolloutTrack> constants =
            Map.ofEntries(
                    Map.entry("at_renewal", AT_RENEWAL),
                    Map.entry("term_end", TERM_END),
                    Map.entry("ramp", RAMP),
                    Map.entry("delayed", DELAYED),
                    Map.entry("pay_less", PAY_LESS));

    private final String value;
    private final Value variant;

    private RolloutTrack(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RolloutTrack holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RolloutTrack of(String value) {
        RolloutTrack constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RolloutTrack(value, Value._UNKNOWN);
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
                    "unknown RolloutTrack: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RolloutTrack && Objects.equals(value, ((RolloutTrack) o).value);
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
        /** The {@code AT_RENEWAL} constant. */
        AT_RENEWAL,
        /** The {@code TERM_END} constant. */
        TERM_END,
        /** The {@code RAMP} constant. */
        RAMP,
        /** The {@code DELAYED} constant. */
        DELAYED,
        /** The {@code PAY_LESS} constant. */
        PAY_LESS
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code AT_RENEWAL} constant. */
        AT_RENEWAL,
        /** The {@code TERM_END} constant. */
        TERM_END,
        /** The {@code RAMP} constant. */
        RAMP,
        /** The {@code DELAYED} constant. */
        DELAYED,
        /** The {@code PAY_LESS} constant. */
        PAY_LESS,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
