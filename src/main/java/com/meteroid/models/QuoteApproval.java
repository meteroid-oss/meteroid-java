// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Whether the quote needs an approval before it is sent: <code>not_required</code>, <code>pending
 * </code>, <code>approved</code>, <code>rejected</code>.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class QuoteApproval implements ToQueryParam {
    /** The value {@code "not_required"}. */
    public static final QuoteApproval NOT_REQUIRED =
            new QuoteApproval("not_required", Value.NOT_REQUIRED);

    /** The value {@code "pending"}. */
    public static final QuoteApproval PENDING = new QuoteApproval("pending", Value.PENDING);

    /** The value {@code "approved"}. */
    public static final QuoteApproval APPROVED = new QuoteApproval("approved", Value.APPROVED);

    /** The value {@code "rejected"}. */
    public static final QuoteApproval REJECTED = new QuoteApproval("rejected", Value.REJECTED);

    private static final Map<String, QuoteApproval> constants =
            Map.ofEntries(
                    Map.entry("not_required", NOT_REQUIRED),
                    Map.entry("pending", PENDING),
                    Map.entry("approved", APPROVED),
                    Map.entry("rejected", REJECTED));

    private final String value;
    private final Value variant;

    private QuoteApproval(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown QuoteApproval holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static QuoteApproval of(String value) {
        QuoteApproval constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new QuoteApproval(value, Value._UNKNOWN);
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
                    "unknown QuoteApproval: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof QuoteApproval && Objects.equals(value, ((QuoteApproval) o).value);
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
        /** The {@code NOT_REQUIRED} constant. */
        NOT_REQUIRED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code APPROVED} constant. */
        APPROVED,
        /** The {@code REJECTED} constant. */
        REJECTED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code NOT_REQUIRED} constant. */
        NOT_REQUIRED,
        /** The {@code PENDING} constant. */
        PENDING,
        /** The {@code APPROVED} constant. */
        APPROVED,
        /** The {@code REJECTED} constant. */
        REJECTED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
