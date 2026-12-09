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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A credit note, its amounts in minor units of its currency and negative, as it gives back. Lists
 * carry what the note itself holds; <code>lines</code> are read on a single one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditNote {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("credited")
    private Long credited;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("customer_details")
    private DocumentCustomer customerDetails;

    @JsonProperty("debt_cancelled")
    private Long debtCancelled;

    @JsonProperty("einvoicing_status")
    private EInvoicingStatus einvoicingStatus;

    @JsonProperty("files")
    private DocumentFiles files;

    @JsonProperty("finalized_at")
    private OffsetDateTime finalizedAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("lines")
    private List<DocumentLine> lines;

    @JsonProperty("memo")
    private String memo;

    @JsonProperty("number")
    private String number;

    @JsonProperty("origin")
    private CreditNoteOrigin origin;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("refund_status")
    private RefundStatus refundStatus;

    @JsonProperty("refunded")
    private Long refunded;

    @JsonProperty("status")
    private CreditNoteStatus status;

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

    @JsonProperty("type")
    private CreditNoteType type;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("voided_at")
    private OffsetDateTime voidedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditNote() {}

    private CreditNote(Builder builder) {
        this.createdAt = builder.createdAt;
        this.credited = builder.credited;
        this.currency = builder.currency;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.customer = builder.customer;
        this.customerDetails = builder.customerDetails;
        this.debtCancelled = builder.debtCancelled;
        this.einvoicingStatus = builder.einvoicingStatus;
        this.files = builder.files;
        this.finalizedAt = builder.finalizedAt;
        this.id = builder.id;
        this.invoice = builder.invoice;
        this.lines = Utils.copyList(builder.lines);
        this.memo = builder.memo;
        this.number = builder.number;
        this.origin = builder.origin;
        this.reason = builder.reason;
        this.refundStatus = builder.refundStatus;
        this.refunded = builder.refunded;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.subtotal = builder.subtotal;
        this.tax = builder.tax;
        this.taxes = Utils.copyList(builder.taxes);
        this.total = builder.total;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.voidedAt = builder.voidedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditNote}.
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
        builder.createdAt = createdAt;
        builder.credited = credited;
        builder.currency = currency;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.customer = customer;
        builder.customerDetails = customerDetails;
        builder.debtCancelled = debtCancelled;
        builder.einvoicingStatus = einvoicingStatus;
        builder.files = files;
        builder.finalizedAt = finalizedAt;
        builder.id = id;
        builder.invoice = invoice;
        builder.lines = Utils.mutableList(lines);
        builder.memo = memo;
        builder.number = number;
        builder.origin = origin;
        builder.reason = reason;
        builder.refundStatus = refundStatus;
        builder.refunded = refunded;
        builder.status = status;
        builder.subscription = subscription;
        builder.subtotal = subtotal;
        builder.tax = tax;
        builder.taxes = Utils.mutableList(taxes);
        builder.total = total;
        builder.type = type;
        builder.updatedAt = updatedAt;
        builder.voidedAt = voidedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * When it was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * Of the total, what went to the customer's credit balance (positive).
     *
     * @return the value, never null
     */
    public Long credited() {
        return Utils.required(credited, "credited");
    }

    /**
     * ISO 4217, its invoice's.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Values of the tenant's credit note properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The customer credited.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The customer as the note prints it.
     *
     * @return the value, never null
     */
    public DocumentCustomer customerDetails() {
        return Utils.required(customerDetails, "customer_details");
    }

    /**
     * Of the total, the invoice's debt it cancelled (positive).
     *
     * @return the value, never null
     */
    public Long debtCancelled() {
        return Utils.required(debtCancelled, "debt_cancelled");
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
     * The credit note's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The invoice it credits: <code>GET /api/v2/invoices/{id}</code>.
     *
     * @return the value, never null
     */
    public InvoiceRef invoice() {
        return Utils.required(invoice, "invoice");
    }

    /**
     * Its lines, as issued; read on a single note, absent from lists.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentLine>> lines() {
        return Optional.ofNullable(lines);
    }

    /**
     * A note printed on it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> memo() {
        return Optional.ofNullable(memo);
    }

    /**
     * Its number as printed.
     *
     * @return the value, never null
     */
    public String number() {
        return Utils.required(number, "number");
    }

    /**
     * Who issued it, and why.
     *
     * @return the value, never null
     */
    public CreditNoteOrigin origin() {
        return Utils.required(origin, "origin");
    }

    /**
     * Why it was issued.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * Where the money of a refund note stands; read on a single note, absent from lists and on
     * other notes.
     *
     * @return the value, empty when unset
     */
    public Optional<RefundStatus> refundStatus() {
        return Optional.ofNullable(refundStatus);
    }

    /**
     * Of the total, what is to be refunded in money (positive): <code>refund_status</code> says
     * whether the money moved.
     *
     * @return the value, never null
     */
    public Long refunded() {
        return Utils.required(refunded, "refunded");
    }

    /**
     * Where it is.
     *
     * @return the value, never null
     */
    public CreditNoteStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription its invoice bills; absent for a one-off invoice's.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Before tax.
     *
     * @return the value, never null
     */
    public Long subtotal() {
        return Utils.required(subtotal, "subtotal");
    }

    /**
     * The tax given back.
     *
     * @return the value, never null
     */
    public Long tax() {
        return Utils.required(tax, "tax");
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
     * <code>subtotal + tax</code>.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * How the credited amount goes back to the customer.
     *
     * @return the value, never null
     */
    public CreditNoteType type() {
        return Utils.required(type, "type");
    }

    /**
     * When it last changed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAt() {
        return Optional.ofNullable(updatedAt);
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
        CreditNote that = (CreditNote) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(credited, that.credited)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(customerDetails, that.customerDetails)
                && Objects.equals(debtCancelled, that.debtCancelled)
                && Objects.equals(einvoicingStatus, that.einvoicingStatus)
                && Objects.equals(files, that.files)
                && Objects.equals(finalizedAt, that.finalizedAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(lines, that.lines)
                && Objects.equals(memo, that.memo)
                && Objects.equals(number, that.number)
                && Objects.equals(origin, that.origin)
                && Objects.equals(reason, that.reason)
                && Objects.equals(refundStatus, that.refundStatus)
                && Objects.equals(refunded, that.refunded)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(subtotal, that.subtotal)
                && Objects.equals(tax, that.tax)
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
                createdAt,
                credited,
                currency,
                customProperties,
                customer,
                customerDetails,
                debtCancelled,
                einvoicingStatus,
                files,
                finalizedAt,
                id,
                invoice,
                lines,
                memo,
                number,
                origin,
                reason,
                refundStatus,
                refunded,
                status,
                subscription,
                subtotal,
                tax,
                taxes,
                total,
                type,
                updatedAt,
                voidedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditNote{"
                + "createdAt="
                + createdAt
                + ", credited="
                + credited
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", customerDetails="
                + customerDetails
                + ", debtCancelled="
                + debtCancelled
                + ", einvoicingStatus="
                + einvoicingStatus
                + ", files="
                + files
                + ", finalizedAt="
                + finalizedAt
                + ", id="
                + id
                + ", invoice="
                + invoice
                + ", lines="
                + lines
                + ", memo="
                + memo
                + ", number="
                + number
                + ", origin="
                + origin
                + ", reason="
                + reason
                + ", refundStatus="
                + refundStatus
                + ", refunded="
                + refunded
                + ", status="
                + status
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

    /** Builds {@link CreditNote}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private Long credited;
        private String currency;
        private Map<String, Object> customProperties;
        private CustomerRef customer;
        private DocumentCustomer customerDetails;
        private Long debtCancelled;
        private EInvoicingStatus einvoicingStatus;
        private DocumentFiles files;
        private OffsetDateTime finalizedAt;
        private String id;
        private InvoiceRef invoice;
        private List<DocumentLine> lines;
        private String memo;
        private String number;
        private CreditNoteOrigin origin;
        private String reason;
        private RefundStatus refundStatus;
        private Long refunded;
        private CreditNoteStatus status;
        private SubscriptionRef subscription;
        private Long subtotal;
        private Long tax;
        private List<DocumentTax> taxes;
        private Long total;
        private CreditNoteType type;
        private OffsetDateTime updatedAt;
        private OffsetDateTime voidedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * When it was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * Of the total, what went to the customer's credit balance (positive).
         *
         * @param credited the value
         * @return this builder
         */
        public Builder credited(Long credited) {
            this.credited = credited;
            return this;
        }

        /**
         * ISO 4217, its invoice's.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Values of the tenant's credit note properties, by key.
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
         * The customer credited.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The customer as the note prints it.
         *
         * @param customerDetails the value
         * @return this builder
         */
        public Builder customerDetails(DocumentCustomer customerDetails) {
            this.customerDetails = customerDetails;
            return this;
        }

        /**
         * Of the total, the invoice's debt it cancelled (positive).
         *
         * @param debtCancelled the value
         * @return this builder
         */
        public Builder debtCancelled(Long debtCancelled) {
            this.debtCancelled = debtCancelled;
            return this;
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
         * The credit note's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The invoice it credits: <code>GET /api/v2/invoices/{id}</code>.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * Its lines, as issued; read on a single note, absent from lists.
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
         * A note printed on it.
         *
         * @param memo the value
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = memo;
            return this;
        }

        /**
         * Its number as printed.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(String number) {
            this.number = number;
            return this;
        }

        /**
         * Who issued it, and why.
         *
         * @param origin the value
         * @return this builder
         */
        public Builder origin(CreditNoteOrigin origin) {
            this.origin = origin;
            return this;
        }

        /**
         * Who issued it, and why.
         *
         * @param origin the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder origin(String origin) {
            return origin(CreditNoteOrigin.of(origin));
        }

        /**
         * Why it was issued.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * Where the money of a refund note stands; read on a single note, absent from lists and on
         * other notes.
         *
         * @param refundStatus the value
         * @return this builder
         */
        public Builder refundStatus(RefundStatus refundStatus) {
            this.refundStatus = refundStatus;
            return this;
        }

        /**
         * Where the money of a refund note stands; read on a single note, absent from lists and on
         * other notes.
         *
         * @param refundStatus the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder refundStatus(String refundStatus) {
            return refundStatus(RefundStatus.of(refundStatus));
        }

        /**
         * Of the total, what is to be refunded in money (positive): <code>refund_status</code> says
         * whether the money moved.
         *
         * @param refunded the value
         * @return this builder
         */
        public Builder refunded(Long refunded) {
            this.refunded = refunded;
            return this;
        }

        /**
         * Where it is.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(CreditNoteStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it is.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(CreditNoteStatus.of(status));
        }

        /**
         * The subscription its invoice bills; absent for a one-off invoice's.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Before tax.
         *
         * @param subtotal the value
         * @return this builder
         */
        public Builder subtotal(Long subtotal) {
            this.subtotal = subtotal;
            return this;
        }

        /**
         * The tax given back.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(Long tax) {
            this.tax = tax;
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
         * <code>subtotal + tax</code>.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * How the credited amount goes back to the customer.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CreditNoteType type) {
            this.type = type;
            return this;
        }

        /**
         * How the credited amount goes back to the customer.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CreditNoteType.of(type));
        }

        /**
         * When it last changed.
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
         * The {@code CreditNote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditNote build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(credited, "credited");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(customerDetails, "customer_details");
            Utils.checkRequired(debtCancelled, "debt_cancelled");
            Utils.checkRequired(files, "files");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoice, "invoice");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(origin, "origin");
            Utils.checkRequired(refunded, "refunded");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(subtotal, "subtotal");
            Utils.checkRequired(tax, "tax");
            Utils.checkRequired(taxes, "taxes");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(type, "type");
            return new CreditNote(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditNote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditNote fromJson(String json) {
        return Utils.parse(json, CreditNote.class);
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
