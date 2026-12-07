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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A one-off invoice, written by hand: billed beside any subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateInvoice {
    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("due_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> dueDate = JsonField.missing();

    @JsonProperty("invoice_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> invoiceDate = JsonField.missing();

    @JsonProperty("lines")
    private List<InvoiceLineInput> lines;

    @JsonProperty("memo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memo = JsonField.missing();

    @JsonProperty("purchase_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purchaseOrder = JsonField.missing();

    @JsonProperty("status")
    private NewInvoiceStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateInvoice() {}

    private CreateInvoice(Builder builder) {
        this.currency = builder.currency;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.customer = builder.customer;
        this.dueDate = builder.dueDate;
        this.invoiceDate = builder.invoiceDate;
        this.lines = Utils.copyList(builder.lines);
        this.memo = builder.memo;
        this.purchaseOrder = builder.purchaseOrder;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateInvoice}.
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
        builder.currency = currency;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.customer = customer;
        builder.dueDate = dueDate;
        builder.invoiceDate = invoiceDate;
        builder.lines = Utils.mutableList(lines);
        builder.memo = memo;
        builder.purchaseOrder = purchaseOrder;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ISO 4217; the customer's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Validated against the tenant's invoice custom property definitions.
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
     * Its net terms from the day it is issued when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> dueDate() {
        return dueDate.asOptional();
    }

    /**
     * Today when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> invoiceDate() {
        return invoiceDate.asOptional();
    }

    /**
     * One at least, each with its <code>name</code>, <code>quantity</code> and <code>unit_price
     * </code> (no <code>id</code>).
     *
     * @return the value, never null
     */
    public List<InvoiceLineInput> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * A note printed on the invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memo() {
        return memo.asOptional();
    }

    /**
     * The customer's purchase order number, printed on the invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purchaseOrder() {
        return purchaseOrder.asOptional();
    }

    /**
     * <code>draft</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<NewInvoiceStatus> status() {
        return Optional.ofNullable(status);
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
        CreateInvoice that = (CreateInvoice) o;
        return Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(customer, that.customer)
                && Objects.equals(dueDate, that.dueDate)
                && Objects.equals(invoiceDate, that.invoiceDate)
                && Objects.equals(lines, that.lines)
                && Objects.equals(memo, that.memo)
                && Objects.equals(purchaseOrder, that.purchaseOrder)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currency,
                customProperties,
                customer,
                dueDate,
                invoiceDate,
                lines,
                memo,
                purchaseOrder,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateInvoice{"
                + "currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", customer="
                + customer
                + ", dueDate="
                + dueDate
                + ", invoiceDate="
                + invoiceDate
                + ", lines="
                + lines
                + ", memo="
                + memo
                + ", purchaseOrder="
                + purchaseOrder
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateInvoice}. */
    public static final class Builder {
        private JsonField<String> currency = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private String customer;
        private JsonField<LocalDate> dueDate = JsonField.missing();
        private JsonField<LocalDate> invoiceDate = JsonField.missing();
        private List<InvoiceLineInput> lines;
        private JsonField<String> memo = JsonField.missing();
        private JsonField<String> purchaseOrder = JsonField.missing();
        private NewInvoiceStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ISO 4217; the customer's when left out.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Validated against the tenant's invoice custom property definitions.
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
         * Its net terms from the day it is issued when left out.
         *
         * @param dueDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = JsonField.ofNullable(dueDate);
            return this;
        }

        /**
         * Today when left out.
         *
         * @param invoiceDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invoiceDate(LocalDate invoiceDate) {
            this.invoiceDate = JsonField.ofNullable(invoiceDate);
            return this;
        }

        /**
         * One at least, each with its <code>name</code>, <code>quantity</code> and <code>unit_price
         * </code> (no <code>id</code>).
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<InvoiceLineInput> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(InvoiceLineInput item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * A note printed on the invoice.
         *
         * @param memo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = JsonField.ofNullable(memo);
            return this;
        }

        /**
         * The customer's purchase order number, printed on the invoice.
         *
         * @param purchaseOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purchaseOrder(String purchaseOrder) {
            this.purchaseOrder = JsonField.ofNullable(purchaseOrder);
            return this;
        }

        /**
         * <code>draft</code> by default.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(NewInvoiceStatus status) {
            this.status = status;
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
         * The {@code CreateInvoice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateInvoice build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(lines, "lines");
            return new CreateInvoice(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateInvoice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateInvoice fromJson(String json) {
        return Utils.parse(json, CreateInvoice.class);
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
