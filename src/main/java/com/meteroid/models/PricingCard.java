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
 * A plan of the ladder as its card reads.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PricingCard {
    @JsonProperty("after_trial")
    private AfterTrial afterTrial;

    @JsonProperty("contact_url")
    private String contactUrl;

    @JsonProperty("cta_label")
    private String ctaLabel;

    @JsonProperty("cta_url")
    private String ctaUrl;

    @JsonProperty("custom_price")
    private CustomCardPrice customPrice;

    @JsonProperty("free")
    private Boolean free;

    @JsonProperty("hide_price")
    private Boolean hidePrice;

    @JsonProperty("highlights")
    private List<String> highlights;

    @JsonProperty("includes_plan_name")
    private String includesPlanName;

    @JsonProperty("name")
    private String name;

    @JsonProperty("option_note")
    private String optionNote;

    @JsonProperty("options")
    private List<String> options;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("popular")
    private Boolean popular;

    @JsonProperty("price")
    private CardPrice price;

    @JsonProperty("sales_led")
    private Boolean salesLed;

    @JsonProperty("tagline")
    private String tagline;

    @JsonProperty("trial_days")
    private Integer trialDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PricingCard() {}

    private PricingCard(Builder builder) {
        this.afterTrial = builder.afterTrial;
        this.contactUrl = builder.contactUrl;
        this.ctaLabel = builder.ctaLabel;
        this.ctaUrl = builder.ctaUrl;
        this.customPrice = builder.customPrice;
        this.free = builder.free;
        this.hidePrice = builder.hidePrice;
        this.highlights = Utils.copyList(builder.highlights);
        this.includesPlanName = builder.includesPlanName;
        this.name = builder.name;
        this.optionNote = builder.optionNote;
        this.options = Utils.copyList(builder.options);
        this.plan = builder.plan;
        this.popular = builder.popular;
        this.price = builder.price;
        this.salesLed = builder.salesLed;
        this.tagline = builder.tagline;
        this.trialDays = builder.trialDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PricingCard}.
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
        builder.afterTrial = afterTrial;
        builder.contactUrl = contactUrl;
        builder.ctaLabel = ctaLabel;
        builder.ctaUrl = ctaUrl;
        builder.customPrice = customPrice;
        builder.free = free;
        builder.hidePrice = hidePrice;
        builder.highlights = Utils.mutableList(highlights);
        builder.includesPlanName = includesPlanName;
        builder.name = name;
        builder.optionNote = optionNote;
        builder.options = Utils.mutableList(options);
        builder.plan = plan;
        builder.popular = popular;
        builder.price = price;
        builder.salesLed = salesLed;
        builder.tagline = tagline;
        builder.trialDays = trialDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * With a trial started today: what is billed each period once it ends, the card's base price;
     * none when the price is not shown or has no base.
     *
     * @return the value, empty when unset
     */
    public Optional<AfterTrial> afterTrial() {
        return Optional.ofNullable(afterTrial);
    }

    /**
     * Where a sales-led card's button leads.
     *
     * @return the value, empty when unset
     */
    public Optional<String> contactUrl() {
        return Optional.ofNullable(contactUrl);
    }

    /**
     * The label of the card's button.
     *
     * @return the value, empty when unset
     */
    public Optional<String> ctaLabel() {
        return Optional.ofNullable(ctaLabel);
    }

    /**
     * Where a self-serve card's button leads: the product family's sign-up URL or Meteroid's hosted
     * checkout, with <code>plan</code>, <code>currency</code> and <code>option</code> (when the
     * plan sells the option shown) as query parameters. For a card with <code>price.levels</code>,
     * append <code>capacity</code>, the <code>included</code> of the level picked. Append the
     * visitor's <code>utm_*</code> parameters too, so the purchase is attributed to its campaign.
     * Absent on a sales-led card (see <code>contact_url</code>), or while the product family has no
     * sign-up URL.
     *
     * @return the value, empty when unset
     */
    public Optional<String> ctaUrl() {
        return Optional.ofNullable(ctaUrl);
    }

    /**
     * The price as the operator wrote it, to show in place of <code>price</code> (and of "Custom
     * pricing" when the price is hidden).
     *
     * @return the value, empty when unset
     */
    public Optional<CustomCardPrice> customPrice() {
        return Optional.ofNullable(customPrice);
    }

    /**
     * Its price is 0 with no other item: nothing to pay.
     *
     * @return the value, never null
     */
    public Boolean free() {
        return Utils.required(free, "free");
    }

    /**
     * The price is not shown: <code>price</code> is none and the card reads "Custom pricing".
     *
     * @return the value, never null
     */
    public Boolean hidePrice() {
        return Utils.required(hidePrice, "hide_price");
    }

    /**
     * The lines listed on the card.
     *
     * @return the value, never null
     */
    public List<String> highlights() {
        return Utils.required(highlights, "highlights");
    }

    /**
     * "Everything in &lt;plan&gt;, plus".
     *
     * @return the value, empty when unset
     */
    public Optional<String> includesPlanName() {
        return Optional.ofNullable(includesPlanName);
    }

    /**
     * The plan's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Under the price when the plan does not sell the option shown ("Billed monthly").
     *
     * @return the value, empty when unset
     */
    public Optional<String> optionNote() {
        return Optional.ofNullable(optionNote);
    }

    /**
     * The aliases of the options the plan sells in the currency.
     *
     * @return the value, never null
     */
    public List<String> options() {
        return Utils.required(options, "options");
    }

    /**
     * The plan, without version or option.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * Highlighted.
     *
     * @return the value, never null
     */
    public Boolean popular() {
        return Utils.required(popular, "popular");
    }

    /**
     * Absent when the plan is not sold in the currency, or its price is hidden.
     *
     * @return the value, empty when unset
     */
    public Optional<CardPrice> price() {
        return Optional.ofNullable(price);
    }

    /**
     * Sold by contacting sales.
     *
     * @return the value, never null
     */
    public Boolean salesLed() {
        return Utils.required(salesLed, "sales_led");
    }

    /**
     * The plan's listing tagline.
     *
     * @return the value, empty when unset
     */
    public Optional<String> tagline() {
        return Optional.ofNullable(tagline);
    }

    /**
     * The trial's length in days, when the plan has one.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> trialDays() {
        return Optional.ofNullable(trialDays);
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
        PricingCard that = (PricingCard) o;
        return Objects.equals(afterTrial, that.afterTrial)
                && Objects.equals(contactUrl, that.contactUrl)
                && Objects.equals(ctaLabel, that.ctaLabel)
                && Objects.equals(ctaUrl, that.ctaUrl)
                && Objects.equals(customPrice, that.customPrice)
                && Objects.equals(free, that.free)
                && Objects.equals(hidePrice, that.hidePrice)
                && Objects.equals(highlights, that.highlights)
                && Objects.equals(includesPlanName, that.includesPlanName)
                && Objects.equals(name, that.name)
                && Objects.equals(optionNote, that.optionNote)
                && Objects.equals(options, that.options)
                && Objects.equals(plan, that.plan)
                && Objects.equals(popular, that.popular)
                && Objects.equals(price, that.price)
                && Objects.equals(salesLed, that.salesLed)
                && Objects.equals(tagline, that.tagline)
                && Objects.equals(trialDays, that.trialDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                afterTrial,
                contactUrl,
                ctaLabel,
                ctaUrl,
                customPrice,
                free,
                hidePrice,
                highlights,
                includesPlanName,
                name,
                optionNote,
                options,
                plan,
                popular,
                price,
                salesLed,
                tagline,
                trialDays,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PricingCard{"
                + "afterTrial="
                + afterTrial
                + ", contactUrl="
                + contactUrl
                + ", ctaLabel="
                + ctaLabel
                + ", ctaUrl="
                + ctaUrl
                + ", customPrice="
                + customPrice
                + ", free="
                + free
                + ", hidePrice="
                + hidePrice
                + ", highlights="
                + highlights
                + ", includesPlanName="
                + includesPlanName
                + ", name="
                + name
                + ", optionNote="
                + optionNote
                + ", options="
                + options
                + ", plan="
                + plan
                + ", popular="
                + popular
                + ", price="
                + price
                + ", salesLed="
                + salesLed
                + ", tagline="
                + tagline
                + ", trialDays="
                + trialDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PricingCard}. */
    public static final class Builder {
        private AfterTrial afterTrial;
        private String contactUrl;
        private String ctaLabel;
        private String ctaUrl;
        private CustomCardPrice customPrice;
        private Boolean free;
        private Boolean hidePrice;
        private List<String> highlights;
        private String includesPlanName;
        private String name;
        private String optionNote;
        private List<String> options;
        private PlanRef plan;
        private Boolean popular;
        private CardPrice price;
        private Boolean salesLed;
        private String tagline;
        private Integer trialDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * With a trial started today: what is billed each period once it ends, the card's base
         * price; none when the price is not shown or has no base.
         *
         * @param afterTrial the value
         * @return this builder
         */
        public Builder afterTrial(AfterTrial afterTrial) {
            this.afterTrial = afterTrial;
            return this;
        }

        /**
         * Where a sales-led card's button leads.
         *
         * @param contactUrl the value
         * @return this builder
         */
        public Builder contactUrl(String contactUrl) {
            this.contactUrl = contactUrl;
            return this;
        }

        /**
         * The label of the card's button.
         *
         * @param ctaLabel the value
         * @return this builder
         */
        public Builder ctaLabel(String ctaLabel) {
            this.ctaLabel = ctaLabel;
            return this;
        }

        /**
         * Where a self-serve card's button leads: the product family's sign-up URL or Meteroid's
         * hosted checkout, with <code>plan</code>, <code>currency</code> and <code>option</code>
         * (when the plan sells the option shown) as query parameters. For a card with <code>
         * price.levels</code>, append <code>capacity</code>, the <code>included</code> of the level
         * picked. Append the visitor's <code>utm_*</code> parameters too, so the purchase is
         * attributed to its campaign. Absent on a sales-led card (see <code>contact_url</code>), or
         * while the product family has no sign-up URL.
         *
         * @param ctaUrl the value
         * @return this builder
         */
        public Builder ctaUrl(String ctaUrl) {
            this.ctaUrl = ctaUrl;
            return this;
        }

        /**
         * The price as the operator wrote it, to show in place of <code>price</code> (and of
         * "Custom pricing" when the price is hidden).
         *
         * @param customPrice the value
         * @return this builder
         */
        public Builder customPrice(CustomCardPrice customPrice) {
            this.customPrice = customPrice;
            return this;
        }

        /**
         * Its price is 0 with no other item: nothing to pay.
         *
         * @param free the value
         * @return this builder
         */
        public Builder free(Boolean free) {
            this.free = free;
            return this;
        }

        /**
         * The price is not shown: <code>price</code> is none and the card reads "Custom pricing".
         *
         * @param hidePrice the value
         * @return this builder
         */
        public Builder hidePrice(Boolean hidePrice) {
            this.hidePrice = hidePrice;
            return this;
        }

        /**
         * The lines listed on the card.
         *
         * @param highlights the value
         * @return this builder
         */
        public Builder highlights(List<String> highlights) {
            this.highlights = Utils.mutableList(highlights);
            return this;
        }

        /**
         * Adds an item to {@code highlights}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHighlightsItem(String item) {
            if (this.highlights == null) {
                this.highlights = new ArrayList<>();
            }
            this.highlights.add(item);
            return this;
        }

        /**
         * "Everything in &lt;plan&gt;, plus".
         *
         * @param includesPlanName the value
         * @return this builder
         */
        public Builder includesPlanName(String includesPlanName) {
            this.includesPlanName = includesPlanName;
            return this;
        }

        /**
         * The plan's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Under the price when the plan does not sell the option shown ("Billed monthly").
         *
         * @param optionNote the value
         * @return this builder
         */
        public Builder optionNote(String optionNote) {
            this.optionNote = optionNote;
            return this;
        }

        /**
         * The aliases of the options the plan sells in the currency.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<String> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(String item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * The plan, without version or option.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Highlighted.
         *
         * @param popular the value
         * @return this builder
         */
        public Builder popular(Boolean popular) {
            this.popular = popular;
            return this;
        }

        /**
         * Absent when the plan is not sold in the currency, or its price is hidden.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(CardPrice price) {
            this.price = price;
            return this;
        }

        /**
         * Sold by contacting sales.
         *
         * @param salesLed the value
         * @return this builder
         */
        public Builder salesLed(Boolean salesLed) {
            this.salesLed = salesLed;
            return this;
        }

        /**
         * The plan's listing tagline.
         *
         * @param tagline the value
         * @return this builder
         */
        public Builder tagline(String tagline) {
            this.tagline = tagline;
            return this;
        }

        /**
         * The trial's length in days, when the plan has one.
         *
         * @param trialDays the value
         * @return this builder
         */
        public Builder trialDays(Integer trialDays) {
            this.trialDays = trialDays;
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
         * The {@code PricingCard}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PricingCard build() {
            Utils.checkRequired(free, "free");
            Utils.checkRequired(hidePrice, "hide_price");
            Utils.checkRequired(highlights, "highlights");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(options, "options");
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(popular, "popular");
            Utils.checkRequired(salesLed, "sales_led");
            return new PricingCard(this);
        }
    }

    /**
     * Parse {@code json} as {@code PricingCard}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PricingCard fromJson(String json) {
        return Utils.parse(json, PricingCard.class);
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
