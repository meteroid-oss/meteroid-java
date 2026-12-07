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
 * What a new subscription is given beside its plan: the plan's start offer, none, or a catalog
 * offer. Left out: the plan's start offer, nothing when the customer already had it. Its trial is
 * the offer's unless <code>trial</code> asks none or its own.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = SubscriptionOfferInput.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = SubscriptionOfferInput.Plan.class, name = "plan"),
    @JsonSubTypes.Type(value = SubscriptionOfferInput.None.class, name = "none"),
    @JsonSubTypes.Type(value = SubscriptionOfferInput.Offer.class, name = "offer")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class SubscriptionOfferInput {

    private SubscriptionOfferInput() {}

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
     * Whether this is the {@code offer} variant.
     *
     * @return whether it is
     */
    public final boolean isOffer() {
        return this instanceof Offer;
    }

    /**
     * This value as the {@code offer} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Offer asOffer() {
        if (this instanceof Offer) {
            return (Offer) this;
        }
        throw new IllegalStateException("not the offer variant: " + type());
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
        R visitPlan(OfferOfThePlan value);

        /**
         * Visits the {@code none} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitNone(NoOffer value);

        /**
         * Visits the {@code offer} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOffer(NamedOffer value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown SubscriptionOfferInput variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionOfferInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionOfferInput fromJson(String json) {
        return Utils.parse(json, SubscriptionOfferInput.class);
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
    public static final class Plan extends SubscriptionOfferInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferOfThePlan data;

        private Plan() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Plan(OfferOfThePlan data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Plan of(OfferOfThePlan data) {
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
        public OfferOfThePlan data() {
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
    public static final class None extends SubscriptionOfferInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NoOffer data;

        private None() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public None(NoOffer data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static None of(NoOffer data) {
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
        public NoOffer data() {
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

    /** The {@code offer} variant. */
    @JsonTypeName("offer")
    public static final class Offer extends SubscriptionOfferInput {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private NamedOffer data;

        private Offer() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Offer(NamedOffer data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Offer of(NamedOffer data) {
            return new Offer(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "offer";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public NamedOffer data() {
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
            Offer that = (Offer) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Offer{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOffer(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends SubscriptionOfferInput {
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
