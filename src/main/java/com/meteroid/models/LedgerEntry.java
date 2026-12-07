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
 * One movement of the customer's credit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LedgerEntry {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("applies_to")
    private AppliesTo appliesTo;

    @JsonProperty("balance_after")
    private Long balanceAfter;

    @JsonProperty("cost")
    private Money cost;

    @JsonProperty("credit_note")
    private CreditNoteRef creditNote;

    @JsonProperty("credit_unit")
    private CreditUnitRef creditUnit;

    @JsonProperty("credit_unit_precision")
    private Integer creditUnitPrecision;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("effective_at")
    private OffsetDateTime effectiveAt;

    @JsonProperty("grant")
    private String grant;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("recorded_at")
    private OffsetDateTime recordedAt;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("sequence")
    private Long sequence;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("type")
    private LedgerEntryType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LedgerEntry() {}

    private LedgerEntry(Builder builder) {
        this.amount = builder.amount;
        this.appliesTo = builder.appliesTo;
        this.balanceAfter = builder.balanceAfter;
        this.cost = builder.cost;
        this.creditNote = builder.creditNote;
        this.creditUnit = builder.creditUnit;
        this.creditUnitPrecision = builder.creditUnitPrecision;
        this.currency = builder.currency;
        this.effectiveAt = builder.effectiveAt;
        this.grant = builder.grant;
        this.id = builder.id;
        this.invoice = builder.invoice;
        this.reason = builder.reason;
        this.recordedAt = builder.recordedAt;
        this.reference = builder.reference;
        this.sequence = builder.sequence;
        this.subscription = builder.subscription;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LedgerEntry}.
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
        builder.appliesTo = appliesTo;
        builder.balanceAfter = balanceAfter;
        builder.cost = cost;
        builder.creditNote = creditNote;
        builder.creditUnit = creditUnit;
        builder.creditUnitPrecision = creditUnitPrecision;
        builder.currency = currency;
        builder.effectiveAt = effectiveAt;
        builder.grant = grant;
        builder.id = id;
        builder.invoice = invoice;
        builder.reason = reason;
        builder.recordedAt = recordedAt;
        builder.reference = reference;
        builder.sequence = sequence;
        builder.subscription = subscription;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Signed change of the credit on account.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * What the grant's credit pays.
     *
     * @return the value, never null
     */
    public AppliesTo appliesTo() {
        return Utils.required(appliesTo, "applies_to");
    }

    /**
     * The credit on account after it.
     *
     * @return the value, never null
     */
    public Long balanceAfter() {
        return Utils.required(balanceAfter, "balance_after");
    }

    /**
     * The share of its grant's cost it moved, signed like <code>amount</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Money> cost() {
        return Optional.ofNullable(cost);
    }

    /**
     * The credit note that gave the credit back or removed it.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditNoteRef> creditNote() {
        return Optional.ofNullable(creditNote);
    }

    /**
     * The credit unit its amounts are in; absent for a currency.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditUnitRef> creditUnit() {
        return Optional.ofNullable(creditUnit);
    }

    /**
     * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> creditUnitPrecision() {
        return Optional.ofNullable(creditUnitPrecision);
    }

    /**
     * The currency of its amounts (ISO 4217); absent for a credit unit ledger.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * When the movement took effect: the ledger's order.
     *
     * @return the value, never null
     */
    public OffsetDateTime effectiveAt() {
        return Utils.required(effectiveAt, "effective_at");
    }

    /**
     * The grant the credit moved in or out of.
     *
     * @return the value, never null
     */
    public String grant() {
        return Utils.required(grant, "grant");
    }

    /**
     * The movement's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The invoice the credit was applied to or given back by.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * Why the credit moved, as the ledger shows it.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
    }

    /**
     * When it was recorded.
     *
     * @return the value, never null
     */
    public OffsetDateTime recordedAt() {
        return Utils.required(recordedAt, "recorded_at");
    }

    /**
     * Your own reference, e.g. a contract or support ticket.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * Position in the wallet's ledger, from 1, in the order movements took effect.
     *
     * @return the value, never null
     */
    public Long sequence() {
        return Utils.required(sequence, "sequence");
    }

    /**
     * The subscription the grant belongs to, when it belongs to one.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * What moved the credit.
     *
     * @return the value, never null
     */
    public LedgerEntryType type() {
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
        LedgerEntry that = (LedgerEntry) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(balanceAfter, that.balanceAfter)
                && Objects.equals(cost, that.cost)
                && Objects.equals(creditNote, that.creditNote)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(creditUnitPrecision, that.creditUnitPrecision)
                && Objects.equals(currency, that.currency)
                && Objects.equals(effectiveAt, that.effectiveAt)
                && Objects.equals(grant, that.grant)
                && Objects.equals(id, that.id)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(reason, that.reason)
                && Objects.equals(recordedAt, that.recordedAt)
                && Objects.equals(reference, that.reference)
                && Objects.equals(sequence, that.sequence)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                appliesTo,
                balanceAfter,
                cost,
                creditNote,
                creditUnit,
                creditUnitPrecision,
                currency,
                effectiveAt,
                grant,
                id,
                invoice,
                reason,
                recordedAt,
                reference,
                sequence,
                subscription,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "LedgerEntry{"
                + "amount="
                + amount
                + ", appliesTo="
                + appliesTo
                + ", balanceAfter="
                + balanceAfter
                + ", cost="
                + cost
                + ", creditNote="
                + creditNote
                + ", creditUnit="
                + creditUnit
                + ", creditUnitPrecision="
                + creditUnitPrecision
                + ", currency="
                + currency
                + ", effectiveAt="
                + effectiveAt
                + ", grant="
                + grant
                + ", id="
                + id
                + ", invoice="
                + invoice
                + ", reason="
                + reason
                + ", recordedAt="
                + recordedAt
                + ", reference="
                + reference
                + ", sequence="
                + sequence
                + ", subscription="
                + subscription
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LedgerEntry}. */
    public static final class Builder {
        private Long amount;
        private AppliesTo appliesTo;
        private Long balanceAfter;
        private Money cost;
        private CreditNoteRef creditNote;
        private CreditUnitRef creditUnit;
        private Integer creditUnitPrecision;
        private String currency;
        private OffsetDateTime effectiveAt;
        private String grant;
        private String id;
        private InvoiceRef invoice;
        private String reason;
        private OffsetDateTime recordedAt;
        private String reference;
        private Long sequence;
        private SubscriptionRef subscription;
        private LedgerEntryType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Signed change of the credit on account.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * What the grant's credit pays.
         *
         * @param appliesTo the value
         * @return this builder
         */
        public Builder appliesTo(AppliesTo appliesTo) {
            this.appliesTo = appliesTo;
            return this;
        }

        /**
         * What the grant's credit pays.
         *
         * @param appliesTo the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder appliesTo(String appliesTo) {
            return appliesTo(AppliesTo.of(appliesTo));
        }

        /**
         * The credit on account after it.
         *
         * @param balanceAfter the value
         * @return this builder
         */
        public Builder balanceAfter(Long balanceAfter) {
            this.balanceAfter = balanceAfter;
            return this;
        }

        /**
         * The share of its grant's cost it moved, signed like <code>amount</code>.
         *
         * @param cost the value
         * @return this builder
         */
        public Builder cost(Money cost) {
            this.cost = cost;
            return this;
        }

        /**
         * The credit note that gave the credit back or removed it.
         *
         * @param creditNote the value
         * @return this builder
         */
        public Builder creditNote(CreditNoteRef creditNote) {
            this.creditNote = creditNote;
            return this;
        }

        /**
         * The credit unit its amounts are in; absent for a currency.
         *
         * @param creditUnit the value
         * @return this builder
         */
        public Builder creditUnit(CreditUnitRef creditUnit) {
            this.creditUnit = creditUnit;
            return this;
        }

        /**
         * Decimal places of <code>credit_unit</code>: amounts are integers of 10^-precision credit.
         *
         * @param creditUnitPrecision the value
         * @return this builder
         */
        public Builder creditUnitPrecision(Integer creditUnitPrecision) {
            this.creditUnitPrecision = creditUnitPrecision;
            return this;
        }

        /**
         * The currency of its amounts (ISO 4217); absent for a credit unit ledger.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * When the movement took effect: the ledger's order.
         *
         * @param effectiveAt the value
         * @return this builder
         */
        public Builder effectiveAt(OffsetDateTime effectiveAt) {
            this.effectiveAt = effectiveAt;
            return this;
        }

        /**
         * The grant the credit moved in or out of.
         *
         * @param grant the value
         * @return this builder
         */
        public Builder grant(String grant) {
            this.grant = grant;
            return this;
        }

        /**
         * The movement's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The invoice the credit was applied to or given back by.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * Why the credit moved, as the ledger shows it.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * When it was recorded.
         *
         * @param recordedAt the value
         * @return this builder
         */
        public Builder recordedAt(OffsetDateTime recordedAt) {
            this.recordedAt = recordedAt;
            return this;
        }

        /**
         * Your own reference, e.g. a contract or support ticket.
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * Position in the wallet's ledger, from 1, in the order movements took effect.
         *
         * @param sequence the value
         * @return this builder
         */
        public Builder sequence(Long sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * The subscription the grant belongs to, when it belongs to one.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * What moved the credit.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(LedgerEntryType type) {
            this.type = type;
            return this;
        }

        /**
         * What moved the credit.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(LedgerEntryType.of(type));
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
         * The {@code LedgerEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LedgerEntry build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(appliesTo, "applies_to");
            Utils.checkRequired(balanceAfter, "balance_after");
            Utils.checkRequired(effectiveAt, "effective_at");
            Utils.checkRequired(grant, "grant");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(recordedAt, "recorded_at");
            Utils.checkRequired(sequence, "sequence");
            Utils.checkRequired(type, "type");
            return new LedgerEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code LedgerEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LedgerEntry fromJson(String json) {
        return Utils.parse(json, LedgerEntry.class);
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
