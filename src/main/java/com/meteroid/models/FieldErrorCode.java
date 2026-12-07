// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why a field is refused. New codes may be added without a new <code>Meteroid-Version</code>: a
 * client reads one it does not know as <code>invalid</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FieldErrorCode implements ToQueryParam {
    /** The value {@code "required"}. */
    public static final FieldErrorCode REQUIRED = new FieldErrorCode("required", Value.REQUIRED);

    /** The value {@code "invalid"}. */
    public static final FieldErrorCode INVALID = new FieldErrorCode("invalid", Value.INVALID);

    /** The value {@code "unknown"}. */
    public static final FieldErrorCode UNKNOWN = new FieldErrorCode("unknown", Value.UNKNOWN);

    /** The value {@code "not_found"}. */
    public static final FieldErrorCode NOT_FOUND = new FieldErrorCode("not_found", Value.NOT_FOUND);

    /** The value {@code "archived"}. */
    public static final FieldErrorCode ARCHIVED = new FieldErrorCode("archived", Value.ARCHIVED);

    /** The value {@code "ambiguous"}. */
    public static final FieldErrorCode AMBIGUOUS = new FieldErrorCode("ambiguous", Value.AMBIGUOUS);

    /** The value {@code "duplicate"}. */
    public static final FieldErrorCode DUPLICATE = new FieldErrorCode("duplicate", Value.DUPLICATE);

    /** The value {@code "not_expressible"}. */
    public static final FieldErrorCode NOT_EXPRESSIBLE =
            new FieldErrorCode("not_expressible", Value.NOT_EXPRESSIBLE);

    /** The value {@code "preset_conflict"}. */
    public static final FieldErrorCode PRESET_CONFLICT =
            new FieldErrorCode("preset_conflict", Value.PRESET_CONFLICT);

    /** The value {@code "when_refused"}. */
    public static final FieldErrorCode WHEN_REFUSED =
            new FieldErrorCode("when_refused", Value.WHEN_REFUSED);

    /** The value {@code "not_redeemable"}. */
    public static final FieldErrorCode NOT_REDEEMABLE =
            new FieldErrorCode("not_redeemable", Value.NOT_REDEEMABLE);

    /** The value {@code "already_redeemed"}. */
    public static final FieldErrorCode ALREADY_REDEEMED =
            new FieldErrorCode("already_redeemed", Value.ALREADY_REDEEMED);

    /** The value {@code "already_applied"}. */
    public static final FieldErrorCode ALREADY_APPLIED =
            new FieldErrorCode("already_applied", Value.ALREADY_APPLIED);

    /** The value {@code "not_eligible"}. */
    public static final FieldErrorCode NOT_ELIGIBLE =
            new FieldErrorCode("not_eligible", Value.NOT_ELIGIBLE);

    /** The value {@code "not_applicable"}. */
    public static final FieldErrorCode NOT_APPLICABLE =
            new FieldErrorCode("not_applicable", Value.NOT_APPLICABLE);

    private static final Map<String, FieldErrorCode> constants =
            Map.ofEntries(
                    Map.entry("required", REQUIRED),
                    Map.entry("invalid", INVALID),
                    Map.entry("unknown", UNKNOWN),
                    Map.entry("not_found", NOT_FOUND),
                    Map.entry("archived", ARCHIVED),
                    Map.entry("ambiguous", AMBIGUOUS),
                    Map.entry("duplicate", DUPLICATE),
                    Map.entry("not_expressible", NOT_EXPRESSIBLE),
                    Map.entry("preset_conflict", PRESET_CONFLICT),
                    Map.entry("when_refused", WHEN_REFUSED),
                    Map.entry("not_redeemable", NOT_REDEEMABLE),
                    Map.entry("already_redeemed", ALREADY_REDEEMED),
                    Map.entry("already_applied", ALREADY_APPLIED),
                    Map.entry("not_eligible", NOT_ELIGIBLE),
                    Map.entry("not_applicable", NOT_APPLICABLE));

    private final String value;
    private final Value variant;

    private FieldErrorCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FieldErrorCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FieldErrorCode of(String value) {
        FieldErrorCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FieldErrorCode(value, Value._UNKNOWN);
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
                    "unknown FieldErrorCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FieldErrorCode && Objects.equals(value, ((FieldErrorCode) o).value);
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
        /** The {@code REQUIRED} constant. */
        REQUIRED,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code AMBIGUOUS} constant. */
        AMBIGUOUS,
        /** The {@code DUPLICATE} constant. */
        DUPLICATE,
        /** The {@code NOT_EXPRESSIBLE} constant. */
        NOT_EXPRESSIBLE,
        /** The {@code PRESET_CONFLICT} constant. */
        PRESET_CONFLICT,
        /** The {@code WHEN_REFUSED} constant. */
        WHEN_REFUSED,
        /** The {@code NOT_REDEEMABLE} constant. */
        NOT_REDEEMABLE,
        /** The {@code ALREADY_REDEEMED} constant. */
        ALREADY_REDEEMED,
        /** The {@code ALREADY_APPLIED} constant. */
        ALREADY_APPLIED,
        /** The {@code NOT_ELIGIBLE} constant. */
        NOT_ELIGIBLE,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code REQUIRED} constant. */
        REQUIRED,
        /** The {@code INVALID} constant. */
        INVALID,
        /** The {@code UNKNOWN} constant. */
        UNKNOWN,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** The {@code AMBIGUOUS} constant. */
        AMBIGUOUS,
        /** The {@code DUPLICATE} constant. */
        DUPLICATE,
        /** The {@code NOT_EXPRESSIBLE} constant. */
        NOT_EXPRESSIBLE,
        /** The {@code PRESET_CONFLICT} constant. */
        PRESET_CONFLICT,
        /** The {@code WHEN_REFUSED} constant. */
        WHEN_REFUSED,
        /** The {@code NOT_REDEEMABLE} constant. */
        NOT_REDEEMABLE,
        /** The {@code ALREADY_REDEEMED} constant. */
        ALREADY_REDEEMED,
        /** The {@code ALREADY_APPLIED} constant. */
        ALREADY_APPLIED,
        /** The {@code NOT_ELIGIBLE} constant. */
        NOT_ELIGIBLE,
        /** The {@code NOT_APPLICABLE} constant. */
        NOT_APPLICABLE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
