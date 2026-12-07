// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Shorthand filling <code>quantity</code> and <code>timing</code>; an explicit one contradicting it
 * is refused (<code>preset_conflict</code>). <code>flat_fee</code>, <code>seats</code> and <code>
 * usage_levels</code> bill in advance, <code>usage</code> in arrears, <code>one_time</code> once; a
 * <code>credit_pack</code>'s price buys its <code>grant</code>. In responses, a hint.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class Preset implements ToQueryParam {
    /** The value {@code "flat_fee"}. */
    public static final Preset FLAT_FEE = new Preset("flat_fee", Value.FLAT_FEE);

    /** The value {@code "seats"}. */
    public static final Preset SEATS = new Preset("seats", Value.SEATS);

    /** The value {@code "usage"}. */
    public static final Preset USAGE = new Preset("usage", Value.USAGE);

    /** The value {@code "usage_levels"}. */
    public static final Preset USAGE_LEVELS = new Preset("usage_levels", Value.USAGE_LEVELS);

    /** The value {@code "one_time"}. */
    public static final Preset ONE_TIME = new Preset("one_time", Value.ONE_TIME);

    /** The value {@code "credit_pack"}. */
    public static final Preset CREDIT_PACK = new Preset("credit_pack", Value.CREDIT_PACK);

    private static final Map<String, Preset> constants =
            Map.ofEntries(
                    Map.entry("flat_fee", FLAT_FEE),
                    Map.entry("seats", SEATS),
                    Map.entry("usage", USAGE),
                    Map.entry("usage_levels", USAGE_LEVELS),
                    Map.entry("one_time", ONE_TIME),
                    Map.entry("credit_pack", CREDIT_PACK));

    private final String value;
    private final Value variant;

    private Preset(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown Preset holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static Preset of(String value) {
        Preset constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new Preset(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown Preset: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof Preset && Objects.equals(value, ((Preset) o).value);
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
        /** The {@code FLAT_FEE} constant. */
        FLAT_FEE,
        /** The {@code SEATS} constant. */
        SEATS,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code USAGE_LEVELS} constant. */
        USAGE_LEVELS,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** The {@code CREDIT_PACK} constant. */
        CREDIT_PACK
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code FLAT_FEE} constant. */
        FLAT_FEE,
        /** The {@code SEATS} constant. */
        SEATS,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code USAGE_LEVELS} constant. */
        USAGE_LEVELS,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** The {@code CREDIT_PACK} constant. */
        CREDIT_PACK,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
