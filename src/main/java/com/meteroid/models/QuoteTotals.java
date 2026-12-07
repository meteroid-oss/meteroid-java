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
 * What the quote adds up to, amounts in minor units of <code>currency</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class QuoteTotals {
    @JsonProperty("contract")
    private ContractValue contract;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("first_invoice")
    private Long firstInvoice;

    @JsonProperty("first_invoice_date")
    private LocalDate firstInvoiceDate;

    @JsonProperty("recurring")
    private List<QuoteRecurringTotal> recurring;

    @JsonProperty("usage")
    private Boolean usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private QuoteTotals() {}

    private QuoteTotals(Builder builder) {
        this.contract = builder.contract;
        this.currency = builder.currency;
        this.firstInvoice = builder.firstInvoice;
        this.firstInvoiceDate = builder.firstInvoiceDate;
        this.recurring = Utils.copyList(builder.recurring);
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code QuoteTotals}.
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
        builder.contract = contract;
        builder.currency = currency;
        builder.firstInvoice = firstInvoice;
        builder.firstInvoiceDate = firstInvoiceDate;
        builder.recurring = Utils.mutableList(recurring);
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code contract} property.
     *
     * @return the value, empty when unset
     */
    public Optional<ContractValue> contract() {
        return Optional.ofNullable(contract);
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
     * The subscription's first invoice, before tax.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> firstInvoice() {
        return Optional.ofNullable(firstInvoice);
    }

    /**
     * The day it is issued.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> firstInvoiceDate() {
        return Optional.ofNullable(firstInvoiceDate);
    }

    /**
     * By cadence, shortest first; one-time charges last.
     *
     * @return the value, never null
     */
    public List<QuoteRecurringTotal> recurring() {
        return Utils.required(recurring, "recurring");
    }

    /**
     * Some line bills usage, which the totals leave out.
     *
     * @return the value, never null
     */
    public Boolean usage() {
        return Utils.required(usage, "usage");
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
        QuoteTotals that = (QuoteTotals) o;
        return Objects.equals(contract, that.contract)
                && Objects.equals(currency, that.currency)
                && Objects.equals(firstInvoice, that.firstInvoice)
                && Objects.equals(firstInvoiceDate, that.firstInvoiceDate)
                && Objects.equals(recurring, that.recurring)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                contract,
                currency,
                firstInvoice,
                firstInvoiceDate,
                recurring,
                usage,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "QuoteTotals{"
                + "contract="
                + contract
                + ", currency="
                + currency
                + ", firstInvoice="
                + firstInvoice
                + ", firstInvoiceDate="
                + firstInvoiceDate
                + ", recurring="
                + recurring
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link QuoteTotals}. */
    public static final class Builder {
        private ContractValue contract;
        private String currency;
        private Long firstInvoice;
        private LocalDate firstInvoiceDate;
        private List<QuoteRecurringTotal> recurring;
        private Boolean usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code contract} property.
         *
         * @param contract the value
         * @return this builder
         */
        public Builder contract(ContractValue contract) {
            this.contract = contract;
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
         * The subscription's first invoice, before tax.
         *
         * @param firstInvoice the value
         * @return this builder
         */
        public Builder firstInvoice(Long firstInvoice) {
            this.firstInvoice = firstInvoice;
            return this;
        }

        /**
         * The day it is issued.
         *
         * @param firstInvoiceDate the value
         * @return this builder
         */
        public Builder firstInvoiceDate(LocalDate firstInvoiceDate) {
            this.firstInvoiceDate = firstInvoiceDate;
            return this;
        }

        /**
         * By cadence, shortest first; one-time charges last.
         *
         * @param recurring the value
         * @return this builder
         */
        public Builder recurring(List<QuoteRecurringTotal> recurring) {
            this.recurring = Utils.mutableList(recurring);
            return this;
        }

        /**
         * Adds an item to {@code recurring}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecurringItem(QuoteRecurringTotal item) {
            if (this.recurring == null) {
                this.recurring = new ArrayList<>();
            }
            this.recurring.add(item);
            return this;
        }

        /**
         * Some line bills usage, which the totals leave out.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(Boolean usage) {
            this.usage = usage;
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
         * The {@code QuoteTotals}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public QuoteTotals build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(recurring, "recurring");
            Utils.checkRequired(usage, "usage");
            return new QuoteTotals(this);
        }
    }

    /**
     * Parse {@code json} as {@code QuoteTotals}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static QuoteTotals fromJson(String json) {
        return Utils.parse(json, QuoteTotals.class);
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
