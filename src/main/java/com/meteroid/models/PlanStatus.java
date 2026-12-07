// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Where a plan is in its life: <code>draft</code>, never published; <code>active</code>, published
 * and sold; <code>inactive</code>, published but off pricing pages and checkout links (no v2 write
 * sets it); <code>archived</code>, no longer sold, its subscriptions keeping it.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class PlanStatus implements ToQueryParam {
    /** The value {@code "draft"}. */
    public static final PlanStatus DRAFT = new PlanStatus("draft", Value.DRAFT);

    /** The value {@code "active"}. */
    public static final PlanStatus ACTIVE = new PlanStatus("active", Value.ACTIVE);

    /** The value {@code "inactive"}. */
    public static final PlanStatus INACTIVE = new PlanStatus("inactive", Value.INACTIVE);

    /** The value {@code "archived"}. */
    public static final PlanStatus ARCHIVED = new PlanStatus("archived", Value.ARCHIVED);

    private static final Map<String, PlanStatus> constants =
            Map.ofEntries(
                    Map.entry("draft", DRAFT),
                    Map.entry("active", ACTIVE),
                    Map.entry("inactive", INACTIVE),
                    Map.entry("archived", ARCHIVED));

    private final String value;
    private final Value variant;

    private PlanStatus(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown PlanStatus holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static PlanStatus of(String value) {
        PlanStatus constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new PlanStatus(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown PlanStatus: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof PlanStatus && Objects.equals(value, ((PlanStatus) o).value);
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
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code INACTIVE} constant. */
        INACTIVE,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code DRAFT} constant. */
        DRAFT,
        /** The {@code ACTIVE} constant. */
        ACTIVE,
        /** The {@code INACTIVE} constant. */
        INACTIVE,
        /** The {@code ARCHIVED} constant. */
        ARCHIVED,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
