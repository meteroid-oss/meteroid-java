// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Who made a change: <code>system</code> (Meteroid itself), a dashboard <code>user</code>, an
 * <code>api_key</code>, a <code>customer</code> in its portal, a <code>quote_recipient</code>, or
 * an <code>oauth_app</code> acting for a connected account.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ActorKind implements ToQueryParam {
    /** The value {@code "system"}. */
    public static final ActorKind SYSTEM = new ActorKind("system", Value.SYSTEM);

    /** The value {@code "user"}. */
    public static final ActorKind USER = new ActorKind("user", Value.USER);

    /** The value {@code "api_key"}. */
    public static final ActorKind API_KEY = new ActorKind("api_key", Value.API_KEY);

    /** The value {@code "customer"}. */
    public static final ActorKind CUSTOMER = new ActorKind("customer", Value.CUSTOMER);

    /** The value {@code "quote_recipient"}. */
    public static final ActorKind QUOTE_RECIPIENT =
            new ActorKind("quote_recipient", Value.QUOTE_RECIPIENT);

    /** The value {@code "oauth_app"}. */
    public static final ActorKind OAUTH_APP = new ActorKind("oauth_app", Value.OAUTH_APP);

    /** The value {@code "workflow"}. */
    public static final ActorKind WORKFLOW = new ActorKind("workflow", Value.WORKFLOW);

    private static final Map<String, ActorKind> constants =
            Map.ofEntries(
                    Map.entry("system", SYSTEM),
                    Map.entry("user", USER),
                    Map.entry("api_key", API_KEY),
                    Map.entry("customer", CUSTOMER),
                    Map.entry("quote_recipient", QUOTE_RECIPIENT),
                    Map.entry("oauth_app", OAUTH_APP),
                    Map.entry("workflow", WORKFLOW));

    private final String value;
    private final Value variant;

    private ActorKind(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ActorKind holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ActorKind of(String value) {
        ActorKind constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ActorKind(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown ActorKind: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ActorKind && Objects.equals(value, ((ActorKind) o).value);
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
        /** The {@code SYSTEM} constant. */
        SYSTEM,
        /** The {@code USER} constant. */
        USER,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code QUOTE_RECIPIENT} constant. */
        QUOTE_RECIPIENT,
        /** The {@code OAUTH_APP} constant. */
        OAUTH_APP,
        /** The {@code WORKFLOW} constant. */
        WORKFLOW
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code SYSTEM} constant. */
        SYSTEM,
        /** The {@code USER} constant. */
        USER,
        /** The {@code API_KEY} constant. */
        API_KEY,
        /** The {@code CUSTOMER} constant. */
        CUSTOMER,
        /** The {@code QUOTE_RECIPIENT} constant. */
        QUOTE_RECIPIENT,
        /** The {@code OAUTH_APP} constant. */
        OAUTH_APP,
        /** The {@code WORKFLOW} constant. */
        WORKFLOW,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
