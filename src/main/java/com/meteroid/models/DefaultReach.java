// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * Who a feature's default row reaches: <code>held</code>, the customers holding the feature's
 * product (every customer for a feature without one); <code>everyone</code>, every customer,
 * product held or not. Where both reach a customer, the default where held wins.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class DefaultReach implements ToQueryParam {
    /** The value {@code "held"}. */
    public static final DefaultReach HELD = new DefaultReach("held", Value.HELD);

    /** The value {@code "everyone"}. */
    public static final DefaultReach EVERYONE = new DefaultReach("everyone", Value.EVERYONE);

    private static final Map<String, DefaultReach> constants =
            Map.ofEntries(Map.entry("held", HELD), Map.entry("everyone", EVERYONE));

    private final String value;
    private final Value variant;

    private DefaultReach(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown DefaultReach holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static DefaultReach of(String value) {
        DefaultReach constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new DefaultReach(value, Value._UNKNOWN);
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
                    "unknown DefaultReach: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof DefaultReach && Objects.equals(value, ((DefaultReach) o).value);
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
        /** The {@code HELD} constant. */
        HELD,
        /** The {@code EVERYONE} constant. */
        EVERYONE
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code HELD} constant. */
        HELD,
        /** The {@code EVERYONE} constant. */
        EVERYONE,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
