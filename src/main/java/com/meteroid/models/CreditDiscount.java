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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Credit added to the customer's balance when the subscription it is redeemed on starts; never an
 * invoice discount. Redeemed once per customer, its code matched whatever the case.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditDiscount {
    @JsonProperty("amount_decimal")
    private BigDecimal amountDecimal;

    @JsonProperty("amounts_decimal")
    private Map<String, BigDecimal> amountsDecimal;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("expires_in_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expiresInDays = JsonField.missing();

    @JsonProperty("scope")
    private CreditScope scope;

    @JsonProperty("type")
    private String type = "credit";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditDiscount() {}

    private CreditDiscount(Builder builder) {
        this.amountDecimal = builder.amountDecimal;
        this.amountsDecimal = Utils.copyMap(builder.amountsDecimal);
        this.currency = builder.currency;
        this.expiresInDays = builder.expiresInDays;
        this.scope = builder.scope;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditDiscount}.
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
        builder.amountDecimal = amountDecimal;
        builder.amountsDecimal = Utils.mutableMap(amountsDecimal);
        builder.currency = currency;
        builder.expiresInDays = expiresInDays;
        builder.scope = scope;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Positive, in the major unit of <code>currency</code>.
     *
     * @return the value, never null
     */
    public BigDecimal amountDecimal() {
        return Utils.required(amountDecimal, "amount_decimal");
    }

    /**
     * The amount in other currencies, by ISO 4217 code: a subscription in a currency with no amount
     * is not given it.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> amountsDecimal() {
        return Optional.ofNullable(amountsDecimal);
    }

    /**
     * The currency of the subscriptions that may redeem it.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Days the credit stays spendable, 1 to 3660; none: it never expires.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expiresInDays() {
        return expiresInDays.asOptional();
    }

    /**
     * <code>customer</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditScope> scope() {
        return Optional.ofNullable(scope);
    }

    /**
     * <code>credit</code>: names this variant of <code>CouponDiscount</code>.
     *
     * @return the value, never null
     */
    public String type() {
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
        CreditDiscount that = (CreditDiscount) o;
        return Objects.equals(amountDecimal, that.amountDecimal)
                && Objects.equals(amountsDecimal, that.amountsDecimal)
                && Objects.equals(currency, that.currency)
                && Objects.equals(expiresInDays, that.expiresInDays)
                && Objects.equals(scope, that.scope)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDecimal,
                amountsDecimal,
                currency,
                expiresInDays,
                scope,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditDiscount{"
                + "amountDecimal="
                + amountDecimal
                + ", amountsDecimal="
                + amountsDecimal
                + ", currency="
                + currency
                + ", expiresInDays="
                + expiresInDays
                + ", scope="
                + scope
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditDiscount}. */
    public static final class Builder {
        private BigDecimal amountDecimal;
        private Map<String, BigDecimal> amountsDecimal;
        private String currency;
        private JsonField<Integer> expiresInDays = JsonField.missing();
        private CreditScope scope;
        private String type = "credit";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Positive, in the major unit of <code>currency</code>.
         *
         * @param amountDecimal the value
         * @return this builder
         */
        public Builder amountDecimal(BigDecimal amountDecimal) {
            this.amountDecimal = amountDecimal;
            return this;
        }

        /**
         * The amount in other currencies, by ISO 4217 code: a subscription in a currency with no
         * amount is not given it.
         *
         * @param amountsDecimal the value
         * @return this builder
         */
        public Builder amountsDecimal(Map<String, BigDecimal> amountsDecimal) {
            this.amountsDecimal = Utils.mutableMap(amountsDecimal);
            return this;
        }

        /**
         * Puts an entry in {@code amounts_decimal}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAmountsDecimalItem(String key, BigDecimal item) {
            if (this.amountsDecimal == null) {
                this.amountsDecimal = new LinkedHashMap<>();
            }
            this.amountsDecimal.put(key, item);
            return this;
        }

        /**
         * The currency of the subscriptions that may redeem it.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Days the credit stays spendable, 1 to 3660; none: it never expires.
         *
         * @param expiresInDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresInDays(Integer expiresInDays) {
            this.expiresInDays = JsonField.ofNullable(expiresInDays);
            return this;
        }

        /**
         * <code>customer</code> when left out.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(CreditScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * <code>customer</code> when left out.
         *
         * @param scope the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder scope(String scope) {
            return scope(CreditScope.of(scope));
        }

        /**
         * <code>credit</code>: names this variant of <code>CouponDiscount</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CreditDiscount}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditDiscount build() {
            Utils.checkRequired(amountDecimal, "amount_decimal");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(type, "type");
            return new CreditDiscount(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditDiscount}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditDiscount fromJson(String json) {
        return Utils.parse(json, CreditDiscount.class);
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
