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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer finished the portal cancel flow: kept by an offer, asking to be contacted, or
 * cancelled.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionSessionCompletedEventData {
    @JsonProperty("comment")
    private String comment;

    @JsonProperty("completed_at")
    private OffsetDateTime completedAt;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("effective_date")
    private LocalDate effectiveDate;

    @JsonProperty("outcome")
    private RetentionOutcome outcome;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("retention_offer")
    private RetentionOffer retentionOffer;

    @JsonProperty("session")
    private String session;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionSessionCompletedEventData() {}

    private RetentionSessionCompletedEventData(Builder builder) {
        this.comment = builder.comment;
        this.completedAt = builder.completedAt;
        this.customer = builder.customer;
        this.effectiveDate = builder.effectiveDate;
        this.outcome = builder.outcome;
        this.reason = builder.reason;
        this.retentionOffer = builder.retentionOffer;
        this.session = builder.session;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionSessionCompletedEventData}.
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
        builder.completedAt = completedAt;
        builder.customer = customer;
        builder.effectiveDate = effectiveDate;
        builder.outcome = outcome;
        builder.reason = reason;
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
     * The {@code completed_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime completedAt() {
        return Utils.required(completedAt, "completed_at");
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
     * When the accepted offer or the cancellation takes effect.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> effectiveDate() {
        return Optional.ofNullable(effectiveDate);
    }

    /**
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public RetentionOutcome outcome() {
        return Utils.required(outcome, "outcome");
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
     * The cancel flow's offer accepted, or the one declined before cancelling.
     *
     * @return the value, empty when unset
     */
    public Optional<RetentionOffer> retentionOffer() {
        return Optional.ofNullable(retentionOffer);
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
        RetentionSessionCompletedEventData that = (RetentionSessionCompletedEventData) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(customer, that.customer)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(reason, that.reason)
                && Objects.equals(retentionOffer, that.retentionOffer)
                && Objects.equals(session, that.session)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment,
                completedAt,
                customer,
                effectiveDate,
                outcome,
                reason,
                retentionOffer,
                session,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionSessionCompletedEventData{"
                + "comment="
                + comment
                + ", completedAt="
                + completedAt
                + ", customer="
                + customer
                + ", effectiveDate="
                + effectiveDate
                + ", outcome="
                + outcome
                + ", reason="
                + reason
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

    /** Builds {@link RetentionSessionCompletedEventData}. */
    public static final class Builder {
        private String comment;
        private OffsetDateTime completedAt;
        private CustomerRef customer;
        private LocalDate effectiveDate;
        private RetentionOutcome outcome;
        private String reason;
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
         * The {@code completed_at} property.
         *
         * @param completedAt the value
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = completedAt;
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
         * When the accepted offer or the cancellation takes effect.
         *
         * @param effectiveDate the value
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = effectiveDate;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(RetentionOutcome outcome) {
            this.outcome = outcome;
            return this;
        }

        /**
         * The {@code outcome} property.
         *
         * @param outcome the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder outcome(String outcome) {
            return outcome(RetentionOutcome.of(outcome));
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
         * The cancel flow's offer accepted, or the one declined before cancelling.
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
         * The {@code RetentionSessionCompletedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionSessionCompletedEventData build() {
            Utils.checkRequired(completedAt, "completed_at");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(session, "session");
            Utils.checkRequired(subscription, "subscription");
            return new RetentionSessionCompletedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionSessionCompletedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionSessionCompletedEventData fromJson(String json) {
        return Utils.parse(json, RetentionSessionCompletedEventData.class);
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
