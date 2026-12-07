// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What an item of a card prices: <code>base</code>, the fixed fees billed on the card's period,
 * summed; <code>per_seat</code>, per seat of a managed quantity; <code>usage</code>, metered usage;
 * <code>one_time</code>, a fee billed once; <code>credit_pack</code>, a pack of credit; <code>
 * recurring</code>, a fixed fee billed on its own period.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ExtraKind implements ToQueryParam {
    /** The value {@code "base"}. */
    public static final ExtraKind BASE = new ExtraKind("base", Value.BASE);

    /** The value {@code "per_seat"}. */
    public static final ExtraKind PER_SEAT = new ExtraKind("per_seat", Value.PER_SEAT);

    /** The value {@code "usage"}. */
    public static final ExtraKind USAGE = new ExtraKind("usage", Value.USAGE);

    /** The value {@code "one_time"}. */
    public static final ExtraKind ONE_TIME = new ExtraKind("one_time", Value.ONE_TIME);

    /** The value {@code "credit_pack"}. */
    public static final ExtraKind CREDIT_PACK = new ExtraKind("credit_pack", Value.CREDIT_PACK);

    /** The value {@code "recurring"}. */
    public static final ExtraKind RECURRING = new ExtraKind("recurring", Value.RECURRING);

    private static final Map<String, ExtraKind> constants =
            Map.ofEntries(
                    Map.entry("base", BASE),
                    Map.entry("per_seat", PER_SEAT),
                    Map.entry("usage", USAGE),
                    Map.entry("one_time", ONE_TIME),
                    Map.entry("credit_pack", CREDIT_PACK),
                    Map.entry("recurring", RECURRING));

    private final String value;
    private final Value variant;

    private ExtraKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ExtraKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ExtraKind of(String value) {
        ExtraKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ExtraKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown ExtraKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ExtraKind && Objects.equals(value, ((ExtraKind) o).value);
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
        /** The {@code BASE} constant. */
        BASE,
        /** The {@code PER_SEAT} constant. */
        PER_SEAT,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** The {@code CREDIT_PACK} constant. */
        CREDIT_PACK,
        /** The {@code RECURRING} constant. */
        RECURRING
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BASE} constant. */
        BASE,
        /** The {@code PER_SEAT} constant. */
        PER_SEAT,
        /** The {@code USAGE} constant. */
        USAGE,
        /** The {@code ONE_TIME} constant. */
        ONE_TIME,
        /** The {@code CREDIT_PACK} constant. */
        CREDIT_PACK,
        /** The {@code RECURRING} constant. */
        RECURRING,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
