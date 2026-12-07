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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A product family's pricing page: its self-serve ladder, one card per plan, priced in one currency
 * and one option.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PricingPage {
    @JsonProperty("cards")
    private List<PricingCard> cards;

    @JsonProperty("currencies")
    private List<String> currencies;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("family")
    private ProductFamilyRef family;

    @JsonProperty("name")
    private String name;

    @JsonProperty("option")
    private String option;

    @JsonProperty("options")
    private List<PageOption> options;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PricingPage() {}

    private PricingPage(Builder builder) {
        this.cards = Utils.copyList(builder.cards);
        this.currencies = Utils.copyList(builder.currencies);
        this.currency = builder.currency;
        this.family = builder.family;
        this.name = builder.name;
        this.option = builder.option;
        this.options = Utils.copyList(builder.options);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PricingPage}.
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
        builder.cards = Utils.mutableList(cards);
        builder.currencies = Utils.mutableList(currencies);
        builder.currency = currency;
        builder.family = family;
        builder.name = name;
        builder.option = option;
        builder.options = Utils.mutableList(options);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * One per plan of the ladder sold in the currency or by contacting sales, in ladder order; none
     * for an unlisted plan (<code>listing.unlisted</code>).
     *
     * @return the value, never null
     */
    public List<PricingCard> cards() {
        return Utils.required(cards, "cards");
    }

    /**
     * The currencies a visitor switches between: those the ladder is sold in.
     *
     * @return the value, never null
     */
    public List<String> currencies() {
        return Utils.required(currencies, "currencies");
    }

    /**
     * The currency the page is priced in (ISO 4217).
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The product family.
     *
     * @return the value, never null
     */
    public ProductFamilyRef family() {
        return Utils.required(family, "family");
    }

    /**
     * The product family's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The alias of the option shown; none when no plan is sold in the currency.
     *
     * @return the value, empty when unset
     */
    public Optional<String> option() {
        return Optional.ofNullable(option);
    }

    /**
     * The options a visitor switches between.
     *
     * @return the value, never null
     */
    public List<PageOption> options() {
        return Utils.required(options, "options");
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
        PricingPage that = (PricingPage) o;
        return Objects.equals(cards, that.cards)
                && Objects.equals(currencies, that.currencies)
                && Objects.equals(currency, that.currency)
                && Objects.equals(family, that.family)
                && Objects.equals(name, that.name)
                && Objects.equals(option, that.option)
                && Objects.equals(options, that.options)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                cards, currencies, currency, family, name, option, options, additionalProperties);
    }

    @Override
    public String toString() {
        return "PricingPage{"
                + "cards="
                + cards
                + ", currencies="
                + currencies
                + ", currency="
                + currency
                + ", family="
                + family
                + ", name="
                + name
                + ", option="
                + option
                + ", options="
                + options
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PricingPage}. */
    public static final class Builder {
        private List<PricingCard> cards;
        private List<String> currencies;
        private String currency;
        private ProductFamilyRef family;
        private String name;
        private String option;
        private List<PageOption> options;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * One per plan of the ladder sold in the currency or by contacting sales, in ladder order;
         * none for an unlisted plan (<code>listing.unlisted</code>).
         *
         * @param cards the value
         * @return this builder
         */
        public Builder cards(List<PricingCard> cards) {
            this.cards = Utils.mutableList(cards);
            return this;
        }

        /**
         * Adds an item to {@code cards}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCardsItem(PricingCard item) {
            if (this.cards == null) {
                this.cards = new ArrayList<>();
            }
            this.cards.add(item);
            return this;
        }

        /**
         * The currencies a visitor switches between: those the ladder is sold in.
         *
         * @param currencies the value
         * @return this builder
         */
        public Builder currencies(List<String> currencies) {
            this.currencies = Utils.mutableList(currencies);
            return this;
        }

        /**
         * Adds an item to {@code currencies}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCurrenciesItem(String item) {
            if (this.currencies == null) {
                this.currencies = new ArrayList<>();
            }
            this.currencies.add(item);
            return this;
        }

        /**
         * The currency the page is priced in (ISO 4217).
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The product family.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(ProductFamilyRef family) {
            this.family = family;
            return this;
        }

        /**
         * The product family's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The alias of the option shown; none when no plan is sold in the currency.
         *
         * @param option the value
         * @return this builder
         */
        public Builder option(String option) {
            this.option = option;
            return this;
        }

        /**
         * The options a visitor switches between.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<PageOption> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(PageOption item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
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
         * The {@code PricingPage}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PricingPage build() {
            Utils.checkRequired(cards, "cards");
            Utils.checkRequired(currencies, "currencies");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(family, "family");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(options, "options");
            return new PricingPage(this);
        }
    }

    /**
     * Parse {@code json} as {@code PricingPage}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PricingPage fromJson(String json) {
        return Utils.parse(json, PricingPage.class);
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
