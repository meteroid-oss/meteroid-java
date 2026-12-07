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
 * A spend limit to set on the customer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSpendLimit {
    @JsonProperty("action")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SpendLimitAction> action = JsonField.missing();

    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("notify_customer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> notifyCustomer = JsonField.missing();

    @JsonProperty("set_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SpendLimitSetBy> setBy = JsonField.missing();

    @JsonProperty("threshold_percents")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> thresholdPercents = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSpendLimit() {}

    private CreateSpendLimit(Builder builder) {
        this.action = builder.action;
        this.amount = builder.amount;
        this.currency = builder.currency;
        this.notifyCustomer = builder.notifyCustomer;
        this.setBy = builder.setBy;
        this.thresholdPercents = builder.thresholdPercents.map(Utils::copyList);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSpendLimit}.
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
        builder.currency = currency;
        builder.notifyCustomer = notifyCustomer;
        builder.setBy = setBy;
        builder.thresholdPercents = thresholdPercents.map(Utils::mutableList);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>notify</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SpendLimitAction> action() {
        return action.asOptional();
    }

    /**
     * In minor units of the currency.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * An ISO 4217 currency the customer is billed in. A customer has one live limit per currency
     * set by you, and one set by the customer.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Whether the customer receives its alerts by email; by default, only for a limit <code>set_by
     * </code> the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> notifyCustomer() {
        return notifyCustomer.asOptional();
    }

    /**
     * <code>tenant</code> when left out; <code>customer</code> sets it on the customer's behalf, as
     * if from the portal, so they can change it there.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SpendLimitSetBy> setBy() {
        return setBy.asOptional();
    }

    /**
     * Whole percents of the amount (1 to 1000, at most 10); 50, 80 and 100 when left out. Reaching
     * the amount always sends an alert.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> thresholdPercents() {
        return thresholdPercents.asOptional();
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
        CreateSpendLimit that = (CreateSpendLimit) o;
        return Objects.equals(action, that.action)
                && Objects.equals(amount, that.amount)
                && Objects.equals(currency, that.currency)
                && Objects.equals(notifyCustomer, that.notifyCustomer)
                && Objects.equals(setBy, that.setBy)
                && Objects.equals(thresholdPercents, that.thresholdPercents)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                action,
                amount,
                currency,
                notifyCustomer,
                setBy,
                thresholdPercents,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSpendLimit{"
                + "action="
                + action
                + ", amount="
                + amount
                + ", currency="
                + currency
                + ", notifyCustomer="
                + notifyCustomer
                + ", setBy="
                + setBy
                + ", thresholdPercents="
                + thresholdPercents
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSpendLimit}. */
    public static final class Builder {
        private JsonField<SpendLimitAction> action = JsonField.missing();
        private Long amount;
        private String currency;
        private JsonField<Boolean> notifyCustomer = JsonField.missing();
        private JsonField<SpendLimitSetBy> setBy = JsonField.missing();
        private JsonField<List<String>> thresholdPercents = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>notify</code> when left out.
         *
         * @param action the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder action(SpendLimitAction action) {
            this.action = JsonField.ofNullable(action);
            return this;
        }

        /**
         * In minor units of the currency.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * An ISO 4217 currency the customer is billed in. A customer has one live limit per
         * currency set by you, and one set by the customer.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Whether the customer receives its alerts by email; by default, only for a limit <code>
         * set_by</code> the customer.
         *
         * @param notifyCustomer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notifyCustomer(Boolean notifyCustomer) {
            this.notifyCustomer = JsonField.ofNullable(notifyCustomer);
            return this;
        }

        /**
         * <code>tenant</code> when left out; <code>customer</code> sets it on the customer's
         * behalf, as if from the portal, so they can change it there.
         *
         * @param setBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder setBy(SpendLimitSetBy setBy) {
            this.setBy = JsonField.ofNullable(setBy);
            return this;
        }

        /**
         * Whole percents of the amount (1 to 1000, at most 10); 50, 80 and 100 when left out.
         * Reaching the amount always sends an alert.
         *
         * @param thresholdPercents the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder thresholdPercents(List<String> thresholdPercents) {
            this.thresholdPercents = JsonField.ofNullable(Utils.mutableList(thresholdPercents));
            return this;
        }

        /**
         * Adds an item to {@code threshold_percents}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addThresholdPercentsItem(String item) {
            List<String> items = this.thresholdPercents.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.thresholdPercents = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * The {@code CreateSpendLimit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSpendLimit build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(currency, "currency");
            return new CreateSpendLimit(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSpendLimit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateSpendLimit fromJson(String json) {
        return Utils.parse(json, CreateSpendLimit.class);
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
