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

/**
 * The monthly recurring amounts of the subscriptions that move, in one currency.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RolloutTotal {
    @JsonProperty("after_monthly_amount")
    private Long afterMonthlyAmount;

    @JsonProperty("before_monthly_amount")
    private Long beforeMonthlyAmount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("subscriptions")
    private Long subscriptions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RolloutTotal() {}

    private RolloutTotal(Builder builder) {
        this.afterMonthlyAmount = builder.afterMonthlyAmount;
        this.beforeMonthlyAmount = builder.beforeMonthlyAmount;
        this.currency = builder.currency;
        this.subscriptions = builder.subscriptions;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RolloutTotal}.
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
        builder.afterMonthlyAmount = afterMonthlyAmount;
        builder.beforeMonthlyAmount = beforeMonthlyAmount;
        builder.currency = currency;
        builder.subscriptions = subscriptions;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code after_monthly_amount} property.
     *
     * @return the value, never null
     */
    public Long afterMonthlyAmount() {
        return Utils.required(afterMonthlyAmount, "after_monthly_amount");
    }

    /**
     * In minor units, coupons taken off and usage aside.
     *
     * @return the value, never null
     */
    public Long beforeMonthlyAmount() {
        return Utils.required(beforeMonthlyAmount, "before_monthly_amount");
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
     * The {@code subscriptions} property.
     *
     * @return the value, never null
     */
    public Long subscriptions() {
        return Utils.required(subscriptions, "subscriptions");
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
        RolloutTotal that = (RolloutTotal) o;
        return Objects.equals(afterMonthlyAmount, that.afterMonthlyAmount)
                && Objects.equals(beforeMonthlyAmount, that.beforeMonthlyAmount)
                && Objects.equals(currency, that.currency)
                && Objects.equals(subscriptions, that.subscriptions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                afterMonthlyAmount,
                beforeMonthlyAmount,
                currency,
                subscriptions,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RolloutTotal{"
                + "afterMonthlyAmount="
                + afterMonthlyAmount
                + ", beforeMonthlyAmount="
                + beforeMonthlyAmount
                + ", currency="
                + currency
                + ", subscriptions="
                + subscriptions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RolloutTotal}. */
    public static final class Builder {
        private Long afterMonthlyAmount;
        private Long beforeMonthlyAmount;
        private String currency;
        private Long subscriptions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code after_monthly_amount} property.
         *
         * @param afterMonthlyAmount the value
         * @return this builder
         */
        public Builder afterMonthlyAmount(Long afterMonthlyAmount) {
            this.afterMonthlyAmount = afterMonthlyAmount;
            return this;
        }

        /**
         * In minor units, coupons taken off and usage aside.
         *
         * @param beforeMonthlyAmount the value
         * @return this builder
         */
        public Builder beforeMonthlyAmount(Long beforeMonthlyAmount) {
            this.beforeMonthlyAmount = beforeMonthlyAmount;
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
         * The {@code subscriptions} property.
         *
         * @param subscriptions the value
         * @return this builder
         */
        public Builder subscriptions(Long subscriptions) {
            this.subscriptions = subscriptions;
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
         * The {@code RolloutTotal}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RolloutTotal build() {
            Utils.checkRequired(afterMonthlyAmount, "after_monthly_amount");
            Utils.checkRequired(beforeMonthlyAmount, "before_monthly_amount");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(subscriptions, "subscriptions");
            return new RolloutTotal(this);
        }
    }

    /**
     * Parse {@code json} as {@code RolloutTotal}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RolloutTotal fromJson(String json) {
        return Utils.parse(json, RolloutTotal.class);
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
