// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Values this version of the SDK does not know are kept, and sent back unchanged: {@link #value()}
 * is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on them.
 */
public final class ErrorCode implements ToQueryParam {
    /** The value {@code "BAD_REQUEST"}. */
    public static final ErrorCode BAD_REQUEST = new ErrorCode("BAD_REQUEST", Value.BAD_REQUEST);

    /** The value {@code "NOT_FOUND"}. */
    public static final ErrorCode NOT_FOUND = new ErrorCode("NOT_FOUND", Value.NOT_FOUND);

    /** The value {@code "CONFLICT"}. */
    public static final ErrorCode CONFLICT = new ErrorCode("CONFLICT", Value.CONFLICT);

    /** The value {@code "FORBIDDEN"}. */
    public static final ErrorCode FORBIDDEN = new ErrorCode("FORBIDDEN", Value.FORBIDDEN);

    /** The value {@code "UNAUTHORIZED"}. */
    public static final ErrorCode UNAUTHORIZED = new ErrorCode("UNAUTHORIZED", Value.UNAUTHORIZED);

    /** The value {@code "TOKEN_EXPIRED"}. */
    public static final ErrorCode TOKEN_EXPIRED =
            new ErrorCode("TOKEN_EXPIRED", Value.TOKEN_EXPIRED);

    /** The value {@code "TOO_MANY_REQUESTS"}. */
    public static final ErrorCode TOO_MANY_REQUESTS =
            new ErrorCode("TOO_MANY_REQUESTS", Value.TOO_MANY_REQUESTS);

    /** The value {@code "INTERNAL_SERVER_ERROR"}. */
    public static final ErrorCode INTERNAL_SERVER_ERROR =
            new ErrorCode("INTERNAL_SERVER_ERROR", Value.INTERNAL_SERVER_ERROR);

    /** The value {@code "RESOURCE_REQUIRED"}. */
    public static final ErrorCode RESOURCE_REQUIRED =
            new ErrorCode("RESOURCE_REQUIRED", Value.RESOURCE_REQUIRED);

    /** The value {@code "NOT_SUBSCRIBED"}. */
    public static final ErrorCode NOT_SUBSCRIBED =
            new ErrorCode("NOT_SUBSCRIBED", Value.NOT_SUBSCRIBED);

    /** The value {@code "RESOURCE_TYPE_ARCHIVED"}. */
    public static final ErrorCode RESOURCE_TYPE_ARCHIVED =
            new ErrorCode("RESOURCE_TYPE_ARCHIVED", Value.RESOURCE_TYPE_ARCHIVED);

    /** The value {@code "RESOURCE_LIMIT_REACHED"}. */
    public static final ErrorCode RESOURCE_LIMIT_REACHED =
            new ErrorCode("RESOURCE_LIMIT_REACHED", Value.RESOURCE_LIMIT_REACHED);

    /** The value {@code "RESOURCE_HIERARCHY_UNSUPPORTED"}. */
    public static final ErrorCode RESOURCE_HIERARCHY_UNSUPPORTED =
            new ErrorCode("RESOURCE_HIERARCHY_UNSUPPORTED", Value.RESOURCE_HIERARCHY_UNSUPPORTED);

    /** The value {@code "IDEMPOTENCY_KEY_REUSED"}. */
    public static final ErrorCode IDEMPOTENCY_KEY_REUSED =
            new ErrorCode("IDEMPOTENCY_KEY_REUSED", Value.IDEMPOTENCY_KEY_REUSED);

    /** The value {@code "STALE_SET"}. */
    public static final ErrorCode STALE_SET = new ErrorCode("STALE_SET", Value.STALE_SET);

    /** The value {@code "RESOURCE_KEY_CLASH"}. */
    public static final ErrorCode RESOURCE_KEY_CLASH =
            new ErrorCode("RESOURCE_KEY_CLASH", Value.RESOURCE_KEY_CLASH);

