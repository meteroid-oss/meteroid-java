// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * The minimum commitment a phase bills.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = PhaseMinimum.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = PhaseMinimum.Kept.class, name = "kept"),
    @JsonSubTypes.Type(value = PhaseMinimum.Ended.class, name = "ended"),
    @JsonSubTypes.Type(value = PhaseMinimum.Amount.class, name = "amount")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class PhaseMinimum {

    private PhaseMinimum() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code kept} variant.
     *
     * @return whether it is
     */
    public final boolean isKept() {
        return this instanceof Kept;
    }

    /**
     * This value as the {@code kept} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Kept asKept() {
        if (this instanceof Kept) {
            return (Kept) this;
        }
        throw new IllegalStateException("not the kept variant: " + type());
    }

    /**
     * Whether this is the {@code ended} variant.
     *
     * @return whether it is
     */
    public final boolean isEnded() {
        return this instanceof Ended;
    }

    /**
     * This value as the {@code ended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Ended asEnded() {
        if (this instanceof Ended) {
            return (Ended) this;
        }
        throw new IllegalStateException("not the ended variant: " + type());
    }

    /**
     * Whether this is the {@code amount} variant.
     *
     * @return whether it is
     */
    public final boolean isAmount() {
        return this instanceof Amount;
    }

    /**
     * This value as the {@code amount} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Amount asAmount() {
        if (this instanceof Amount) {
            return (Amount) this;
        }
        throw new IllegalStateException("not the amount variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code kept} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitKept(PhaseMinimumKeptVariant value);

        /**
         * Visits the {@code ended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEnded(PhaseMinimumEndedVariant value);

        /**
         * Visits the {@code amount} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAmount(PhaseMinimumAmountVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown PhaseMinimum variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code PhaseMinimum}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseMinimum fromJson(String json) {
        return Utils.parse(json, PhaseMinimum.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code kept} variant. */
    @JsonTypeName("kept")
    public static final class Kept extends PhaseMinimum {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PhaseMinimumKeptVariant data;

        private Kept() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Kept(PhaseMinimumKeptVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Kept of(PhaseMinimumKeptVariant data) {
            return new Kept(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "kept";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PhaseMinimumKeptVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Kept that = (Kept) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Kept{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitKept(data);
        }
    }

    /** The {@code ended} variant. */
    @JsonTypeName("ended")
    public static final class Ended extends PhaseMinimum {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PhaseMinimumEndedVariant data;

        private Ended() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Ended(PhaseMinimumEndedVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Ended of(PhaseMinimumEndedVariant data) {
            return new Ended(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "ended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PhaseMinimumEndedVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Ended that = (Ended) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Ended{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEnded(data);
        }
    }

    /** The {@code amount} variant. */
    @JsonTypeName("amount")
    public static final class Amount extends PhaseMinimum {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PhaseMinimumAmountVariant data;

        private Amount() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Amount(PhaseMinimumAmountVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Amount of(PhaseMinimumAmountVariant data) {
            return new Amount(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "amount";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PhaseMinimumAmountVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Amount that = (Amount) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Amount{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAmount(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends PhaseMinimum {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
