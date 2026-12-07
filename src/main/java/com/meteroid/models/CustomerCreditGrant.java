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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A lot of credit given to or bought by the customer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerCreditGrant {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("applies_to")
    private AppliesTo appliesTo;

    @JsonProperty("bonus_grant")
    private String bonusGrant;

    @JsonProperty("cost")
    private Money cost;

    @JsonProperty("cost_basis")
    private BigDecimal costBasis;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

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

    @JsonProperty("ended_at")
    private OffsetDateTime endedAt;

    @JsonProperty("expired_amount")
    private Long expiredAmount;

    @JsonProperty("expires_at")
    private OffsetDateTime expiresAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoice")
    private InvoiceRef invoice;

    @JsonProperty("kind")
    private GrantKind kind;

    @JsonProperty("kind_label")
    private String kindLabel;

    @JsonProperty("priority")
    private Integer priority;

    @JsonProperty("products")
    private List<ProductRef> products;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("remaining")
    private Long remaining;

    @JsonProperty("source")
    private GrantSource source;

    @JsonProperty("status")
    private GrantStatus status;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("type")
    private GrantType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerCreditGrant() {}

    private CustomerCreditGrant(Builder builder) {
        this.amount = builder.amount;
        this.appliesTo = builder.appliesTo;
        this.bonusGrant = builder.bonusGrant;
        this.cost = builder.cost;
        this.costBasis = builder.costBasis;
        this.createdAt = builder.createdAt;
        this.creditNote = builder.creditNote;
        this.creditUnit = builder.creditUnit;
        this.creditUnitPrecision = builder.creditUnitPrecision;
        this.currency = builder.currency;
        this.effectiveAt = builder.effectiveAt;
        this.endedAt = builder.endedAt;
        this.expiredAmount = builder.expiredAmount;
        this.expiresAt = builder.expiresAt;
        this.id = builder.id;
        this.invoice = builder.invoice;
        this.kind = builder.kind;
        this.kindLabel = builder.kindLabel;
        this.priority = builder.priority;
        this.products = Utils.copyList(builder.products);
        this.reason = builder.reason;
        this.reference = builder.reference;
        this.remaining = builder.remaining;
        this.source = builder.source;
        this.status = builder.status;
        this.subscription = builder.subscription;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerCreditGrant}.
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
        builder.bonusGrant = bonusGrant;
        builder.cost = cost;
        builder.costBasis = costBasis;
        builder.createdAt = createdAt;
        builder.creditNote = creditNote;
        builder.creditUnit = creditUnit;
        builder.creditUnitPrecision = creditUnitPrecision;
        builder.currency = currency;
        builder.effectiveAt = effectiveAt;
        builder.endedAt = endedAt;
        builder.expiredAmount = expiredAmount;
        builder.expiresAt = expiresAt;
        builder.id = id;
        builder.invoice = invoice;
        builder.kind = kind;
        builder.kindLabel = kindLabel;
        builder.priority = priority;
        builder.products = Utils.mutableList(products);
        builder.reason = reason;
        builder.reference = reference;
        builder.remaining = remaining;
        builder.source = source;
        builder.status = status;
        builder.subscription = subscription;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Credit granted, in minor units of <code>currency</code> or <code>credit_unit</code>.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * What the credit pays, combined with <code>products</code>.
     *
     * @return the value, never null
     */
    public AppliesTo appliesTo() {
        return Utils.required(appliesTo, "applies_to");
    }

    /**
     * On the response that created paid credit costing less than its amount: the promotional grant
     * made beside it for the difference.
     *
     * @return the value, empty when unset
     */
    public Optional<String> bonusGrant() {
        return Optional.ofNullable(bonusGrant);
    }

    /**
     * What the whole grant was paid, net of tax.
     *
     * @return the value, empty when unset
     */
    public Optional<Money> cost() {
        return Optional.ofNullable(cost);
    }

    /**
     * <code>cost</code> per one credit, in major units of its currency (<code>"0.008"</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> costBasis() {
        return Optional.ofNullable(costBasis);
    }

    /**
     * When the grant was recorded.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The credit note that gave the credit back.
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
     * The currency of its amounts (ISO 4217); absent for a credit unit grant.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * When the credit became, or becomes, spendable.
     *
     * @return the value, never null
     */
    public OffsetDateTime effectiveAt() {
        return Utils.required(effectiveAt, "effective_at");
    }

    /**
     * When the subscription it belongs to ended: unspent credit lapses then, even before <code>
     * expires_at</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> endedAt() {
        return Optional.ofNullable(endedAt);
    }

    /**
     * Lost to expiry; present only on an expired grant.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> expiredAmount() {
        return Optional.ofNullable(expiredAmount);
    }

    /**
     * When unspent credit lapses; absent when it never does.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> expiresAt() {
        return Optional.ofNullable(expiresAt);
    }

    /**
     * The grant's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The invoice that sold the credit, or whose void or negative total gave it back.
     *
     * @return the value, empty when unset
     */
    public Optional<InvoiceRef> invoice() {
        return Optional.ofNullable(invoice);
    }

    /**
     * The group the grant is shown in.
     *
     * @return the value, never null
     */
    public GrantKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The group's name as shown: "Included with Pro", "Purchased credit"…
     *
     * @return the value, never null
     */
    public String kindLabel() {
        return Utils.required(kindLabel, "kind_label");
    }

    /**
     * Lower is drawn first among grants paying the same charges.
     *
     * @return the value, never null
     */
    public Integer priority() {
        return Utils.required(priority, "priority");
    }

    /**
     * The products whose charges it pays; empty for every product.
     *
     * @return the value, never null
     */
    public List<ProductRef> products() {
        return Utils.required(products, "products");
    }

    /**
     * Shown on the credit ledger.
     *
     * @return the value, never null
     */
    public String reason() {
        return Utils.required(reason, "reason");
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
     * Not spent yet, in the same minor units.
     *
     * @return the value, never null
     */
    public Long remaining() {
        return Utils.required(remaining, "remaining");
    }

    /**
     * Where the credit came from.
     *
     * @return the value, never null
     */
    public GrantSource source() {
        return Utils.required(source, "source");
    }

    /**
     * Where the grant is.
     *
     * @return the value, never null
     */
    public GrantStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The subscription it belongs to: it pays that subscription's charges only.
     *
     * @return the value, empty when unset
     */
    public Optional<SubscriptionRef> subscription() {
        return Optional.ofNullable(subscription);
    }

    /**
     * Whether it applies after tax (<code>paid</code>) or before (<code>promotional</code>).
     *
     * @return the value, never null
     */
    public GrantType type() {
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
        CustomerCreditGrant that = (CustomerCreditGrant) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(appliesTo, that.appliesTo)
                && Objects.equals(bonusGrant, that.bonusGrant)
                && Objects.equals(cost, that.cost)
                && Objects.equals(costBasis, that.costBasis)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(creditNote, that.creditNote)
                && Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(creditUnitPrecision, that.creditUnitPrecision)
                && Objects.equals(currency, that.currency)
                && Objects.equals(effectiveAt, that.effectiveAt)
                && Objects.equals(endedAt, that.endedAt)
                && Objects.equals(expiredAmount, that.expiredAmount)
                && Objects.equals(expiresAt, that.expiresAt)
                && Objects.equals(id, that.id)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(kind, that.kind)
                && Objects.equals(kindLabel, that.kindLabel)
                && Objects.equals(priority, that.priority)
                && Objects.equals(products, that.products)
                && Objects.equals(reason, that.reason)
                && Objects.equals(reference, that.reference)
                && Objects.equals(remaining, that.remaining)
                && Objects.equals(source, that.source)
                && Objects.equals(status, that.status)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                appliesTo,
                bonusGrant,
                cost,
                costBasis,
                createdAt,
                creditNote,
                creditUnit,
                creditUnitPrecision,
                currency,
                effectiveAt,
                endedAt,
                expiredAmount,
                expiresAt,
                id,
                invoice,
                kind,
                kindLabel,
                priority,
                products,
                reason,
                reference,
                remaining,
                source,
                status,
                subscription,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerCreditGrant{"
                + "amount="
                + amount
                + ", appliesTo="
                + appliesTo
                + ", bonusGrant="
                + bonusGrant
                + ", cost="
                + cost
                + ", costBasis="
                + costBasis
                + ", createdAt="
                + createdAt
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
                + ", endedAt="
                + endedAt
                + ", expiredAmount="
                + expiredAmount
                + ", expiresAt="
                + expiresAt
                + ", id="
                + id
                + ", invoice="
                + invoice
                + ", kind="
                + kind
                + ", kindLabel="
                + kindLabel
                + ", priority="
                + priority
                + ", products="
                + products
                + ", reason="
                + reason
                + ", reference="
                + reference
                + ", remaining="
                + remaining
                + ", source="
                + source
                + ", status="
                + status
                + ", subscription="
                + subscription
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerCreditGrant}. */
    public static final class Builder {
        private Long amount;
        private AppliesTo appliesTo;
        private String bonusGrant;
        private Money cost;
        private BigDecimal costBasis;
        private OffsetDateTime createdAt;
        private CreditNoteRef creditNote;
        private CreditUnitRef creditUnit;
        private Integer creditUnitPrecision;
        private String currency;
        private OffsetDateTime effectiveAt;
        private OffsetDateTime endedAt;
        private Long expiredAmount;
        private OffsetDateTime expiresAt;
        private String id;
        private InvoiceRef invoice;
        private GrantKind kind;
        private String kindLabel;
        private Integer priority;
        private List<ProductRef> products;
        private String reason;
        private String reference;
        private Long remaining;
        private GrantSource source;
        private GrantStatus status;
        private SubscriptionRef subscription;
        private GrantType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Credit granted, in minor units of <code>currency</code> or <code>credit_unit</code>.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * What the credit pays, combined with <code>products</code>.
         *
         * @param appliesTo the value
         * @return this builder
         */
        public Builder appliesTo(AppliesTo appliesTo) {
            this.appliesTo = appliesTo;
            return this;
        }

        /**
         * What the credit pays, combined with <code>products</code>.
         *
         * @param appliesTo the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder appliesTo(String appliesTo) {
            return appliesTo(AppliesTo.of(appliesTo));
        }

        /**
         * On the response that created paid credit costing less than its amount: the promotional
         * grant made beside it for the difference.
         *
         * @param bonusGrant the value
         * @return this builder
         */
        public Builder bonusGrant(String bonusGrant) {
            this.bonusGrant = bonusGrant;
            return this;
        }

        /**
         * What the whole grant was paid, net of tax.
         *
         * @param cost the value
         * @return this builder
         */
        public Builder cost(Money cost) {
            this.cost = cost;
            return this;
        }

        /**
         * <code>cost</code> per one credit, in major units of its currency (<code>"0.008"</code>).
         *
         * @param costBasis the value
         * @return this builder
         */
        public Builder costBasis(BigDecimal costBasis) {
            this.costBasis = costBasis;
            return this;
        }

        /**
         * When the grant was recorded.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The credit note that gave the credit back.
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
         * The currency of its amounts (ISO 4217); absent for a credit unit grant.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * When the credit became, or becomes, spendable.
         *
         * @param effectiveAt the value
         * @return this builder
         */
        public Builder effectiveAt(OffsetDateTime effectiveAt) {
            this.effectiveAt = effectiveAt;
            return this;
        }

        /**
         * When the subscription it belongs to ended: unspent credit lapses then, even before <code>
         * expires_at</code>.
         *
         * @param endedAt the value
         * @return this builder
         */
        public Builder endedAt(OffsetDateTime endedAt) {
            this.endedAt = endedAt;
            return this;
        }

        /**
         * Lost to expiry; present only on an expired grant.
         *
         * @param expiredAmount the value
         * @return this builder
         */
        public Builder expiredAmount(Long expiredAmount) {
            this.expiredAmount = expiredAmount;
            return this;
        }

        /**
         * When unspent credit lapses; absent when it never does.
         *
         * @param expiresAt the value
         * @return this builder
         */
        public Builder expiresAt(OffsetDateTime expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }

        /**
         * The grant's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The invoice that sold the credit, or whose void or negative total gave it back.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(InvoiceRef invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * The group the grant is shown in.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(GrantKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The group the grant is shown in.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(GrantKind.of(kind));
        }

        /**
         * The group's name as shown: "Included with Pro", "Purchased credit"…
         *
         * @param kindLabel the value
         * @return this builder
         */
        public Builder kindLabel(String kindLabel) {
            this.kindLabel = kindLabel;
            return this;
        }

        /**
         * Lower is drawn first among grants paying the same charges.
         *
         * @param priority the value
         * @return this builder
         */
        public Builder priority(Integer priority) {
            this.priority = priority;
            return this;
        }

        /**
         * The products whose charges it pays; empty for every product.
         *
         * @param products the value
         * @return this builder
         */
        public Builder products(List<ProductRef> products) {
            this.products = Utils.mutableList(products);
            return this;
        }

        /**
         * Adds an item to {@code products}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addProductsItem(ProductRef item) {
            if (this.products == null) {
                this.products = new ArrayList<>();
            }
            this.products.add(item);
            return this;
        }

        /**
         * Shown on the credit ledger.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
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
         * Not spent yet, in the same minor units.
         *
         * @param remaining the value
         * @return this builder
         */
        public Builder remaining(Long remaining) {
            this.remaining = remaining;
            return this;
        }

        /**
         * Where the credit came from.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(GrantSource source) {
            this.source = source;
            return this;
        }

        /**
         * Where the credit came from.
         *
         * @param source the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder source(String source) {
            return source(GrantSource.of(source));
        }

        /**
         * Where the grant is.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(GrantStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where the grant is.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(GrantStatus.of(status));
        }

        /**
         * The subscription it belongs to: it pays that subscription's charges only.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * Whether it applies after tax (<code>paid</code>) or before (<code>promotional</code>).
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(GrantType type) {
            this.type = type;
            return this;
        }

        /**
         * Whether it applies after tax (<code>paid</code>) or before (<code>promotional</code>).
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(GrantType.of(type));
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
         * The {@code CustomerCreditGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerCreditGrant build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(appliesTo, "applies_to");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(effectiveAt, "effective_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(kindLabel, "kind_label");
            Utils.checkRequired(priority, "priority");
            Utils.checkRequired(products, "products");
            Utils.checkRequired(reason, "reason");
            Utils.checkRequired(remaining, "remaining");
            Utils.checkRequired(source, "source");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new CustomerCreditGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerCreditGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerCreditGrant fromJson(String json) {
        return Utils.parse(json, CustomerCreditGrant.class);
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
