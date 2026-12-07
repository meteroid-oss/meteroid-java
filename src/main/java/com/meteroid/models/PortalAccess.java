// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a customer may do with a subscription in the customer portal: <code>allowed</code>; <code>
 * ask_team</code>, shown, the customer is sent to your team; <code>hidden</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PortalAccess implements ToQueryParam {
    /** The value {@code "allowed"}. */
    public static final PortalAccess ALLOWED = new PortalAccess("allowed", Value.ALLOWED);

    /** The value {@code "ask_team"}. */
    public static final PortalAccess ASK_TEAM = new PortalAccess("ask_team", Value.ASK_TEAM);

    /** The value {@code "hidden"}. */
    public static final PortalAccess HIDDEN = new PortalAccess("hidden", Value.HIDDEN);

    private static final Map<String, PortalAccess> constants =
            Map.ofEntries(
                    Map.entry("allowed", ALLOWED),
                    Map.entry("ask_team", ASK_TEAM),
                    Map.entry("hidden", HIDDEN));

    private final String value;
    private final Value variant;

    private PortalAccess(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PortalAccess holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PortalAccess of(String value) {
        PortalAccess constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PortalAccess(value, Value._UNKNOWN);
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
                    "unknown PortalAccess: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PortalAccess && Objects.equals(value, ((PortalAccess) o).value);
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
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code ASK_TEAM} constant. */
        ASK_TEAM,
        /** The {@code HIDDEN} constant. */
        HIDDEN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ALLOWED} constant. */
        ALLOWED,
        /** The {@code ASK_TEAM} constant. */
        ASK_TEAM,
        /** The {@code HIDDEN} constant. */
        HIDDEN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
