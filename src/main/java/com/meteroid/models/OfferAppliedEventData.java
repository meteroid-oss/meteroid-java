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
import com.meteroid.internal.JsonField;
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
 * An offer was applied to a subscription: at its creation, from a coupon, or later.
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

    @JsonProperty("coupon_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> couponId = JsonField.missing();

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("grant_ids")
    private List<String> grantIds;

    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("source")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferApplicationSource> source = JsonField.missing();

    @JsonProperty("subscription_id")
    private String subscriptionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferAppliedEventData() {}

    private OfferAppliedEventData(Builder builder) {
        this.appliedAt = builder.appliedAt;
        this.couponId = builder.couponId;
        this.customerId = builder.customerId;
        this.grantIds = Utils.copyList(builder.grantIds);
        this.offerId = builder.offerId;
        this.source = builder.source;
        this.subscriptionId = builder.subscriptionId;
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
        builder.couponId = couponId;
        builder.customerId = customerId;
        builder.grantIds = Utils.mutableList(grantIds);
        builder.offerId = offerId;
        builder.source = source;
        builder.subscriptionId = subscriptionId;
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
     * @return the value, empty when unset or null
     */
    public Optional<String> couponId() {
        return couponId.asOptional();
    }

    /**
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
    }

    /**
     * The grants it gives.
     *
     * @return the value, never null
     */
    public List<String> grantIds() {
        return Utils.required(grantIds, "grant_ids");
    }

    /**
     * The {@code offer_id} property.
     *
     * @return the value, never null
     */
    public String offerId() {
        return Utils.required(offerId, "offer_id");
    }

    /**
     * Absent for a source this version does not know.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferApplicationSource> source() {
        return source.asOptional();
    }

    /**
     * The {@code subscription_id} property.
     *
     * @return the value, never null
     */
    public String subscriptionId() {
        return Utils.required(subscriptionId, "subscription_id");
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
                && Objects.equals(couponId, that.couponId)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(grantIds, that.grantIds)
                && Objects.equals(offerId, that.offerId)
                && Objects.equals(source, that.source)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliedAt,
                couponId,
                customerId,
                grantIds,
                offerId,
                source,
                subscriptionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferAppliedEventData{"
                + "appliedAt="
                + appliedAt
                + ", couponId="
                + couponId
                + ", customerId="
                + customerId
                + ", grantIds="
                + grantIds
                + ", offerId="
                + offerId
                + ", source="
                + source
                + ", subscriptionId="
                + subscriptionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferAppliedEventData}. */
    public static final class Builder {
        private OffsetDateTime appliedAt;
        private JsonField<String> couponId = JsonField.missing();
        private String customerId;
        private List<String> grantIds;
        private String offerId;
        private JsonField<OfferApplicationSource> source = JsonField.missing();
        private String subscriptionId;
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
         * @param couponId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder couponId(String couponId) {
            this.couponId = JsonField.ofNullable(couponId);
            return this;
        }

        /**
         * The {@code customer_id} property.
         *
         * @param customerId the value
         * @return this builder
         */
        public Builder customerId(String customerId) {
            this.customerId = customerId;
            return this;
        }

        /**
         * The grants it gives.
         *
         * @param grantIds the value
         * @return this builder
         */
        public Builder grantIds(List<String> grantIds) {
            this.grantIds = Utils.mutableList(grantIds);
            return this;
        }

        /**
         * Adds an item to {@code grant_ids}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantIdsItem(String item) {
            if (this.grantIds == null) {
                this.grantIds = new ArrayList<>();
            }
            this.grantIds.add(item);
            return this;
        }

        /**
         * The {@code offer_id} property.
         *
         * @param offerId the value
         * @return this builder
         */
        public Builder offerId(String offerId) {
            this.offerId = offerId;
            return this;
        }

        /**
         * Absent for a source this version does not know.
         *
         * @param source the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder source(OfferApplicationSource source) {
            this.source = JsonField.ofNullable(source);
            return this;
        }

        /**
         * The {@code subscription_id} property.
         *
         * @param subscriptionId the value
         * @return this builder
         */
        public Builder subscriptionId(String subscriptionId) {
            this.subscriptionId = subscriptionId;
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
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(grantIds, "grant_ids");
            Utils.checkRequired(offerId, "offer_id");
            Utils.checkRequired(subscriptionId, "subscription_id");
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
