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

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionSessionEventData {
    @JsonProperty("comment")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> comment = JsonField.missing();

    @JsonProperty("completed_at")
    private OffsetDateTime completedAt;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("effective_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> effectiveDate = JsonField.missing();

    @JsonProperty("offer_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RetentionOfferKind> offerKind = JsonField.missing();

    @JsonProperty("offer_title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> offerTitle = JsonField.missing();

    @JsonProperty("outcome")
    private RetentionOutcome outcome;

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("session_id")
    private String sessionId;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionSessionEventData() {}

    private RetentionSessionEventData(Builder builder) {
        this.comment = builder.comment;
        this.completedAt = builder.completedAt;
        this.customerId = builder.customerId;
        this.effectiveDate = builder.effectiveDate;
        this.offerKind = builder.offerKind;
        this.offerTitle = builder.offerTitle;
        this.outcome = builder.outcome;
        this.reason = builder.reason;
        this.sessionId = builder.sessionId;
        this.subscriptionId = builder.subscriptionId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionSessionEventData}.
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
        builder.customerId = customerId;
        builder.effectiveDate = effectiveDate;
        builder.offerKind = offerKind;
        builder.offerTitle = offerTitle;
        builder.outcome = outcome;
        builder.reason = reason;
        builder.sessionId = sessionId;
        builder.subscriptionId = subscriptionId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code comment} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> comment() {
        return comment.asOptional();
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
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
    }

    /**
     * When the accepted offer or the cancellation takes effect.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> effectiveDate() {
        return effectiveDate.asOptional();
    }

    /**
     * The offer accepted, or the one declined before cancelling.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RetentionOfferKind> offerKind() {
        return offerKind.asOptional();
    }

    /**
     * The {@code offer_title} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offerTitle() {
        return offerTitle.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * The {@code session_id} property.
     *
     * @return the value, never null
     */
    public String sessionId() {
        return Utils.required(sessionId, "session_id");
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
        RetentionSessionEventData that = (RetentionSessionEventData) o;
        return Objects.equals(comment, that.comment)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(effectiveDate, that.effectiveDate)
                && Objects.equals(offerKind, that.offerKind)
                && Objects.equals(offerTitle, that.offerTitle)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(reason, that.reason)
                && Objects.equals(sessionId, that.sessionId)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                comment,
                completedAt,
                customerId,
                effectiveDate,
                offerKind,
                offerTitle,
                outcome,
                reason,
                sessionId,
                subscriptionId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionSessionEventData{"
                + "comment="
                + comment
                + ", completedAt="
                + completedAt
                + ", customerId="
                + customerId
                + ", effectiveDate="
                + effectiveDate
                + ", offerKind="
                + offerKind
                + ", offerTitle="
                + offerTitle
                + ", outcome="
                + outcome
                + ", reason="
                + reason
                + ", sessionId="
                + sessionId
                + ", subscriptionId="
                + subscriptionId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionSessionEventData}. */
    public static final class Builder {
        private JsonField<String> comment = JsonField.missing();
        private OffsetDateTime completedAt;
        private String customerId;
        private JsonField<LocalDate> effectiveDate = JsonField.missing();
        private JsonField<RetentionOfferKind> offerKind = JsonField.missing();
        private JsonField<String> offerTitle = JsonField.missing();
        private RetentionOutcome outcome;
        private JsonField<String> reason = JsonField.missing();
        private String sessionId;
        private String subscriptionId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code comment} property.
         *
         * @param comment the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder comment(String comment) {
            this.comment = JsonField.ofNullable(comment);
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
         * When the accepted offer or the cancellation takes effect.
         *
         * @param effectiveDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder effectiveDate(LocalDate effectiveDate) {
            this.effectiveDate = JsonField.ofNullable(effectiveDate);
            return this;
        }

        /**
         * The offer accepted, or the one declined before cancelling.
         *
         * @param offerKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offerKind(RetentionOfferKind offerKind) {
            this.offerKind = JsonField.ofNullable(offerKind);
            return this;
        }

        /**
         * The {@code offer_title} property.
         *
         * @param offerTitle the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offerTitle(String offerTitle) {
            this.offerTitle = JsonField.ofNullable(offerTitle);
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
         * The reason the customer picked.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * The {@code session_id} property.
         *
         * @param sessionId the value
         * @return this builder
         */
        public Builder sessionId(String sessionId) {
            this.sessionId = sessionId;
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
         * The {@code RetentionSessionEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionSessionEventData build() {
            Utils.checkRequired(completedAt, "completed_at");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(sessionId, "session_id");
            Utils.checkRequired(subscriptionId, "subscription_id");
            return new RetentionSessionEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionSessionEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionSessionEventData fromJson(String json) {
        return Utils.parse(json, RetentionSessionEventData.class);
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
