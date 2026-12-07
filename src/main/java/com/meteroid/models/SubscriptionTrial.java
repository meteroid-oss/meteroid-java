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
 * The subscription's trial, the free period before it is billed, as recorded at its start; absent
 * when it has none. Lists carry its <code>status</code>, <code>days</code> and dates; the rest is
 * read on a single subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SubscriptionTrial {
    @JsonProperty("at_end")
    private TrialAtEnd atEnd;

    @JsonProperty("billing_start_date")
    private LocalDate billingStartDate;

    @JsonProperty("days")
    private Integer days;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("entitlements_from")
    private PlanRef entitlementsFrom;

    @JsonProperty("first_charge_estimate")
    private FirstChargeEstimate firstChargeEstimate;

    @JsonProperty("has_payment_method")
    private Boolean hasPaymentMethod;

    @JsonProperty("missing_payment_method")
    private TrialMissingPaymentMethod missingPaymentMethod;

    @JsonProperty("offer")
    private OfferRef offer;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("status")
    private TrialStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SubscriptionTrial() {}

    private SubscriptionTrial(Builder builder) {
        this.atEnd = builder.atEnd;
        this.billingStartDate = builder.billingStartDate;
        this.days = builder.days;
        this.endDate = builder.endDate;
        this.endedAt = builder.endedAt;
        this.entitlementsFrom = builder.entitlementsFrom;
        this.firstChargeEstimate = builder.firstChargeEstimate;
        this.hasPaymentMethod = builder.hasPaymentMethod;
        this.missingPaymentMethod = builder.missingPaymentMethod;
        this.offer = builder.offer;
        this.startDate = builder.startDate;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SubscriptionTrial}.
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
        builder.atEnd = atEnd;
        builder.billingStartDate = billingStartDate;
        builder.days = days;
        builder.endDate = endDate;
        builder.endedAt = endedAt;
        builder.entitlementsFrom = entitlementsFrom;
        builder.firstChargeEstimate = firstChargeEstimate;
        builder.hasPaymentMethod = hasPaymentMethod;
        builder.missingPaymentMethod = missingPaymentMethod;
        builder.offer = offer;
        builder.startDate = startDate;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What its end does.
     *
     * @return the value, empty when unset
     */
    public Optional<TrialAtEnd> atEnd() {
        return Optional.ofNullable(atEnd);
    }

    /**
     * The day billing starts when the subscription converts: its end.
     *
     * @return the value, never null
     */
    public LocalDate billingStartDate() {
        return Utils.required(billingStartDate, "billing_start_date");
    }

    /**
     * Its length in days, from its start.
     *
     * @return the value, never null
     */
    public Integer days() {
        return Utils.required(days, "days");
    }

    /**
     * Exclusive: the day after its last.
     *
     * @return the value, never null
     */
    public LocalDate endDate() {
        return Utils.required(endDate, "end_date");
    }

    /**
     * When it ended; absent while it runs.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> endedAt() {
        return Optional.ofNullable(endedAt);
    }

    /**
     * The plan whose entitlements it gives over the subscription's own; none: its own.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanRef> entitlementsFrom() {
        return Optional.ofNullable(entitlementsFrom);
    }

    /**
     * What its end is estimated to charge first, while it runs and converts.
     *
     * @return the value, empty when unset
     */
    public Optional<FirstChargeEstimate> firstChargeEstimate() {
        return Optional.ofNullable(firstChargeEstimate);
    }

    /**
     * Whether the subscription has a payment method it is charged or invoiced with.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> hasPaymentMethod() {
        return Optional.ofNullable(hasPaymentMethod);
    }

    /**
     * What a converting end does if the subscription is charged automatically and has no payment
     * method then.
     *
     * @return the value, empty when unset
     */
    public Optional<TrialMissingPaymentMethod> missingPaymentMethod() {
        return Optional.ofNullable(missingPaymentMethod);
    }

    /**
     * The offer it came from.
     *
     * @return the value, empty when unset
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * Its first day.
     *
     * @return the value, never null
     */
    public LocalDate startDate() {
        return Utils.required(startDate, "start_date");
    }

    /**
     * Where it stands.
     *
     * @return the value, never null
     */
    public TrialStatus status() {
        return Utils.required(status, "status");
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
        SubscriptionTrial that = (SubscriptionTrial) o;
        return Objects.equals(atEnd, that.atEnd)
                && Objects.equals(billingStartDate, that.billingStartDate)
                && Objects.equals(days, that.days)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(entitlementsFrom, that.entitlementsFrom)
                && Objects.equals(firstChargeEstimate, that.firstChargeEstimate)
                && Objects.equals(hasPaymentMethod, that.hasPaymentMethod)
                && Objects.equals(missingPaymentMethod, that.missingPaymentMethod)
                && Objects.equals(offer, that.offer)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                atEnd,
                billingStartDate,
                days,
                endDate,
                endedAt,
                entitlementsFrom,
                firstChargeEstimate,
                hasPaymentMethod,
                missingPaymentMethod,
                offer,
                startDate,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SubscriptionTrial{"
                + "atEnd="
                + atEnd
                + ", billingStartDate="
                + billingStartDate
                + ", days="
                + days
                + ", endDate="
                + endDate
                + ", endedAt="
                + endedAt
                + ", entitlementsFrom="
                + entitlementsFrom
                + ", firstChargeEstimate="
                + firstChargeEstimate
                + ", hasPaymentMethod="
                + hasPaymentMethod
                + ", missingPaymentMethod="
                + missingPaymentMethod
                + ", offer="
                + offer
                + ", startDate="
                + startDate
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SubscriptionTrial}. */
    public static final class Builder {
        private TrialAtEnd atEnd;
        private LocalDate billingStartDate;
        private Integer days;
        private LocalDate endDate;
        private OffsetDateTime endedAt;
        private PlanRef entitlementsFrom;
        private FirstChargeEstimate firstChargeEstimate;
        private Boolean hasPaymentMethod;
        private TrialMissingPaymentMethod missingPaymentMethod;
        private OfferRef offer;
        private LocalDate startDate;
        private TrialStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What its end does.
         *
         * @param atEnd the value
         * @return this builder
         */
        public Builder atEnd(TrialAtEnd atEnd) {
            this.atEnd = atEnd;
            return this;
        }

        /**
         * The day billing starts when the subscription converts: its end.
         *
         * @param billingStartDate the value
         * @return this builder
         */
        public Builder billingStartDate(LocalDate billingStartDate) {
            this.billingStartDate = billingStartDate;
            return this;
        }

        /**
         * Its length in days, from its start.
         *
         * @param days the value
         * @return this builder
         */
        public Builder days(Integer days) {
            this.days = days;
            return this;
        }

        /**
         * Exclusive: the day after its last.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * When it ended; absent while it runs.
         *
         * @param endedAt the value
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * The plan whose entitlements it gives over the subscription's own; none: its own.
         *
         * @param entitlementsFrom the value
         * @return this builder
         */
        public Builder entitlementsFrom(PlanRef entitlementsFrom) {
            this.entitlementsFrom = entitlementsFrom;
            return this;
        }

        /**
         * What its end is estimated to charge first, while it runs and converts.
         *
         * @param firstChargeEstimate the value
         * @return this builder
         */
        public Builder firstChargeEstimate(FirstChargeEstimate firstChargeEstimate) {
            this.firstChargeEstimate = firstChargeEstimate;
            return this;
        }

        /**
         * Whether the subscription has a payment method it is charged or invoiced with.
         *
         * @param hasPaymentMethod the value
         * @return this builder
         */
        public Builder hasPaymentMethod(Boolean hasPaymentMethod) {
            this.hasPaymentMethod = hasPaymentMethod;
            return this;
        }

        /**
         * What a converting end does if the subscription is charged automatically and has no
         * payment method then.
         *
         * @param missingPaymentMethod the value
         * @return this builder
         */
        public Builder missingPaymentMethod(TrialMissingPaymentMethod missingPaymentMethod) {
            this.missingPaymentMethod = missingPaymentMethod;
            return this;
        }

        /**
         * The offer it came from.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * Its first day.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TrialStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it stands.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(TrialStatus.of(status));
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
         * The {@code SubscriptionTrial}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SubscriptionTrial build() {
            Utils.checkRequired(billingStartDate, "billing_start_date");
            Utils.checkRequired(days, "days");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(startDate, "start_date");
            Utils.checkRequired(status, "status");
            return new SubscriptionTrial(this);
        }
    }

    /**
     * Parse {@code json} as {@code SubscriptionTrial}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SubscriptionTrial fromJson(String json) {
        return Utils.parse(json, SubscriptionTrial.class);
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
