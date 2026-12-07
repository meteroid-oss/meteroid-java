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
 * The trial a new subscription starts with in place of the chosen offer's: none, or one of its own
 * terms. The offer's grants are given either way. A trial is free.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = SubscriptionTrialInput.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SubscriptionTrialInput.None.class, name = "none"),
    @JsonSubTypes.Type(value = SubscriptionTrialInput.Custom.class, name = "custom")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class SubscriptionTrialInput {

    private SubscriptionTrialInput() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code none} variant.
     *
     * @return whether it is
     */
    public final boolean isNone() {
        return this instanceof None;
    }

    /**
     * This value as the {@code none} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final None asNone() {
        if (this instanceof None) {
            return (None) this;
        }
        throw new IllegalStateException("not the none variant: " + type());
    }

    /**
     * Whether this is the {@code custom} variant.
     *
     * @return whether it is
     */
    public final boolean isCustom() {
        return this instanceof Custom;
    }

    /**
     * This value as the {@code custom} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Custom asCustom() {
        if (this instanceof Custom) {
            return (Custom) this;
        }
        throw new IllegalStateException("not the custom variant: " + type());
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
         * Visits the {@code none} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNone(NoTrial value);

        /**
         * Visits the {@code custom} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustom(CustomTrial value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown SubscriptionTrialInput variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionTrialInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionTrialInput fromJson(String json) {
        return Utils.parse(json, SubscriptionTrialInput.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code none} variant. */
    @JsonTypeName("none")
    public static final class None extends SubscriptionTrialInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NoTrial data;

        private None() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public None(NoTrial data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static None of(NoTrial data) {
            return new None(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "none";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NoTrial data() {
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
            None that = (None) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "None{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitNone(data);
        }
    }

    /** The {@code custom} variant. */
    @JsonTypeName("custom")
    public static final class Custom extends SubscriptionTrialInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomTrial data;

        private Custom() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Custom(CustomTrial data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Custom of(CustomTrial data) {
            return new Custom(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "custom";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomTrial data() {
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
            Custom that = (Custom) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Custom{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustom(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends SubscriptionTrialInput {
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
