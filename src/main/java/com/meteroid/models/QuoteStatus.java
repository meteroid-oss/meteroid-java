// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where the quote is: <code>draft</code> being written; <code>pending</code> sent, waiting for its
 * signatures; <code>accepted</code> signed; <code>declined</code> by the customer; <code>expired
 * </code> unsigned past its expiry; <code>cancelled</code> withdrawn.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class QuoteStatus implements ToQueryParam {
    /** The value {@code "draft"}. */
    public static final QuoteStatus DRAFT = new QuoteStatus("draft", Value.DRAFT);

    /** The value {@code "pending"}. */
    public static final QuoteStatus PENDING = new QuoteStatus("pending", Value.PENDING);

    /** The value {@code "accepted"}. */
    public static final QuoteStatus ACCEPTED = new QuoteStatus("accepted", Value.ACCEPTED);

    /** The value {@code "declined"}. */
    public static final QuoteStatus DECLINED = new QuoteStatus("declined", Value.DECLINED);

    /** The value {@code "expired"}. */
    public static final QuoteStatus EXPIRED = new QuoteStatus("expired", Value.EXPIRED);

    /** The value {@code "cancelled"}. */
    public static final QuoteStatus CANCELLED = new QuoteStatus("cancelled", Value.CANCELLED);

    private static final Map<String, QuoteStatus> constants =
            Map.ofEntries(
                    Map.entry("draft", DRAFT),
                    Map.entry("pending", PENDING),
                    Map.entry("accepted", ACCEPTED),
                    Map.entry("declined", DECLINED),
                    Map.entry("expired", EXPIRED),
                    Map.entry("cancelled", CANCELLED));

    private final String value;
    private final Value variant;

    private QuoteStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QuoteStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QuoteStatus of(String value) {
        QuoteStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QuoteStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown QuoteStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QuoteStatus && Objects.equals(value, ((QuoteStatus) o).value);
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
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code DECLINED} constant. */
        DECLINED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code ACCEPTED} constant. */
        ACCEPTED,
        /** The {@code DECLINED} constant. */
        DECLINED,
        /** The {@code EXPIRED} constant. */
        EXPIRED,
        /** The {@code CANCELLED} constant. */
        CANCELLED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
