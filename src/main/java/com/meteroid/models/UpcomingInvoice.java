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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A subscription's next invoice as it would be issued today: its fixed charges for the next period,
 * the usage of the current one so far, the changes scheduled by its date, and the credit it would
 * draw once every invoice billed before it drew its own. Amounts in minor units.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpcomingInvoice {
    @JsonProperty("amount_due")
    private Long amountDue;

    @JsonProperty("applied_credits")
    private Long appliedCredits;

    @JsonProperty("billed_first")
    private List<BilledFirst> billedFirst;

    @JsonProperty("change")
    private UpcomingInvoiceChange change;

    @JsonProperty("coupons")
    private List<DocumentCoupon> coupons;

    @JsonProperty("credit_estimate_shared")
    private Boolean creditEstimateShared;

    @JsonProperty("credits")
    private List<UpcomingCredit> credits;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("discount")
    private Long discount;

    @JsonProperty("due_date")
    private LocalDate dueDate;

    @JsonProperty("finalized_on")
    private LocalDate finalizedOn;

    @JsonProperty("invoice_date")
    private LocalDate invoiceDate;

    @JsonProperty("invoiced")
    private Boolean invoiced;

    @JsonProperty("lines")
    private List<DocumentLine> lines;

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("new_plan")
    private PlanRef newPlan;

    @JsonProperty("period_end")
    private LocalDate periodEnd;

    @JsonProperty("period_start")
    private LocalDate periodStart;

    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("promotional_credits")
    private Long promotionalCredits;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("subtotal")
    private Long subtotal;

    @JsonProperty("tax")
    private Long tax;

    @JsonProperty("taxes")
    private List<DocumentTax> taxes;

    @JsonProperty("total")
    private Long total;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpcomingInvoice() {}

    private UpcomingInvoice(Builder builder) {
        this.amountDue = builder.amountDue;
        this.appliedCredits = builder.appliedCredits;
        this.billedFirst = Utils.copyList(builder.billedFirst);
        this.change = builder.change;
        this.coupons = Utils.copyList(builder.coupons);
        this.creditEstimateShared = builder.creditEstimateShared;
        this.credits = Utils.copyList(builder.credits);
        this.currency = builder.currency;
        this.discount = builder.discount;
        this.dueDate = builder.dueDate;
        this.finalizedOn = builder.finalizedOn;
        this.invoiceDate = builder.invoiceDate;
        this.invoiced = builder.invoiced;
        this.lines = Utils.copyList(builder.lines);
        this.netTerms = builder.netTerms;
        this.newPlan = builder.newPlan;
        this.periodEnd = builder.periodEnd;
        this.periodStart = builder.periodStart;
        this.plan = builder.plan;
        this.promotionalCredits = builder.promotionalCredits;
        this.subscription = builder.subscription;
        this.subtotal = builder.subtotal;
        this.tax = builder.tax;
        this.taxes = Utils.copyList(builder.taxes);
        this.total = builder.total;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpcomingInvoice}.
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
        builder.amountDue = amountDue;
        builder.appliedCredits = appliedCredits;
        builder.billedFirst = Utils.mutableList(billedFirst);
        builder.change = change;
        builder.coupons = Utils.mutableList(coupons);
        builder.creditEstimateShared = creditEstimateShared;
        builder.credits = Utils.mutableList(credits);
        builder.currency = currency;
        builder.discount = discount;
        builder.dueDate = dueDate;
        builder.finalizedOn = finalizedOn;
        builder.invoiceDate = invoiceDate;
        builder.invoiced = invoiced;
        builder.lines = Utils.mutableList(lines);
        builder.netTerms = netTerms;
        builder.newPlan = newPlan;
        builder.periodEnd = periodEnd;
        builder.periodStart = periodStart;
        builder.plan = plan;
        builder.promotionalCredits = promotionalCredits;
        builder.subscription = subscription;
        builder.subtotal = subtotal;
        builder.tax = tax;
        builder.taxes = Utils.mutableList(taxes);
        builder.total = total;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What is left to pay once credit applies.
     *
     * @return the value, never null
     */
    public Long amountDue() {
        return Utils.required(amountDue, "amount_due");
    }

    /**
     * Credit drawn on the taxed total.
     *
     * @return the value, never null
     */
    public Long appliedCredits() {
        return Utils.required(appliedCredits, "applied_credits");
    }

    /**
     * The pending invoices billed first that draw on the same credit.
     *
     * @return the value, empty when unset
     */
    public Optional<List<BilledFirst>> billedFirst() {
        return Optional.ofNullable(billedFirst);
    }

    /**
     * What it settles besides a renewal; absent for a plain renewal.
     *
     * @return the value, empty when unset
     */
    public Optional<UpcomingInvoiceChange> change() {
        return Optional.ofNullable(change);
    }

    /**
     * The {@code coupons} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentCoupon>> coupons() {
        return Optional.ofNullable(coupons);
    }

    /**
     * The credit is shared with other pending invoices, so the amounts after it are estimates.
     *
     * @return the value, never null
     */
    public Boolean creditEstimateShared() {
        return Utils.required(creditEstimateShared, "credit_estimate_shared");
    }

    /**
     * The credit drawn, by kind, in draw order.
     *
     * @return the value, never null
     */
    public List<UpcomingCredit> credits() {
        return Utils.required(credits, "credits");
    }

    /**
     * ISO 4217.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * What discounts and coupons take off.
     *
     * @return the value, never null
     */
    public Long discount() {
        return Utils.required(discount, "discount");
    }

    /**
     * <code>finalized_on</code> plus <code>net_terms</code>.
     *
     * @return the value, never null
     */
    public LocalDate dueDate() {
        return Utils.required(dueDate, "due_date");
    }

    /**
     * When it is finalized, issued and dated (and charged, when charged automatically): <code>
     * invoice_date</code> plus the invoicing entity's grace period (24 hours unless set otherwise),
     * which leaves time for late usage events.
     *
     * @return the value, never null
     */
    public LocalDate finalizedOn() {
        return Utils.required(finalizedOn, "finalized_on");
    }

    /**
     * The boundary it bills at: the current period's end, or the end date of a final invoice (
     * <code>change: ends</code>). The invoice is issued, and dated, on <code>finalized_on</code>.
     *
     * @return the value, never null
     */
    public LocalDate invoiceDate() {
        return Utils.required(invoiceDate, "invoice_date");
    }

    /**
     * False when nothing will be invoiced: a subscription that never activated ends without one.
     *
     * @return the value, never null
     */
    public Boolean invoiced() {
        return Utils.required(invoiced, "invoiced");
    }

    /**
     * The {@code lines} property.
     *
     * @return the value, never null
     */
    public List<DocumentLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The {@code net_terms} property.
     *
     * @return the value, never null
     */
    public Integer netTerms() {
        return Utils.required(netTerms, "net_terms");
    }

    /**
     * The plan a scheduled plan change moves to.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanRef> newPlan() {
        return Optional.ofNullable(newPlan);
    }

    /**
     * The day after the last its lines bill, exclusive.
     *
     * @return the value, never null
     */
    public LocalDate periodEnd() {
        return Utils.required(periodEnd, "period_end");
    }

    /**
     * The first day its lines bill, as on the invoice it becomes: a fee billed in advance bills the
     * next period, usage the current one. The current period's start when it bills no days.
     *
     * @return the value, never null
     */
    public LocalDate periodStart() {
        return Utils.required(periodStart, "period_start");
    }

    /**
     * The plan the subscription is on now.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * Promotional credit drawn before tax.
     *
     * @return the value, never null
     */
    public Long promotionalCredits() {
        return Utils.required(promotionalCredits, "promotional_credits");
    }

    /**
     * The {@code subscription} property.
     *
     * @return the value, never null
     */
    public SubscriptionRef subscription() {
        return Utils.required(subscription, "subscription");
    }

    /**
     * The lines' total before discounts, credit and tax.
     *
     * @return the value, never null
     */
    public Long subtotal() {
        return Utils.required(subtotal, "subtotal");
    }

    /**
     * The {@code tax} property.
     *
     * @return the value, never null
     */
    public Long tax() {
        return Utils.required(tax, "tax");
    }

    /**
     * The {@code taxes} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentTax>> taxes() {
        return Optional.ofNullable(taxes);
    }

    /**
     * The total, tax included.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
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
        UpcomingInvoice that = (UpcomingInvoice) o;
        return Objects.equals(amountDue, that.amountDue)
                && Objects.equals(appliedCredits, that.appliedCredits)
                && Objects.equals(billedFirst, that.billedFirst)
                && Objects.equals(change, that.change)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(creditEstimateShared, that.creditEstimateShared)
                && Objects.equals(credits, that.credits)
                && Objects.equals(currency, that.currency)
                && Objects.equals(discount, that.discount)
                && Objects.equals(dueDate, that.dueDate)
                && Objects.equals(finalizedOn, that.finalizedOn)
                && Objects.equals(invoiceDate, that.invoiceDate)
                && Objects.equals(invoiced, that.invoiced)
                && Objects.equals(lines, that.lines)
                && Objects.equals(netTerms, that.netTerms)
                && Objects.equals(newPlan, that.newPlan)
                && Objects.equals(periodEnd, that.periodEnd)
                && Objects.equals(periodStart, that.periodStart)
                && Objects.equals(plan, that.plan)
                && Objects.equals(promotionalCredits, that.promotionalCredits)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(subtotal, that.subtotal)
                && Objects.equals(tax, that.tax)
                && Objects.equals(taxes, that.taxes)
                && Objects.equals(total, that.total)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDue,
                appliedCredits,
                billedFirst,
                change,
                coupons,
                creditEstimateShared,
                credits,
                currency,
                discount,
                dueDate,
                finalizedOn,
                invoiceDate,
                invoiced,
                lines,
                netTerms,
                newPlan,
                periodEnd,
                periodStart,
                plan,
                promotionalCredits,
                subscription,
                subtotal,
                tax,
                taxes,
                total,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpcomingInvoice{"
                + "amountDue="
                + amountDue
                + ", appliedCredits="
                + appliedCredits
                + ", billedFirst="
                + billedFirst
                + ", change="
                + change
                + ", coupons="
                + coupons
                + ", creditEstimateShared="
                + creditEstimateShared
                + ", credits="
                + credits
                + ", currency="
                + currency
                + ", discount="
                + discount
                + ", dueDate="
                + dueDate
                + ", finalizedOn="
                + finalizedOn
                + ", invoiceDate="
                + invoiceDate
                + ", invoiced="
                + invoiced
                + ", lines="
                + lines
                + ", netTerms="
                + netTerms
                + ", newPlan="
                + newPlan
                + ", periodEnd="
                + periodEnd
                + ", periodStart="
                + periodStart
                + ", plan="
                + plan
                + ", promotionalCredits="
                + promotionalCredits
                + ", subscription="
                + subscription
                + ", subtotal="
                + subtotal
                + ", tax="
                + tax
                + ", taxes="
                + taxes
                + ", total="
                + total
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpcomingInvoice}. */
    public static final class Builder {
        private Long amountDue;
        private Long appliedCredits;
        private List<BilledFirst> billedFirst;
        private UpcomingInvoiceChange change;
        private List<DocumentCoupon> coupons;
        private Boolean creditEstimateShared;
        private List<UpcomingCredit> credits;
        private String currency;
        private Long discount;
        private LocalDate dueDate;
        private LocalDate finalizedOn;
        private LocalDate invoiceDate;
        private Boolean invoiced;
        private List<DocumentLine> lines;
        private Integer netTerms;
        private PlanRef newPlan;
        private LocalDate periodEnd;
        private LocalDate periodStart;
        private PlanRef plan;
        private Long promotionalCredits;
        private SubscriptionRef subscription;
        private Long subtotal;
        private Long tax;
        private List<DocumentTax> taxes;
        private Long total;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What is left to pay once credit applies.
         *
         * @param amountDue the value
         * @return this builder
         */
        public Builder amountDue(Long amountDue) {
            this.amountDue = amountDue;
            return this;
        }

        /**
         * Credit drawn on the taxed total.
         *
         * @param appliedCredits the value
         * @return this builder
         */
        public Builder appliedCredits(Long appliedCredits) {
            this.appliedCredits = appliedCredits;
            return this;
        }

        /**
         * The pending invoices billed first that draw on the same credit.
         *
         * @param billedFirst the value
         * @return this builder
         */
        public Builder billedFirst(List<BilledFirst> billedFirst) {
            this.billedFirst = Utils.mutableList(billedFirst);
            return this;
        }

        /**
         * Adds an item to {@code billed_first}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addBilledFirstItem(BilledFirst item) {
            if (this.billedFirst == null) {
                this.billedFirst = new ArrayList<>();
            }
            this.billedFirst.add(item);
            return this;
        }

        /**
         * What it settles besides a renewal; absent for a plain renewal.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(UpcomingInvoiceChange change) {
            this.change = change;
            return this;
        }

        /**
         * What it settles besides a renewal; absent for a plain renewal.
         *
         * @param change the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder change(String change) {
            return change(UpcomingInvoiceChange.of(change));
        }

        /**
         * The {@code coupons} property.
         *
         * @param coupons the value
         * @return this builder
         */
        public Builder coupons(List<DocumentCoupon> coupons) {
            this.coupons = Utils.mutableList(coupons);
            return this;
        }

        /**
         * Adds an item to {@code coupons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCouponsItem(DocumentCoupon item) {
            if (this.coupons == null) {
                this.coupons = new ArrayList<>();
            }
            this.coupons.add(item);
            return this;
        }

        /**
         * The credit is shared with other pending invoices, so the amounts after it are estimates.
         *
         * @param creditEstimateShared the value
         * @return this builder
         */
        public Builder creditEstimateShared(Boolean creditEstimateShared) {
            this.creditEstimateShared = creditEstimateShared;
            return this;
        }

        /**
         * The credit drawn, by kind, in draw order.
         *
         * @param credits the value
         * @return this builder
         */
        public Builder credits(List<UpcomingCredit> credits) {
            this.credits = Utils.mutableList(credits);
            return this;
        }

        /**
         * Adds an item to {@code credits}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCreditsItem(UpcomingCredit item) {
            if (this.credits == null) {
                this.credits = new ArrayList<>();
            }
            this.credits.add(item);
            return this;
        }

        /**
         * ISO 4217.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * What discounts and coupons take off.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(Long discount) {
            this.discount = discount;
            return this;
        }

        /**
         * <code>finalized_on</code> plus <code>net_terms</code>.
         *
         * @param dueDate the value
         * @return this builder
         */
        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        /**
         * When it is finalized, issued and dated (and charged, when charged automatically): <code>
         * invoice_date</code> plus the invoicing entity's grace period (24 hours unless set
         * otherwise), which leaves time for late usage events.
         *
         * @param finalizedOn the value
         * @return this builder
         */
        public Builder finalizedOn(LocalDate finalizedOn) {
            this.finalizedOn = finalizedOn;
            return this;
        }

        /**
         * The boundary it bills at: the current period's end, or the end date of a final invoice (
         * <code>change: ends</code>). The invoice is issued, and dated, on <code>finalized_on
         * </code>.
         *
         * @param invoiceDate the value
         * @return this builder
         */
        public Builder invoiceDate(LocalDate invoiceDate) {
            this.invoiceDate = invoiceDate;
            return this;
        }

        /**
         * False when nothing will be invoiced: a subscription that never activated ends without
         * one.
         *
         * @param invoiced the value
         * @return this builder
         */
        public Builder invoiced(Boolean invoiced) {
            this.invoiced = invoiced;
            return this;
        }

        /**
         * The {@code lines} property.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<DocumentLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(DocumentLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * The {@code net_terms} property.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * The plan a scheduled plan change moves to.
         *
         * @param newPlan the value
         * @return this builder
         */
        public Builder newPlan(PlanRef newPlan) {
            this.newPlan = newPlan;
            return this;
        }

        /**
         * The day after the last its lines bill, exclusive.
         *
         * @param periodEnd the value
         * @return this builder
         */
        public Builder periodEnd(LocalDate periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }

        /**
         * The first day its lines bill, as on the invoice it becomes: a fee billed in advance bills
         * the next period, usage the current one. The current period's start when it bills no days.
         *
         * @param periodStart the value
         * @return this builder
         */
        public Builder periodStart(LocalDate periodStart) {
            this.periodStart = periodStart;
            return this;
        }

        /**
         * The plan the subscription is on now.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * Promotional credit drawn before tax.
         *
         * @param promotionalCredits the value
         * @return this builder
         */
        public Builder promotionalCredits(Long promotionalCredits) {
            this.promotionalCredits = promotionalCredits;
            return this;
        }

        /**
         * The {@code subscription} property.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The lines' total before discounts, credit and tax.
         *
         * @param subtotal the value
         * @return this builder
         */
        public Builder subtotal(Long subtotal) {
            this.subtotal = subtotal;
            return this;
        }

        /**
         * The {@code tax} property.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(Long tax) {
            this.tax = tax;
            return this;
        }

        /**
         * The {@code taxes} property.
         *
         * @param taxes the value
         * @return this builder
         */
        public Builder taxes(List<DocumentTax> taxes) {
            this.taxes = Utils.mutableList(taxes);
            return this;
        }

        /**
         * Adds an item to {@code taxes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTaxesItem(DocumentTax item) {
            if (this.taxes == null) {
                this.taxes = new ArrayList<>();
            }
            this.taxes.add(item);
            return this;
        }

        /**
         * The total, tax included.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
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
         * The {@code UpcomingInvoice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpcomingInvoice build() {
            Utils.checkRequired(amountDue, "amount_due");
            Utils.checkRequired(appliedCredits, "applied_credits");
            Utils.checkRequired(creditEstimateShared, "credit_estimate_shared");
            Utils.checkRequired(credits, "credits");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(dueDate, "due_date");
            Utils.checkRequired(finalizedOn, "finalized_on");
            Utils.checkRequired(invoiceDate, "invoice_date");
            Utils.checkRequired(invoiced, "invoiced");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(netTerms, "net_terms");
            Utils.checkRequired(periodEnd, "period_end");
            Utils.checkRequired(periodStart, "period_start");
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(promotionalCredits, "promotional_credits");
            Utils.checkRequired(subscription, "subscription");
            Utils.checkRequired(subtotal, "subtotal");
            Utils.checkRequired(tax, "tax");
            Utils.checkRequired(total, "total");
            return new UpcomingInvoice(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpcomingInvoice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpcomingInvoice fromJson(String json) {
        return Utils.parse(json, UpcomingInvoice.class);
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
