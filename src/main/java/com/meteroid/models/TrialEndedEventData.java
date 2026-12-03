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

/**
 * A subscription's trial ended, and how; sent again when an outcome awaiting a payment or a
 * decision resolves.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrialEndedEventData {
    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("outcome")
    private TrialEndOutcome outcome;

    @JsonProperty("subscription_id")
    private String subscriptionId;

    @JsonProperty("trial_end")
    private LocalDate trialEnd;

    @JsonProperty("trial_offer_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> trialOfferId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrialEndedEventData() {}

    private TrialEndedEventData(Builder builder) {
        this.customerId = builder.customerId;
        this.endedAt = builder.endedAt;
        this.outcome = builder.outcome;
        this.subscriptionId = builder.subscriptionId;
        this.trialEnd = builder.trialEnd;
        this.trialOfferId = builder.trialOfferId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrialEndedEventData}.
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
        builder.outcome = outcome;
        builder.subscriptionId = subscriptionId;
        builder.trialEnd = trialEnd;
        builder.trialOfferId = trialOfferId;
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
     * The {@code outcome} property.
     *
     * @return the value, never null
     */
    public TrialEndOutcome outcome() {
        return Utils.required(outcome, "outcome");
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
     * The trial's end, exclusive.
     *
     * @return the value, never null
     */
    public LocalDate trialEnd() {
        return Utils.required(trialEnd, "trial_end");
    }

    /**
     * The trial offer it was redeemed from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> trialOfferId() {
        return trialOfferId.asOptional();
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
        TrialEndedEventData that = (TrialEndedEventData) o;
        return Objects.equals(customerId, that.customerId)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(outcome, that.outcome)
                && Objects.equals(subscriptionId, that.subscriptionId)
                && Objects.equals(trialEnd, that.trialEnd)
                && Objects.equals(trialOfferId, that.trialOfferId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customerId,
                endedAt,
                outcome,
                subscriptionId,
                trialEnd,
                trialOfferId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrialEndedEventData{"
                + "customerId="
                + customerId
                + ", endedAt="
                + endedAt
                + ", outcome="
                + outcome
                + ", subscriptionId="
                + subscriptionId
                + ", trialEnd="
                + trialEnd
                + ", trialOfferId="
                + trialOfferId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrialEndedEventData}. */
    public static final class Builder {
        private String customerId;
        private OffsetDateTime endedAt;
        private TrialEndOutcome outcome;
        private String subscriptionId;
        private LocalDate trialEnd;
        private JsonField<String> trialOfferId = JsonField.missing();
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
         * The {@code outcome} property.
         *
         * @param outcome the value
         * @return this builder
         */
        public Builder outcome(TrialEndOutcome outcome) {
            this.outcome = outcome;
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
         * The trial's end, exclusive.
         *
         * @param trialEnd the value
         * @return this builder
         */
        public Builder trialEnd(LocalDate trialEnd) {
            this.trialEnd = trialEnd;
            return this;
        }

        /**
         * The trial offer it was redeemed from.
         *
         * @param trialOfferId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trialOfferId(String trialOfferId) {
            this.trialOfferId = JsonField.ofNullable(trialOfferId);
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
         * The {@code TrialEndedEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrialEndedEventData build() {
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(endedAt, "ended_at");
            Utils.checkRequired(outcome, "outcome");
            Utils.checkRequired(subscriptionId, "subscription_id");
            Utils.checkRequired(trialEnd, "trial_end");
            return new TrialEndedEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrialEndedEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialEndedEventData fromJson(String json) {
        return Utils.parse(json, TrialEndedEventData.class);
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
