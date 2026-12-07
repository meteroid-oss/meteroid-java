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
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A hosted checkout of a plan to create, its purchase named as <code>POST /subscriptions</code>
 * names it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCheckoutSession {
    @JsonProperty("add_ons")
    private List<AddOnPurchase> addOns;

    @JsonProperty("billing_day_anchor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> billingDayAnchor = JsonField.missing();

    @JsonProperty("cancel_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> cancelUrl = JsonField.missing();

    @JsonProperty("charges")
    private CreateCharges charges;

    @JsonProperty("coupons")
    private List<String> coupons;

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> endDate = JsonField.missing();

    @JsonProperty("expires_in_hours")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> expiresInHours = JsonField.missing();

    @JsonProperty("invoicing")
    private InvoicingInput invoicing;

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("metadata")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> metadata = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionOfferInput> offer = JsonField.missing();

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("plan")
    private String plan;

    @JsonProperty("quantities")
    private Map<String, BigDecimal> quantities;

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    @JsonProperty("start_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> startDate = JsonField.missing();

    @JsonProperty("success_url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> successUrl = JsonField.missing();

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionTrialInput> trial = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCheckoutSession() {}

    private CreateCheckoutSession(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.billingDayAnchor = builder.billingDayAnchor;
        this.cancelUrl = builder.cancelUrl;
        this.charges = builder.charges;
        this.coupons = Utils.copyList(builder.coupons);
        this.currency = builder.currency;
        this.customer = builder.customer;
        this.endDate = builder.endDate;
        this.expiresInHours = builder.expiresInHours;
        this.invoicing = builder.invoicing;
        this.levels = Utils.copyMap(builder.levels);
        this.metadata = builder.metadata.map(Utils::copyMap);
        this.offer = builder.offer;
        this.option = builder.option;
        this.plan = builder.plan;
        this.quantities = Utils.copyMap(builder.quantities);
        this.resource = builder.resource;
        this.startDate = builder.startDate;
        this.successUrl = builder.successUrl;
        this.trial = builder.trial;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCheckoutSession}.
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
        builder.billingDayAnchor = billingDayAnchor;
        builder.cancelUrl = cancelUrl;
        builder.charges = charges;
        builder.coupons = Utils.mutableList(coupons);
        builder.currency = currency;
        builder.customer = customer;
        builder.endDate = endDate;
        builder.expiresInHours = expiresInHours;
        builder.invoicing = invoicing;
        builder.levels = Utils.mutableMap(levels);
        builder.metadata = metadata.map(Utils::mutableMap);
        builder.offer = offer;
        builder.option = option;
        builder.plan = plan;
        builder.quantities = Utils.mutableMap(quantities);
        builder.resource = resource;
        builder.startDate = startDate;
        builder.successUrl = successUrl;
        builder.trial = trial;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Add-ons bought with it, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<AddOnPurchase>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * The day of the month periods start on, 1 to 31; the start date's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> billingDayAnchor() {
        return billingDayAnchor.asOptional();
    }

    /**
     * Absolute http(s) URL offered to the customer to leave without paying.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> cancelUrl() {
        return cancelUrl.asOptional();
    }

    /**
     * How its charges differ from its plan's: prices overridden, charges added or left out.
     *
     * @return the value, empty when unset
     */
    public Optional<CreateCharges> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * Coupons, by id (<code>cou_…</code>) or code, 20 at most, each checked at <code>/coupons/*
     * </code> and redeemed when it is paid.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> coupons() {
        return Optional.ofNullable(coupons);
    }

    /**
     * What it is sold in (ISO 4217): its customer's, another refused (no need to send it). A
     * customer without one buys in the one sent, required unless the plan bills nothing, and takes
     * it on with the session.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * The customer's id, or its external id.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The day the subscription stops renewing; it renews until cancelled when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> endDate() {
        return endDate.asOptional();
    }

    /**
     * Hours before it expires, 1 to 8760: 1 by default, 0 for never.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> expiresInHours() {
        return expiresInHours.asOptional();
    }

    /**
     * How the subscription it creates is invoiced.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoicingInput> invoicing() {
        return Optional.ofNullable(invoicing);
    }

    /**
     * The level of each usage-levels charge, by product code, as the usage it includes.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * The integrator's own key-value data, kept with the session and read back as sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> metadata() {
        return metadata.asOptional();
    }

    /**
     * What the subscription it creates is given beside its plan: its trial and grants. Left out,
     * the plan's start offer, nothing when the customer already had it; <code>plan</code> or a
     * catalog offer the customer already had is refused (<code>already_redeemed</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<SubscriptionOfferInput> offer() {
        return offer.asOptional();
    }

    /**
     * The option's alias; the first the currency sells when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * The plan, by code or id.
     *
     * @return the value, never null
     */
    public String plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * The starting count of each managed quantity its seat charges count, by code.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> quantities() {
        return Optional.ofNullable(quantities);
    }

    /**
     * A stored resource of the customer the subscription is for, <code>{"id": …}</code> or <code>
     * {"type": …, "key": …}</code>; the whole customer when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * When billing starts, today or later; the day it is paid when left out or passed by then.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> startDate() {
        return startDate.asOptional();
    }

    /**
     * Absolute http(s) URL the customer is sent to once paid, <code>checkout_session_id</code>
     * appended.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> successUrl() {
        return successUrl.asOptional();
    }

    /**
     * A trial in place of the chosen offer's: none, or one of its own terms. Left out, the chosen
     * offer's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SubscriptionTrialInput> trial() {
        return trial.asOptional();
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
        CreateCheckoutSession that = (CreateCheckoutSession) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(cancelUrl, that.cancelUrl)
                && Objects.equals(charges, that.charges)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customer, that.customer)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(expiresInHours, that.expiresInHours)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(levels, that.levels)
                && Objects.equals(metadata, that.metadata)
                && Objects.equals(offer, that.offer)
                && Objects.equals(option, that.option)
                && Objects.equals(plan, that.plan)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(resource, that.resource)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(successUrl, that.successUrl)
                && Objects.equals(trial, that.trial)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                billingDayAnchor,
                cancelUrl,
                charges,
                coupons,
                currency,
                customer,
                endDate,
                expiresInHours,
                invoicing,
                levels,
                metadata,
                offer,
                option,
                plan,
                quantities,
                resource,
                startDate,
                successUrl,
                trial,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCheckoutSession{"
                + "addOns="
                + addOns
                + ", billingDayAnchor="
                + billingDayAnchor
                + ", cancelUrl="
                + cancelUrl
                + ", charges="
                + charges
                + ", coupons="
                + coupons
                + ", currency="
                + currency
                + ", customer="
                + customer
                + ", endDate="
                + endDate
                + ", expiresInHours="
                + expiresInHours
                + ", invoicing="
                + invoicing
                + ", levels="
                + levels
                + ", metadata="
                + metadata
                + ", offer="
                + offer
                + ", option="
                + option
                + ", plan="
                + plan
                + ", quantities="
                + quantities
                + ", resource="
                + resource
                + ", startDate="
                + startDate
                + ", successUrl="
                + successUrl
                + ", trial="
                + trial
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCheckoutSession}. */
    public static final class Builder {
        private List<AddOnPurchase> addOns;
        private JsonField<Integer> billingDayAnchor = JsonField.missing();
        private JsonField<String> cancelUrl = JsonField.missing();
        private CreateCharges charges;
        private List<String> coupons;
        private JsonField<String> currency = JsonField.missing();
        private String customer;
        private JsonField<LocalDate> endDate = JsonField.missing();
        private JsonField<Integer> expiresInHours = JsonField.missing();
        private InvoicingInput invoicing;
        private Map<String, BigDecimal> levels;
        private JsonField<Map<String, Object>> metadata = JsonField.missing();
        private JsonField<SubscriptionOfferInput> offer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private String plan;
        private Map<String, BigDecimal> quantities;
        private JsonField<ResourceName> resource = JsonField.missing();
        private JsonField<LocalDate> startDate = JsonField.missing();
        private JsonField<String> successUrl = JsonField.missing();
        private JsonField<SubscriptionTrialInput> trial = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Add-ons bought with it, 100 at most.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<AddOnPurchase> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(AddOnPurchase item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The day of the month periods start on, 1 to 31; the start date's when left out.
         *
         * @param billingDayAnchor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingDayAnchor(Integer billingDayAnchor) {
            this.billingDayAnchor = JsonField.ofNullable(billingDayAnchor);
            return this;
        }

        /**
         * Absolute http(s) URL offered to the customer to leave without paying.
         *
         * @param cancelUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder cancelUrl(String cancelUrl) {
            this.cancelUrl = JsonField.ofNullable(cancelUrl);
            return this;
        }

        /**
         * How its charges differ from its plan's: prices overridden, charges added or left out.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(CreateCharges charges) {
            this.charges = charges;
            return this;
        }

        /**
         * Coupons, by id (<code>cou_…</code>) or code, 20 at most, each checked at <code>/coupons/*
         * </code> and redeemed when it is paid.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<String> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(String item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
        }

        /**
         * What it is sold in (ISO 4217): its customer's, another refused (no need to send it). A
         * customer without one buys in the one sent, required unless the plan bills nothing, and
         * takes it on with the session.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * The customer's id, or its external id.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The day the subscription stops renewing; it renews until cancelled when left out.
         *
         * @param endDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = JsonField.ofNullable(endDate);
            return this;
        }

        /**
         * Hours before it expires, 1 to 8760: 1 by default, 0 for never.
         *
         * @param expiresInHours the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresInHours(Integer expiresInHours) {
            this.expiresInHours = JsonField.ofNullable(expiresInHours);
            return this;
        }

        /**
         * How the subscription it creates is invoiced.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(InvoicingInput invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The level of each usage-levels charge, by product code, as the usage it includes.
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
         * The integrator's own key-value data, kept with the session and read back as sent.
         *
         * @param metadata the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metadata(Map<String, Object> metadata) {
            this.metadata = JsonField.ofNullable(Utils.mutableMap(metadata));
            return this;
        }

        /**
         * Puts an entry in {@code metadata}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putMetadataItem(String key, Object item) {
            Map<String, Object> items = this.metadata.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.metadata = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * What the subscription it creates is given beside its plan: its trial and grants. Left
         * out, the plan's start offer, nothing when the customer already had it; <code>plan</code>
         * or a catalog offer the customer already had is refused (<code>already_redeemed</code>).
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(SubscriptionOfferInput offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * The option's alias; the first the currency sells when left out.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * The plan, by code or id.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(String plan) {
            this.plan = plan;
            return this;
        }

        /**
         * The starting count of each managed quantity its seat charges count, by code.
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
         * A stored resource of the customer the subscription is for, <code>{"id": …}</code> or
         * <code>{"type": …, "key": …}</code>; the whole customer when left out.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * When billing starts, today or later; the day it is paid when left out or passed by then.
         *
         * @param startDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = JsonField.ofNullable(startDate);
            return this;
        }

        /**
         * Absolute http(s) URL the customer is sent to once paid, <code>checkout_session_id</code>
         * appended.
         *
         * @param successUrl the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder successUrl(String successUrl) {
            this.successUrl = JsonField.ofNullable(successUrl);
            return this;
        }

        /**
         * A trial in place of the chosen offer's: none, or one of its own terms. Left out, the
         * chosen offer's.
         *
         * @param trial the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trial(SubscriptionTrialInput trial) {
            this.trial = JsonField.ofNullable(trial);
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
         * The {@code CreateCheckoutSession}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCheckoutSession build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(plan, "plan");
            return new CreateCheckoutSession(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCheckoutSession}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCheckoutSession fromJson(String json) {
        return Utils.parse(json, CreateCheckoutSession.class);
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
