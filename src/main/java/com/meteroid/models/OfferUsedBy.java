// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * What gives the offer: the plans naming it as their start offer, the coupons whose code gives it;
 * and how many subscriptions were given it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferUsedBy {
    @JsonProperty("coupons")
    private List<CouponRef> coupons;

    @JsonProperty("plans")
    private List<PlanRef> plans;

    @JsonProperty("subscriptions")
    private Long subscriptions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferUsedBy() {}

    private OfferUsedBy(Builder builder) {
        this.coupons = Utils.copyList(builder.coupons);
        this.plans = Utils.copyList(builder.plans);
        this.subscriptions = builder.subscriptions;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferUsedBy}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.coupons = Utils.mutableList(coupons);
        builder.plans = Utils.mutableList(plans);
        builder.subscriptions = subscriptions;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code coupons} property.
     *
     * @return the value, never null
     */
    public List<CouponRef> coupons() {
        return Utils.required(coupons, "coupons");
    }

    /**
     * The {@code plans} property.
     *
     * @return the value, never null
     */
    public List<PlanRef> plans() {
        return Utils.required(plans, "plans");
    }

    /**
     * Subscriptions given it, those that never started aside.
     *
     * @return the value, never null
     */
    public Long subscriptions() {
        return Utils.required(subscriptions, "subscriptions");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        OfferUsedBy that = (OfferUsedBy) o;
        return Objects.equals(coupons, that.coupons)
                && Objects.equals(plans, that.plans)
                && Objects.equals(subscriptions, that.subscriptions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(coupons, plans, subscriptions, additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferUsedBy{"
                + "coupons="
                + coupons
                + ", plans="
                + plans
                + ", subscriptions="
                + subscriptions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferUsedBy}. */
    public static final class Builder {
        private List<CouponRef> coupons;
        private List<PlanRef> plans;
        private Long subscriptions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code coupons} property.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<CouponRef> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(CouponRef item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
        }

        /**
         * The {@code plans} property.
         *
         * @param plans the value
         * @return this builder
         */
        public Builder plans(List<PlanRef> plans) {
            this.plans = Utils.mutableList(plans);
            return this;
        }

        /**
         * Adds an item to {@code plans}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPlansItem(PlanRef item) {
            if (this.plans == null) {
                this.plans = new ArrayList<>();
            }
            this.plans.add(item);
            return this;
        }

        /**
         * Subscriptions given it, those that never started aside.
         *
         * @param subscriptions the value
         * @return this builder
         */
        public Builder subscriptions(Long subscriptions) {
            this.subscriptions = subscriptions;
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code OfferUsedBy}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferUsedBy build() {
            Utils.checkRequired(coupons, "coupons");
            Utils.checkRequired(plans, "plans");
            Utils.checkRequired(subscriptions, "subscriptions");
            return new OfferUsedBy(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferUsedBy}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferUsedBy fromJson(String json) {
        return Utils.parse(json, OfferUsedBy.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
