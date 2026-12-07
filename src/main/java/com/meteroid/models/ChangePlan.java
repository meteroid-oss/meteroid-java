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
 * A move to another plan, option or version.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ChangePlan {
    @JsonProperty("checkout")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeCheckoutInput> checkout = JsonField.missing();

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("plan")
    private String plan;

    @JsonProperty("prices")
    private Map<String, BigDecimal> prices;

    @JsonProperty("quantities")
    private Map<String, BigDecimal> quantities;

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    @JsonProperty("when")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<When> when = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChangePlan() {}

    private ChangePlan(Builder builder) {
        this.checkout = builder.checkout;
        this.levels = Utils.copyMap(builder.levels);
        this.option = builder.option;
        this.plan = builder.plan;
        this.prices = Utils.copyMap(builder.prices);
        this.quantities = Utils.copyMap(builder.quantities);
        this.version = builder.version;
        this.when = builder.when;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChangePlan}.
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
        builder.checkout = checkout;
        builder.levels = Utils.mutableMap(levels);
        builder.option = option;
        builder.plan = plan;
        builder.prices = Utils.mutableMap(prices);
        builder.quantities = Utils.mutableMap(quantities);
        builder.version = version;
        builder.when = when;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Sold at a checkout: when the change is an immediate upgrade and the customer can pay online,
     * it is not made yet; the answer is <code>checkout_required</code> with the <code>checkout
     * </code> to send the customer to, and the change is made once it is paid. Otherwise the change
     * is made as without it. Not with <code>prices</code>: a checkout sells the plan's own prices.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeCheckoutInput> checkout() {
        return checkout.asOptional();
    }

    /**
     * Levels on the new plan, by product code; the level held when the new plan sells it.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * The option's alias. Left out: the subscription's own alias when the new version sells it in
     * the subscription's currency, else the option billing on the same period, else the first sold
     * there. A subscription never changes currency: a version not sold in it is refused.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * The plan moved to, by code or id.
     *
     * @return the value, never null
     */
    public String plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * Prices on the new plan, by product code: a charge priced by one amount (a rate, a seat, a
     * capacity) at its own price, a decimal in the subscription's currency, over the list price.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> prices() {
        return Optional.ofNullable(prices);
    }

    /**
     * Seat counts on the new plan, by managed quantity code; the counts held when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> quantities() {
        return Optional.ofNullable(quantities);
    }

    /**
     * A published version's number; the active one when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> version() {
        return version.asOptional();
    }

    /**
     * Required: <code>immediate</code> or <code>period_end</code>; a downgrade at the period's end
     * only. Left out on a subscription billing nothing (a free plan, no period to wait for): <code>
     * immediate</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<When> when() {
        return when.asOptional();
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
        ChangePlan that = (ChangePlan) o;
        return Objects.equals(checkout, that.checkout)
                && Objects.equals(levels, that.levels)
                && Objects.equals(option, that.option)
                && Objects.equals(plan, that.plan)
                && Objects.equals(prices, that.prices)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(version, that.version)
                && Objects.equals(when, that.when)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                checkout,
                levels,
                option,
                plan,
                prices,
                quantities,
                version,
                when,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ChangePlan{"
                + "checkout="
                + checkout
                + ", levels="
                + levels
                + ", option="
                + option
                + ", plan="
                + plan
                + ", prices="
                + prices
                + ", quantities="
                + quantities
                + ", version="
                + version
                + ", when="
                + when
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChangePlan}. */
    public static final class Builder {
        private JsonField<ChangeCheckoutInput> checkout = JsonField.missing();
        private Map<String, BigDecimal> levels;
        private JsonField<String> option = JsonField.missing();
        private String plan;
        private Map<String, BigDecimal> prices;
        private Map<String, BigDecimal> quantities;
        private JsonField<Integer> version = JsonField.missing();
        private JsonField<When> when = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sold at a checkout: when the change is an immediate upgrade and the customer can pay
         * online, it is not made yet; the answer is <code>checkout_required</code> with the <code>
         * checkout</code> to send the customer to, and the change is made once it is paid.
         * Otherwise the change is made as without it. Not with <code>prices</code>: a checkout
         * sells the plan's own prices.
         *
         * @param checkout the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder checkout(ChangeCheckoutInput checkout) {
            this.checkout = JsonField.ofNullable(checkout);
            return this;
        }

        /**
         * Levels on the new plan, by product code; the level held when the new plan sells it.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(Map<String, BigDecimal> levels) {
            this.levels = Utils.mutableMap(levels);
            return this;
        }

        /**
         * Puts an entry in {@code levels}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLevelsItem(String key, BigDecimal item) {
            if (this.levels == null) {
                this.levels = new LinkedHashMap<>();
            }
            this.levels.put(key, item);
            return this;
        }

        /**
         * The option's alias. Left out: the subscription's own alias when the new version sells it
         * in the subscription's currency, else the option billing on the same period, else the
         * first sold there. A subscription never changes currency: a version not sold in it is
         * refused.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * The plan moved to, by code or id.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Prices on the new plan, by product code: a charge priced by one amount (a rate, a seat, a
         * capacity) at its own price, a decimal in the subscription's currency, over the list
         * price.
         *
         * @param prices the value
         * @return this builder
         */
        public Builder prices(Map<String, BigDecimal> prices) {
            this.prices = Utils.mutableMap(prices);
            return this;
        }

        /**
         * Puts an entry in {@code prices}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPricesItem(String key, BigDecimal item) {
            if (this.prices == null) {
                this.prices = new LinkedHashMap<>();
            }
            this.prices.put(key, item);
            return this;
        }

        /**
         * Seat counts on the new plan, by managed quantity code; the counts held when left out.
         *
         * @param quantities the value
         * @return this builder
         */
        public Builder quantities(Map<String, BigDecimal> quantities) {
            this.quantities = Utils.mutableMap(quantities);
            return this;
        }

        /**
         * Puts an entry in {@code quantities}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putQuantitiesItem(String key, BigDecimal item) {
            if (this.quantities == null) {
                this.quantities = new LinkedHashMap<>();
            }
            this.quantities.put(key, item);
            return this;
        }

        /**
         * A published version's number; the active one when left out.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * Required: <code>immediate</code> or <code>period_end</code>; a downgrade at the period's
         * end only. Left out on a subscription billing nothing (a free plan, no period to wait
         * for): <code>immediate</code>.
         *
         * @param when the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder when(When when) {
            this.when = JsonField.ofNullable(when);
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
         * The {@code ChangePlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChangePlan build() {
            Utils.checkRequired(plan, "plan");
            return new ChangePlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChangePlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ChangePlan fromJson(String json) {
        return Utils.parse(json, ChangePlan.class);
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
