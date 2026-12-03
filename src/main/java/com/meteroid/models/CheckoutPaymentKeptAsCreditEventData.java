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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A self-serve checkout was paid but its subscription could not be created (its resource was sold
 * meanwhile, or is no longer the customer's): the payment is kept as the customer's credit and the
 * checkout is cancelled.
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

    @JsonProperty("checkout_session_id")
    private String checkoutSessionId;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer_id")
    private String customerId;

    @JsonProperty("payment_id")
    private String paymentId;

    @JsonProperty("plan_version_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> planVersionId = JsonField.missing();

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckoutPaymentKeptAsCreditEventData() {}

    private CheckoutPaymentKeptAsCreditEventData(Builder builder) {
        this.amount = builder.amount;
        this.checkoutSessionId = builder.checkoutSessionId;
        this.currency = builder.currency;
        this.customerId = builder.customerId;
        this.paymentId = builder.paymentId;
        this.planVersionId = builder.planVersionId;
        this.reason = builder.reason;
        this.resourceId = builder.resourceId;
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
        builder.checkoutSessionId = checkoutSessionId;
        builder.currency = currency;
        builder.customerId = customerId;
        builder.paymentId = paymentId;
        builder.planVersionId = planVersionId;
        builder.reason = reason;
        builder.resourceId = resourceId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credited to the customer, in the currency's minor units.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The {@code checkout_session_id} property.
     *
     * @return the value, never null
     */
    public String checkoutSessionId() {
        return Utils.required(checkoutSessionId, "checkout_session_id");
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
     * The {@code customer_id} property.
     *
     * @return the value, never null
     */
    public String customerId() {
        return Utils.required(customerId, "customer_id");
    }

    /**
     * The payment kept as credit.
     *
     * @return the value, never null
     */
    public String paymentId() {
        return Utils.required(paymentId, "payment_id");
    }

    /**
     * The plan version the checkout sold.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> planVersionId() {
        return planVersionId.asOptional();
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
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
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
                && Objects.equals(checkoutSessionId, that.checkoutSessionId)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customerId, that.customerId)
                && Objects.equals(paymentId, that.paymentId)
                && Objects.equals(planVersionId, that.planVersionId)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                checkoutSessionId,
                currency,
                customerId,
                paymentId,
                planVersionId,
                reason,
                resourceId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckoutPaymentKeptAsCreditEventData{"
                + "amount="
                + amount
                + ", checkoutSessionId="
                + checkoutSessionId
                + ", currency="
                + currency
                + ", customerId="
                + customerId
                + ", paymentId="
                + paymentId
                + ", planVersionId="
                + planVersionId
                + ", reason="
                + reason
                + ", resourceId="
                + resourceId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckoutPaymentKeptAsCreditEventData}. */
    public static final class Builder {
        private Long amount;
        private String checkoutSessionId;
        private String currency;
        private String customerId;
        private String paymentId;
        private JsonField<String> planVersionId = JsonField.missing();
        private String reason;
        private JsonField<String> resourceId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credited to the customer, in the currency's minor units.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The {@code checkout_session_id} property.
         *
         * @param checkoutSessionId the value
         * @return this builder
         */
        public Builder checkoutSessionId(String checkoutSessionId) {
            this.checkoutSessionId = checkoutSessionId;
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
         * The payment kept as credit.
         *
         * @param paymentId the value
         * @return this builder
         */
        public Builder paymentId(String paymentId) {
            this.paymentId = paymentId;
            return this;
        }

        /**
         * The plan version the checkout sold.
         *
         * @param planVersionId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder planVersionId(String planVersionId) {
            this.planVersionId = JsonField.ofNullable(planVersionId);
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
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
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
            Utils.checkRequired(checkoutSessionId, "checkout_session_id");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customerId, "customer_id");
            Utils.checkRequired(paymentId, "payment_id");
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
