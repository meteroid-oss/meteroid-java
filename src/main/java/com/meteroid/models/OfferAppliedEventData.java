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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An offer was applied to a subscription: its plan's start offer or a catalog offer at its
 * creation, one a coupon's code, the cancel flow or a signed quote gives, or one applied to the
 * running subscription. Sent once per application.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferAppliedEventData {
    @JsonProperty("applied_at")
    private OffsetDateTime appliedAt;

    @JsonProperty("coupon")
    private CouponRef coupon;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("grants")
    private List<SubscriptionGrant> grants;

    @JsonProperty("offer")
    private OfferRef offer;

    @JsonProperty("source")
    private OfferGrantSourceType source;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferAppliedEventData() {}

    private OfferAppliedEventData(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.coupon = builder.coupon;
        this.customer = builder.customer;
        this.grants = Utils.copyList(builder.grants);
        this.offer = builder.offer;
        this.source = builder.source;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferAppliedEventData}.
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
        builder.appliedAt = appliedAt;
        builder.coupon = coupon;
        builder.customer = customer;
        builder.grants = Utils.mutableList(grants);
        builder.offer = offer;
        builder.source = source;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code applied_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime appliedAt() {
        return Utils.required(appliedAt, "applied_at");
    }

    /**
     * The coupon whose code gave it.
     *
     * @return the value, empty when unset
     */
    public Optional<CouponRef> coupon() {
        return Optional.ofNullable(coupon);
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The grants it gives, as the subscription's <code>grants</code> read them.
     *
     * @return the value, never null
     */
    public List<SubscriptionGrant> grants() {
        return Utils.required(grants, "grants");
    }

    /**
     * The offer applied.
     *
     * @return the value, never null
     */
    public OfferRef offer() {
        return Utils.required(offer, "offer");
    }

    /**
     * How it came to the subscription.
     *
     * @return the value, never null
     */
    public OfferGrantSourceType source() {
        return Utils.required(source, "source");
    }

    /**
     * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
     *
     * @return the value, never null
     */
    public Subscription subscription() {
        return Utils.required(subscription, "subscription");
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
        OfferAppliedEventData that = (OfferAppliedEventData) o;
        return Objects.equals(appliedAt, that.appliedAt)
                && Objects.equals(coupon, that.coupon)
                && Objects.equals(customer, that.customer)
                && Objects.equals(grants, that.grants)
                && Objects.equals(offer, that.offer)
                && Objects.equals(source, that.source)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                coupon,
                customer,
                grants,
                offer,
                source,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferAppliedEventData{"
                + "appliedAt="
                + appliedAt
                + ", coupon="
                + coupon
                + ", customer="
                + customer
                + ", grants="
                + grants
                + ", offer="
                + offer
                + ", source="
                + source
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferAppliedEventData}. */
    public static final class Builder {
        private OffsetDateTime appliedAt;
        private CouponRef coupon;
        private CustomerRef customer;
        private List<SubscriptionGrant> grants;
        private OfferRef offer;
        private OfferGrantSourceType source;
        private Subscription subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code applied_at} property.
         *
         * @param appliedAt the value
         * @return this builder
         */
        public Builder appliedAt(OffsetDateTime appliedAt) {
            this.appliedAt = appliedAt;
            return this;
        }

        /**
         * The coupon whose code gave it.
         *
         * @param coupon the value
         * @return this builder
         */
        public Builder coupon(CouponRef coupon) {
            this.coupon = coupon;
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The grants it gives, as the subscription's <code>grants</code> read them.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<SubscriptionGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(SubscriptionGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The offer applied.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * How it came to the subscription.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(OfferGrantSourceType source) {
            this.source = source;
            return this;
        }

        /**
         * How it came to the subscription.
         *
         * @param source the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder source(String source) {
            return source(OfferGrantSourceType.of(source));
        }

        /**
         * The subscription, as <code>GET /subscriptions/{id}</code> reads it.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(Subscription subscription) {
            this.subscription = subscription;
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
         * The {@code OfferAppliedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferAppliedEventData build() {
            Utils.checkRequired(appliedAt, "applied_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(offer, "offer");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(subscription, "subscription");
            return new OfferAppliedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferAppliedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferAppliedEventData fromJson(String json) {
        return Utils.parse(json, OfferAppliedEventData.class);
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
