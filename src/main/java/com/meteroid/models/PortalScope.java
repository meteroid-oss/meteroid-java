// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a portal token may do: <code>read</code> the customer's billing state, or <code>manage
 * </code> it too.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PortalScope implements ToQueryParam {
    /** The value {@code "read"}. */
    public static final PortalScope READ = new PortalScope("read", Value.READ);

    /** The value {@code "manage"}. */
    public static final PortalScope MANAGE = new PortalScope("manage", Value.MANAGE);

    private static final Map<String, PortalScope> constants =
            Map.ofEntries(Map.entry("read", READ), Map.entry("manage", MANAGE));

    private final String value;
    private final Value variant;

    private PortalScope(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PortalScope holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PortalScope of(String value) {
        PortalScope constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PortalScope(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown PortalScope: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PortalScope && Objects.equals(value, ((PortalScope) o).value);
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
        /** The {@code READ} constant. */
        READ,
        /** The {@code MANAGE} constant. */
        MANAGE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code READ} constant. */
        READ,
        /** The {@code MANAGE} constant. */
        MANAGE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
