// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What a spend limit's owner wants once it is reached. Meteroid only reports it: your product stops
 * usage, or not.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class WebhookOutSpendLimitAction implements ToQueryParam {
    /** The value {@code "notify"}. */
    public static final WebhookOutSpendLimitAction NOTIFY =
            new WebhookOutSpendLimitAction("notify", Value.NOTIFY);

    /** The value {@code "stop"}. */
    public static final WebhookOutSpendLimitAction STOP =
            new WebhookOutSpendLimitAction("stop", Value.STOP);

    private static final Map<String, WebhookOutSpendLimitAction> constants =
            Map.ofEntries(Map.entry("notify", NOTIFY), Map.entry("stop", STOP));

    private final String value;
    private final Value variant;

    private WebhookOutSpendLimitAction(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown WebhookOutSpendLimitAction holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static WebhookOutSpendLimitAction of(String value) {
        WebhookOutSpendLimitAction constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new WebhookOutSpendLimitAction(value, Value._UNKNOWN);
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
                    "unknown WebhookOutSpendLimitAction: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof WebhookOutSpendLimitAction
                && Objects.equals(value, ((WebhookOutSpendLimitAction) o).value);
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
        /** The {@code NOTIFY} constant. */
        NOTIFY,
        /** The {@code STOP} constant. */
        STOP
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOTIFY} constant. */
        NOTIFY,
        /** The {@code STOP} constant. */
        STOP,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
