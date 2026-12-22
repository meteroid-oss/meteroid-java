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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An invoice, its amounts in minor units of its currency. Lists carry what the invoice itself
 * holds; <code>lines</code>, <code>payments</code> and <code>credit_notes</code> are read on a
 * single one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Invoice {
    @JsonProperty("amount_due")
    private Long amountDue;

    @JsonProperty("amount_paid")
    private Long amountPaid;

    @JsonProperty("applied_credits")
    private Long appliedCredits;

    @JsonProperty("auto_collection")
    private Boolean autoCollection;

    @JsonProperty("carried_balance")
    private Long carriedBalance;

    @JsonProperty("consolidated_into")
    private InvoiceRef consolidatedInto;

    @JsonProperty("corrected_by")
    private InvoiceRef correctedBy;

    @JsonProperty("corrects")
    private InvoiceRef corrects;

    @JsonProperty("coupons")
    private List<DocumentCoupon> coupons;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("credit_notes")
    private List<CreditNoteRef> creditNotes;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("customer_details")
    private DocumentCustomer customerDetails;

    @JsonProperty("discount")
    private Long discount;

    @JsonProperty("due_date")
    private LocalDate dueDate;

    @JsonProperty("dunning_status")
    private DunningStatus dunningStatus;

    @JsonProperty("einvoicing_status")
    private EInvoicingStatus einvoicingStatus;

    @JsonProperty("files")
    private DocumentFiles files;

    @JsonProperty("finalized_at")
    private OffsetDateTime finalizedAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoice_date")
    private LocalDate invoiceDate;

    @JsonProperty("lines")
    private List<DocumentLine> lines;

    @JsonProperty("marked_uncollectible_at")
    private OffsetDateTime markedUncollectibleAt;

    @JsonProperty("memo")
    private String memo;

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("next_payment_attempt_at")
    private OffsetDateTime nextPaymentAttemptAt;

    @JsonProperty("number")
    private String number;

    @JsonProperty("paid_at")
    private OffsetDateTime paidAt;

    @JsonProperty("payment_attempt_count")
    private Integer paymentAttemptCount;

    @JsonProperty("payment_status")
    private PaymentStatus paymentStatus;

    @JsonProperty("payments")
    private List<InvoicePayment> payments;

    @JsonProperty("period_end")
    private LocalDate periodEnd;

    @JsonProperty("period_start")
    private LocalDate periodStart;

    @JsonProperty("promotional_credits")
    private Long promotionalCredits;

    @JsonProperty("purchase_order")
    private String purchaseOrder;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("status")
    private InvoiceStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("subtotal")
    private Long subtotal;

    @JsonProperty("tax")
    private Long tax;

    @JsonProperty("tax_inclusive")
    private Boolean taxInclusive;

    @JsonProperty("taxes")
    private List<DocumentTax> taxes;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("type")
    private InvoiceType type;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("voided_at")
    private OffsetDateTime voidedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Invoice() {}

    private Invoice(Builder builder) {
        this.amountDue = builder.amountDue;
        this.amountPaid = builder.amountPaid;
        this.appliedCredits = builder.appliedCredits;
        this.autoCollection = builder.autoCollection;
        this.carriedBalance = builder.carriedBalance;
        this.consolidatedInto = builder.consolidatedInto;
        this.correctedBy = builder.correctedBy;
        this.corrects = builder.corrects;
        this.coupons = Utils.copyList(builder.coupons);
        this.createdAt = builder.createdAt;
        this.creditNotes = Utils.copyList(builder.creditNotes);
        this.currency = builder.currency;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.customer = builder.customer;
        this.customerDetails = builder.customerDetails;
        this.discount = builder.discount;
        this.dueDate = builder.dueDate;
        this.dunningStatus = builder.dunningStatus;
        this.einvoicingStatus = builder.einvoicingStatus;
        this.files = builder.files;
        this.finalizedAt = builder.finalizedAt;
        this.id = builder.id;
        this.invoiceDate = builder.invoiceDate;
        this.lines = Utils.copyList(builder.lines);
        this.markedUncollectibleAt = builder.markedUncollectibleAt;
        this.memo = builder.memo;
        this.netTerms = builder.netTerms;
        this.nextPaymentAttemptAt = builder.nextPaymentAttemptAt;
        this.number = builder.number;
        this.paidAt = builder.paidAt;
        this.paymentAttemptCount = builder.paymentAttemptCount;
        this.paymentStatus = builder.paymentStatus;
        this.payments = Utils.copyList(builder.payments);
        this.periodEnd = builder.periodEnd;
        this.periodStart = builder.periodStart;
        this.promotionalCredits = builder.promotionalCredits;
        this.purchaseOrder = builder.purchaseOrder;
        this.reference = builder.reference;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.subtotal = builder.subtotal;
        this.tax = builder.tax;
        this.taxInclusive = builder.taxInclusive;
        this.taxes = Utils.copyList(builder.taxes);
        this.total = builder.total;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.voidedAt = builder.voidedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Invoice}.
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
        builder.amountPaid = amountPaid;
        builder.appliedCredits = appliedCredits;
        builder.autoCollection = autoCollection;
        builder.carriedBalance = carriedBalance;
        builder.consolidatedInto = consolidatedInto;
        builder.correctedBy = correctedBy;
        builder.corrects = corrects;
        builder.coupons = Utils.mutableList(coupons);
        builder.createdAt = createdAt;
        builder.creditNotes = Utils.mutableList(creditNotes);
        builder.currency = currency;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.customer = customer;
        builder.customerDetails = customerDetails;
        builder.discount = discount;
        builder.dueDate = dueDate;
        builder.dunningStatus = dunningStatus;
        builder.einvoicingStatus = einvoicingStatus;
        builder.files = files;
        builder.finalizedAt = finalizedAt;
        builder.id = id;
        builder.invoiceDate = invoiceDate;
        builder.lines = Utils.mutableList(lines);
        builder.markedUncollectibleAt = markedUncollectibleAt;
        builder.memo = memo;
        builder.netTerms = netTerms;
        builder.nextPaymentAttemptAt = nextPaymentAttemptAt;
        builder.number = number;
        builder.paidAt = paidAt;
        builder.paymentAttemptCount = paymentAttemptCount;
        builder.paymentStatus = paymentStatus;
        builder.payments = Utils.mutableList(payments);
        builder.periodEnd = periodEnd;
        builder.periodStart = periodStart;
        builder.promotionalCredits = promotionalCredits;
        builder.purchaseOrder = purchaseOrder;
        builder.reference = reference;
        builder.status = status;
        builder.subscription = subscription;
        builder.subtotal = subtotal;
        builder.tax = tax;
        builder.taxInclusive = taxInclusive;
        builder.taxes = Utils.mutableList(taxes);
        builder.total = total;
        builder.type = type;
        builder.updatedAt = updatedAt;
        builder.voidedAt = voidedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>total + carried_balance - applied_credits - amount_paid</code>.
     *
     * @return the value, never null
     */
    public Long amountDue() {
        return Utils.required(amountDue, "amount_due");
    }

    /**
     * What payments (and credit notes cancelling its debt) settled of it.
     *
     * @return the value, never null
     */
    public Long amountPaid() {
        return Utils.required(amountPaid, "amount_paid");
    }

    /**
     * Paid credit drawn on it, after tax.
     *
     * @return the value, never null
     */
    public Long appliedCredits() {
        return Utils.required(appliedCredits, "applied_credits");
    }

    /**
     * Whether it is charged automatically to its subscription's payment method, first and on each
     * retry; <code>false</code>: never, until set back (<code>dunning_status: paused</code> while
     * it is due).
     *
     * @return the value, never null
     */
    public Boolean autoCollection() {
        return Utils.required(autoCollection, "auto_collection");
    }

    /**
     * Debts carried in from earlier invoices, less a debt it carried to a later one.
     *
     * @return the value, never null
     */
    public Long carriedBalance() {
        return Utils.required(carriedBalance, "carried_balance");
    }

    /**
     * The consolidated invoice this draft was merged into, which bills it in its place.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> consolidatedInto() {
        return Optional.ofNullable(consolidatedInto);
    }

    /**
     * The invoice reissued in place of this one.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> correctedBy() {
        return Optional.ofNullable(correctedBy);
    }

    /**
     * The invoice this one corrects (cancelled by a credit note and reissued as this one).
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> corrects() {
        return Optional.ofNullable(corrects);
    }

    /**
     * The coupons it applied.
     *
     * @return the value, never null
     */
    public List<DocumentCoupon> coupons() {
        return Utils.required(coupons, "coupons");
    }

    /**
     * When it was created, as a draft or issued at once.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The credit notes issued against it: <code>GET /api/v2/credit-notes/{id}</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditNoteRef>> creditNotes() {
        return Optional.ofNullable(creditNotes);
    }

    /**
     * ISO 4217: every amount of the invoice is in its minor units.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Values of the tenant's invoice properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The customer billed.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The customer as the invoice prints it.
     *
     * @return the value, never null
     */
    public DocumentCustomer customerDetails() {
        return Utils.required(customerDetails, "customer_details");
    }

    /**
     * What coupons and discounts took off, before tax.
     *
     * @return the value, never null
     */
    public Long discount() {
        return Utils.required(discount, "discount");
    }

    /**
     * When it is due: <code>invoice_date</code> plus <code>net_terms</code>, unless the due date
     * was overridden; <code>net_terms</code> then counts the days up to it.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> dueDate() {
        return Optional.ofNullable(dueDate);
    }

    /**
     * Where the automatic charge's retries stand; read on a single invoice, absent from lists and
     * outside dunning (no automatic charge failed and none is paused, or nothing is due).
     *
     * @return the value, empty when unset
     */
    public Optional<DunningStatus> dunningStatus() {
        return Optional.ofNullable(dunningStatus);
    }

    /**
     * Whether the structured e-invoice was produced; none when e-invoicing was off.
     *
     * @return the value, empty when unset
     */
    public Optional<EInvoicingStatus> einvoicingStatus() {
        return Optional.ofNullable(einvoicingStatus);
    }

    /**
     * Which of its files (PDF, e-invoice XML) are ready to download.
     *
     * @return the value, never null
     */
    public DocumentFiles files() {
        return Utils.required(files, "files");
    }

    /**
     * When it was issued.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> finalizedAt() {
        return Optional.ofNullable(finalizedAt);
    }

    /**
     * The invoice's id, <code>inv_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * When it is issued; a draft's, the date finalizing it today would stamp.
     *
     * @return the value, never null
     */
    public LocalDate invoiceDate() {
        return Utils.required(invoiceDate, "invoice_date");
    }

    /**
     * Its lines, as issued; read on a single invoice, absent from lists.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentLine>> lines() {
        return Optional.ofNullable(lines);
    }

    /**
     * When it was written off.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> markedUncollectibleAt() {
        return Optional.ofNullable(markedUncollectibleAt);
    }

    /**
     * A note printed on the invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<String> memo() {
        return Optional.ofNullable(memo);
    }

    /**
     * Days it is due after it is issued.
     *
     * @return the value, never null
     */
    public Integer netTerms() {
        return Utils.required(netTerms, "net_terms");
    }

    /**
     * When the automatic charge is retried next, as the dunning policy plans it; absent once none
     * is planned.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> nextPaymentAttemptAt() {
        return Optional.ofNullable(nextPaymentAttemptAt);
    }

    /**
     * Its number as printed, from the invoicing entity's sequence when it is finalized; absent
     * until then, and on an invoice closed or voided without being finalized.
     *
     * @return the value, empty when unset
     */
    public Optional<String> number() {
        return Optional.ofNullable(number);
    }

    /**
     * When it was paid in full.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> paidAt() {
        return Optional.ofNullable(paidAt);
    }

    /**
     * The automatic charges that failed so far (the customer's own attempts are not counted); read
     * on a single invoice, absent from lists.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> paymentAttemptCount() {
        return Optional.ofNullable(paymentAttemptCount);
    }

    /**
     * What is paid of it.
     *
     * @return the value, never null
     */
    public PaymentStatus paymentStatus() {
        return Utils.required(paymentStatus, "payment_status");
    }

    /**
     * Its payments and refunds, by when they were processed (those not processed yet first).
     *
     * @return the value, empty when unset
     */
    public Optional<List<InvoicePayment>> payments() {
        return Optional.ofNullable(payments);
    }

    /**
     * The day after the last its lines bill, exclusive (<code>[period_start, period_end)</code>);
     * absent on an invoice of no period. Dates are UTC days.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> periodEnd() {
        return Optional.ofNullable(periodEnd);
    }

    /**
     * The first day its lines bill (a renewal billing usage in arrears starts on the period it
     * closes), or its own date for an invoice of no period.
     *
     * @return the value, never null
     */
    public LocalDate periodStart() {
        return Utils.required(periodStart, "period_start");
    }

    /**
     * Promotional credit taken off before tax.
     *
     * @return the value, never null
     */
    public Long promotionalCredits() {
        return Utils.required(promotionalCredits, "promotional_credits");
    }

    /**
     * The customer's purchase order number, printed on the invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<String> purchaseOrder() {
        return Optional.ofNullable(purchaseOrder);
    }

    /**
     * The payment reference a transfer quotes: the number's letters and digits, set when it is
     * finalized.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * Where it is in its life.
     *
     * @return the value, never null
     */
    public InvoiceStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription it bills; absent on a one-off invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Before discounts, credit and tax.
     *
     * @return the value, never null
     */
    public Long subtotal() {
        return Utils.required(subtotal, "subtotal");
    }

    /**
     * The tax, the sum of <code>taxes</code>.
     *
     * @return the value, never null
     */
    public Long tax() {
        return Utils.required(tax, "tax");
    }

    /**
     * Its prices were quoted tax included. Amounts are net all the same: the tax was carved out.
     *
     * @return the value, never null
     */
    public Boolean taxInclusive() {
        return Utils.required(taxInclusive, "tax_inclusive");
    }

    /**
     * Its tax, one entry per rate.
     *
     * @return the value, never null
     */
    public List<DocumentTax> taxes() {
        return Utils.required(taxes, "taxes");
    }

    /**
     * <code>subtotal - discount - promotional_credits + tax</code>.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * Why it was issued.
     *
     * @return the value, never null
     */
    public InvoiceType type() {
        return Utils.required(type, "type");
    }

    /**
     * When it last changed: any edit of a draft (its lines, its customer's details, its annexes),
     * its issue, its payment, its custom properties. What <code>updated_after</code> filters on.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
    }

    /**
     * When it was voided.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> voidedAt() {
        return Optional.ofNullable(voidedAt);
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
        Invoice that = (Invoice) o;
        return Objects.equals(amountDue, that.amountDue)
                && Objects.equals(amountPaid, that.amountPaid)
                && Objects.equals(appliedCredits, that.appliedCredits)
                && Objects.equals(autoCollection, that.autoCollection)
                && Objects.equals(carriedBalance, that.carriedBalance)
                && Objects.equals(consolidatedInto, that.consolidatedInto)
                && Objects.equals(correctedBy, that.correctedBy)
                && Objects.equals(corrects, that.corrects)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creditNotes, that.creditNotes)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(customerDetails, that.customerDetails)
                && Objects.equals(discount, that.discount)
                && Objects.equals(dueDate, that.dueDate)
                && Objects.equals(dunningStatus, that.dunningStatus)
                && Objects.equals(einvoicingStatus, that.einvoicingStatus)
                && Objects.equals(files, that.files)
                && Objects.equals(finalizedAt, that.finalizedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invoiceDate, that.invoiceDate)
                && Objects.equals(lines, that.lines)
                && Objects.equals(markedUncollectibleAt, that.markedUncollectibleAt)
                && Objects.equals(memo, that.memo)
                && Objects.equals(netTerms, that.netTerms)
                && Objects.equals(nextPaymentAttemptAt, that.nextPaymentAttemptAt)
                && Objects.equals(number, that.number)
                && Objects.equals(paidAt, that.paidAt)
                && Objects.equals(paymentAttemptCount, that.paymentAttemptCount)
                && Objects.equals(paymentStatus, that.paymentStatus)
                && Objects.equals(payments, that.payments)
                && Objects.equals(periodEnd, that.periodEnd)
                && Objects.equals(periodStart, that.periodStart)
                && Objects.equals(promotionalCredits, that.promotionalCredits)
                && Objects.equals(purchaseOrder, that.purchaseOrder)
                && Objects.equals(reference, that.reference)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(subtotal, that.subtotal)
                && Objects.equals(tax, that.tax)
                && Objects.equals(taxInclusive, that.taxInclusive)
                && Objects.equals(taxes, that.taxes)
                && Objects.equals(total, that.total)
                && Objects.equals(type, that.type)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(voidedAt, that.voidedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDue,
                amountPaid,
                appliedCredits,
                autoCollection,
                carriedBalance,
                consolidatedInto,
                correctedBy,
                corrects,
                coupons,
                createdAt,
                creditNotes,
                currency,
                customProperties,
                customer,
                customerDetails,
                discount,
                dueDate,
                dunningStatus,
                einvoicingStatus,
                files,
                finalizedAt,
                id,
                invoiceDate,
                lines,
                markedUncollectibleAt,
                memo,
                netTerms,
                nextPaymentAttemptAt,
                number,
                paidAt,
                paymentAttemptCount,
                paymentStatus,
                payments,
                periodEnd,
                periodStart,
                promotionalCredits,
                purchaseOrder,
                reference,
                status,
                subscription,
                subtotal,
                tax,
                taxInclusive,
                taxes,
                total,
                type,
                updatedAt,
                voidedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Invoice{"
                + "amountDue="
                + amountDue
                + ", amountPaid="
                + amountPaid
                + ", appliedCredits="
                + appliedCredits
                + ", autoCollection="
                + autoCollection
                + ", carriedBalance="
                + carriedBalance
                + ", consolidatedInto="
                + consolidatedInto
                + ", correctedBy="
                + correctedBy
                + ", corrects="
                + corrects
                + ", coupons="
                + coupons
                + ", createdAt="
                + createdAt
                + ", creditNotes="
                + creditNotes
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", customerDetails="
                + customerDetails
                + ", discount="
                + discount
                + ", dueDate="
                + dueDate
                + ", dunningStatus="
                + dunningStatus
                + ", einvoicingStatus="
                + einvoicingStatus
                + ", files="
                + files
                + ", finalizedAt="
                + finalizedAt
                + ", id="
                + id
                + ", invoiceDate="
                + invoiceDate
                + ", lines="
                + lines
                + ", markedUncollectibleAt="
                + markedUncollectibleAt
                + ", memo="
                + memo
                + ", netTerms="
                + netTerms
                + ", nextPaymentAttemptAt="
                + nextPaymentAttemptAt
                + ", number="
                + number
                + ", paidAt="
                + paidAt
                + ", paymentAttemptCount="
                + paymentAttemptCount
                + ", paymentStatus="
                + paymentStatus
                + ", payments="
                + payments
                + ", periodEnd="
                + periodEnd
                + ", periodStart="
                + periodStart
                + ", promotionalCredits="
                + promotionalCredits
                + ", purchaseOrder="
                + purchaseOrder
                + ", reference="
                + reference
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", subtotal="
                + subtotal
                + ", tax="
                + tax
                + ", taxInclusive="
                + taxInclusive
                + ", taxes="
                + taxes
                + ", total="
                + total
                + ", type="
                + type
                + ", updatedAt="
                + updatedAt
                + ", voidedAt="
                + voidedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Invoice}. */
    public static final class Builder {
        private Long amountDue;
        private Long amountPaid;
        private Long appliedCredits;
        private Boolean autoCollection;
        private Long carriedBalance;
        private InvoiceRef consolidatedInto;
        private InvoiceRef correctedBy;
        private InvoiceRef corrects;
        private List<DocumentCoupon> coupons;
        private OffsetDateTime createdAt;
        private List<CreditNoteRef> creditNotes;
        private String currency;
        private Map<String, Object> customProperties;
        private CustomerRef customer;
        private DocumentCustomer customerDetails;
        private Long discount;
        private LocalDate dueDate;
        private DunningStatus dunningStatus;
        private EInvoicingStatus einvoicingStatus;
        private DocumentFiles files;
        private OffsetDateTime finalizedAt;
        private String id;
        private LocalDate invoiceDate;
        private List<DocumentLine> lines;
        private OffsetDateTime markedUncollectibleAt;
        private String memo;
        private Integer netTerms;
        private OffsetDateTime nextPaymentAttemptAt;
        private String number;
        private OffsetDateTime paidAt;
        private Integer paymentAttemptCount;
        private PaymentStatus paymentStatus;
        private List<InvoicePayment> payments;
        private LocalDate periodEnd;
        private LocalDate periodStart;
        private Long promotionalCredits;
        private String purchaseOrder;
        private String reference;
        private InvoiceStatus status;
        private SubscriptionRef subscription;
        private Long subtotal;
        private Long tax;
        private Boolean taxInclusive;
        private List<DocumentTax> taxes;
        private Long total;
        private InvoiceType type;
        private OffsetDateTime updatedAt;
        private OffsetDateTime voidedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>total + carried_balance - applied_credits - amount_paid</code>.
         *
         * @param amountDue the value
         * @return this builder
         */
        public Builder amountDue(Long amountDue) {
            this.amountDue = amountDue;
            return this;
        }

        /**
         * What payments (and credit notes cancelling its debt) settled of it.
         *
         * @param amountPaid the value
         * @return this builder
         */
        public Builder amountPaid(Long amountPaid) {
            this.amountPaid = amountPaid;
            return this;
        }

        /**
         * Paid credit drawn on it, after tax.
         *
         * @param appliedCredits the value
         * @return this builder
         */
        public Builder appliedCredits(Long appliedCredits) {
            this.appliedCredits = appliedCredits;
            return this;
        }

        /**
         * Whether it is charged automatically to its subscription's payment method, first and on
         * each retry; <code>false</code>: never, until set back (<code>dunning_status: paused
         * </code> while it is due).
         *
         * @param autoCollection the value
         * @return this builder
         */
        public Builder autoCollection(Boolean autoCollection) {
            this.autoCollection = autoCollection;
            return this;
        }

        /**
         * Debts carried in from earlier invoices, less a debt it carried to a later one.
         *
         * @param carriedBalance the value
         * @return this builder
         */
        public Builder carriedBalance(Long carriedBalance) {
            this.carriedBalance = carriedBalance;
            return this;
        }

        /**
         * The consolidated invoice this draft was merged into, which bills it in its place.
         *
         * @param consolidatedInto the value
         * @return this builder
         */
        public Builder consolidatedInto(InvoiceRef consolidatedInto) {
            this.consolidatedInto = consolidatedInto;
            return this;
        }

        /**
         * The invoice reissued in place of this one.
         *
         * @param correctedBy the value
         * @return this builder
         */
        public Builder correctedBy(InvoiceRef correctedBy) {
            this.correctedBy = correctedBy;
            return this;
        }

        /**
         * The invoice this one corrects (cancelled by a credit note and reissued as this one).
         *
         * @param corrects the value
         * @return this builder
         */
        public Builder corrects(InvoiceRef corrects) {
            this.corrects = corrects;
            return this;
        }

        /**
         * The coupons it applied.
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
         * When it was created, as a draft or issued at once.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The credit notes issued against it: <code>GET /api/v2/credit-notes/{id}</code>.
         *
         * @param creditNotes the value
         * @return this builder
         */
        public Builder creditNotes(List<CreditNoteRef> creditNotes) {
            this.creditNotes = Utils.mutableList(creditNotes);
            return this;
        }

        /**
         * Adds an item to {@code credit_notes}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCreditNotesItem(CreditNoteRef item) {
            if (this.creditNotes == null) {
                this.creditNotes = new ArrayList<>();
            }
            this.creditNotes.add(item);
            return this;
        }

        /**
         * ISO 4217: every amount of the invoice is in its minor units.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Values of the tenant's invoice properties, by key.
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
         * The customer billed.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The customer as the invoice prints it.
         *
         * @param customerDetails the value
         * @return this builder
         */
        public Builder customerDetails(DocumentCustomer customerDetails) {
            this.customerDetails = customerDetails;
            return this;
        }

        /**
         * What coupons and discounts took off, before tax.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(Long discount) {
            this.discount = discount;
            return this;
        }

        /**
         * When it is due: <code>invoice_date</code> plus <code>net_terms</code>, unless the due
         * date was overridden; <code>net_terms</code> then counts the days up to it.
         *
         * @param dueDate the value
         * @return this builder
         */
        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = dueDate;
            return this;
        }

        /**
         * Where the automatic charge's retries stand; read on a single invoice, absent from lists
         * and outside dunning (no automatic charge failed and none is paused, or nothing is due).
         *
         * @param dunningStatus the value
         * @return this builder
         */
        public Builder dunningStatus(DunningStatus dunningStatus) {
            this.dunningStatus = dunningStatus;
            return this;
        }

        /**
         * Where the automatic charge's retries stand; read on a single invoice, absent from lists
         * and outside dunning (no automatic charge failed and none is paused, or nothing is due).
         *
         * @param dunningStatus the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder dunningStatus(String dunningStatus) {
            return dunningStatus(DunningStatus.of(dunningStatus));
        }

        /**
         * Whether the structured e-invoice was produced; none when e-invoicing was off.
         *
         * @param einvoicingStatus the value
         * @return this builder
         */
        public Builder einvoicingStatus(EInvoicingStatus einvoicingStatus) {
            this.einvoicingStatus = einvoicingStatus;
            return this;
        }

        /**
         * Whether the structured e-invoice was produced; none when e-invoicing was off.
         *
         * @param einvoicingStatus the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder einvoicingStatus(String einvoicingStatus) {
            return einvoicingStatus(EInvoicingStatus.of(einvoicingStatus));
        }

        /**
         * Which of its files (PDF, e-invoice XML) are ready to download.
         *
         * @param files the value
         * @return this builder
         */
        public Builder files(DocumentFiles files) {
            this.files = files;
            return this;
        }

        /**
         * When it was issued.
         *
         * @param finalizedAt the value
         * @return this builder
         */
        public Builder finalizedAt(OffsetDateTime finalizedAt) {
            this.finalizedAt = finalizedAt;
            return this;
        }

        /**
         * The invoice's id, <code>inv_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * When it is issued; a draft's, the date finalizing it today would stamp.
         *
         * @param invoiceDate the value
         * @return this builder
         */
        public Builder invoiceDate(LocalDate invoiceDate) {
            this.invoiceDate = invoiceDate;
            return this;
        }

        /**
         * Its lines, as issued; read on a single invoice, absent from lists.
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
         * When it was written off.
         *
         * @param markedUncollectibleAt the value
         * @return this builder
         */
        public Builder markedUncollectibleAt(OffsetDateTime markedUncollectibleAt) {
            this.markedUncollectibleAt = markedUncollectibleAt;
            return this;
        }

        /**
         * A note printed on the invoice.
         *
         * @param memo the value
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = memo;
            return this;
        }

        /**
         * Days it is due after it is issued.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * When the automatic charge is retried next, as the dunning policy plans it; absent once
         * none is planned.
         *
         * @param nextPaymentAttemptAt the value
         * @return this builder
         */
        public Builder nextPaymentAttemptAt(OffsetDateTime nextPaymentAttemptAt) {
            this.nextPaymentAttemptAt = nextPaymentAttemptAt;
            return this;
        }

        /**
         * Its number as printed, from the invoicing entity's sequence when it is finalized; absent
         * until then, and on an invoice closed or voided without being finalized.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(String number) {
            this.number = number;
            return this;
        }

        /**
         * When it was paid in full.
         *
         * @param paidAt the value
         * @return this builder
         */
        public Builder paidAt(OffsetDateTime paidAt) {
            this.paidAt = paidAt;
            return this;
        }

        /**
         * The automatic charges that failed so far (the customer's own attempts are not counted);
         * read on a single invoice, absent from lists.
         *
         * @param paymentAttemptCount the value
         * @return this builder
         */
        public Builder paymentAttemptCount(Integer paymentAttemptCount) {
            this.paymentAttemptCount = paymentAttemptCount;
            return this;
        }

        /**
         * What is paid of it.
         *
         * @param paymentStatus the value
         * @return this builder
         */
        public Builder paymentStatus(PaymentStatus paymentStatus) {
            this.paymentStatus = paymentStatus;
            return this;
        }

        /**
         * What is paid of it.
         *
         * @param paymentStatus the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder paymentStatus(String paymentStatus) {
            return paymentStatus(PaymentStatus.of(paymentStatus));
        }

        /**
         * Its payments and refunds, by when they were processed (those not processed yet first).
         *
         * @param payments the value
         * @return this builder
         */
        public Builder payments(List<InvoicePayment> payments) {
            this.payments = Utils.mutableList(payments);
            return this;
        }

        /**
         * Adds an item to {@code payments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPaymentsItem(InvoicePayment item) {
            if (this.payments == null) {
                this.payments = new ArrayList<>();
            }
            this.payments.add(item);
            return this;
        }

        /**
         * The day after the last its lines bill, exclusive (<code>[period_start, period_end)</code>
         * ); absent on an invoice of no period. Dates are UTC days.
         *
         * @param periodEnd the value
         * @return this builder
         */
        public Builder periodEnd(LocalDate periodEnd) {
            this.periodEnd = periodEnd;
            return this;
        }

        /**
         * The first day its lines bill (a renewal billing usage in arrears starts on the period it
         * closes), or its own date for an invoice of no period.
         *
         * @param periodStart the value
         * @return this builder
         */
        public Builder periodStart(LocalDate periodStart) {
            this.periodStart = periodStart;
            return this;
        }

        /**
         * Promotional credit taken off before tax.
         *
         * @param promotionalCredits the value
         * @return this builder
         */
        public Builder promotionalCredits(Long promotionalCredits) {
            this.promotionalCredits = promotionalCredits;
            return this;
        }

        /**
         * The customer's purchase order number, printed on the invoice.
         *
         * @param purchaseOrder the value
         * @return this builder
         */
        public Builder purchaseOrder(String purchaseOrder) {
            this.purchaseOrder = purchaseOrder;
            return this;
        }

        /**
         * The payment reference a transfer quotes: the number's letters and digits, set when it is
         * finalized.
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * Where it is in its life.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(InvoiceStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it is in its life.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(InvoiceStatus.of(status));
        }

        /**
         * The subscription it bills; absent on a one-off invoice.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Before discounts, credit and tax.
         *
         * @param subtotal the value
         * @return this builder
         */
        public Builder subtotal(Long subtotal) {
            this.subtotal = subtotal;
            return this;
        }

        /**
         * The tax, the sum of <code>taxes</code>.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(Long tax) {
            this.tax = tax;
            return this;
        }

        /**
         * Its prices were quoted tax included. Amounts are net all the same: the tax was carved
         * out.
         *
         * @param taxInclusive the value
         * @return this builder
         */
        public Builder taxInclusive(Boolean taxInclusive) {
            this.taxInclusive = taxInclusive;
            return this;
        }

        /**
         * Its tax, one entry per rate.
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
         * <code>subtotal - discount - promotional_credits + tax</code>.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * Why it was issued.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(InvoiceType type) {
            this.type = type;
            return this;
        }

        /**
         * Why it was issued.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(InvoiceType.of(type));
        }

        /**
         * When it last changed: any edit of a draft (its lines, its customer's details, its
         * annexes), its issue, its payment, its custom properties. What <code>updated_after</code>
         * filters on.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * When it was voided.
         *
         * @param voidedAt the value
         * @return this builder
         */
        public Builder voidedAt(OffsetDateTime voidedAt) {
            this.voidedAt = voidedAt;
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
         * The {@code Invoice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Invoice build() {
            Utils.checkRequired(amountDue, "amount_due");
            Utils.checkRequired(amountPaid, "amount_paid");
            Utils.checkRequired(appliedCredits, "applied_credits");
            Utils.checkRequired(autoCollection, "auto_collection");
            Utils.checkRequired(carriedBalance, "carried_balance");
            Utils.checkRequired(coupons, "coupons");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(customerDetails, "customer_details");
            Utils.checkRequired(discount, "discount");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoiceDate, "invoice_date");
            Utils.checkRequired(netTerms, "net_terms");
            Utils.checkRequired(paymentStatus, "payment_status");
            Utils.checkRequired(periodStart, "period_start");
            Utils.checkRequired(promotionalCredits, "promotional_credits");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subtotal, "subtotal");
            Utils.checkRequired(tax, "tax");
            Utils.checkRequired(taxInclusive, "tax_inclusive");
            Utils.checkRequired(taxes, "taxes");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Invoice(this);
        }
    }

    /**
     * Parse {@code json} as {@code Invoice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Invoice fromJson(String json) {
        return Utils.parse(json, Invoice.class);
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
