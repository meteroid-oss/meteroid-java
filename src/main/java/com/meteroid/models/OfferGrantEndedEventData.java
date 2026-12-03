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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A grant of an offer applied to a subscription ended: its window over, or before it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferGrantEndedEventData {
    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("grant_id")
    private String grantId;

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferGrantType> kind = JsonField.missing();

    @JsonProperty("offer_id")
    private String offerId;

    @JsonProperty("reason")
    private OfferGrantEndReason reason;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferGrantEndedEventData() {}

    private OfferGrantEndedEventData(Builder builder) {
        this.customerId = builder.customerId;
        this.endedAt = builder.endedAt;
        this.grantId = builder.grantId;
        this.kind = builder.kind;
        this.offerId = builder.offerId;
        this.reason = builder.reason;
        this.subscriptionId = builder.subscriptionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferGrantEndedEventData}.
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
        builder.customerId = customerId;
        builder.endedAt = endedAt;
        builder.grantId = grantId;
        builder.kind = kind;
        builder.offerId = offerId;
        builder.reason = reason;
        builder.subscriptionId = subscriptionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code ended_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime endedAt() {
        return Utils.required(endedAt, "ended_at");
    }

    /**
     * The {@code grant_id} property.
     *
     * @return the value, never null
     */
    public String grantId() {
        return Utils.required(grantId, "grant_id");
    }

    /**
     * What it gave; absent for a kind this version does not know.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferGrantType> kind() {
        return kind.asOptional();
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
     * The {@code reason} property.
     *
     * @return the value, never null
     */
    public OfferGrantEndReason reason() {
        return Utils.required(reason, "reason");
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
        OfferGrantEndedEventData that = (OfferGrantEndedEventData) o;
        return Objects.equals(customerId, that.customerId)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(grantId, that.grantId)
                && Objects.equals(kind, that.kind)
                && Objects.equals(offerId, that.offerId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customerId,
                endedAt,
                grantId,
                kind,
                offerId,
                reason,
                subscriptionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferGrantEndedEventData{"
                + "customerId="
                + customerId
                + ", endedAt="
                + endedAt
                + ", grantId="
                + grantId
                + ", kind="
                + kind
                + ", offerId="
                + offerId
                + ", reason="
                + reason
                + ", subscriptionId="
                + subscriptionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferGrantEndedEventData}. */
    public static final class Builder {
        private String customerId;
        private OffsetDateTime endedAt;
        private String grantId;
        private JsonField<OfferGrantType> kind = JsonField.missing();
        private String offerId;
        private OfferGrantEndReason reason;
        private String subscriptionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code ended_at} property.
         *
         * @param endedAt the value
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * The {@code grant_id} property.
         *
         * @param grantId the value
         * @return this builder
         */
        public Builder grantId(String grantId) {
            this.grantId = grantId;
            return this;
        }

        /**
         * What it gave; absent for a kind this version does not know.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(OfferGrantType kind) {
            this.kind = JsonField.ofNullable(kind);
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
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(OfferGrantEndReason reason) {
            this.reason = reason;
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
         * The {@code OfferGrantEndedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferGrantEndedEventData build() {
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(endedAt, "ended_at");
            Utils.checkRequired(grantId, "grant_id");
            Utils.checkRequired(offerId, "offer_id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(subscriptionId, "subscription_id");
            return new OfferGrantEndedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferGrantEndedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferGrantEndedEventData fromJson(String json) {
        return Utils.parse(json, OfferGrantEndedEventData.class);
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
