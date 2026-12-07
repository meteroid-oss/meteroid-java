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
 * A quote. Lists carry what the quote itself holds; <code>charges</code>, <code>add_ons</code>,
 * <code>coupons</code>, <code>minimum</code>, <code>phases</code>, <code>term</code>, <code>
 * signatures</code> and <code>totals</code> are read on a single one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Quote {
    @JsonProperty("accepted_at")
    private OffsetDateTime acceptedAt;

    @JsonProperty("activation")
    private Activation activation;

    @JsonProperty("add_ons")
    private List<QuotedAddOn> addOns;

    @JsonProperty("approval")
    private QuoteApproval approval;

    @JsonProperty("billing_day_anchor")
    private Integer billingDayAnchor;

    @JsonProperty("charges")
    private List<QuoteCharge> charges;

    @JsonProperty("conversion_error")
    private ConversionError conversionError;

    @JsonProperty("converted_at")
    private OffsetDateTime convertedAt;

    @JsonProperty("coupons")
    private List<CouponRef> coupons;

    @JsonProperty("create_subscription_on_acceptance")
    private Boolean createSubscriptionOnAcceptance;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("customer_actions")
    private CustomerActions customerActions;

    @JsonProperty("decline_reason")
    private String declineReason;

    @JsonProperty("declined_at")
    private OffsetDateTime declinedAt;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("hubspot_deal_id")
    private String hubspotDealId;

    @JsonProperty("id")
    private String id;

    @JsonProperty("internal_notes")
    private String internalNotes;

    @JsonProperty("invoicing")
    private QuoteInvoicing invoicing;

    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("minimum")
    private Minimum minimum;

    @JsonProperty("number")
    private String number;

    @JsonProperty("offer")
    private SubscriptionOfferInput offer;

    @JsonProperty("offer_grants")
    private QuoteOfferGrants offerGrants;

    @JsonProperty("overview")
    private String overview;

    @JsonProperty("payment_methods")
    private PaymentMethods paymentMethods;

    @JsonProperty("phases")
    private List<QuotePhase> phases;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("quantities")
    private Map<String, BigDecimal> quantities;

    @JsonProperty("sections")
    private List<QuoteSection> sections;

    @JsonProperty("sent_at")
    private OffsetDateTime sentAt;

    @JsonProperty("signatures")
    private List<QuoteSignature> signatures;

    @JsonProperty("signers")
    private QuoteSigners signers;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("status")
    private QuoteStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("term")
    private QuoteTerm term;

    @JsonProperty("terms")
    private String terms;

    @JsonProperty("totals")
    private QuoteTotals totals;

    @JsonProperty("trial")
    private QuoteTrial trial;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("volume_agreement")
    private VolumeAgreementRef volumeAgreement;

    @JsonProperty("warnings")
    private List<String> warnings;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Quote() {}

    private Quote(Builder builder) {
        this.acceptedAt = builder.acceptedAt;
        this.activation = builder.activation;
        this.addOns = Utils.copyList(builder.addOns);
        this.approval = builder.approval;
        this.billingDayAnchor = builder.billingDayAnchor;
        this.charges = Utils.copyList(builder.charges);
        this.conversionError = builder.conversionError;
        this.convertedAt = builder.convertedAt;
        this.coupons = Utils.copyList(builder.coupons);
        this.createSubscriptionOnAcceptance = builder.createSubscriptionOnAcceptance;
        this.createdAt = builder.createdAt;
        this.currency = builder.currency;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.customer = builder.customer;
        this.customerActions = builder.customerActions;
        this.declineReason = builder.declineReason;
        this.declinedAt = builder.declinedAt;
        this.endDate = builder.endDate;
        this.expiresAt = builder.expiresAt;
        this.hubspotDealId = builder.hubspotDealId;
        this.id = builder.id;
        this.internalNotes = builder.internalNotes;
        this.invoicing = builder.invoicing;
        this.levels = Utils.copyMap(builder.levels);
        this.minimum = builder.minimum;
        this.number = builder.number;
        this.offer = builder.offer;
        this.offerGrants = builder.offerGrants;
        this.overview = builder.overview;
        this.paymentMethods = builder.paymentMethods;
        this.phases = Utils.copyList(builder.phases);
        this.plan = builder.plan;
        this.quantities = Utils.copyMap(builder.quantities);
        this.sections = Utils.copyList(builder.sections);
        this.sentAt = builder.sentAt;
        this.signatures = Utils.copyList(builder.signatures);
        this.signers = builder.signers;
        this.startDate = builder.startDate;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.term = builder.term;
        this.terms = builder.terms;
        this.totals = builder.totals;
        this.trial = builder.trial;
        this.updatedAt = builder.updatedAt;
        this.volumeAgreement = builder.volumeAgreement;
        this.warnings = Utils.copyList(builder.warnings);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Quote}.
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
        builder.acceptedAt = acceptedAt;
        builder.activation = activation;
        builder.addOns = Utils.mutableList(addOns);
        builder.approval = approval;
        builder.billingDayAnchor = billingDayAnchor;
        builder.charges = Utils.mutableList(charges);
        builder.conversionError = conversionError;
        builder.convertedAt = convertedAt;
        builder.coupons = Utils.mutableList(coupons);
        builder.createSubscriptionOnAcceptance = createSubscriptionOnAcceptance;
        builder.createdAt = createdAt;
        builder.currency = currency;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.customer = customer;
        builder.customerActions = customerActions;
        builder.declineReason = declineReason;
        builder.declinedAt = declinedAt;
        builder.endDate = endDate;
        builder.expiresAt = expiresAt;
        builder.hubspotDealId = hubspotDealId;
        builder.id = id;
        builder.internalNotes = internalNotes;
        builder.invoicing = invoicing;
        builder.levels = Utils.mutableMap(levels);
        builder.minimum = minimum;
        builder.number = number;
        builder.offer = offer;
        builder.offerGrants = offerGrants;
        builder.overview = overview;
        builder.paymentMethods = paymentMethods;
        builder.phases = Utils.mutableList(phases);
        builder.plan = plan;
        builder.quantities = Utils.mutableMap(quantities);
        builder.sections = Utils.mutableList(sections);
        builder.sentAt = sentAt;
        builder.signatures = Utils.mutableList(signatures);
        builder.signers = signers;
        builder.startDate = startDate;
        builder.status = status;
        builder.subscription = subscription;
        builder.term = term;
        builder.terms = terms;
        builder.totals = totals;
        builder.trial = trial;
        builder.updatedAt = updatedAt;
        builder.volumeAgreement = volumeAgreement;
        builder.warnings = Utils.mutableList(warnings);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code accepted_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> acceptedAt() {
        return Optional.ofNullable(acceptedAt);
    }

    /**
     * The {@code activation} property.
     *
     * @return the value, never null
     */
    public Activation activation() {
        return Utils.required(activation, "activation");
    }

    /**
     * The {@code add_ons} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuotedAddOn>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * The {@code approval} property.
     *
     * @return the value, never null
     */
    public QuoteApproval approval() {
        return Utils.required(approval, "approval");
    }

    /**
     * The {@code billing_day_anchor} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> billingDayAnchor() {
        return Optional.ofNullable(billingDayAnchor);
    }

    /**
     * The {@code charges} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuoteCharge>> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * The {@code conversion_error} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ConversionError> conversionError() {
        return Optional.ofNullable(conversionError);
    }

    /**
     * The {@code converted_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> convertedAt() {
        return Optional.ofNullable(convertedAt);
    }

    /**
     * The {@code coupons} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CouponRef>> coupons() {
        return Optional.ofNullable(coupons);
    }

    /**
     * Accepted, it converts into its subscription at once.
     *
     * @return the value, never null
     */
    public Boolean createSubscriptionOnAcceptance() {
        return Utils.required(createSubscriptionOnAcceptance, "create_subscription_on_acceptance");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Values of the tenant's quote properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The {@code customer_actions} property.
     *
     * @return the value, never null
     */
    public CustomerActions customerActions() {
        return Utils.required(customerActions, "customer_actions");
    }

    /**
     * The {@code decline_reason} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> declineReason() {
        return Optional.ofNullable(declineReason);
    }

    /**
     * The {@code declined_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> declinedAt() {
        return Optional.ofNullable(declinedAt);
    }

    /**
     * The {@code end_date} property.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> endDate() {
        return Optional.ofNullable(endDate);
    }

    /**
     * The {@code expires_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    /**
     * The {@code hubspot_deal_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> hubspotDealId() {
        return Optional.ofNullable(hubspotDealId);
    }

    /**
     * The quote's id, <code>quo_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Never shown to the customer.
     *
     * @return the value, empty when unset
     */
    public Optional<String> internalNotes() {
        return Optional.ofNullable(internalNotes);
    }

    /**
     * The {@code invoicing} property.
     *
     * @return the value, never null
     */
    public QuoteInvoicing invoicing() {
        return Utils.required(invoicing, "invoicing");
    }

    /**
     * The level of each usage-levels charge, by product code, as the usage it includes: <code>
     * {"api": "10000"}</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * The {@code minimum} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Minimum> minimum() {
        return Optional.ofNullable(minimum);
    }

    /**
     * The {@code number} property.
     *
     * @return the value, never null
     */
    public String number() {
        return Utils.required(number, "number");
    }

    /**
     * The offer it states, as written: its plan's start offer (<code>plan</code>), <code>none
     * </code>, or a catalog offer. Read on a single one.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionOfferInput> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * What its offer gives the subscription: frozen when the quote is sent, else as the offer
     * stands. Absent when it states none; read on a single one.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteOfferGrants> offerGrants() {
        return Optional.ofNullable(offerGrants);
    }

    /**
     * Markdown before the pricing.
     *
     * @return the value, empty when unset
     */
    public Optional<String> overview() {
        return Optional.ofNullable(overview);
    }

    /**
     * How its subscription's invoices are paid; absent: as its invoicing entity offers.
     *
     * @return the value, empty when unset
     */
    public Optional<PaymentMethods> paymentMethods() {
        return Optional.ofNullable(paymentMethods);
    }

    /**
     * Its price schedule.
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuotePhase>> phases() {
        return Optional.ofNullable(phases);
    }

    /**
     * The plan, with the version and option it sells.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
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
     * The {@code sections} property.
     *
     * @return the value, never null
     */
    public List<QuoteSection> sections() {
        return Utils.required(sections, "sections");
    }

    /**
     * The {@code sent_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> sentAt() {
        return Optional.ofNullable(sentAt);
    }

    /**
     * The {@code signatures} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<QuoteSignature>> signatures() {
        return Optional.ofNullable(signatures);
    }

    /**
     * The {@code signers} property.
     *
     * @return the value, never null
     */
    public QuoteSigners signers() {
        return Utils.required(signers, "signers");
    }

    /**
     * The day its subscription starts; the acceptance's when absent.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> startDate() {
        return Optional.ofNullable(startDate);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public QuoteStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription it converted to.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * The {@code term} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTerm> term() {
        return Optional.ofNullable(term);
    }

    /**
     * Markdown after the pricing.
     *
     * @return the value, empty when unset
     */
    public Optional<String> terms() {
        return Optional.ofNullable(terms);
    }

    /**
     * The {@code totals} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTotals> totals() {
        return Optional.ofNullable(totals);
    }

    /**
     * The {@code trial} property.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTrial> trial() {
        return Optional.ofNullable(trial);
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * The volume agreement its subscription joins; read on a single one.
     *
     * @return the value, empty when unset
     */
    public Optional<VolumeAgreementRef> volumeAgreement() {
        return Optional.ofNullable(volumeAgreement);
    }

    /**
     * What its subscription would be accepted with, as created or replaced: <code>
     * plan_sold_for_mismatch</code>, <code>metric_not_attributed</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> warnings() {
        return Optional.ofNullable(warnings);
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
        Quote that = (Quote) o;
        return Objects.equals(acceptedAt, that.acceptedAt)
                && Objects.equals(activation, that.activation)
                && Objects.equals(addOns, that.addOns)
                && Objects.equals(approval, that.approval)
                && Objects.equals(billingDayAnchor, that.billingDayAnchor)
                && Objects.equals(charges, that.charges)
                && Objects.equals(conversionError, that.conversionError)
                && Objects.equals(convertedAt, that.convertedAt)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(
                        createSubscriptionOnAcceptance, that.createSubscriptionOnAcceptance)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(customerActions, that.customerActions)
                && Objects.equals(declineReason, that.declineReason)
                && Objects.equals(declinedAt, that.declinedAt)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(hubspotDealId, that.hubspotDealId)
                && Objects.equals(id, that.id)
                && Objects.equals(internalNotes, that.internalNotes)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(levels, that.levels)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(number, that.number)
                && Objects.equals(offer, that.offer)
                && Objects.equals(offerGrants, that.offerGrants)
                && Objects.equals(overview, that.overview)
                && Objects.equals(paymentMethods, that.paymentMethods)
                && Objects.equals(phases, that.phases)
                && Objects.equals(plan, that.plan)
                && Objects.equals(quantities, that.quantities)
                && Objects.equals(sections, that.sections)
                && Objects.equals(sentAt, that.sentAt)
                && Objects.equals(signatures, that.signatures)
                && Objects.equals(signers, that.signers)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(term, that.term)
                && Objects.equals(terms, that.terms)
                && Objects.equals(totals, that.totals)
                && Objects.equals(trial, that.trial)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(volumeAgreement, that.volumeAgreement)
                && Objects.equals(warnings, that.warnings)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acceptedAt,
                activation,
                addOns,
                approval,
                billingDayAnchor,
                charges,
                conversionError,
                convertedAt,
                coupons,
                createSubscriptionOnAcceptance,
                createdAt,
                currency,
                customProperties,
                customer,
                customerActions,
                declineReason,
                declinedAt,
                endDate,
                expiresAt,
                hubspotDealId,
                id,
                internalNotes,
                invoicing,
                levels,
                minimum,
                number,
                offer,
                offerGrants,
                overview,
                paymentMethods,
                phases,
                plan,
                quantities,
                sections,
                sentAt,
                signatures,
                signers,
                startDate,
                status,
                subscription,
                term,
                terms,
                totals,
                trial,
                updatedAt,
                volumeAgreement,
                warnings,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Quote{"
                + "acceptedAt="
                + acceptedAt
                + ", activation="
                + activation
                + ", addOns="
                + addOns
                + ", approval="
                + approval
                + ", billingDayAnchor="
                + billingDayAnchor
                + ", charges="
                + charges
                + ", conversionError="
                + conversionError
                + ", convertedAt="
                + convertedAt
                + ", coupons="
                + coupons
                + ", createSubscriptionOnAcceptance="
                + createSubscriptionOnAcceptance
                + ", createdAt="
                + createdAt
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", customerActions="
                + customerActions
                + ", declineReason="
                + declineReason
                + ", declinedAt="
                + declinedAt
                + ", endDate="
                + endDate
                + ", expiresAt="
                + expiresAt
                + ", hubspotDealId="
                + hubspotDealId
                + ", id="
                + id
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
                + ", offerGrants="
                + offerGrants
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
                + ", sentAt="
                + sentAt
                + ", signatures="
                + signatures
                + ", signers="
                + signers
                + ", startDate="
                + startDate
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", term="
                + term
                + ", terms="
                + terms
                + ", totals="
                + totals
                + ", trial="
                + trial
                + ", updatedAt="
                + updatedAt
                + ", volumeAgreement="
                + volumeAgreement
                + ", warnings="
                + warnings
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Quote}. */
    public static final class Builder {
        private OffsetDateTime acceptedAt;
        private Activation activation;
        private List<QuotedAddOn> addOns;
        private QuoteApproval approval;
        private Integer billingDayAnchor;
        private List<QuoteCharge> charges;
        private ConversionError conversionError;
        private OffsetDateTime convertedAt;
        private List<CouponRef> coupons;
        private Boolean createSubscriptionOnAcceptance;
        private OffsetDateTime createdAt;
        private String currency;
        private Map<String, Object> customProperties;
        private CustomerRef customer;
        private CustomerActions customerActions;
        private String declineReason;
        private OffsetDateTime declinedAt;
        private LocalDate endDate;
        private OffsetDateTime expiresAt;
        private String hubspotDealId;
        private String id;
        private String internalNotes;
        private QuoteInvoicing invoicing;
        private Map<String, BigDecimal> levels;
        private Minimum minimum;
        private String number;
        private SubscriptionOfferInput offer;
        private QuoteOfferGrants offerGrants;
        private String overview;
        private PaymentMethods paymentMethods;
        private List<QuotePhase> phases;
        private PlanRef plan;
        private Map<String, BigDecimal> quantities;
        private List<QuoteSection> sections;
        private OffsetDateTime sentAt;
        private List<QuoteSignature> signatures;
        private QuoteSigners signers;
        private LocalDate startDate;
        private QuoteStatus status;
        private SubscriptionRef subscription;
        private QuoteTerm term;
        private String terms;
        private QuoteTotals totals;
        private QuoteTrial trial;
        private OffsetDateTime updatedAt;
        private VolumeAgreementRef volumeAgreement;
        private List<String> warnings;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code accepted_at} property.
         *
         * @param acceptedAt the value
         * @return this builder
         */
        public Builder acceptedAt(OffsetDateTime acceptedAt) {
            this.acceptedAt = acceptedAt;
            return this;
        }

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
         * The {@code add_ons} property.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<QuotedAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(QuotedAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code approval} property.
         *
         * @param approval the value
         * @return this builder
         */
        public Builder approval(QuoteApproval approval) {
            this.approval = approval;
            return this;
        }

        /**
         * The {@code approval} property.
         *
         * @param approval the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder approval(String approval) {
            return approval(QuoteApproval.of(approval));
        }

        /**
         * The {@code billing_day_anchor} property.
         *
         * @param billingDayAnchor the value
         * @return this builder
         */
        public Builder billingDayAnchor(Integer billingDayAnchor) {
            this.billingDayAnchor = billingDayAnchor;
            return this;
        }

        /**
         * The {@code charges} property.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(List<QuoteCharge> charges) {
            this.charges = Utils.mutableList(charges);
            return this;
        }

        /**
         * Adds an item to {@code charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChargesItem(QuoteCharge item) {
            if (this.charges == null) {
                this.charges = new ArrayList<>();
            }
            this.charges.add(item);
            return this;
        }

        /**
         * The {@code conversion_error} property.
         *
         * @param conversionError the value
         * @return this builder
         */
        public Builder conversionError(ConversionError conversionError) {
            this.conversionError = conversionError;
            return this;
        }

        /**
         * The {@code converted_at} property.
         *
         * @param convertedAt the value
         * @return this builder
         */
        public Builder convertedAt(OffsetDateTime convertedAt) {
            this.convertedAt = convertedAt;
            return this;
        }

        /**
         * The {@code coupons} property.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<CouponRef> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(CouponRef item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
        }

        /**
         * Accepted, it converts into its subscription at once.
         *
         * @param createSubscriptionOnAcceptance the value
         * @return this builder
         */
        public Builder createSubscriptionOnAcceptance(Boolean createSubscriptionOnAcceptance) {
            this.createSubscriptionOnAcceptance = createSubscriptionOnAcceptance;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Values of the tenant's quote properties, by key.
         *
         * @param customProperties the value
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = Utils.mutableMap(customProperties);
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
            if (this.customProperties == null) {
                this.customProperties = new LinkedHashMap<>();
            }
            this.customProperties.put(key, item);
            return this;
        }

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The {@code customer_actions} property.
         *
         * @param customerActions the value
         * @return this builder
         */
        public Builder customerActions(CustomerActions customerActions) {
            this.customerActions = customerActions;
            return this;
        }

        /**
         * The {@code decline_reason} property.
         *
         * @param declineReason the value
         * @return this builder
         */
        public Builder declineReason(String declineReason) {
            this.declineReason = declineReason;
            return this;
        }

        /**
         * The {@code declined_at} property.
         *
         * @param declinedAt the value
         * @return this builder
         */
        public Builder declinedAt(OffsetDateTime declinedAt) {
            this.declinedAt = declinedAt;
            return this;
        }

        /**
         * The {@code end_date} property.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * The {@code expires_at} property.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The {@code hubspot_deal_id} property.
         *
         * @param hubspotDealId the value
         * @return this builder
         */
        public Builder hubspotDealId(String hubspotDealId) {
            this.hubspotDealId = hubspotDealId;
            return this;
        }

        /**
         * The quote's id, <code>quo_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Never shown to the customer.
         *
         * @param internalNotes the value
         * @return this builder
         */
        public Builder internalNotes(String internalNotes) {
            this.internalNotes = internalNotes;
            return this;
        }

        /**
         * The {@code invoicing} property.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(QuoteInvoicing invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The level of each usage-levels charge, by product code, as the usage it includes: <code>
         * {"api": "10000"}</code>.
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
         * The {@code minimum} property.
         *
         * @param minimum the value
         * @return this builder
         */
        public Builder minimum(Minimum minimum) {
            this.minimum = minimum;
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(String number) {
            this.number = number;
            return this;
        }

        /**
         * The offer it states, as written: its plan's start offer (<code>plan</code>), <code>none
         * </code>, or a catalog offer. Read on a single one.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(SubscriptionOfferInput offer) {
            this.offer = offer;
            return this;
        }

        /**
         * What its offer gives the subscription: frozen when the quote is sent, else as the offer
         * stands. Absent when it states none; read on a single one.
         *
         * @param offerGrants the value
         * @return this builder
         */
        public Builder offerGrants(QuoteOfferGrants offerGrants) {
            this.offerGrants = offerGrants;
            return this;
        }

        /**
         * Markdown before the pricing.
         *
         * @param overview the value
         * @return this builder
         */
        public Builder overview(String overview) {
            this.overview = overview;
            return this;
        }

        /**
         * How its subscription's invoices are paid; absent: as its invoicing entity offers.
         *
         * @param paymentMethods the value
         * @return this builder
         */
        public Builder paymentMethods(PaymentMethods paymentMethods) {
            this.paymentMethods = paymentMethods;
            return this;
        }

        /**
         * Its price schedule.
         *
         * @param phases the value
         * @return this builder
         */
        public Builder phases(List<QuotePhase> phases) {
            this.phases = Utils.mutableList(phases);
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(QuotePhase item) {
            if (this.phases == null) {
                this.phases = new ArrayList<>();
            }
            this.phases.add(item);
            return this;
        }

        /**
         * The plan, with the version and option it sells.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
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
         * The {@code sent_at} property.
         *
         * @param sentAt the value
         * @return this builder
         */
        public Builder sentAt(OffsetDateTime sentAt) {
            this.sentAt = sentAt;
            return this;
        }

        /**
         * The {@code signatures} property.
         *
         * @param signatures the value
         * @return this builder
         */
        public Builder signatures(List<QuoteSignature> signatures) {
            this.signatures = Utils.mutableList(signatures);
            return this;
        }

        /**
         * Adds an item to {@code signatures}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSignaturesItem(QuoteSignature item) {
            if (this.signatures == null) {
                this.signatures = new ArrayList<>();
            }
            this.signatures.add(item);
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
         * The day its subscription starts; the acceptance's when absent.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(QuoteStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(QuoteStatus.of(status));
        }

        /**
         * The subscription it converted to.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The {@code term} property.
         *
         * @param term the value
         * @return this builder
         */
        public Builder term(QuoteTerm term) {
            this.term = term;
            return this;
        }

        /**
         * Markdown after the pricing.
         *
         * @param terms the value
         * @return this builder
         */
        public Builder terms(String terms) {
            this.terms = terms;
            return this;
        }

        /**
         * The {@code totals} property.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(QuoteTotals totals) {
            this.totals = totals;
            return this;
        }

        /**
         * The {@code trial} property.
         *
         * @param trial the value
         * @return this builder
         */
        public Builder trial(QuoteTrial trial) {
            this.trial = trial;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The volume agreement its subscription joins; read on a single one.
         *
         * @param volumeAgreement the value
         * @return this builder
         */
        public Builder volumeAgreement(VolumeAgreementRef volumeAgreement) {
            this.volumeAgreement = volumeAgreement;
            return this;
        }

        /**
         * What its subscription would be accepted with, as created or replaced: <code>
         * plan_sold_for_mismatch</code>, <code>metric_not_attributed</code>.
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
         * The {@code Quote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Quote build() {
            Utils.checkRequired(activation, "activation");
            Utils.checkRequired(approval, "approval");
            Utils.checkRequired(
                    createSubscriptionOnAcceptance, "create_subscription_on_acceptance");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(customerActions, "customer_actions");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoicing, "invoicing");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(sections, "sections");
            Utils.checkRequired(signers, "signers");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Quote(this);
        }
    }

    /**
     * Parse {@code json} as {@code Quote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Quote fromJson(String json) {
        return Utils.parse(json, Quote.class);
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
