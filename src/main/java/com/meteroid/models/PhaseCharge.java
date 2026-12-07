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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A charge a phase prices, adds or removes: one of the subscription's (<code>charge</code>), one of
 * the plan's (<code>plan_charge</code>), or one it adds (<code>added</code>, or <code>new_product
 * </code> for a product it makes). A charge named is priced by one amount (<code>price</code>), an
 * amount in each option and currency the plan sells it in (<code>prices</code>, a plan's phases, as
 * its charges list them), a price of any model (<code>model</code>) or a catalog price of its
 * product (<code>price_id</code>), or <code>removed</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PhaseCharge {
    @JsonProperty("added")
    private Charge added;

    @JsonProperty("charge")
    private String charge;

    @JsonProperty("model")
    private PriceModel model;

    @JsonProperty("name")
    private String name;

    @JsonProperty("new_product")
    private PhaseNewProduct newProduct;

    @JsonProperty("plan_charge")
    private String planCharge;

    @JsonProperty("price")
    private BigDecimal price;

    @JsonProperty("price_id")
    private String priceId;

    @JsonProperty("prices")
    private List<ChargePrice> prices;

    @JsonProperty("removed")
    private Boolean removed;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PhaseCharge() {}

    private PhaseCharge(Builder builder) {
        this.added = builder.added;
        this.charge = builder.charge;
        this.model = builder.model;
        this.name = builder.name;
        this.newProduct = builder.newProduct;
        this.planCharge = builder.planCharge;
        this.price = builder.price;
        this.priceId = builder.priceId;
        this.prices = Utils.copyList(builder.prices);
        this.removed = builder.removed;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PhaseCharge}.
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
        builder.added = added;
        builder.charge = charge;
        builder.model = model;
        builder.name = name;
        builder.newProduct = newProduct;
        builder.planCharge = planCharge;
        builder.price = price;
        builder.priceId = priceId;
        builder.prices = Utils.mutableList(prices);
        builder.removed = removed;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A charge the phase adds, with one price in the subscription's currency, or none and a catalog
     * price of its product (<code>price_id</code>): the next phase restating it continues it, one
     * leaving it out ends it.
     *
     * @return the value, empty when unset
     */
    public Optional<Charge> added() {
        return Optional.ofNullable(added);
    }

    /**
     * The subscription's charge, in a subscription's timeline: the <code>id</code> its charge reads
     * on <code>GET /subscriptions/{id_or_external_id}</code> (<code>sub_price_…</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> charge() {
        return Optional.ofNullable(charge);
    }

    /**
     * A price of any model, in the subscription's currency and major units, on the charge's
     * cadence: the charge keeps how it bills its product. Read when v2 can express it.
     *
     * @return the value, empty when unset
     */
    public Optional<PriceModel> model() {
        return Optional.ofNullable(model);
    }

    /**
     * Read only.
     *
     * @return the value, empty when unset
     */
    public Optional<String> name() {
        return Optional.ofNullable(name);
    }

    /**
     * A charge the phase adds for a product it makes, as <code>added</code>; read so until the
     * phase is set, then as <code>added</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<PhaseNewProduct> newProduct() {
        return Optional.ofNullable(newProduct);
    }

    /**
     * The plan's charge, by its id or its product's code: of the plan this phase or an earlier one
     * switches to, else of the plan bought. In a subscription's timeline, a charge of the plan it
     * is on is named by id only: the <code>plan_charge</code> its charge reads on <code>
     * GET /subscriptions/{id_or_external_id}</code> (<code>price_…</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> planCharge() {
        return Optional.ofNullable(planCharge);
    }

    /**
     * One amount, in the subscription's currency: a rate, a seat's or a unit's price, or a
     * capacity's base rate.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> price() {
        return Optional.ofNullable(price);
    }

    /**
     * A catalog price of the charge's product, in the subscription's currency.
     *
     * @return the value, empty when unset
     */
    public Optional<String> priceId() {
        return Optional.ofNullable(priceId);
    }

    /**
     * A plan's phase: the plan charge's price in each option and currency the plan sells it in, as
     * its <code>charges</code> list them (any model; <code>option</code> <code>*</code> for every
     * option), every one of them; a subscription takes its own option's and currency's. Needed for
     * a charge sold at several prices, where one <code>price</code> or <code>model</code> would
     * name none.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ChargePrice>> prices() {
        return Optional.ofNullable(prices);
    }

    /**
     * Billed nothing over the phase; the next phase not removing it bills it again.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> removed() {
        return Optional.ofNullable(removed);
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
        PhaseCharge that = (PhaseCharge) o;
        return Objects.equals(added, that.added)
                && Objects.equals(charge, that.charge)
                && Objects.equals(model, that.model)
                && Objects.equals(name, that.name)
                && Objects.equals(newProduct, that.newProduct)
                && Objects.equals(planCharge, that.planCharge)
                && Objects.equals(price, that.price)
                && Objects.equals(priceId, that.priceId)
                && Objects.equals(prices, that.prices)
                && Objects.equals(removed, that.removed)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                added,
                charge,
                model,
                name,
                newProduct,
                planCharge,
                price,
                priceId,
                prices,
                removed,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PhaseCharge{"
                + "added="
                + added
                + ", charge="
                + charge
                + ", model="
                + model
                + ", name="
                + name
                + ", newProduct="
                + newProduct
                + ", planCharge="
                + planCharge
                + ", price="
                + price
                + ", priceId="
                + priceId
                + ", prices="
                + prices
                + ", removed="
                + removed
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PhaseCharge}. */
    public static final class Builder {
        private Charge added;
        private String charge;
        private PriceModel model;
        private String name;
        private PhaseNewProduct newProduct;
        private String planCharge;
        private BigDecimal price;
        private String priceId;
        private List<ChargePrice> prices;
        private Boolean removed;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A charge the phase adds, with one price in the subscription's currency, or none and a
         * catalog price of its product (<code>price_id</code>): the next phase restating it
         * continues it, one leaving it out ends it.
         *
         * @param added the value
         * @return this builder
         */
        public Builder added(Charge added) {
            this.added = added;
            return this;
        }

        /**
         * The subscription's charge, in a subscription's timeline: the <code>id</code> its charge
         * reads on <code>GET /subscriptions/{id_or_external_id}</code> (<code>sub_price_…</code>).
         *
         * @param charge the value
         * @return this builder
         */
        public Builder charge(String charge) {
            this.charge = charge;
            return this;
        }

        /**
         * A price of any model, in the subscription's currency and major units, on the charge's
         * cadence: the charge keeps how it bills its product. Read when v2 can express it.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(PriceModel model) {
            this.model = model;
            return this;
        }

        /**
         * Read only.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * A charge the phase adds for a product it makes, as <code>added</code>; read so until the
         * phase is set, then as <code>added</code>.
         *
         * @param newProduct the value
         * @return this builder
         */
        public Builder newProduct(PhaseNewProduct newProduct) {
            this.newProduct = newProduct;
            return this;
        }

        /**
         * The plan's charge, by its id or its product's code: of the plan this phase or an earlier
         * one switches to, else of the plan bought. In a subscription's timeline, a charge of the
         * plan it is on is named by id only: the <code>plan_charge</code> its charge reads on
         * <code>GET /subscriptions/{id_or_external_id}</code> (<code>price_…</code>).
         *
         * @param planCharge the value
         * @return this builder
         */
        public Builder planCharge(String planCharge) {
            this.planCharge = planCharge;
            return this;
        }

        /**
         * One amount, in the subscription's currency: a rate, a seat's or a unit's price, or a
         * capacity's base rate.
         *
         * @param price the value
         * @return this builder
         */
        public Builder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        /**
         * A catalog price of the charge's product, in the subscription's currency.
         *
         * @param priceId the value
         * @return this builder
         */
        public Builder priceId(String priceId) {
            this.priceId = priceId;
            return this;
        }

        /**
         * A plan's phase: the plan charge's price in each option and currency the plan sells it in,
         * as its <code>charges</code> list them (any model; <code>option</code> <code>*</code> for
         * every option), every one of them; a subscription takes its own option's and currency's.
         * Needed for a charge sold at several prices, where one <code>price</code> or <code>model
         * </code> would name none.
         *
         * @param prices the value
         * @return this builder
         */
        public Builder prices(List<ChargePrice> prices) {
            this.prices = Utils.mutableList(prices);
            return this;
        }

        /**
         * Adds an item to {@code prices}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPricesItem(ChargePrice item) {
            if (this.prices == null) {
                this.prices = new ArrayList<>();
            }
            this.prices.add(item);
            return this;
        }

        /**
         * Billed nothing over the phase; the next phase not removing it bills it again.
         *
         * @param removed the value
         * @return this builder
         */
        public Builder removed(Boolean removed) {
            this.removed = removed;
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
         * The {@code PhaseCharge}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PhaseCharge build() {
            return new PhaseCharge(this);
        }
    }

    /**
     * Parse {@code json} as {@code PhaseCharge}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PhaseCharge fromJson(String json) {
        return Utils.parse(json, PhaseCharge.class);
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
