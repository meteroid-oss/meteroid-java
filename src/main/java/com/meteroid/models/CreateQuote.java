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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A quote written whole: on create, and to replace a draft or a pending quote nobody signed. What
 * it sells is named as <code>POST /subscriptions</code> names it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateQuote {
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

    @JsonProperty("create_subscription_on_acceptance")
    private Boolean createSubscriptionOnAcceptance;

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("customer_actions")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomerActions> customerActions = JsonField.missing();

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> endDate = JsonField.missing();

    @JsonProperty("expires_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> expiresAt = JsonField.missing();

    @JsonProperty("hubspot_deal_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hubspotDealId = JsonField.missing();

    @JsonProperty("internal_notes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> internalNotes = JsonField.missing();

    @JsonProperty("invoicing")
    private QuoteInvoicingInput invoicing;

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("minimum")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QuoteMinimumInput> minimum = JsonField.missing();

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> number = JsonField.missing();

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SubscriptionOfferInput> offer = JsonField.missing();

    @JsonProperty("option")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> option = JsonField.missing();

    @JsonProperty("overview")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> overview = JsonField.missing();

    @JsonProperty("payment_methods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PaymentMethods> paymentMethods = JsonField.missing();

    @JsonProperty("phases")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<CreatePhase>> phases = JsonField.missing();

    @JsonProperty("plan")
    private String plan;

    @JsonProperty("quantities")
    private Map<String, BigDecimal> quantities;

    @JsonProperty("sections")
    private List<QuoteSection> sections;

    @JsonProperty("signers")
    private QuoteSigners signers;

    @JsonProperty("start_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> startDate = JsonField.missing();

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QuoteTerm> term = JsonField.missing();

    @JsonProperty("terms")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> terms = JsonField.missing();

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QuoteTrial> trial = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    @JsonProperty("volume_agreement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> volumeAgreement = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateQuote() {}

    private CreateQuote(Builder builder) {
        this.activation = builder.activation;
        this.addOns = Utils.copyList(builder.addOns);
        this.billingDayAnchor = builder.billingDayAnchor;
        this.charges = builder.charges;
        this.coupons = Utils.copyList(builder.coupons);
        this.createSubscriptionOnAcceptance = builder.createSubscriptionOnAcceptance;
        this.currency = builder.currency;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.customer = builder.customer;
        this.customerActions = builder.customerActions;
        this.endDate = builder.endDate;
        this.expiresAt = builder.expiresAt;
        this.hubspotDealId = builder.hubspotDealId;
        this.internalNotes = builder.internalNotes;
        this.invoicing = builder.invoicing;
        this.levels = Utils.copyMap(builder.levels);
        this.minimum = builder.minimum;
        this.number = builder.number;
        this.offer = builder.offer;
        this.option = builder.option;
        this.overview = builder.overview;
        this.paymentMethods = builder.paymentMethods;
        this.phases = builder.phases.map(Utils::copyList);
        this.plan = builder.plan;
        this.quantities = Utils.copyMap(builder.quantities);
        this.sections = Utils.copyList(builder.sections);
        this.signers = builder.signers;
        this.startDate = builder.startDate;
        this.term = builder.term;
        this.terms = builder.terms;
        this.trial = builder.trial;
        this.version = builder.version;
        this.volumeAgreement = builder.volumeAgreement;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateQuote}.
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
        builder.createSubscriptionOnAcceptance = createSubscriptionOnAcceptance;
        builder.currency = currency;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.customer = customer;
        builder.customerActions = customerActions;
        builder.endDate = endDate;
        builder.expiresAt = expiresAt;
        builder.hubspotDealId = hubspotDealId;
        builder.internalNotes = internalNotes;
        builder.invoicing = invoicing;
        builder.levels = Utils.mutableMap(levels);
        builder.minimum = minimum;
        builder.number = number;
        builder.offer = offer;
        builder.option = option;
        builder.overview = overview;
        builder.paymentMethods = paymentMethods;
        builder.phases = phases.map(Utils::mutableList);
        builder.plan = plan;
        builder.quantities = Utils.mutableMap(quantities);
        builder.sections = Utils.mutableList(sections);
        builder.signers = signers;
        builder.startDate = startDate;
        builder.term = term;
        builder.terms = terms;
        builder.trial = trial;
        builder.version = version;
        builder.volumeAgreement = volumeAgreement;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code activation} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Activation> activation() {
        return Optional.ofNullable(activation);
    }

    /**
     * Add-ons, each at its catalog price or its own (<code>override</code>), 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreateSubscriptionAddOn>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * 1 to 31.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> billingDayAnchor() {
        return billingDayAnchor.asOptional();
    }

    /**
     * How its charges differ from its plan's.
     *
     * @return the value, empty when unset
     */
    public Optional<CreateCharges> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * Coupon codes, 20 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> coupons() {
        return Optional.ofNullable(coupons);
    }

    /**
     * Accepted, it converts into its subscription at once; true when left out. False: it is
     * converted by <code>POST /quotes/{id}/convert</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> createSubscriptionOnAcceptance() {
        return Optional.ofNullable(createSubscriptionOnAcceptance);
    }

    /**
     * Checked when sent: a quote is in its plan's currency; of a plan that bills nothing, in its
     * customer's currency, else the tenant's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Validated against the tenant's quote property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * The customer's id or external id.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The {@code customer_actions} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomerActions> customerActions() {
        return customerActions.asOptional();
    }

    /**
     * The {@code end_date} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> endDate() {
        return endDate.asOptional();
    }

    /**
     * Past it, an unsigned quote expires.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> expiresAt() {
        return expiresAt.asOptional();
    }

    /**
     * The HubSpot deal it is linked to, by id (advanced quoting).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hubspotDealId() {
        return hubspotDealId.asOptional();
    }

    /**
     * The {@code internal_notes} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> internalNotes() {
        return internalNotes.asOptional();
    }

    /**
     * The {@code invoicing} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteInvoicingInput> invoicing() {
        return Optional.ofNullable(invoicing);
    }

    /**
     * The level of each usage-levels charge, by product code.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * Its own minimum in place of the plan's (Enterprise); the plan's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QuoteMinimumInput> minimum() {
        return minimum.asOptional();
    }

    /**
     * Its number; the next of the tenant's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> number() {
        return number.asOptional();
    }

    /**
     * The offer it gives with its subscription: its plan's start offer when left out; <code>none
     * </code> for none; a catalog offer by id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SubscriptionOfferInput> offer() {
        return offer.asOptional();
    }

    /**
     * The option's alias; the first the plan's currency sells when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> option() {
        return option.asOptional();
    }

    /**
     * Markdown before the pricing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> overview() {
        return overview.asOptional();
    }

    /**
     * How its subscription's invoices are paid, as <code>POST /subscriptions</code> takes it; as
     * the invoicing entity offers when left out on create. A replace keeps the quote's when left
     * out, and clears it on <code>null</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PaymentMethods> paymentMethods() {
        return paymentMethods.asOptional();
    }

    /**
     * Its price schedule (Enterprise), as a subscription's creation names it.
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
     * The starting count of each managed quantity its seat charges count, by code.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> quantities() {
        return Optional.ofNullable(quantities);
    }

    /**
     * The {@code sections} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuoteSection>> sections() {
        return Optional.ofNullable(sections);
    }

    /**
     * The {@code signers} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteSigners> signers() {
        return Optional.ofNullable(signers);
    }

    /**
     * The day its subscription starts; the acceptance's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> startDate() {
        return startDate.asOptional();
    }

    /**
     * Its contract term (Enterprise); a quote with a term has no end date. A lock-in or an
     * early-termination fee (<code>cancellation</code>) is Enterprise's full contract terms.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QuoteTerm> term() {
        return term.asOptional();
    }

    /**
     * Markdown after the pricing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> terms() {
        return terms.asOptional();
    }

    /**
     * The {@code trial} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QuoteTrial> trial() {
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
     * The volume agreement its subscription joins on conversion, by id (Enterprise); none when left
     * out or <code>null</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> volumeAgreement() {
        return volumeAgreement.asOptional();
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
        CreateQuote that = (CreateQuote) o;
        return Objects.equals(activation, that.activation)
                && Objects.equals(addOns, that.addOns)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(charges, that.charges)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(
                        createSubscriptionOnAcceptance, that.createSubscriptionOnAcceptance)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(customerActions, that.customerActions)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(hubspotDealId, that.hubspotDealId)
                && Objects.equals(internalNotes, that.internalNotes)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(levels, that.levels)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(number, that.number)
                && Objects.equals(offer, that.offer)
                && Objects.equals(option, that.option)
                && Objects.equals(overview, that.overview)
                && Objects.equals(paymentMethods, that.paymentMethods)
                && Objects.equals(phases, that.phases)
                && Objects.equals(plan, that.plan)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(sections, that.sections)
                && Objects.equals(signers, that.signers)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(term, that.term)
                && Objects.equals(terms, that.terms)
                && Objects.equals(trial, that.trial)
                && Objects.equals(version, that.version)
                && Objects.equals(volumeAgreement, that.volumeAgreement)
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
                createSubscriptionOnAcceptance,
                currency,
                customProperties,
                customer,
                customerActions,
                endDate,
                expiresAt,
                hubspotDealId,
                internalNotes,
                invoicing,
                levels,
                minimum,
                number,
                offer,
                option,
                overview,
                paymentMethods,
                phases,
                plan,
                quantities,
                sections,
                signers,
                startDate,
                term,
                terms,
                trial,
                version,
                volumeAgreement,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateQuote{"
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
                + ", createSubscriptionOnAcceptance="
                + createSubscriptionOnAcceptance
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", customerActions="
                + customerActions
                + ", endDate="
                + endDate
                + ", expiresAt="
                + expiresAt
                + ", hubspotDealId="
                + hubspotDealId
                + ", internalNotes="
                + internalNotes
                + ", invoicing="
                + invoicing
                + ", levels="
                + levels
                + ", minimum="
                + minimum
                + ", number="
                + number
                + ", offer="
                + offer
                + ", option="
                + option
                + ", overview="
                + overview
                + ", paymentMethods="
                + paymentMethods
                + ", phases="
                + phases
                + ", plan="
                + plan
                + ", quantities="
                + quantities
                + ", sections="
                + sections
                + ", signers="
                + signers
                + ", startDate="
                + startDate
                + ", term="
                + term
                + ", terms="
                + terms
                + ", trial="
                + trial
                + ", version="
                + version
                + ", volumeAgreement="
                + volumeAgreement
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateQuote}. */
    public static final class Builder {
        private Activation activation;
        private List<CreateSubscriptionAddOn> addOns;
        private JsonField<Integer> billingDayAnchor = JsonField.missing();
        private CreateCharges charges;
        private List<String> coupons;
        private Boolean createSubscriptionOnAcceptance;
        private JsonField<String> currency = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private String customer;
        private JsonField<CustomerActions> customerActions = JsonField.missing();
        private JsonField<LocalDate> endDate = JsonField.missing();
        private JsonField<OffsetDateTime> expiresAt = JsonField.missing();
        private JsonField<String> hubspotDealId = JsonField.missing();
        private JsonField<String> internalNotes = JsonField.missing();
        private QuoteInvoicingInput invoicing;
        private Map<String, BigDecimal> levels;
        private JsonField<QuoteMinimumInput> minimum = JsonField.missing();
        private JsonField<String> number = JsonField.missing();
        private JsonField<SubscriptionOfferInput> offer = JsonField.missing();
        private JsonField<String> option = JsonField.missing();
        private JsonField<String> overview = JsonField.missing();
        private JsonField<PaymentMethods> paymentMethods = JsonField.missing();
        private JsonField<List<CreatePhase>> phases = JsonField.missing();
        private String plan;
        private Map<String, BigDecimal> quantities;
        private List<QuoteSection> sections;
        private QuoteSigners signers;
        private JsonField<LocalDate> startDate = JsonField.missing();
        private JsonField<QuoteTerm> term = JsonField.missing();
        private JsonField<String> terms = JsonField.missing();
        private JsonField<QuoteTrial> trial = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private JsonField<String> volumeAgreement = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code activation} property.
         *
         * @param activation the value
         * @return this builder
         */
        public Builder activation(Activation activation) {
            this.activation = activation;
            return this;
        }

        /**
         * The {@code activation} property.
         *
         * @param activation the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder activation(String activation) {
            return activation(Activation.of(activation));
        }

        /**
         * Add-ons, each at its catalog price or its own (<code>override</code>), 100 at most.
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
         * 1 to 31.
         *
         * @param billingDayAnchor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingDayAnchor(Integer billingDayAnchor) {
            this.billingDayAnchor = JsonField.ofNullable(billingDayAnchor);
            return this;
        }

        /**
         * How its charges differ from its plan's.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(CreateCharges charges) {
            this.charges = charges;
            return this;
        }

        /**
         * Coupon codes, 20 at most.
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
         * Accepted, it converts into its subscription at once; true when left out. False: it is
         * converted by <code>POST /quotes/{id}/convert</code>.
         *
         * @param createSubscriptionOnAcceptance the value
         * @return this builder
         */
        public Builder createSubscriptionOnAcceptance(Boolean createSubscriptionOnAcceptance) {
            this.createSubscriptionOnAcceptance = createSubscriptionOnAcceptance;
            return this;
        }

        /**
         * Checked when sent: a quote is in its plan's currency; of a plan that bills nothing, in
         * its customer's currency, else the tenant's.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Validated against the tenant's quote property definitions.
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
         * The customer's id or external id.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The {@code customer_actions} property.
         *
         * @param customerActions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customerActions(CustomerActions customerActions) {
            this.customerActions = JsonField.ofNullable(customerActions);
            return this;
        }

        /**
         * The {@code end_date} property.
         *
         * @param endDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = JsonField.ofNullable(endDate);
            return this;
        }

        /**
         * Past it, an unsigned quote expires.
         *
         * @param expiresAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = JsonField.ofNullable(expiresAt);
            return this;
        }

        /**
         * The HubSpot deal it is linked to, by id (advanced quoting).
         *
         * @param hubspotDealId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hubspotDealId(String hubspotDealId) {
            this.hubspotDealId = JsonField.ofNullable(hubspotDealId);
            return this;
        }

        /**
         * The {@code internal_notes} property.
         *
         * @param internalNotes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder internalNotes(String internalNotes) {
            this.internalNotes = JsonField.ofNullable(internalNotes);
            return this;
        }

        /**
         * The {@code invoicing} property.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(QuoteInvoicingInput invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The level of each usage-levels charge, by product code.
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
         * Its own minimum in place of the plan's (Enterprise); the plan's when left out.
         *
         * @param minimum the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minimum(QuoteMinimumInput minimum) {
            this.minimum = JsonField.ofNullable(minimum);
            return this;
        }

        /**
         * Its number; the next of the tenant's when left out.
         *
         * @param number the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder number(String number) {
            this.number = JsonField.ofNullable(number);
            return this;
        }

        /**
         * The offer it gives with its subscription: its plan's start offer when left out; <code>
         * none</code> for none; a catalog offer by id.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(SubscriptionOfferInput offer) {
            this.offer = JsonField.ofNullable(offer);
            return this;
        }

        /**
         * The option's alias; the first the plan's currency sells when left out.
         *
         * @param option the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder option(String option) {
            this.option = JsonField.ofNullable(option);
            return this;
        }

        /**
         * Markdown before the pricing.
         *
         * @param overview the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder overview(String overview) {
            this.overview = JsonField.ofNullable(overview);
            return this;
        }

        /**
         * How its subscription's invoices are paid, as <code>POST /subscriptions</code> takes it;
         * as the invoicing entity offers when left out on create. A replace keeps the quote's when
         * left out, and clears it on <code>null</code>.
         *
         * @param paymentMethods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethods(PaymentMethods paymentMethods) {
            this.paymentMethods = JsonField.ofNullable(paymentMethods);
            return this;
        }

        /**
         * Its price schedule (Enterprise), as a subscription's creation names it.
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
         * The {@code sections} property.
         *
         * @param sections the value
         * @return this builder
         */
        public Builder sections(List<QuoteSection> sections) {
            this.sections = Utils.mutableList(sections);
            return this;
        }

        /**
         * Adds an item to {@code sections}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSectionsItem(QuoteSection item) {
            if (this.sections == null) {
                this.sections = new ArrayList<>();
            }
            this.sections.add(item);
            return this;
        }

        /**
         * The {@code signers} property.
         *
         * @param signers the value
         * @return this builder
         */
        public Builder signers(QuoteSigners signers) {
            this.signers = signers;
            return this;
        }

        /**
         * The day its subscription starts; the acceptance's when left out.
         *
         * @param startDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = JsonField.ofNullable(startDate);
            return this;
        }

        /**
         * Its contract term (Enterprise); a quote with a term has no end date. A lock-in or an
         * early-termination fee (<code>cancellation</code>) is Enterprise's full contract terms.
         *
         * @param term the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder term(QuoteTerm term) {
            this.term = JsonField.ofNullable(term);
            return this;
        }

        /**
         * Markdown after the pricing.
         *
         * @param terms the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder terms(String terms) {
            this.terms = JsonField.ofNullable(terms);
            return this;
        }

        /**
         * The {@code trial} property.
         *
         * @param trial the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trial(QuoteTrial trial) {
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
         * The volume agreement its subscription joins on conversion, by id (Enterprise); none when
         * left out or <code>null</code>.
         *
         * @param volumeAgreement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder volumeAgreement(String volumeAgreement) {
            this.volumeAgreement = JsonField.ofNullable(volumeAgreement);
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
         * The {@code CreateQuote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateQuote build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(plan, "plan");
            return new CreateQuote(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateQuote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateQuote fromJson(String json) {
        return Utils.parse(json, CreateQuote.class);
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
