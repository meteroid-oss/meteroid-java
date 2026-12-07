// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a signer proves who they are: <code>simple</code> by the link sent to them; <code>verified
 * </code> also by a code sent to their email or phone.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class SignatureLevel implements ToQueryParam {
    /** The value {@code "simple"}. */
    public static final SignatureLevel SIMPLE = new SignatureLevel("simple", Value.SIMPLE);

    /** The value {@code "verified"}. */
    public static final SignatureLevel VERIFIED = new SignatureLevel("verified", Value.VERIFIED);

    private static final Map<String, SignatureLevel> constants =
            Map.ofEntries(Map.entry("simple", SIMPLE), Map.entry("verified", VERIFIED));

    private final String value;
    private final Value variant;

    private SignatureLevel(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown SignatureLevel holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static SignatureLevel of(String value) {
        SignatureLevel constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new SignatureLevel(value, Value._UNKNOWN);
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
                    "unknown SignatureLevel: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof SignatureLevel && Objects.equals(value, ((SignatureLevel) o).value);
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
        /** The {@code SIMPLE} constant. */
        SIMPLE,
        /** The {@code VERIFIED} constant. */
        VERIFIED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SIMPLE} constant. */
        SIMPLE,
        /** The {@code VERIFIED} constant. */
        VERIFIED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
