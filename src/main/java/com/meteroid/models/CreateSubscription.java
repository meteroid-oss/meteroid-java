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
 * A subscription to create: a customer on a published version of a plan, in one of its options,
 * with its seats, levels, price overrides, own charges, add-ons and coupons.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSubscription {
    @JsonProperty("activation")
    private Activation activation;

    @JsonProperty("add_ons")
    private List<CreateSubscriptionAddOn> addOns;

    @JsonProperty("billing_day_anchor")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> billingDayAnchor = JsonField.missing();

    @JsonProperty("charges")
    private CreateCharges charges;

    @JsonProperty("coupons")
    private List<String> coupons;

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> endDate = JsonField.missing();

    @JsonProperty("entitlement_overrides")
    private List<EntitlementInput> entitlementOverrides;

    @JsonProperty("external_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalId = JsonField.missing();

    @JsonProperty("invoicing")
    private InvoicingInput invoicing;

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("minimum")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionMinimumInput> minimum = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionOfferInput> offer = JsonField.missing();

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("payment_methods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PaymentMethods> paymentMethods = JsonField.missing();

    @JsonProperty("phases")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<CreatePhase>> phases = JsonField.missing();

    @JsonProperty("plan")
    private String plan;

    @JsonProperty("portal")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionPortalInput> portal = JsonField.missing();

    @JsonProperty("quantities")
    private Map<String, BigDecimal> quantities;

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    @JsonProperty("skip_past_invoices")
    private Boolean skipPastInvoices;

    @JsonProperty("start_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> startDate = JsonField.missing();

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QuoteTerm> term = JsonField.missing();

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionTrialInput> trial = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSubscription() {}

    private CreateSubscription(Builder builder) {
        this.activation = builder.activation;
        this.addOns = Utils.copyList(builder.addOns);
        this.billingDayAnchor = builder.billingDayAnchor;
        this.charges = builder.charges;
        this.coupons = Utils.copyList(builder.coupons);
        this.currency = builder.currency;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.customer = builder.customer;
        this.endDate = builder.endDate;
        this.entitlementOverrides = Utils.copyList(builder.entitlementOverrides);
        this.externalId = builder.externalId;
        this.invoicing = builder.invoicing;
        this.levels = Utils.copyMap(builder.levels);
        this.minimum = builder.minimum;
        this.offer = builder.offer;
        this.option = builder.option;
        this.paymentMethods = builder.paymentMethods;
        this.phases = builder.phases.map(Utils::copyList);
        this.plan = builder.plan;
        this.portal = builder.portal;
        this.quantities = Utils.copyMap(builder.quantities);
        this.resource = builder.resource;
        this.skipPastInvoices = builder.skipPastInvoices;
        this.startDate = builder.startDate;
        this.term = builder.term;
        this.trial = builder.trial;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSubscription}.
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
        builder.activation = activation;
        builder.addOns = Utils.mutableList(addOns);
        builder.billingDayAnchor = billingDayAnchor;
        builder.charges = charges;
        builder.coupons = Utils.mutableList(coupons);
        builder.currency = currency;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.customer = customer;
        builder.endDate = endDate;
        builder.entitlementOverrides = Utils.mutableList(entitlementOverrides);
        builder.externalId = externalId;
        builder.invoicing = invoicing;
        builder.levels = Utils.mutableMap(levels);
        builder.minimum = minimum;
        builder.offer = offer;
        builder.option = option;
        builder.paymentMethods = paymentMethods;
        builder.phases = phases.map(Utils::mutableList);
        builder.plan = plan;
        builder.portal = portal;
        builder.quantities = Utils.mutableMap(quantities);
        builder.resource = resource;
        builder.skipPastInvoices = skipPastInvoices;
        builder.startDate = startDate;
        builder.term = term;
        builder.trial = trial;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What starts it; <code>on_start</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Activation> activation() {
        return Optional.ofNullable(activation);
    }

    /**
     * Add-ons bought with it, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreateSubscriptionAddOn>> addOns() {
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
     * How its charges differ from its plan's: prices overridden, charges added or left out.
     *
     * @return the value, empty when unset
     */
    public Optional<CreateCharges> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * Coupons, by id (<code>cou_…</code>) or code, 20 at most, each checked as a creation redeems
     * it (a refusal at <code>/coupons/*</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> coupons() {
        return Optional.ofNullable(coupons);
    }

    /**
     * What it is sold in (ISO 4217): its customer's, another refused (no need to send it). A
     * customer without one buys in the one sent, required unless the plan bills nothing, and adopts
     * it once billed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Validated against the tenant's custom property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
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
     * The day it stops renewing and completes; it renews until cancelled when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> endDate() {
        return endDate.asOptional();
    }

    /**
     * The subscription's own entitlement rows, above its plan's (<code>set</code> only).
     *
     * @return the value, empty when unset
     */
    public Optional<List<EntitlementInput>> entitlementOverrides() {
        return Optional.ofNullable(entitlementOverrides);
    }

    /**
     * The integrator's own id, unique per tenant, 1 to 255 bytes; paths take it in place of the id.
     * One taken answers <code>409 code_taken</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalId() {
        return externalId.asOptional();
    }

    /**
     * How it is invoiced.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoicingInput> invoicing() {
        return Optional.ofNullable(invoicing);
    }

    /**
     * The level of each usage-levels charge, by product code, as the usage it includes: <code>
     * {"api": "10000"}</code>. The lowest when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * Its minimum: the plan's when left out, none, or its own (Enterprise).
     *
     * @return the value, empty when unset or null
     */
    public Optional<SubscriptionMinimumInput> minimum() {
        return minimum.asOptional();
    }

    /**
     * What it is given beside its plan: its trial and grants. Left out, the plan's start offer,
     * nothing when the customer already had it; <code>plan</code> or a catalog offer the customer
     * already had is refused (<code>already_redeemed</code> at <code>/offer</code>).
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
     * How its invoices are paid; as its invoicing entity offers when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PaymentMethods> paymentMethods() {
        return paymentMethods.asOptional();
    }

    /**
     * Its phases, in place of its plan version's: the plan's when left out, none when empty. Phases
     * of its own are Enterprise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<CreatePhase>> phases() {
        return phases.asOptional();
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
     * How the customer portal treats it (a plan feature): a portal policy in place of its plan's
     * default, and actions set over the policy. Left out, it follows its plan's default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SubscriptionPortalInput> portal() {
        return portal.asOptional();
    }

    /**
     * The starting count of each managed quantity its seat charges count, by code: <code>
     * {"users": "12"}</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> quantities() {
        return Optional.ofNullable(quantities);
    }

    /**
     * A stored resource of the customer to subscribe for, <code>{"id": …}</code> or <code>
     * {"type": …, "key": …}</code>; the whole customer when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
    }

    /**
     * With a past <code>start_date</code>: no invoice for the periods before the current one, which
     * it starts in (a subscription moved from another system). False when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> skipPastInvoices() {
        return Optional.ofNullable(skipPastInvoices);
    }

    /**
     * The day it starts; today when left out. A past date bills the periods since, unless <code>
     * skip_past_invoices</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> startDate() {
        return startDate.asOptional();
    }

    /**
     * Its contract term, in place of its plan version's default (Enterprise): the plan's when left
     * out, none when <code>null</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QuoteTerm> term() {
        return term.asOptional();
    }

    /**
     * A trial in place of the chosen offer's: none, or one of its own terms. Left out (or <code>
     * null</code>), the chosen offer's.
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
        CreateSubscription that = (CreateSubscription) o;
        return Objects.equals(activation, that.activation)
                && Objects.equals(addOns, that.addOns)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(charges, that.charges)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(entitlementOverrides, that.entitlementOverrides)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(levels, that.levels)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(offer, that.offer)
                && Objects.equals(option, that.option)
                && Objects.equals(paymentMethods, that.paymentMethods)
                && Objects.equals(phases, that.phases)
                && Objects.equals(plan, that.plan)
                && Objects.equals(portal, that.portal)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(resource, that.resource)
                && Objects.equals(skipPastInvoices, that.skipPastInvoices)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(term, that.term)
                && Objects.equals(trial, that.trial)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activation,
                addOns,
                billingDayAnchor,
                charges,
                coupons,
                currency,
                customProperties,
                customer,
                endDate,
                entitlementOverrides,
                externalId,
                invoicing,
                levels,
                minimum,
                offer,
                option,
                paymentMethods,
                phases,
                plan,
                portal,
                quantities,
                resource,
                skipPastInvoices,
                startDate,
                term,
                trial,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSubscription{"
                + "activation="
                + activation
                + ", addOns="
                + addOns
                + ", billingDayAnchor="
                + billingDayAnchor
                + ", charges="
                + charges
                + ", coupons="
                + coupons
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", endDate="
                + endDate
                + ", entitlementOverrides="
                + entitlementOverrides
                + ", externalId="
                + externalId
                + ", invoicing="
                + invoicing
                + ", levels="
                + levels
                + ", minimum="
                + minimum
                + ", offer="
                + offer
                + ", option="
                + option
                + ", paymentMethods="
                + paymentMethods
                + ", phases="
                + phases
                + ", plan="
                + plan
                + ", portal="
                + portal
                + ", quantities="
                + quantities
                + ", resource="
                + resource
                + ", skipPastInvoices="
                + skipPastInvoices
                + ", startDate="
                + startDate
                + ", term="
                + term
                + ", trial="
                + trial
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSubscription}. */
    public static final class Builder {
        private Activation activation;
        private List<CreateSubscriptionAddOn> addOns;
        private JsonField<Integer> billingDayAnchor = JsonField.missing();
        private CreateCharges charges;
        private List<String> coupons;
        private JsonField<String> currency = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private String customer;
        private JsonField<LocalDate> endDate = JsonField.missing();
        private List<EntitlementInput> entitlementOverrides;
        private JsonField<String> externalId = JsonField.missing();
        private InvoicingInput invoicing;
        private Map<String, BigDecimal> levels;
        private JsonField<SubscriptionMinimumInput> minimum = JsonField.missing();
        private JsonField<SubscriptionOfferInput> offer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private JsonField<PaymentMethods> paymentMethods = JsonField.missing();
        private JsonField<List<CreatePhase>> phases = JsonField.missing();
        private String plan;
        private JsonField<SubscriptionPortalInput> portal = JsonField.missing();
        private Map<String, BigDecimal> quantities;
        private JsonField<ResourceName> resource = JsonField.missing();
        private Boolean skipPastInvoices;
        private JsonField<LocalDate> startDate = JsonField.missing();
        private JsonField<QuoteTerm> term = JsonField.missing();
        private JsonField<SubscriptionTrialInput> trial = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What starts it; <code>on_start</code> when left out.
         *
         * @param activation the value
         * @return this builder
         */
        public Builder activation(Activation activation) {
            this.activation = activation;
            return this;
        }

        /**
         * What starts it; <code>on_start</code> when left out.
         *
         * @param activation the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder activation(String activation) {
            return activation(Activation.of(activation));
        }

        /**
         * Add-ons bought with it, 100 at most.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<CreateSubscriptionAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(CreateSubscriptionAddOn item) {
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
         * Coupons, by id (<code>cou_…</code>) or code, 20 at most, each checked as a creation
         * redeems it (a refusal at <code>/coupons/*</code>).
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
         * adopts it once billed.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Validated against the tenant's custom property definitions.
         *
         * @param customProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = JsonField.ofNullable(Utils.mutableMap(customProperties));
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            Map<String, Object> items = this.customProperties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.customProperties = JsonField.ofNullable(items);
            }
            items.put(key, item);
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
         * The day it stops renewing and completes; it renews until cancelled when left out.
         *
         * @param endDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = JsonField.ofNullable(endDate);
            return this;
        }

        /**
         * The subscription's own entitlement rows, above its plan's (<code>set</code> only).
         *
         * @param entitlementOverrides the value
         * @return this builder
         */
        public Builder entitlementOverrides(List<EntitlementInput> entitlementOverrides) {
            this.entitlementOverrides = Utils.mutableList(entitlementOverrides);
            return this;
        }

        /**
         * Adds an item to {@code entitlement_overrides}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementOverridesItem(EntitlementInput item) {
            if (this.entitlementOverrides == null) {
                this.entitlementOverrides = new ArrayList<>();
            }
            this.entitlementOverrides.add(item);
            return this;
        }

        /**
         * The integrator's own id, unique per tenant, 1 to 255 bytes; paths take it in place of the
         * id. One taken answers <code>409 code_taken</code>.
         *
         * @param externalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = JsonField.ofNullable(externalId);
            return this;
        }

        /**
         * How it is invoiced.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(InvoicingInput invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The level of each usage-levels charge, by product code, as the usage it includes: <code>
         * {"api": "10000"}</code>. The lowest when left out.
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
         * Its minimum: the plan's when left out, none, or its own (Enterprise).
         *
         * @param minimum the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minimum(SubscriptionMinimumInput minimum) {
            this.minimum = JsonField.ofNullable(minimum);
            return this;
        }

        /**
         * What it is given beside its plan: its trial and grants. Left out, the plan's start offer,
         * nothing when the customer already had it; <code>plan</code> or a catalog offer the
         * customer already had is refused (<code>already_redeemed</code> at <code>/offer</code>).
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
         * How its invoices are paid; as its invoicing entity offers when left out.
         *
         * @param paymentMethods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethods(PaymentMethods paymentMethods) {
            this.paymentMethods = JsonField.ofNullable(paymentMethods);
            return this;
        }

        /**
         * Its phases, in place of its plan version's: the plan's when left out, none when empty.
         * Phases of its own are Enterprise.
         *
         * @param phases the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phases(List<CreatePhase> phases) {
            this.phases = JsonField.ofNullable(Utils.mutableList(phases));
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(CreatePhase item) {
            List<CreatePhase> items = this.phases.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.phases = JsonField.ofNullable(items);
            }
            items.add(item);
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
         * How the customer portal treats it (a plan feature): a portal policy in place of its
         * plan's default, and actions set over the policy. Left out, it follows its plan's default.
         *
         * @param portal the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder portal(SubscriptionPortalInput portal) {
            this.portal = JsonField.ofNullable(portal);
            return this;
        }

        /**
         * The starting count of each managed quantity its seat charges count, by code: <code>
         * {"users": "12"}</code>.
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
         * A stored resource of the customer to subscribe for, <code>{"id": …}</code> or <code>
         * {"type": …, "key": …}</code>; the whole customer when left out.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
            return this;
        }

        /**
         * With a past <code>start_date</code>: no invoice for the periods before the current one,
         * which it starts in (a subscription moved from another system). False when left out.
         *
         * @param skipPastInvoices the value
         * @return this builder
         */
        public Builder skipPastInvoices(Boolean skipPastInvoices) {
            this.skipPastInvoices = skipPastInvoices;
            return this;
        }

        /**
         * The day it starts; today when left out. A past date bills the periods since, unless
         * <code>skip_past_invoices</code>.
         *
         * @param startDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = JsonField.ofNullable(startDate);
            return this;
        }

        /**
         * Its contract term, in place of its plan version's default (Enterprise): the plan's when
         * left out, none when <code>null</code>.
         *
         * @param term the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder term(QuoteTerm term) {
            this.term = JsonField.ofNullable(term);
            return this;
        }

        /**
         * A trial in place of the chosen offer's: none, or one of its own terms. Left out (or
         * <code>null</code>), the chosen offer's.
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
         * The {@code CreateSubscription}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSubscription build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(plan, "plan");
            return new CreateSubscription(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSubscription}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateSubscription fromJson(String json) {
        return Utils.parse(json, CreateSubscription.class);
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