    private static final Map<String, ErrorCode> constants =
            Map.ofEntries(
                    Map.entry("BAD_REQUEST", BAD_REQUEST),
                    Map.entry("NOT_FOUND", NOT_FOUND),
                    Map.entry("CONFLICT", CONFLICT),
                    Map.entry("FORBIDDEN", FORBIDDEN),
                    Map.entry("UNAUTHORIZED", UNAUTHORIZED),
                    Map.entry("TOKEN_EXPIRED", TOKEN_EXPIRED),
                    Map.entry("TOO_MANY_REQUESTS", TOO_MANY_REQUESTS),
                    Map.entry("INTERNAL_SERVER_ERROR", INTERNAL_SERVER_ERROR),
                    Map.entry("RESOURCE_REQUIRED", RESOURCE_REQUIRED),
                    Map.entry("NOT_SUBSCRIBED", NOT_SUBSCRIBED),
                    Map.entry("RESOURCE_TYPE_ARCHIVED", RESOURCE_TYPE_ARCHIVED),
                    Map.entry("RESOURCE_LIMIT_REACHED", RESOURCE_LIMIT_REACHED),
                    Map.entry("RESOURCE_HIERARCHY_UNSUPPORTED", RESOURCE_HIERARCHY_UNSUPPORTED),
                    Map.entry("IDEMPOTENCY_KEY_REUSED", IDEMPOTENCY_KEY_REUSED),
                    Map.entry("STALE_SET", STALE_SET),
                    Map.entry("RESOURCE_KEY_CLASH", RESOURCE_KEY_CLASH));

    private final String value;
    private final Value variant;

    private ErrorCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ErrorCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ErrorCode of(String value) {
        ErrorCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ErrorCode(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown ErrorCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ErrorCode && Objects.equals(value, ((ErrorCode) o).value);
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
        /** The {@code BAD_REQUEST} constant. */
        BAD_REQUEST,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code CONFLICT} constant. */
        CONFLICT,
        /** The {@code FORBIDDEN} constant. */
        FORBIDDEN,
        /** The {@code UNAUTHORIZED} constant. */
        UNAUTHORIZED,
        /** The {@code TOKEN_EXPIRED} constant. */
        TOKEN_EXPIRED,
        /** The {@code TOO_MANY_REQUESTS} constant. */
        TOO_MANY_REQUESTS,
        /** The {@code INTERNAL_SERVER_ERROR} constant. */
        INTERNAL_SERVER_ERROR,
        /** The {@code RESOURCE_REQUIRED} constant. */
        RESOURCE_REQUIRED,
        /** The {@code NOT_SUBSCRIBED} constant. */
        NOT_SUBSCRIBED,
        /** The {@code RESOURCE_TYPE_ARCHIVED} constant. */
        RESOURCE_TYPE_ARCHIVED,
        /** The {@code RESOURCE_LIMIT_REACHED} constant. */
        RESOURCE_LIMIT_REACHED,
        /** The {@code RESOURCE_HIERARCHY_UNSUPPORTED} constant. */
        RESOURCE_HIERARCHY_UNSUPPORTED,
        /** The {@code IDEMPOTENCY_KEY_REUSED} constant. */
        IDEMPOTENCY_KEY_REUSED,
        /** The {@code STALE_SET} constant. */
        STALE_SET,
        /** The {@code RESOURCE_KEY_CLASH} constant. */
        RESOURCE_KEY_CLASH
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code BAD_REQUEST} constant. */
        BAD_REQUEST,
        /** The {@code NOT_FOUND} constant. */
        NOT_FOUND,
        /** The {@code CONFLICT} constant. */
        CONFLICT,
        /** The {@code FORBIDDEN} constant. */
        FORBIDDEN,
        /** The {@code UNAUTHORIZED} constant. */
        UNAUTHORIZED,
        /** The {@code TOKEN_EXPIRED} constant. */
        TOKEN_EXPIRED,
        /** The {@code TOO_MANY_REQUESTS} constant. */
        TOO_MANY_REQUESTS,
        /** The {@code INTERNAL_SERVER_ERROR} constant. */
        INTERNAL_SERVER_ERROR,
        /** The {@code RESOURCE_REQUIRED} constant. */
        RESOURCE_REQUIRED,
        /** The {@code NOT_SUBSCRIBED} constant. */
        NOT_SUBSCRIBED,
        /** The {@code RESOURCE_TYPE_ARCHIVED} constant. */
        RESOURCE_TYPE_ARCHIVED,
        /** The {@code RESOURCE_LIMIT_REACHED} constant. */
        RESOURCE_LIMIT_REACHED,
        /** The {@code RESOURCE_HIERARCHY_UNSUPPORTED} constant. */
        RESOURCE_HIERARCHY_UNSUPPORTED,
        /** The {@code IDEMPOTENCY_KEY_REUSED} constant. */
        IDEMPOTENCY_KEY_REUSED,
        /** The {@code STALE_SET} constant. */
        STALE_SET,
        /** The {@code RESOURCE_KEY_CLASH} constant. */
        RESOURCE_KEY_CLASH,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
