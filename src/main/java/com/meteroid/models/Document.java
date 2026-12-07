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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A document a change issues, its amounts in minor units, its lines as an invoice's read.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Document {
    @JsonProperty("amount_due")
    private Long amountDue;

    @JsonProperty("coupons")
    private List<DocumentCoupon> coupons;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("discount")
    private Long discount;

    @JsonProperty("lines")
    private List<DocumentLine> lines;

    @JsonProperty("subtotal")
    private Long subtotal;

    @JsonProperty("tax")
    private Long tax;

    @JsonProperty("taxes")
    private List<DocumentTax> taxes;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("type")
    private DocumentType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Document() {}

    private Document(Builder builder) {
        this.amountDue = builder.amountDue;
        this.coupons = Utils.copyList(builder.coupons);
        this.currency = builder.currency;
        this.discount = builder.discount;
        this.lines = Utils.copyList(builder.lines);
        this.subtotal = builder.subtotal;
        this.tax = builder.tax;
        this.taxes = Utils.copyList(builder.taxes);
        this.total = builder.total;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Document}.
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
        builder.coupons = Utils.mutableList(coupons);
        builder.currency = currency;
        builder.discount = discount;
        builder.lines = Utils.mutableList(lines);
        builder.subtotal = subtotal;
        builder.tax = tax;
        builder.taxes = Utils.mutableList(taxes);
        builder.total = total;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What is left to pay once the customer's credit applies, in minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> amountDue() {
        return Optional.ofNullable(amountDue);
    }

    /**
     * The coupons it applies; absent when none.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentCoupon>> coupons() {
        return Optional.ofNullable(coupons);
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
     * What discounts and coupons take off, in minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> discount() {
        return Optional.ofNullable(discount);
    }

    /**
     * Its lines, as an invoice's read.
     *
     * @return the value, never null
     */
    public List<DocumentLine> lines() {
        return Utils.required(lines, "lines");
    }

    /**
     * The lines' total before discounts, credit and tax, in minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> subtotal() {
        return Optional.ofNullable(subtotal);
    }

    /**
     * The tax, in minor units.
     *
     * @return the value, empty when unset
     */
    public Optional<Long> tax() {
        return Optional.ofNullable(tax);
    }

    /**
     * Its tax by rate; absent when it has none.
     *
     * @return the value, empty when unset
     */
    public Optional<List<DocumentTax>> taxes() {
        return Optional.ofNullable(taxes);
    }

    /**
     * The total, tax included, in minor units.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * What the document is.
     *
     * @return the value, never null
     */
    public DocumentType type() {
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
        Document that = (Document) o;
        return Objects.equals(amountDue, that.amountDue)
                && Objects.equals(coupons, that.coupons)
                && Objects.equals(currency, that.currency)
                && Objects.equals(discount, that.discount)
                && Objects.equals(lines, that.lines)
                && Objects.equals(subtotal, that.subtotal)
                && Objects.equals(tax, that.tax)
                && Objects.equals(taxes, that.taxes)
                && Objects.equals(total, that.total)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountDue,
                coupons,
                currency,
                discount,
                lines,
                subtotal,
                tax,
                taxes,
                total,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Document{"
                + "amountDue="
                + amountDue
                + ", coupons="
                + coupons
                + ", currency="
                + currency
                + ", discount="
                + discount
                + ", lines="
                + lines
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
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Document}. */
    public static final class Builder {
        private Long amountDue;
        private List<DocumentCoupon> coupons;
        private String currency;
        private Long discount;
        private List<DocumentLine> lines;
        private Long subtotal;
        private Long tax;
        private List<DocumentTax> taxes;
        private Long total;
        private DocumentType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What is left to pay once the customer's credit applies, in minor units.
         *
         * @param amountDue the value
         * @return this builder
         */
        public Builder amountDue(Long amountDue) {
            this.amountDue = amountDue;
            return this;
        }

        /**
         * The coupons it applies; absent when none.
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
         * What discounts and coupons take off, in minor units.
         *
         * @param discount the value
         * @return this builder
         */
        public Builder discount(Long discount) {
            this.discount = discount;
            return this;
        }

        /**
         * Its lines, as an invoice's read.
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
         * The lines' total before discounts, credit and tax, in minor units.
         *
         * @param subtotal the value
         * @return this builder
         */
        public Builder subtotal(Long subtotal) {
            this.subtotal = subtotal;
            return this;
        }

        /**
         * The tax, in minor units.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(Long tax) {
            this.tax = tax;
            return this;
        }

        /**
         * Its tax by rate; absent when it has none.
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
         * The total, tax included, in minor units.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * What the document is.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(DocumentType type) {
            this.type = type;
            return this;
        }

        /**
         * What the document is.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(DocumentType.of(type));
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
         * The {@code Document}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Document build() {
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(lines, "lines");
            Utils.checkRequired(total, "total");
            Utils.checkRequired(type, "type");
            return new Document(this);
        }
    }

    /**
     * Parse {@code json} as {@code Document}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Document fromJson(String json) {
        return Utils.parse(json, Document.class);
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
