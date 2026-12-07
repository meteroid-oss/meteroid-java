// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why the dashboard does not edit a grant's credits from the grant: they are edited on the credit
 * charges.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CreditsLocked implements ToQueryParam {
    /** The value {@code "published"}. */
    public static final CreditsLocked PUBLISHED = new CreditsLocked("published", Value.PUBLISHED);

    /** The value {@code "several_charges"}. */
    public static final CreditsLocked SEVERAL_CHARGES =
            new CreditsLocked("several_charges", Value.SEVERAL_CHARGES);

    /** The value {@code "varies"}. */
    public static final CreditsLocked VARIES = new CreditsLocked("varies", Value.VARIES);

    /** The value {@code "add_on"}. */
    public static final CreditsLocked ADD_ON = new CreditsLocked("add_on", Value.ADD_ON);

    private static final Map<String, CreditsLocked> constants =
            Map.ofEntries(
                    Map.entry("published", PUBLISHED),
                    Map.entry("several_charges", SEVERAL_CHARGES),
                    Map.entry("varies", VARIES),
                    Map.entry("add_on", ADD_ON));

    private final String value;
    private final Value variant;

    private CreditsLocked(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CreditsLocked holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CreditsLocked of(String value) {
        CreditsLocked constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CreditsLocked(value, Value._UNKNOWN);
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
                    "unknown CreditsLocked: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CreditsLocked && Objects.equals(value, ((CreditsLocked) o).value);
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
        /** The {@code PUBLISHED} constant. */
        PUBLISHED,
        /** The {@code SEVERAL_CHARGES} constant. */
        SEVERAL_CHARGES,
        /** The {@code VARIES} constant. */
        VARIES,
        /** The {@code ADD_ON} constant. */
        ADD_ON
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PUBLISHED} constant. */
        PUBLISHED,
        /** The {@code SEVERAL_CHARGES} constant. */
        SEVERAL_CHARGES,
        /** The {@code VARIES} constant. */
        VARIES,
        /** The {@code ADD_ON} constant. */
        ADD_ON,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
