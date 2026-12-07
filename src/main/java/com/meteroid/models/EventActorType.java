// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Who changed something: a user, the customer, an API key, an OAuth app, or Meteroid itself.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EventActorType implements ToQueryParam {
    /** The value {@code "user"}. */
    public static final EventActorType USER = new EventActorType("user", Value.USER);

    /** The value {@code "customer"}. */
    public static final EventActorType CUSTOMER = new EventActorType("customer", Value.CUSTOMER);

    /** The value {@code "system"}. */
    public static final EventActorType SYSTEM = new EventActorType("system", Value.SYSTEM);

    /** The value {@code "api_key"}. */
    public static final EventActorType API_KEY = new EventActorType("api_key", Value.API_KEY);

    /** The value {@code "oauth_app"}. */
    public static final EventActorType OAUTH_APP = new EventActorType("oauth_app", Value.OAUTH_APP);

    /** The value {@code "workflow"}. */
    public static final EventActorType WORKFLOW = new EventActorType("workflow", Value.WORKFLOW);

    private static final Map<String, EventActorType> constants =
            Map.ofEntries(
                    Map.entry("user", USER),
                    Map.entry("customer", CUSTOMER),
                    Map.entry("system", SYSTEM),
                    Map.entry("api_key", API_KEY),
                    Map.entry("oauth_app", OAUTH_APP),
                    Map.entry("workflow", WORKFLOW));

    private final String value;
    private final Value variant;

    private EventActorType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EventActorType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EventActorType of(String value) {
        EventActorType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EventActorType(value, Value._UNKNOWN);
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
                    "unknown EventActorType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EventActorType && Objects.equals(value, ((EventActorType) o).value);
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
        /** The {@code USER} constant. */
        USER,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code SYSTEM} constant. */
        SYSTEM,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code OAUTH_APP} constant. */
        OAUTH_APP,
        /** The {@code WORKFLOW} constant. */
        WORKFLOW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code USER} constant. */
        USER,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code SYSTEM} constant. */
        SYSTEM,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code OAUTH_APP} constant. */
        OAUTH_APP,
        /** The {@code WORKFLOW} constant. */
        WORKFLOW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
