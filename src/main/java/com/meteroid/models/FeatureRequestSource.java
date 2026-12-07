// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the request was made.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class FeatureRequestSource implements ToQueryParam {
    /** The value {@code "dashboard"}. */
    public static final FeatureRequestSource DASHBOARD =
            new FeatureRequestSource("dashboard", Value.DASHBOARD);

    /** The value {@code "api"}. */
    public static final FeatureRequestSource API = new FeatureRequestSource("api", Value.API);

    /** The value {@code "client"}. */
    public static final FeatureRequestSource CLIENT =
            new FeatureRequestSource("client", Value.CLIENT);

    /** The value {@code "portal"}. */
    public static final FeatureRequestSource PORTAL =
            new FeatureRequestSource("portal", Value.PORTAL);

    /** The value {@code "license"}. */
    public static final FeatureRequestSource LICENSE =
            new FeatureRequestSource("license", Value.LICENSE);

    private static final Map<String, FeatureRequestSource> constants =
            Map.ofEntries(
                    Map.entry("dashboard", DASHBOARD),
                    Map.entry("api", API),
                    Map.entry("client", CLIENT),
                    Map.entry("portal", PORTAL),
                    Map.entry("license", LICENSE));

    private final String value;
    private final Value variant;

    private FeatureRequestSource(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown FeatureRequestSource holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static FeatureRequestSource of(String value) {
        FeatureRequestSource constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new FeatureRequestSource(value, Value._UNKNOWN);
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
                    "unknown FeatureRequestSource: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof FeatureRequestSource
                && Objects.equals(value, ((FeatureRequestSource) o).value);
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
        /** The {@code DASHBOARD} constant. */
        DASHBOARD,
        /** The {@code API} constant. */
        API,
        /** The {@code CLIENT} constant. */
        CLIENT,
        /** The {@code PORTAL} constant. */
        PORTAL,
        /** The {@code LICENSE} constant. */
        LICENSE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DASHBOARD} constant. */
        DASHBOARD,
        /** The {@code API} constant. */
        API,
        /** The {@code CLIENT} constant. */
        CLIENT,
        /** The {@code PORTAL} constant. */
        PORTAL,
        /** The {@code LICENSE} constant. */
        LICENSE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
