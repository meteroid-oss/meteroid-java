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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a code is checked for. With <code>subscription</code>, its redemption on that running
 * subscription; else with <code>plan</code>, a new subscription's; else the code alone, and the
 * customer's when named.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckCoupon {
    @JsonProperty("add_ons")
    private List<String> addOns;

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> customer = JsonField.missing();

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> plan = JsonField.missing();

    @JsonProperty("subscription")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subscription = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckCoupon() {}

    private CheckCoupon(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.option = builder.option;
        this.plan = builder.plan;
        this.subscription = builder.subscription;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckCoupon}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.currency = currency;
        builder.customer = customer;
        builder.option = option;
        builder.plan = plan;
        builder.subscription = subscription;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-ons bought with it, by code or id.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * ISO 4217; with <code>plan</code>, the currency the subscription would be sold in when left
     * out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * The customer redeeming it, by id or external id: its eligibility and its past redemptions are
     * checked.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> customer() {
        return customer.asOptional();
    }

    /**
     * With <code>plan</code>: the option sold, by alias.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * The plan of a new subscription, by code or id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> plan() {
        return plan.asOptional();
    }

    /**
     * A running subscription it would be redeemed on, by id or external id; its customer, plan,
     * currency and add-ons are the subscription's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subscription() {
        return subscription.asOptional();
    }

    /**
     * With <code>plan</code>: a published version's number; the active one when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> version() {
        return version.asOptional();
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
        CheckCoupon that = (CheckCoupon) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(option, that.option)
                && Objects.equals(plan, that.plan)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                currency,
                customer,
                option,
                plan,
                subscription,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckCoupon{"
                + "addOns="
                + addOns
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", option="
                + option
                + ", plan="
                + plan
                + ", subscription="
                + subscription
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckCoupon}. */
    public static final class Builder {
        private List<String> addOns;
        private JsonField<String> currency = JsonField.missing();
        private JsonField<String> customer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private JsonField<String> plan = JsonField.missing();
        private JsonField<String> subscription = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-ons bought with it, by code or id.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<String> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(String item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * ISO 4217; with <code>plan</code>, the currency the subscription would be sold in when
         * left out.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * The customer redeeming it, by id or external id: its eligibility and its past redemptions
         * are checked.
         *
         * @param customer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = JsonField.ofNullable(customer);
            return this;
        }

        /**
         * With <code>plan</code>: the option sold, by alias.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * The plan of a new subscription, by code or id.
         *
         * @param plan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = JsonField.ofNullable(plan);
            return this;
        }

        /**
         * A running subscription it would be redeemed on, by id or external id; its customer, plan,
         * currency and add-ons are the subscription's.
         *
         * @param subscription the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = JsonField.ofNullable(subscription);
            return this;
        }

        /**
         * With <code>plan</code>: a published version's number; the active one when left out.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = JsonField.ofNullable(version);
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
         * The {@code CheckCoupon}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckCoupon build() {
            return new CheckCoupon(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckCoupon}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckCoupon fromJson(String json) {
        return Utils.parse(json, CheckCoupon.class);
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
