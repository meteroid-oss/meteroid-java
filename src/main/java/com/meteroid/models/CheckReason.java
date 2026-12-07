// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Why the check, or a level, refuses. When several apply, the first in this list is given. New
 * reasons may be added: treat an unknown one as a refusal.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class CheckReason implements ToQueryParam {
    /** The value {@code "resource_required"}. */
    public static final CheckReason RESOURCE_REQUIRED =
            new CheckReason("resource_required", Value.RESOURCE_REQUIRED);

    /** The value {@code "metric_not_found"}. */
    public static final CheckReason METRIC_NOT_FOUND =
            new CheckReason("metric_not_found", Value.METRIC_NOT_FOUND);

    /** The value {@code "not_subscribed"}. */
    public static final CheckReason NOT_SUBSCRIBED =
            new CheckReason("not_subscribed", Value.NOT_SUBSCRIBED);

    /** The value {@code "not_entitled"}. */
    public static final CheckReason NOT_ENTITLED =
            new CheckReason("not_entitled", Value.NOT_ENTITLED);

    /** The value {@code "usage_unavailable"}. */
    public static final CheckReason USAGE_UNAVAILABLE =
            new CheckReason("usage_unavailable", Value.USAGE_UNAVAILABLE);

    /** The value {@code "limit_reached"}. */
    public static final CheckReason LIMIT_REACHED =
            new CheckReason("limit_reached", Value.LIMIT_REACHED);

    /** The value {@code "credit_exhausted"}. */
    public static final CheckReason CREDIT_EXHAUSTED =
            new CheckReason("credit_exhausted", Value.CREDIT_EXHAUSTED);

    private static final Map<String, CheckReason> constants =
            Map.ofEntries(
                    Map.entry("resource_required", RESOURCE_REQUIRED),
                    Map.entry("metric_not_found", METRIC_NOT_FOUND),
                    Map.entry("not_subscribed", NOT_SUBSCRIBED),
                    Map.entry("not_entitled", NOT_ENTITLED),
                    Map.entry("usage_unavailable", USAGE_UNAVAILABLE),
                    Map.entry("limit_reached", LIMIT_REACHED),
                    Map.entry("credit_exhausted", CREDIT_EXHAUSTED));

    private final String value;
    private final Value variant;

    private CheckReason(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown CheckReason holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static CheckReason of(String value) {
        CheckReason constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new CheckReason(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown CheckReason: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof CheckReason && Objects.equals(value, ((CheckReason) o).value);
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
        /** The {@code RESOURCE_REQUIRED} constant. */
        RESOURCE_REQUIRED,
        /** The {@code METRIC_NOT_FOUND} constant. */
        METRIC_NOT_FOUND,
        /** The {@code NOT_SUBSCRIBED} constant. */
        NOT_SUBSCRIBED,
        /** The {@code NOT_ENTITLED} constant. */
        NOT_ENTITLED,
        /** The {@code USAGE_UNAVAILABLE} constant. */
        USAGE_UNAVAILABLE,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code CREDIT_EXHAUSTED} constant. */
        CREDIT_EXHAUSTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code RESOURCE_REQUIRED} constant. */
        RESOURCE_REQUIRED,
        /** The {@code METRIC_NOT_FOUND} constant. */
        METRIC_NOT_FOUND,
        /** The {@code NOT_SUBSCRIBED} constant. */
        NOT_SUBSCRIBED,
        /** The {@code NOT_ENTITLED} constant. */
        NOT_ENTITLED,
        /** The {@code USAGE_UNAVAILABLE} constant. */
        USAGE_UNAVAILABLE,
        /** The {@code LIMIT_REACHED} constant. */
        LIMIT_REACHED,
        /** The {@code CREDIT_EXHAUSTED} constant. */
        CREDIT_EXHAUSTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
