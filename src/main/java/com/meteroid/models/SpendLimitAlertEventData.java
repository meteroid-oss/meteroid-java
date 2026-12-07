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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer's usage charges reached a percentage of a spend limit (<code>
 * spend_limit.threshold_reached</code>), the limit itself (<code>spend_limit.reached</code>), or
 * fell back under it (<code>spend_limit.cleared</code>). Amounts in minor units of <code>currency
 * </code>. Meteroid never stops usage: <code>action</code> says what the limit's owner wants your
 * product to do.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SpendLimitAlertEventData {
    @JsonProperty("action")
    private String action;

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("as_of")
    private OffsetDateTime asOf;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("exact")
    private Boolean exact;

    @JsonProperty("resets_at")
    private LocalDate resetsAt;

    @JsonProperty("set_by")
    private String setBy;

    @JsonProperty("spend")
    private Long spend;

    @JsonProperty("spend_limit")
    private String spendLimit;

    @JsonProperty("threshold_percent")
    private BigDecimal thresholdPercent;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SpendLimitAlertEventData() {}

    private SpendLimitAlertEventData(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.asOf = builder.asOf;
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.exact = builder.exact;
        this.resetsAt = builder.resetsAt;
        this.setBy = builder.setBy;
        this.spend = builder.spend;
        this.spendLimit = builder.spendLimit;
        this.thresholdPercent = builder.thresholdPercent;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SpendLimitAlertEventData}.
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
        builder.action = action;
        builder.amount = amount;
        builder.asOf = asOf;
        builder.currency = currency;
        builder.customer = customer;
        builder.exact = exact;
        builder.resetsAt = resetsAt;
        builder.setBy = setBy;
        builder.spend = spend;
        builder.spendLimit = spendLimit;
        builder.thresholdPercent = thresholdPercent;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code action} property.
     *
     * @return the value, never null
     */
    public String action() {
        return Utils.required(action, "action");
    }

    /**
     * The {@code amount} property.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The {@code as_of} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime asOf() {
        return Utils.required(asOf, "as_of");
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
     * The {@code exact} property.
     *
     * @return the value, never null
     */
    public Boolean exact() {
        return Utils.required(exact, "exact");
    }

    /**
     * When the earliest current billing period ends; absent without an active subscription.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> resetsAt() {
        return Optional.ofNullable(resetsAt);
    }

    /**
     * The {@code set_by} property.
     *
     * @return the value, never null
     */
    public String setBy() {
        return Utils.required(setBy, "set_by");
    }

    /**
     * Usage charges of the current billing periods, usage not invoiced yet included.
     *
     * @return the value, never null
     */
    public Long spend() {
        return Utils.required(spend, "spend");
    }

    /**
     * The {@code spend_limit} property.
     *
     * @return the value, never null
     */
    public String spendLimit() {
        return Utils.required(spendLimit, "spend_limit");
    }

    /**
     * The percent of the limit reached, <code>"100"</code> the limit itself.
     *
     * @return the value, never null
     */
    public BigDecimal thresholdPercent() {
        return Utils.required(thresholdPercent, "threshold_percent");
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
        SpendLimitAlertEventData that = (SpendLimitAlertEventData) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(asOf, that.asOf)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(exact, that.exact)
                && Objects.equals(resetsAt, that.resetsAt)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(spend, that.spend)
                && Objects.equals(spendLimit, that.spendLimit)
                && Objects.equals(thresholdPercent, that.thresholdPercent)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                amount,
                asOf,
                currency,
                customer,
                exact,
                resetsAt,
                setBy,
                spend,
                spendLimit,
                thresholdPercent,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SpendLimitAlertEventData{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", asOf="
                + asOf
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", exact="
                + exact
                + ", resetsAt="
                + resetsAt
                + ", setBy="
                + setBy
                + ", spend="
                + spend
                + ", spendLimit="
                + spendLimit
                + ", thresholdPercent="
                + thresholdPercent
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SpendLimitAlertEventData}. */
    public static final class Builder {
        private String action;
        private Long amount;
        private OffsetDateTime asOf;
        private String currency;
        private CustomerRef customer;
        private Boolean exact;
        private LocalDate resetsAt;
        private String setBy;
        private Long spend;
        private String spendLimit;
        private BigDecimal thresholdPercent;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code action} property.
         *
         * @param action the value
         * @return this builder
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * The {@code amount} property.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The {@code as_of} property.
         *
         * @param asOf the value
         * @return this builder
         */
        public Builder asOf(OffsetDateTime asOf) {
            this.asOf = asOf;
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
         * The {@code exact} property.
         *
         * @param exact the value
         * @return this builder
         */
        public Builder exact(Boolean exact) {
            this.exact = exact;
            return this;
        }

        /**
         * When the earliest current billing period ends; absent without an active subscription.
         *
         * @param resetsAt the value
         * @return this builder
         */
        public Builder resetsAt(LocalDate resetsAt) {
            this.resetsAt = resetsAt;
            return this;
        }

        /**
         * The {@code set_by} property.
         *
         * @param setBy the value
         * @return this builder
         */
        public Builder setBy(String setBy) {
            this.setBy = setBy;
            return this;
        }

        /**
         * Usage charges of the current billing periods, usage not invoiced yet included.
         *
         * @param spend the value
         * @return this builder
         */
        public Builder spend(Long spend) {
            this.spend = spend;
            return this;
        }

        /**
         * The {@code spend_limit} property.
         *
         * @param spendLimit the value
         * @return this builder
         */
        public Builder spendLimit(String spendLimit) {
            this.spendLimit = spendLimit;
            return this;
        }

        /**
         * The percent of the limit reached, <code>"100"</code> the limit itself.
         *
         * @param thresholdPercent the value
         * @return this builder
         */
        public Builder thresholdPercent(BigDecimal thresholdPercent) {
            this.thresholdPercent = thresholdPercent;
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
         * The {@code SpendLimitAlertEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SpendLimitAlertEventData build() {
            Utils.checkRequired(action, "action");
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(asOf, "as_of");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(exact, "exact");
            Utils.checkRequired(setBy, "set_by");
            Utils.checkRequired(spend, "spend");
            Utils.checkRequired(spendLimit, "spend_limit");
            Utils.checkRequired(thresholdPercent, "threshold_percent");
            return new SpendLimitAlertEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code SpendLimitAlertEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SpendLimitAlertEventData fromJson(String json) {
        return Utils.parse(json, SpendLimitAlertEventData.class);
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
