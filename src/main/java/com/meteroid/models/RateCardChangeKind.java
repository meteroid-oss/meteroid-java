// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a change of a rate card was: <code>created</code>, <code>rates_set</code> (a batch of rates
 * and removals), <code>updated</code> (renamed, or what unmatched usage does changed), <code>
 * archived</code> or <code>unarchived</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class RateCardChangeKind implements ToQueryParam {
    /** The value {@code "created"}. */
    public static final RateCardChangeKind CREATED =
            new RateCardChangeKind("created", Value.CREATED);

    /** The value {@code "rates_set"}. */
    public static final RateCardChangeKind RATES_SET =
            new RateCardChangeKind("rates_set", Value.RATES_SET);

    /** The value {@code "updated"}. */
    public static final RateCardChangeKind UPDATED =
            new RateCardChangeKind("updated", Value.UPDATED);

    /** The value {@code "archived"}. */
    public static final RateCardChangeKind ARCHIVED =
            new RateCardChangeKind("archived", Value.ARCHIVED);

    /** The value {@code "unarchived"}. */
    public static final RateCardChangeKind UNARCHIVED =
            new RateCardChangeKind("unarchived", Value.UNARCHIVED);

    private static final Map<String, RateCardChangeKind> constants =
            Map.ofEntries(
                    Map.entry("created", CREATED),
                    Map.entry("rates_set", RATES_SET),
                    Map.entry("updated", UPDATED),
                    Map.entry("archived", ARCHIVED),
                    Map.entry("unarchived", UNARCHIVED));

    private final String value;
    private final Value variant;

    private RateCardChangeKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown RateCardChangeKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static RateCardChangeKind of(String value) {
        RateCardChangeKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new RateCardChangeKind(value, Value._UNKNOWN);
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
                    "unknown RateCardChangeKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof RateCardChangeKind
                && Objects.equals(value, ((RateCardChangeKind) o).value);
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
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code RATES_SET} constant. */
        RATES_SET,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code UNARCHIVED} constant. */
        UNARCHIVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code CREATED} constant. */
        CREATED,
        /** The {@code RATES_SET} constant. */
        RATES_SET,
        /** The {@code UPDATED} constant. */
        UPDATED,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code UNARCHIVED} constant. */
        UNARCHIVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
