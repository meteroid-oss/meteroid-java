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
import com.meteroid.internal.Unions;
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
 * A subscription read whole.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Subscription {
    @JsonProperty("add_ons")
    private List<SubscribedAddOn> addOns;

    @JsonProperty("cancellation")
    private Cancellation cancellation;

    @JsonProperty("charges")
    private List<SubscriptionCharge> charges;

    @JsonProperty("checkout_session")
    private SubscriptionCheckout checkoutSession;

    @JsonProperty("contract_charges")
    private List<ContractCharge> contractCharges;

    @JsonProperty("coupons")
    private List<AppliedCoupon> coupons;

    @JsonProperty("entitlement_overrides")
    private List<Entitlement> entitlementOverrides;

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("metrics_not_attributed")
    private List<String> metricsNotAttributed;

    @JsonProperty("minimum")
    private Minimum minimum;

    @JsonProperty("portal")
    private SubscriptionPortal portal;

    @JsonProperty("quantities")
    private Map<String, QuantityState> quantities;

    @JsonProperty("schedule")
    private List<ScheduledChange> schedule;

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Subscription() {}

    private Subscription(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.cancellation = builder.cancellation;
        this.charges = Utils.copyList(builder.charges);
        this.checkoutSession = builder.checkoutSession;
        this.contractCharges = Utils.copyList(builder.contractCharges);
        this.coupons = Utils.copyList(builder.coupons);
        this.entitlementOverrides = Utils.copyList(builder.entitlementOverrides);
        this.levels = Utils.copyMap(builder.levels);
        this.metricsNotAttributed = Utils.copyList(builder.metricsNotAttributed);
        this.minimum = builder.minimum;
        this.portal = builder.portal;
        this.quantities = Utils.copyMap(builder.quantities);
        this.schedule = Utils.copyList(builder.schedule);
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Subscription}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.cancellation = cancellation;
        builder.charges = Utils.mutableList(charges);
        builder.checkoutSession = checkoutSession;
        builder.contractCharges = Utils.mutableList(contractCharges);
        builder.coupons = Utils.mutableList(coupons);
        builder.entitlementOverrides = Utils.mutableList(entitlementOverrides);
        builder.levels = Utils.mutableMap(levels);
        builder.metricsNotAttributed = Utils.mutableList(metricsNotAttributed);
        builder.minimum = minimum;
        builder.portal = portal;
        builder.quantities = Utils.mutableMap(quantities);
        builder.schedule = Utils.mutableList(schedule);
        builder.warnings = Utils.mutableList(warnings);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link SubscriptionSummary}, which this schema extends.
     *
     * @return the properties of this part
     */
    public SubscriptionSummary subscriptionSummary() {
        return Unions.convert(additionalProperties, SubscriptionSummary.class);
    }

    /**
     * The add-ons it holds.
     *
     * @return the value, never null
     */
    public List<SubscribedAddOn> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * The cancellation waiting for its date; absent when none is scheduled.
     *
     * @return the value, empty when unset
     */
    public Optional<Cancellation> cancellation() {
        return Optional.ofNullable(cancellation);
    }

    /**
     * The charges it bills: its plan's, its add-ons' and those added to it.
     *
     * @return the value, never null
     */
    public List<SubscriptionCharge> charges() {
        return Utils.required(charges, "charges");
    }

    /**
     * Answered by <code>POST /subscriptions</code> with <code>activation: on_checkout</code>: the
     * checkout session the customer pays on, which activates it. Absent otherwise.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionCheckout> checkoutSession() {
        return Optional.ofNullable(checkoutSession);
    }

    /**
     * What its contract bills once, apart from its charges: an early-termination fee, a milestone
     * of its payment schedule billed or billed by its ending. Absent when none.
     *
     * @return the value, empty when unset
     */
    public Optional<List<ContractCharge>> contractCharges() {
        return Optional.ofNullable(contractCharges);
    }

    /**
     * The codes redeemed on it, oldest first: a code's own discount, or the offer it gives.
     *
     * @return the value, never null
     */
    public List<AppliedCoupon> coupons() {
        return Utils.required(coupons, "coupons");
    }

    /**
     * Its own entitlement rows, the subscription tier (<code>set</code> only).
     *
     * @return the value, never null
     */
    public List<Entitlement> entitlementOverrides() {
        return Utils.required(entitlementOverrides, "entitlement_overrides");
    }

    /**
     * The level of each usage-levels charge, by product code, as the usage it includes: <code>
     * {"api": "10000"}</code>, its free level too (whose charge reads as an allowance, a <code>
     * usage</code> charge with <code>included</code> and its overage price).
     *
     * @return the value, never null
     */
    public Map<String, BigDecimal> levels() {
        return Utils.required(levels, "levels");
    }

    /**
     * With <code>metric_not_attributed</code>: the codes of the metrics it prices that are not
     * attributed to its resource's type, so it bills none of their usage.
     *
     * @return the value, never null
     */
    public List<String> metricsNotAttributed() {
        return Utils.required(metricsNotAttributed, "metrics_not_attributed");
    }

    /**
     * The floor on what it is billed each period; absent when it has none.
     *
     * @return the value, empty when unset
     */
    public Optional<Minimum> minimum() {
        return Optional.ofNullable(minimum);
    }

    /**
     * How the customer portal treats it: its own portal policy and the actions it sets over the
     * policy it follows.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionPortal> portal() {
        return Optional.ofNullable(portal);
    }

    /**
     * The managed quantities it holds (seats), by code.
     *
     * @return the value, never null
     */
    public Map<String, QuantityState> quantities() {
        return Utils.required(quantities, "quantities");
    }

    /**
     * The changes waiting for their date, soonest first.
     *
     * @return the value, never null
     */
    public List<ScheduledChange> schedule() {
        return Utils.required(schedule, "schedule");
    }

    /**
     * Read whole, what it is sold with as it stands: <code>plan_sold_for_mismatch</code> (the plan
     * is sold for another resource type than the subscription's resource, or for the customer),
     * <code>metric_not_attributed</code> (its resource never bills some metrics it prices).
     *
     * @return the value, never null
     */
    public List<String> warnings() {
        return Utils.required(warnings, "warnings");
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(subscriptionSummary().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        Subscription that = (Subscription) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(cancellation, that.cancellation)
                && Objects.equals(charges, that.charges)
                && Objects.equals(checkoutSession, that.checkoutSession)
                && Objects.equals(contractCharges, that.contractCharges)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(entitlementOverrides, that.entitlementOverrides)
                && Objects.equals(levels, that.levels)
                && Objects.equals(metricsNotAttributed, that.metricsNotAttributed)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(portal, that.portal)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                cancellation,
                charges,
                checkoutSession,
                contractCharges,
                coupons,
                entitlementOverrides,
                levels,
                metricsNotAttributed,
                minimum,
                portal,
                quantities,
                schedule,
                warnings,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Subscription{"
                + "addOns="
                + addOns
                + ", cancellation="
                + cancellation
                + ", charges="
                + charges
                + ", checkoutSession="
                + checkoutSession
                + ", contractCharges="
                + contractCharges
                + ", coupons="
                + coupons
                + ", entitlementOverrides="
                + entitlementOverrides
                + ", levels="
                + levels
                + ", metricsNotAttributed="
                + metricsNotAttributed
                + ", minimum="
                + minimum
                + ", portal="
                + portal
                + ", quantities="
                + quantities
                + ", schedule="
                + schedule
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Subscription}. */
    public static final class Builder {
        private List<SubscribedAddOn> addOns;
        private Cancellation cancellation;
        private List<SubscriptionCharge> charges;
        private SubscriptionCheckout checkoutSession;
        private List<ContractCharge> contractCharges;
        private List<AppliedCoupon> coupons;
        private List<Entitlement> entitlementOverrides;
        private Map<String, BigDecimal> levels;
        private List<String> metricsNotAttributed;
        private Minimum minimum;
        private SubscriptionPortal portal;
        private Map<String, QuantityState> quantities;
        private List<ScheduledChange> schedule;
        private List<String> warnings;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link SubscriptionSummary}, which this schema extends.
         *
         * @param subscriptionSummary the properties
         * @return this builder
         */
        public Builder subscriptionSummary(SubscriptionSummary subscriptionSummary) {
            additionalProperties.putAll(Utils.properties(subscriptionSummary));
            return this;
        }

        /**
         * The add-ons it holds.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<SubscribedAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(SubscribedAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The cancellation waiting for its date; absent when none is scheduled.
         *
         * @param cancellation the value
         * @return this builder
         */
        public Builder cancellation(Cancellation cancellation) {
            this.cancellation = cancellation;
            return this;
        }

        /**
         * The charges it bills: its plan's, its add-ons' and those added to it.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(List<SubscriptionCharge> charges) {
            this.charges = Utils.mutableList(charges);
            return this;
        }

        /**
         * Adds an item to {@code charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChargesItem(SubscriptionCharge item) {
            if (this.charges == null) {
                this.charges = new ArrayList<>();
            }
            this.charges.add(item);
            return this;
        }

        /**
         * Answered by <code>POST /subscriptions</code> with <code>activation: on_checkout</code>:
         * the checkout session the customer pays on, which activates it. Absent otherwise.
         *
         * @param checkoutSession the value
         * @return this builder
         */
        public Builder checkoutSession(SubscriptionCheckout checkoutSession) {
            this.checkoutSession = checkoutSession;
            return this;
        }

        /**
         * What its contract bills once, apart from its charges: an early-termination fee, a
         * milestone of its payment schedule billed or billed by its ending. Absent when none.
         *
         * @param contractCharges the value
         * @return this builder
         */
        public Builder contractCharges(List<ContractCharge> contractCharges) {
            this.contractCharges = Utils.mutableList(contractCharges);
            return this;
        }

        /**
         * Adds an item to {@code contract_charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContractChargesItem(ContractCharge item) {
            if (this.contractCharges == null) {
                this.contractCharges = new ArrayList<>();
            }
            this.contractCharges.add(item);
            return this;
        }

        /**
         * The codes redeemed on it, oldest first: a code's own discount, or the offer it gives.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<AppliedCoupon> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(AppliedCoupon item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
        }

        /**
         * Its own entitlement rows, the subscription tier (<code>set</code> only).
         *
         * @param entitlementOverrides the value
         * @return this builder
         */
        public Builder entitlementOverrides(List<Entitlement> entitlementOverrides) {
            this.entitlementOverrides = Utils.mutableList(entitlementOverrides);
            return this;
        }

        /**
         * Adds an item to {@code entitlement_overrides}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementOverridesItem(Entitlement item) {
            if (this.entitlementOverrides == null) {
                this.entitlementOverrides = new ArrayList<>();
            }
            this.entitlementOverrides.add(item);
            return this;
        }

        /**
         * The level of each usage-levels charge, by product code, as the usage it includes: <code>
         * {"api": "10000"}</code>, its free level too (whose charge reads as an allowance, a <code>
         * usage</code> charge with <code>included</code> and its overage price).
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
         * With <code>metric_not_attributed</code>: the codes of the metrics it prices that are not
         * attributed to its resource's type, so it bills none of their usage.
         *
         * @param metricsNotAttributed the value
         * @return this builder
         */
        public Builder metricsNotAttributed(List<String> metricsNotAttributed) {
            this.metricsNotAttributed = Utils.mutableList(metricsNotAttributed);
            return this;
        }

        /**
         * Adds an item to {@code metrics_not_attributed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMetricsNotAttributedItem(String item) {
            if (this.metricsNotAttributed == null) {
                this.metricsNotAttributed = new ArrayList<>();
            }
            this.metricsNotAttributed.add(item);
            return this;
        }

        /**
         * The floor on what it is billed each period; absent when it has none.
         *
         * @param minimum the value
         * @return this builder
         */
        public Builder minimum(Minimum minimum) {
            this.minimum = minimum;
            return this;
        }

        /**
         * How the customer portal treats it: its own portal policy and the actions it sets over the
         * policy it follows.
         *
         * @param portal the value
         * @return this builder
         */
        public Builder portal(SubscriptionPortal portal) {
            this.portal = portal;
            return this;
        }

        /**
         * The managed quantities it holds (seats), by code.
         *
         * @param quantities the value
         * @return this builder
         */
        public Builder quantities(Map<String, QuantityState> quantities) {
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
        public Builder putQuantitiesItem(String key, QuantityState item) {
            if (this.quantities == null) {
                this.quantities = new LinkedHashMap<>();
            }
            this.quantities.put(key, item);
            return this;
        }

        /**
         * The changes waiting for their date, soonest first.
         *
         * @param schedule the value
         * @return this builder
         */
        public Builder schedule(List<ScheduledChange> schedule) {
            this.schedule = Utils.mutableList(schedule);
            return this;
        }

        /**
         * Adds an item to {@code schedule}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addScheduleItem(ScheduledChange item) {
            if (this.schedule == null) {
                this.schedule = new ArrayList<>();
            }
            this.schedule.add(item);
            return this;
        }

        /**
         * Read whole, what it is sold with as it stands: <code>plan_sold_for_mismatch</code> (the
         * plan is sold for another resource type than the subscription's resource, or for the
         * customer), <code>metric_not_attributed</code> (its resource never bills some metrics it
         * prices).
         *
         * @param warnings the value
         * @return this builder
         */
        public Builder warnings(List<String> warnings) {
            this.warnings = Utils.mutableList(warnings);
            return this;
        }

        /**
         * Adds an item to {@code warnings}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWarningsItem(String item) {
            if (this.warnings == null) {
                this.warnings = new ArrayList<>();
            }
            this.warnings.add(item);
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
         * The {@code Subscription}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Subscription build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(charges, "charges");
            Utils.checkRequired(coupons, "coupons");
            Utils.checkRequired(entitlementOverrides, "entitlement_overrides");
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(metricsNotAttributed, "metrics_not_attributed");
            Utils.checkRequired(quantities, "quantities");
            Utils.checkRequired(schedule, "schedule");
            Utils.checkRequired(warnings, "warnings");
            return new Subscription(this);
        }
    }

    /**
     * Parse {@code json} as {@code Subscription}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Subscription fromJson(String json) {
        return Utils.parse(json, Subscription.class);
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
