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
 * The floor on what a new subscription is billed each period: its plan's (<code>plan</code>), none
 * (<code>none</code>), or its own (<code>custom</code>, Enterprise).
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = SubscriptionMinimumInput.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SubscriptionMinimumInput.Plan.class, name = "plan"),
    @JsonSubTypes.Type(value = SubscriptionMinimumInput.None.class, name = "none"),
    @JsonSubTypes.Type(value = SubscriptionMinimumInput.Custom.class, name = "custom")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class SubscriptionMinimumInput {

    private SubscriptionMinimumInput() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code plan} variant.
     *
     * @return whether it is
     */
    public final boolean isPlan() {
        return this instanceof Plan;
    }

    /**
     * This value as the {@code plan} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Plan asPlan() {
        if (this instanceof Plan) {
            return (Plan) this;
        }
        throw new IllegalStateException("not the plan variant: " + type());
    }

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
         * Visits the {@code plan} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlan(MinimumOfThePlan value);

        /**
         * Visits the {@code none} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNone(NoMinimum value);

        /**
         * Visits the {@code custom} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustom(CustomMinimum value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown SubscriptionMinimumInput variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionMinimumInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionMinimumInput fromJson(String json) {
        return Utils.parse(json, SubscriptionMinimumInput.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code plan} variant. */
    @JsonTypeName("plan")
    public static final class Plan extends SubscriptionMinimumInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MinimumOfThePlan data;

        private Plan() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Plan(MinimumOfThePlan data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Plan of(MinimumOfThePlan data) {
            return new Plan(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plan";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MinimumOfThePlan data() {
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
            Plan that = (Plan) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Plan{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlan(data);
        }
    }

    /** The {@code none} variant. */
    @JsonTypeName("none")
    public static final class None extends SubscriptionMinimumInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NoMinimum data;

        private None() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public None(NoMinimum data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static None of(NoMinimum data) {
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
        public NoMinimum data() {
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
    public static final class Custom extends SubscriptionMinimumInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomMinimum data;

        private Custom() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Custom(CustomMinimum data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Custom of(CustomMinimum data) {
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
        public CustomMinimum data() {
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
    public static final class Unrecognized extends SubscriptionMinimumInput {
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
