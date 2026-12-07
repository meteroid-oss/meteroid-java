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

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Credit sold to the customer, charged or invoiced. It is paid credit that pays any charge.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateTopUp {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("collection")
    private TopUpCollection collection;

    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnit = JsonField.missing();

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("payment_method")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> paymentMethod = JsonField.missing();

    @JsonProperty("unit_price")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> unitPrice = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateTopUp() {}

    private CreateTopUp(Builder builder) {
        this.amount = builder.amount;
        this.collection = builder.collection;
        this.creditUnit = builder.creditUnit;
        this.currency = builder.currency;
        this.expiresAt = builder.expiresAt;
        this.paymentMethod = builder.paymentMethod;
        this.unitPrice = builder.unitPrice;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateTopUp}.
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
        builder.collection = collection;
        builder.creditUnit = creditUnit;
        builder.currency = currency;
        builder.expiresAt = expiresAt;
        builder.paymentMethod = paymentMethod;
        builder.unitPrice = unitPrice;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credit bought, positive: minor units of the currency, sold one for one untaxed (the usage it
     * pays is taxed when invoiced); or minor units of <code>credit_unit</code>, sold at its price
     * per credit in the customer's currency, taxed under the unit's product.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * How it is paid; <code>charge</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<TopUpCollection> collection() {
        return Optional.ofNullable(collection);
    }

    /**
     * A credit unit (its code) to buy credit of, instead of a currency.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * The customer's currency when left out; <code>send_invoice</code> sells only in it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * The credit bought lapses then; never when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * <code>charge</code> only, a payment method id; the customer's default when left out. Without
     * one, the answer carries a <code>checkout_url</code> where the customer pays.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> paymentMethod() {
        return paymentMethod.asOptional();
    }

    /**
     * With <code>credit_unit</code>: this purchase's price of one credit, a decimal string in major
     * units of the customer's currency; the customer's agreed price, else the list price, by
     * default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> unitPrice() {
        return unitPrice.asOptional();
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
        CreateTopUp that = (CreateTopUp) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(collection, that.collection)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(currency, that.currency)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(paymentMethod, that.paymentMethod)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                collection,
                creditUnit,
                currency,
                expiresAt,
                paymentMethod,
                unitPrice,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateTopUp{"
                + "amount="
                + amount
                + ", collection="
                + collection
                + ", creditUnit="
                + creditUnit
                + ", currency="
                + currency
                + ", expiresAt="
                + expiresAt
                + ", paymentMethod="
                + paymentMethod
                + ", unitPrice="
                + unitPrice
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateTopUp}. */
    public static final class Builder {
        private Long amount;
        private TopUpCollection collection;
        private JsonField<String> creditUnit = JsonField.missing();
        private JsonField<String> currency = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<String> paymentMethod = JsonField.missing();
        private JsonField<BigDecimal> unitPrice = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credit bought, positive: minor units of the currency, sold one for one untaxed (the usage
         * it pays is taxed when invoiced); or minor units of <code>credit_unit</code>, sold at its
         * price per credit in the customer's currency, taxed under the unit's product.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * How it is paid; <code>charge</code> by default.
         *
         * @param collection the value
         * @return this builder
         */
        public Builder collection(TopUpCollection collection) {
            this.collection = collection;
            return this;
        }

        /**
         * A credit unit (its code) to buy credit of, instead of a currency.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(String creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * The customer's currency when left out; <code>send_invoice</code> sells only in it.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * The credit bought lapses then; never when left out.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * <code>charge</code> only, a payment method id; the customer's default when left out.
         * Without one, the answer carries a <code>checkout_url</code> where the customer pays.
         *
         * @param paymentMethod the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethod(String paymentMethod) {
            this.paymentMethod = JsonField.ofNullable(paymentMethod);
            return this;
        }

        /**
         * With <code>credit_unit</code>: this purchase's price of one credit, a decimal string in
         * major units of the customer's currency; the customer's agreed price, else the list price,
         * by default.
         *
         * @param unitPrice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = JsonField.ofNullable(unitPrice);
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
         * The {@code CreateTopUp}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateTopUp build() {
            Utils.checkRequired(amount, "amount");
            return new CreateTopUp(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateTopUp}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateTopUp fromJson(String json) {
        return Utils.parse(json, CreateTopUp.class);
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
