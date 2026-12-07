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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A payment of the invoice, or a refund from one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvoicePayment {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("amount_disputed")
    private Long amountDisputed;

    @JsonProperty("amount_refunded")
    private Long amountRefunded;

    @JsonProperty("amount_reversed")
    private Long amountReversed;

    @JsonProperty("credit_note")
    private CreditNoteRef creditNote;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("error")
    private String error;

    @JsonProperty("id")
    private String id;

    @JsonProperty("processed_at")
    private OffsetDateTime processedAt;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("refunds_payment")
    private String refundsPayment;

    @JsonProperty("reversal_kind")
    private ReversalKind reversalKind;

    @JsonProperty("reversal_reason")
    private String reversalReason;

    @JsonProperty("status")
    private PaymentState status;

    @JsonProperty("type")
    private PaymentType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvoicePayment() {}

    private InvoicePayment(Builder builder) {
        this.amount = builder.amount;
        this.amountDisputed = builder.amountDisputed;
        this.amountRefunded = builder.amountRefunded;
        this.amountReversed = builder.amountReversed;
        this.creditNote = builder.creditNote;
        this.currency = builder.currency;
        this.error = builder.error;
        this.id = builder.id;
        this.processedAt = builder.processedAt;
        this.reference = builder.reference;
        this.refundsPayment = builder.refundsPayment;
        this.reversalKind = builder.reversalKind;
        this.reversalReason = builder.reversalReason;
        this.status = builder.status;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvoicePayment}.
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
        builder.amount = amount;
        builder.amountDisputed = amountDisputed;
        builder.amountRefunded = amountRefunded;
        builder.amountReversed = amountReversed;
        builder.creditNote = creditNote;
        builder.currency = currency;
        builder.error = error;
        builder.id = id;
        builder.processedAt = processedAt;
        builder.reference = reference;
        builder.refundsPayment = refundsPayment;
        builder.reversalKind = reversalKind;
        builder.reversalReason = reversalReason;
        builder.status = status;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In minor units.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * Of <code>amount_reversed</code>, what disputes took, in minor units: the invoice stays paid.
     *
     * @return the value, never null
     */
    public Long amountDisputed() {
        return Utils.required(amountDisputed, "amount_disputed");
    }

    /**
     * Given back voluntarily, in minor units: the invoice stays paid, the refund's credit note
     * reduces it.
     *
     * @return the value, never null
     */
    public Long amountRefunded() {
        return Utils.required(amountRefunded, "amount_refunded");
    }

    /**
     * Clawed back (chargeback, recall, lost dispute), in minor units.
     *
     * @return the value, never null
     */
    public Long amountReversed() {
        return Utils.required(amountReversed, "amount_reversed");
    }

    /**
     * The credit note a refund was drawn against.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditNoteRef> creditNote() {
        return Optional.ofNullable(creditNote);
    }

    /**
     * ISO 4217, the invoice's.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * Why it failed.
     *
     * @return the value, empty when unset
     */
    public Optional<String> error() {
        return Optional.ofNullable(error);
    }

    /**
     * The payment's id: <code>POST /invoices/{id}/payments/{payment_id}/reverse</code> names it.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * When the provider processed it, or when a payment recorded by hand was received; absent while
     * it is not processed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> processedAt() {
        return Optional.ofNullable(processedAt);
    }

    /**
     * The provider's id of it, or the reference a payment recorded by hand was given.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * A refund's payment: the payment it gives money back from.
     *
     * @return the value, empty when unset
     */
    public Optional<String> refundsPayment() {
        return Optional.ofNullable(refundsPayment);
    }

    /**
     * Why it was clawed back; absent on a payment never reversed.
     *
     * @return the value, empty when unset
     */
    public Optional<ReversalKind> reversalKind() {
        return Optional.ofNullable(reversalKind);
    }

    /**
     * The reason given when it was reversed.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reversalReason() {
        return Optional.ofNullable(reversalReason);
    }

    /**
     * Where it is.
     *
     * @return the value, never null
     */
    public PaymentState status() {
        return Utils.required(status, "status");
    }

    /**
     * A payment, or a refund from one.
     *
     * @return the value, never null
     */
    public PaymentType type() {
        return Utils.required(type, "type");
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
        InvoicePayment that = (InvoicePayment) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(amountDisputed, that.amountDisputed)
                && Objects.equals(amountRefunded, that.amountRefunded)
                && Objects.equals(amountReversed, that.amountReversed)
                && Objects.equals(creditNote, that.creditNote)
                && Objects.equals(currency, that.currency)
                && Objects.equals(error, that.error)
                && Objects.equals(id, that.id)
                && Objects.equals(processedAt, that.processedAt)
                && Objects.equals(reference, that.reference)
                && Objects.equals(refundsPayment, that.refundsPayment)
                && Objects.equals(reversalKind, that.reversalKind)
                && Objects.equals(reversalReason, that.reversalReason)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                amountDisputed,
                amountRefunded,
                amountReversed,
                creditNote,
                currency,
                error,
                id,
                processedAt,
                reference,
                refundsPayment,
                reversalKind,
                reversalReason,
                status,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InvoicePayment{"
                + "amount="
                + amount
                + ", amountDisputed="
                + amountDisputed
                + ", amountRefunded="
                + amountRefunded
                + ", amountReversed="
                + amountReversed
                + ", creditNote="
                + creditNote
                + ", currency="
                + currency
                + ", error="
                + error
                + ", id="
                + id
                + ", processedAt="
                + processedAt
                + ", reference="
                + reference
                + ", refundsPayment="
                + refundsPayment
                + ", reversalKind="
                + reversalKind
                + ", reversalReason="
                + reversalReason
                + ", status="
                + status
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvoicePayment}. */
    public static final class Builder {
        private Long amount;
        private Long amountDisputed;
        private Long amountRefunded;
        private Long amountReversed;
        private CreditNoteRef creditNote;
        private String currency;
        private String error;
        private String id;
        private OffsetDateTime processedAt;
        private String reference;
        private String refundsPayment;
        private ReversalKind reversalKind;
        private String reversalReason;
        private PaymentState status;
        private PaymentType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In minor units.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Of <code>amount_reversed</code>, what disputes took, in minor units: the invoice stays
         * paid.
         *
         * @param amountDisputed the value
         * @return this builder
         */
        public Builder amountDisputed(Long amountDisputed) {
            this.amountDisputed = amountDisputed;
            return this;
        }

        /**
         * Given back voluntarily, in minor units: the invoice stays paid, the refund's credit note
         * reduces it.
         *
         * @param amountRefunded the value
         * @return this builder
         */
        public Builder amountRefunded(Long amountRefunded) {
            this.amountRefunded = amountRefunded;
            return this;
        }

        /**
         * Clawed back (chargeback, recall, lost dispute), in minor units.
         *
         * @param amountReversed the value
         * @return this builder
         */
        public Builder amountReversed(Long amountReversed) {
            this.amountReversed = amountReversed;
            return this;
        }

        /**
         * The credit note a refund was drawn against.
         *
         * @param creditNote the value
         * @return this builder
         */
        public Builder creditNote(CreditNoteRef creditNote) {
            this.creditNote = creditNote;
            return this;
        }

        /**
         * ISO 4217, the invoice's.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Why it failed.
         *
         * @param error the value
         * @return this builder
         */
        public Builder error(String error) {
            this.error = error;
            return this;
        }

        /**
         * The payment's id: <code>POST /invoices/{id}/payments/{payment_id}/reverse</code> names
         * it.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * When the provider processed it, or when a payment recorded by hand was received; absent
         * while it is not processed.
         *
         * @param processedAt the value
         * @return this builder
         */
        public Builder processedAt(OffsetDateTime processedAt) {
            this.processedAt = processedAt;
            return this;
        }

        /**
         * The provider's id of it, or the reference a payment recorded by hand was given.
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * A refund's payment: the payment it gives money back from.
         *
         * @param refundsPayment the value
         * @return this builder
         */
        public Builder refundsPayment(String refundsPayment) {
            this.refundsPayment = refundsPayment;
            return this;
        }

        /**
         * Why it was clawed back; absent on a payment never reversed.
         *
         * @param reversalKind the value
         * @return this builder
         */
        public Builder reversalKind(ReversalKind reversalKind) {
            this.reversalKind = reversalKind;
            return this;
        }

        /**
         * Why it was clawed back; absent on a payment never reversed.
         *
         * @param reversalKind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder reversalKind(String reversalKind) {
            return reversalKind(ReversalKind.of(reversalKind));
        }

        /**
         * The reason given when it was reversed.
         *
         * @param reversalReason the value
         * @return this builder
         */
        public Builder reversalReason(String reversalReason) {
            this.reversalReason = reversalReason;
            return this;
        }

        /**
         * Where it is.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(PaymentState status) {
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
            return status(PaymentState.of(status));
        }

        /**
         * A payment, or a refund from one.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(PaymentType type) {
            this.type = type;
            return this;
        }

        /**
         * A payment, or a refund from one.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(PaymentType.of(type));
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
         * The {@code InvoicePayment}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvoicePayment build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(amountDisputed, "amount_disputed");
            Utils.checkRequired(amountRefunded, "amount_refunded");
            Utils.checkRequired(amountReversed, "amount_reversed");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new InvoicePayment(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvoicePayment}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static InvoicePayment fromJson(String json) {
        return Utils.parse(json, InvoicePayment.class);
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
