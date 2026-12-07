// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * The tenant's environment: <code>production</code> bills for real; the others are for tests.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class TenantEnvironment implements ToQueryParam {
    /** The value {@code "production"}. */
    public static final TenantEnvironment PRODUCTION =
            new TenantEnvironment("production", Value.PRODUCTION);

    /** The value {@code "staging"}. */
    public static final TenantEnvironment STAGING = new TenantEnvironment("staging", Value.STAGING);

    /** The value {@code "qa"}. */
    public static final TenantEnvironment QA = new TenantEnvironment("qa", Value.QA);

    /** The value {@code "development"}. */
    public static final TenantEnvironment DEVELOPMENT =
            new TenantEnvironment("development", Value.DEVELOPMENT);

    /** The value {@code "sandbox"}. */
    public static final TenantEnvironment SANDBOX = new TenantEnvironment("sandbox", Value.SANDBOX);

    /** The value {@code "demo"}. */
    public static final TenantEnvironment DEMO = new TenantEnvironment("demo", Value.DEMO);

    private static final Map<String, TenantEnvironment> constants =
            Map.ofEntries(
                    Map.entry("production", PRODUCTION),
                    Map.entry("staging", STAGING),
                    Map.entry("qa", QA),
                    Map.entry("development", DEVELOPMENT),
                    Map.entry("sandbox", SANDBOX),
                    Map.entry("demo", DEMO));

    private final String value;
    private final Value variant;

    private TenantEnvironment(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown TenantEnvironment holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static TenantEnvironment of(String value) {
        TenantEnvironment constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new TenantEnvironment(value, Value._UNKNOWN);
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
                    "unknown TenantEnvironment: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof TenantEnvironment
                && Objects.equals(value, ((TenantEnvironment) o).value);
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
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code QA} constant. */
        QA,
        /** The {@code DEVELOPMENT} constant. */
        DEVELOPMENT,
        /** The {@code SANDBOX} constant. */
        SANDBOX,
        /** The {@code DEMO} constant. */
        DEMO
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code PRODUCTION} constant. */
        PRODUCTION,
        /** The {@code STAGING} constant. */
        STAGING,
        /** The {@code QA} constant. */
        QA,
        /** The {@code DEVELOPMENT} constant. */
        DEVELOPMENT,
        /** The {@code SANDBOX} constant. */
        SANDBOX,
        /** The {@code DEMO} constant. */
        DEMO,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
