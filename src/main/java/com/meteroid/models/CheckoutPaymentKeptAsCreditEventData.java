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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A self-serve checkout was paid but its subscription could not be created (its resource was sold
 * meanwhile, or is no longer the customer's): the payment is kept as the customer's credit and the
 * session is cancelled.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckoutPaymentKeptAsCreditEventData {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("checkout_session")
    private CheckoutSession checkoutSession;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("payment")
    private String payment;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resource")
    private ResourceRef resource;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckoutPaymentKeptAsCreditEventData() {}

    private CheckoutPaymentKeptAsCreditEventData(Builder builder) {
        this.amount = builder.amount;
        this.checkoutSession = builder.checkoutSession;
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.payment = builder.payment;
        this.plan = builder.plan;
        this.reason = builder.reason;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckoutPaymentKeptAsCreditEventData}.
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
        builder.amount = amount;
        builder.checkoutSession = checkoutSession;
        builder.currency = currency;
        builder.customer = customer;
        builder.payment = payment;
        builder.plan = plan;
        builder.reason = reason;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credited to the customer, in minor units of <code>currency</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The checkout session, cancelled, as <code>GET /checkout-sessions/{id}</code> reads it.
     *
     * @return the value, never null
     */
    public CheckoutSession checkoutSession() {
        return Utils.required(checkoutSession, "checkout_session");
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * The payment kept as credit.
     *
     * @return the value, never null
     */
    public String payment() {
        return Utils.required(payment, "payment");
    }

    /**
     * The plan the session sold, with its version.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanRef> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * Why the subscription was refused.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * The resource the subscription was for; absent for the whole customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceRef> resource() {
        return Optional.ofNullable(resource);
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
        CheckoutPaymentKeptAsCreditEventData that = (CheckoutPaymentKeptAsCreditEventData) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(checkoutSession, that.checkoutSession)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(payment, that.payment)
                && Objects.equals(plan, that.plan)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                checkoutSession,
                currency,
                customer,
                payment,
                plan,
                reason,
                resource,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckoutPaymentKeptAsCreditEventData{"
                + "amount="
                + amount
                + ", checkoutSession="
                + checkoutSession
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", payment="
                + payment
                + ", plan="
                + plan
                + ", reason="
                + reason
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckoutPaymentKeptAsCreditEventData}. */
    public static final class Builder {
        private Long amount;
        private CheckoutSession checkoutSession;
        private String currency;
        private CustomerRef customer;
        private String payment;
        private PlanRef plan;
        private String reason;
        private ResourceRef resource;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credited to the customer, in minor units of <code>currency</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The checkout session, cancelled, as <code>GET /checkout-sessions/{id}</code> reads it.
         *
         * @param checkoutSession the value
         * @return this builder
         */
        public Builder checkoutSession(CheckoutSession checkoutSession) {
            this.checkoutSession = checkoutSession;
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * The payment kept as credit.
         *
         * @param payment the value
         * @return this builder
         */
        public Builder payment(String payment) {
            this.payment = payment;
            return this;
        }

        /**
         * The plan the session sold, with its version.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Why the subscription was refused.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The resource the subscription was for; absent for the whole customer.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(ResourceRef resource) {
            this.resource = resource;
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
         * The {@code CheckoutPaymentKeptAsCreditEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckoutPaymentKeptAsCreditEventData build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(checkoutSession, "checkout_session");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(payment, "payment");
            Utils.checkRequired(reason, "reason");
            return new CheckoutPaymentKeptAsCreditEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckoutPaymentKeptAsCreditEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckoutPaymentKeptAsCreditEventData fromJson(String json) {
        return Utils.parse(json, CheckoutPaymentKeptAsCreditEventData.class);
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
