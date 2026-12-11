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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Promotional credit, spendable for the window.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OfferCreditGrant {
    @JsonProperty("amount_decimal")
    private BigDecimal amountDecimal;

    @JsonProperty("amounts_decimal")
    private Map<String, BigDecimal> amountsDecimal;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("id")
    private String id;

    @JsonProperty("scope")
    private CreditScope scope;

    @JsonProperty("type")
    private String type = "credit";

    @JsonProperty("window")
    private OfferGrantWindow window;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OfferCreditGrant() {}

    private OfferCreditGrant(Builder builder) {
        this.amountDecimal = builder.amountDecimal;
        this.amountsDecimal = Utils.copyMap(builder.amountsDecimal);
        this.currency = builder.currency;
        this.id = builder.id;
        this.scope = builder.scope;
        this.type = builder.type;
        this.window = builder.window;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OfferCreditGrant}.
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
        builder.id = id;
        builder.scope = scope;
        builder.type = type;
        builder.window = window;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In the major unit of <code>currency</code>.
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
     * ISO 4217. A subscription in a currency with no amount is not given it when the offer is its
     * plan's asked by default, and refused it when the offer is named or given by a code.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code scope} property.
     *
     * @return the value, never null
     */
    public CreditScope scope() {
        return Utils.required(scope, "scope");
    }

    /**
     * <code>credit</code>: names this variant of <code>OfferGrant</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code window} property.
     *
     * @return the value, never null
     */
    public OfferGrantWindow window() {
        return Utils.required(window, "window");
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
        OfferCreditGrant that = (OfferCreditGrant) o;
        return Objects.equals(amountDecimal, that.amountDecimal)
                && Objects.equals(amountsDecimal, that.amountsDecimal)
                && Objects.equals(currency, that.currency)
                && Objects.equals(id, that.id)
                && Objects.equals(scope, that.scope)
                && Objects.equals(type, that.type)
                && Objects.equals(window, that.window)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDecimal,
                amountsDecimal,
                currency,
                id,
                scope,
                type,
                window,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OfferCreditGrant{"
                + "amountDecimal="
                + amountDecimal
                + ", amountsDecimal="
                + amountsDecimal
                + ", currency="
                + currency
                + ", id="
                + id
                + ", scope="
                + scope
                + ", type="
                + type
                + ", window="
                + window
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OfferCreditGrant}. */
    public static final class Builder {
        private BigDecimal amountDecimal;
        private Map<String, BigDecimal> amountsDecimal;
        private String currency;
        private String id;
        private CreditScope scope;
        private String type = "credit";
        private OfferGrantWindow window;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In the major unit of <code>currency</code>.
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
         * ISO 4217. A subscription in a currency with no amount is not given it when the offer is
         * its plan's asked by default, and refused it when the offer is named or given by a code.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value
         * @return this builder
         */
        public Builder scope(CreditScope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * The {@code scope} property.
         *
         * @param scope the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder scope(String scope) {
            return scope(CreditScope.of(scope));
        }

        /**
         * <code>credit</code>: names this variant of <code>OfferGrant</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code window} property.
         *
         * @param window the value
         * @return this builder
         */
        public Builder window(OfferGrantWindow window) {
            this.window = window;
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
         * The {@code OfferCreditGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OfferCreditGrant build() {
            Utils.checkRequired(amountDecimal, "amount_decimal");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(scope, "scope");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(window, "window");
            return new OfferCreditGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OfferCreditGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OfferCreditGrant fromJson(String json) {
        return Utils.parse(json, OfferCreditGrant.class);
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
