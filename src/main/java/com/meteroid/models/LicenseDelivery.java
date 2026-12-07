// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * How a license reaches its installation: <code>online</code>, activated once with a one-time code
 * then refreshed by the installation; <code>offline</code>, signed at once for an air-gapped
 * installation, never refreshed; <code>ephemeral</code>, a reusable code for CI and other
 * short-lived installations, each activation getting a license of <code>ephemeral_hours</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class LicenseDelivery implements ToQueryParam {
    /** The value {@code "online"}. */
    public static final LicenseDelivery ONLINE = new LicenseDelivery("online", Value.ONLINE);

    /** The value {@code "offline"}. */
    public static final LicenseDelivery OFFLINE = new LicenseDelivery("offline", Value.OFFLINE);

    /** The value {@code "ephemeral"}. */
    public static final LicenseDelivery EPHEMERAL =
            new LicenseDelivery("ephemeral", Value.EPHEMERAL);

    private static final Map<String, LicenseDelivery> constants =
            Map.ofEntries(
                    Map.entry("online", ONLINE),
                    Map.entry("offline", OFFLINE),
                    Map.entry("ephemeral", EPHEMERAL));

    private final String value;
    private final Value variant;

    private LicenseDelivery(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown LicenseDelivery holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static LicenseDelivery of(String value) {
        LicenseDelivery constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new LicenseDelivery(value, Value._UNKNOWN);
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
                    "unknown LicenseDelivery: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof LicenseDelivery && Objects.equals(value, ((LicenseDelivery) o).value);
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
        /** The {@code ONLINE} constant. */
        ONLINE,
        /** The {@code OFFLINE} constant. */
        OFFLINE,
        /** The {@code EPHEMERAL} constant. */
        EPHEMERAL
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code ONLINE} constant. */
        ONLINE,
        /** The {@code OFFLINE} constant. */
        OFFLINE,
        /** The {@code EPHEMERAL} constant. */
        EPHEMERAL,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
