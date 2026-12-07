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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Credit granted without charging or invoicing.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCreditGrant {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("applies_to")
    private AppliesTo appliesTo;

    @JsonProperty("cost")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CostInput> cost = JsonField.missing();

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnit = JsonField.missing();

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("priority")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> priority = JsonField.missing();

    @JsonProperty("products")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> products = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reference = JsonField.missing();

    @JsonProperty("subscription")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> subscription = JsonField.missing();

    @JsonProperty("type")
    private GrantType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCreditGrant() {}

    private CreateCreditGrant(Builder builder) {
        this.amount = builder.amount;
        this.appliesTo = builder.appliesTo;
        this.cost = builder.cost;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.expiresAt = builder.expiresAt;
        this.priority = builder.priority;
        this.products = builder.products.map(Utils::copyList);
        this.reason = builder.reason;
        this.reference = builder.reference;
        this.subscription = builder.subscription;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCreditGrant}.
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
        builder.appliesTo = appliesTo;
        builder.cost = cost;
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.expiresAt = expiresAt;
        builder.priority = priority;
        builder.products = products.map(Utils::mutableList);
        builder.reason = reason;
        builder.reference = reference;
        builder.subscription = subscription;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Positive, in minor units of the currency, or of <code>credit_unit</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * What the credit pays; <code>all</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<AppliesTo> appliesTo() {
        return Optional.ofNullable(appliesTo);
    }

    /**
     * Required for paid credit in a credit unit. Paid currency credit costing less than its amount
     * is granted as paid for the cost and promotional for the rest (<code>bonus_grant</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<CostInput> cost() {
        return cost.asOptional();
    }

    /**
     * A credit unit (its code) instead of a currency; its credit pays any charge.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * The customer's currency when left out (and no <code>credit_unit</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Unspent credit lapses then; never when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * 100 by default; lower is drawn first.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> priority() {
        return priority.asOptional();
    }

    /**
     * Only these products' charges, by code or id; every product when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> products() {
        return products.asOptional();
    }

    /**
     * Shown on the credit ledger.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * Your own reference; required for paid credit costing more than zero when the customer's
     * invoicing entity is French (the invoice or receipt of its payment).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reference() {
        return reference.asOptional();
    }

    /**
     * The subscription it belongs to, by id or external id: it pays only that subscription's
     * charges, and lapses when it ends.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> subscription() {
        return subscription.asOptional();
    }

    /**
     * <code>promotional</code> gives credit; <code>paid</code> records credit the customer paid for
     * outside of Meteroid (nothing is charged nor invoiced). Sell credit with a top-up.
     *
     * @return the value, never null
     */
    public GrantType type() {
        return Utils.required(type, "type");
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
        CreateCreditGrant that = (CreateCreditGrant) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(cost, that.cost)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(priority, that.priority)
                && Objects.equals(products, that.products)
                && Objects.equals(reason, that.reason)
                && Objects.equals(reference, that.reference)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                appliesTo,
                cost,
                creditUnit,
                currency,
                expiresAt,
                priority,
                products,
                reason,
                reference,
                subscription,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCreditGrant{"
                + "amount="
                + amount
                + ", appliesTo="
                + appliesTo
                + ", cost="
                + cost
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", expiresAt="
                + expiresAt
                + ", priority="
                + priority
                + ", products="
                + products
                + ", reason="
                + reason
                + ", reference="
                + reference
                + ", subscription="
                + subscription
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCreditGrant}. */
    public static final class Builder {
        private Long amount;
        private AppliesTo appliesTo;
        private JsonField<CostInput> cost = JsonField.missing();
        private JsonField<String> creditUnit = JsonField.missing();
        private JsonField<String> currency = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<Integer> priority = JsonField.missing();
        private JsonField<List<String>> products = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<String> reference = JsonField.missing();
        private JsonField<String> subscription = JsonField.missing();
        private GrantType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Positive, in minor units of the currency, or of <code>credit_unit</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * What the credit pays; <code>all</code> by default.
         *
         * @param appliesTo the value
         * @return this builder
         */
        public Builder appliesTo(AppliesTo appliesTo) {
            this.appliesTo = appliesTo;
            return this;
        }

        /**
         * What the credit pays; <code>all</code> by default.
         *
         * @param appliesTo the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder appliesTo(String appliesTo) {
            return appliesTo(AppliesTo.of(appliesTo));
        }

        /**
         * Required for paid credit in a credit unit. Paid currency credit costing less than its
         * amount is granted as paid for the cost and promotional for the rest (<code>bonus_grant
         * </code>).
         *
         * @param cost the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cost(CostInput cost) {
            this.cost = JsonField.ofNullable(cost);
            return this;
        }

        /**
         * A credit unit (its code) instead of a currency; its credit pays any charge.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * The customer's currency when left out (and no <code>credit_unit</code>).
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Unspent credit lapses then; never when left out.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * 100 by default; lower is drawn first.
         *
         * @param priority the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder priority(Integer priority) {
            this.priority = JsonField.ofNullable(priority);
            return this;
        }

        /**
         * Only these products' charges, by code or id; every product when left out.
         *
         * @param products the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder products(List<String> products) {
            this.products = JsonField.ofNullable(Utils.mutableList(products));
            return this;
        }

        /**
         * Adds an item to {@code products}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductsItem(String item) {
            List<String> items = this.products.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.products = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Shown on the credit ledger.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * Your own reference; required for paid credit costing more than zero when the customer's
         * invoicing entity is French (the invoice or receipt of its payment).
         *
         * @param reference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = JsonField.ofNullable(reference);
            return this;
        }

        /**
         * The subscription it belongs to, by id or external id: it pays only that subscription's
         * charges, and lapses when it ends.
         *
         * @param subscription the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder subscription(String subscription) {
            this.subscription = JsonField.ofNullable(subscription);
            return this;
        }

        /**
         * <code>promotional</code> gives credit; <code>paid</code> records credit the customer paid
         * for outside of Meteroid (nothing is charged nor invoiced). Sell credit with a top-up.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(GrantType type) {
            this.type = type;
            return this;
        }

        /**
         * <code>promotional</code> gives credit; <code>paid</code> records credit the customer paid
         * for outside of Meteroid (nothing is charged nor invoiced). Sell credit with a top-up.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(GrantType.of(type));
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
         * The {@code CreateCreditGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCreditGrant build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(type, "type");
            return new CreateCreditGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCreditGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCreditGrant fromJson(String json) {
        return Utils.parse(json, CreateCreditGrant.class);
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
