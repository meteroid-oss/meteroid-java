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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer in the portal cancel flow asked to be contacted instead of cancelling: the
 * subscription is kept.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionContactRequestedEventData {
    @JsonProperty("comment")
    private String comment;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("mrr")
    private Money mrr;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("requested_at")
    private OffsetDateTime requestedAt;

    @JsonProperty("retention_offer")
    private RetentionOffer retentionOffer;

    @JsonProperty("session")
    private String session;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionContactRequestedEventData() {}

    private RetentionContactRequestedEventData(Builder builder) {
        this.comment = builder.comment;
        this.customer = builder.customer;
        this.mrr = builder.mrr;
        this.reason = builder.reason;
        this.requestedAt = builder.requestedAt;
        this.retentionOffer = builder.retentionOffer;
        this.session = builder.session;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionContactRequestedEventData}.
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
        builder.comment = comment;
        builder.customer = customer;
        builder.mrr = mrr;
        builder.reason = reason;
        builder.requestedAt = requestedAt;
        builder.retentionOffer = retentionOffer;
        builder.session = session;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> comment() {
        return Optional.ofNullable(comment);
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
     * The subscription's monthly recurring revenue when the contact was requested.
     *
     * @return the value, never null
     */
    public Money mrr() {
        return Utils.required(mrr, "mrr");
    }

    /**
     * The reason the customer picked.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * The {@code requested_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime requestedAt() {
        return Utils.required(requestedAt, "requested_at");
    }

    /**
     * The contact offer the customer took, as shown.
     *
     * @return the value, never null
     */
    public RetentionOffer retentionOffer() {
        return Utils.required(retentionOffer, "retention_offer");
    }

    /**
     * The cancel flow's session.
     *
     * @return the value, never null
     */
    public String session() {
        return Utils.required(session, "session");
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
        RetentionContactRequestedEventData that = (RetentionContactRequestedEventData) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(customer, that.customer)
                && Objects.equals(mrr, that.mrr)
                && Objects.equals(reason, that.reason)
                && Objects.equals(requestedAt, that.requestedAt)
                && Objects.equals(retentionOffer, that.retentionOffer)
                && Objects.equals(session, that.session)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment,
                customer,
                mrr,
                reason,
                requestedAt,
                retentionOffer,
                session,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionContactRequestedEventData{"
                + "comment="
                + comment
                + ", customer="
                + customer
                + ", mrr="
                + mrr
                + ", reason="
                + reason
                + ", requestedAt="
                + requestedAt
                + ", retentionOffer="
                + retentionOffer
                + ", session="
                + session
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionContactRequestedEventData}. */
    public static final class Builder {
        private String comment;
        private CustomerRef customer;
        private Money mrr;
        private String reason;
        private OffsetDateTime requestedAt;
        private RetentionOffer retentionOffer;
        private String session;
        private Subscription subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = comment;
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
         * The subscription's monthly recurring revenue when the contact was requested.
         *
         * @param mrr the value
         * @return this builder
         */
        public Builder mrr(Money mrr) {
            this.mrr = mrr;
            return this;
        }

        /**
         * The reason the customer picked.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The {@code requested_at} property.
         *
         * @param requestedAt the value
         * @return this builder
         */
        public Builder requestedAt(OffsetDateTime requestedAt) {
            this.requestedAt = requestedAt;
            return this;
        }

        /**
         * The contact offer the customer took, as shown.
         *
         * @param retentionOffer the value
         * @return this builder
         */
        public Builder retentionOffer(RetentionOffer retentionOffer) {
            this.retentionOffer = retentionOffer;
            return this;
        }

        /**
         * The cancel flow's session.
         *
         * @param session the value
         * @return this builder
         */
        public Builder session(String session) {
            this.session = session;
            return this;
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
         * The {@code RetentionContactRequestedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionContactRequestedEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(mrr, "mrr");
            Utils.checkRequired(requestedAt, "requested_at");
            Utils.checkRequired(retentionOffer, "retention_offer");
            Utils.checkRequired(session, "session");
            Utils.checkRequired(subscription, "subscription");
            return new RetentionContactRequestedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionContactRequestedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionContactRequestedEventData fromJson(String json) {
        return Utils.parse(json, RetentionContactRequestedEventData.class);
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
