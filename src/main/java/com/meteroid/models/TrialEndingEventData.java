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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A subscription's trial ends within 7 days, once per trial end (at its start when it is shorter).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TrialEndingEventData {
    @JsonProperty("billing_start_date")
    private LocalDate billingStartDate;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("first_charge_estimate")
    private FirstChargeEstimate firstChargeEstimate;

    @JsonProperty("has_payment_method")
    private Boolean hasPaymentMethod;

    @JsonProperty("subscription")
    private Subscription subscription;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TrialEndingEventData() {}

    private TrialEndingEventData(Builder builder) {
        this.billingStartDate = builder.billingStartDate;
        this.customer = builder.customer;
        this.endDate = builder.endDate;
        this.firstChargeEstimate = builder.firstChargeEstimate;
        this.hasPaymentMethod = builder.hasPaymentMethod;
        this.subscription = builder.subscription;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TrialEndingEventData}.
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
        builder.billingStartDate = billingStartDate;
        builder.customer = customer;
        builder.endDate = endDate;
        builder.firstChargeEstimate = firstChargeEstimate;
        builder.hasPaymentMethod = hasPaymentMethod;
        builder.subscription = subscription;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When billing starts, the trial converting at its end; absent when its end cancels the
     * subscription, switches plan or waits for a decision.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> billingStartDate() {
        return Optional.ofNullable(billingStartDate);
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
     * The trial's end, exclusive.
     *
     * @return the value, never null
     */
    public LocalDate endDate() {
        return Utils.required(endDate, "end_date");
    }

    /**
     * What the trial's end is estimated to charge first, when it converts.
     *
     * @return the value, empty when unset
     */
    public Optional<FirstChargeEstimate> firstChargeEstimate() {
        return Optional.ofNullable(firstChargeEstimate);
    }

    /**
     * Whether the subscription has a payment method it is charged or invoiced with.
     *
     * @return the value, never null
     */
    public Boolean hasPaymentMethod() {
        return Utils.required(hasPaymentMethod, "has_payment_method");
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
        TrialEndingEventData that = (TrialEndingEventData) o;
        return Objects.equals(billingStartDate, that.billingStartDate)
                && Objects.equals(customer, that.customer)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(firstChargeEstimate, that.firstChargeEstimate)
                && Objects.equals(hasPaymentMethod, that.hasPaymentMethod)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                billingStartDate,
                customer,
                endDate,
                firstChargeEstimate,
                hasPaymentMethod,
                subscription,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TrialEndingEventData{"
                + "billingStartDate="
                + billingStartDate
                + ", customer="
                + customer
                + ", endDate="
                + endDate
                + ", firstChargeEstimate="
                + firstChargeEstimate
                + ", hasPaymentMethod="
                + hasPaymentMethod
                + ", subscription="
                + subscription
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TrialEndingEventData}. */
    public static final class Builder {
        private LocalDate billingStartDate;
        private CustomerRef customer;
        private LocalDate endDate;
        private FirstChargeEstimate firstChargeEstimate;
        private Boolean hasPaymentMethod;
        private Subscription subscription;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When billing starts, the trial converting at its end; absent when its end cancels the
         * subscription, switches plan or waits for a decision.
         *
         * @param billingStartDate the value
         * @return this builder
         */
        public Builder billingStartDate(LocalDate billingStartDate) {
            this.billingStartDate = billingStartDate;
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
         * The trial's end, exclusive.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * What the trial's end is estimated to charge first, when it converts.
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
         * The {@code TrialEndingEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TrialEndingEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(hasPaymentMethod, "has_payment_method");
            Utils.checkRequired(subscription, "subscription");
            return new TrialEndingEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code TrialEndingEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TrialEndingEventData fromJson(String json) {
        return Utils.parse(json, TrialEndingEventData.class);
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
