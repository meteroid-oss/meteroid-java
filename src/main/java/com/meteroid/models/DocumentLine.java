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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A line of a document, as it was billed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DocumentLine {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("billing")
    private LineBilling billing;

    @JsonProperty("credits")
    private LineCredits credits;

    @JsonProperty("description")
    private String description;

    @JsonProperty("dimensions")
    private Map<String, String> dimensions;

    @JsonProperty("end_date")
    private LocalDate endDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private LineKind kind;

    @JsonProperty("list_unit_price")
    private BigDecimal listUnitPrice;

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("prorated")
    private Boolean prorated;

    @JsonProperty("quantity")
    private BigDecimal quantity;

    @JsonProperty("start_date")
    private LocalDate startDate;

    @JsonProperty("sub_lines")
    private List<SubLine> subLines;

    @JsonProperty("tax")
    private Long tax;

    @JsonProperty("tax_rate")
    private BigDecimal taxRate;

    @JsonProperty("taxable_amount")
    private Long taxableAmount;

    @JsonProperty("total")
    private Long total;

    @JsonProperty("unit_price")
    private BigDecimal unitPrice;

    @JsonProperty("unit_price_is_rate")
    private Boolean unitPriceIsRate;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DocumentLine() {}

    private DocumentLine(Builder builder) {
        this.amount = builder.amount;
        this.billing = builder.billing;
        this.credits = builder.credits;
        this.description = builder.description;
        this.dimensions = Utils.copyMap(builder.dimensions);
        this.endDate = builder.endDate;
        this.id = builder.id;
        this.kind = builder.kind;
        this.listUnitPrice = builder.listUnitPrice;
        this.name = builder.name;
        this.product = builder.product;
        this.prorated = builder.prorated;
        this.quantity = builder.quantity;
        this.startDate = builder.startDate;
        this.subLines = Utils.copyList(builder.subLines);
        this.tax = builder.tax;
        this.taxRate = builder.taxRate;
        this.taxableAmount = builder.taxableAmount;
        this.total = builder.total;
        this.unitPrice = builder.unitPrice;
        this.unitPriceIsRate = builder.unitPriceIsRate;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DocumentLine}.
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
        builder.billing = billing;
        builder.credits = credits;
        builder.description = description;
        builder.dimensions = Utils.mutableMap(dimensions);
        builder.endDate = endDate;
        builder.id = id;
        builder.kind = kind;
        builder.listUnitPrice = listUnitPrice;
        builder.name = name;
        builder.product = product;
        builder.prorated = prorated;
        builder.quantity = quantity;
        builder.startDate = startDate;
        builder.subLines = Utils.mutableList(subLines);
        builder.tax = tax;
        builder.taxRate = taxRate;
        builder.taxableAmount = taxableAmount;
        builder.total = total;
        builder.unitPrice = unitPrice;
        builder.unitPriceIsRate = unitPriceIsRate;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * In minor units, before discounts and tax.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * How the charge it bills recurs; absent on a line written by hand.
     *
     * @return the value, empty when unset
     */
    public Optional<LineBilling> billing() {
        return Optional.ofNullable(billing);
    }

    /**
     * The credit unit its usage is priced in, and what the customer's credits covered.
     *
     * @return the value, empty when unset
     */
    public Optional<LineCredits> credits() {
        return Optional.ofNullable(credits);
    }

    /**
     * Printed under its name; absent when blank.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * The values of the dimensions a usage line is grouped by.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, String>> dimensions() {
        return Optional.ofNullable(dimensions);
    }

    /**
     * The day after the last it bills: the period is <code>[start_date, end_date)</code>.
     *
     * @return the value, never null
     */
    public LocalDate endDate() {
        return Utils.required(endDate, "end_date");
    }

    /**
     * Its id within its document: a credit note names the invoice lines it credits by it, and a
     * draft's edit the lines it keeps. A preview's lines have ids of their own, never issued.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * What the line bills.
     *
     * @return the value, never null
     */
    public LineKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * What one unit costs for a whole period, in the currency's major unit: <code>unit_price</code>
     * on a line billed whole; absent on a prorated line whose units are not all priced alike.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> listUnitPrice() {
        return Optional.ofNullable(listUnitPrice);
    }

    /**
     * As printed: the charge's name, or the name a line written by hand was given.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The product billed; absent on a line written by hand.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * Billed for part of its period only (a change mid-period, a first period started late).
     *
     * @return the value, never null
     */
    public Boolean prorated() {
        return Utils.required(prorated, "prorated");
    }

    /**
     * Absent on a line its <code>sub_lines</code> add up (tiers, packages, dimension rates).
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> quantity() {
        return Optional.ofNullable(quantity);
    }

    /**
     * The first day the line bills.
     *
     * @return the value, never null
     */
    public LocalDate startDate() {
        return Utils.required(startDate, "start_date");
    }

    /**
     * Tiers, packages or dimension rates the line adds up.
     *
     * @return the value, empty when unset
     */
    public Optional<List<SubLine>> subLines() {
        return Optional.ofNullable(subLines);
    }

    /**
     * The tax on <code>taxable_amount</code>, in minor units.
     *
     * @return the value, never null
     */
    public Long tax() {
        return Utils.required(tax, "tax");
    }

    /**
     * A percentage as a decimal string: <code>"20"</code> is 20%.
     *
     * @return the value, never null
     */
    public BigDecimal taxRate() {
        return Utils.required(taxRate, "tax_rate");
    }

    /**
     * What is taxed of <code>amount</code>, discounts and promotional credit taken off.
     *
     * @return the value, never null
     */
    public Long taxableAmount() {
        return Utils.required(taxableAmount, "taxable_amount");
    }

    /**
     * <code>taxable_amount + tax</code>.
     *
     * @return the value, never null
     */
    public Long total() {
        return Utils.required(total, "total");
    }

    /**
     * What each unit bills, in the currency's major unit: on a prorated line, <code>amount</code>
     * over <code>quantity</code>. Absent as <code>quantity</code> is.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> unitPrice() {
        return Optional.ofNullable(unitPrice);
    }

    /**
     * <code>unit_price</code> is a rate of <code>quantity</code>, an amount of money: <code>0.029
     * </code> bills 2.9% of it. Present on such a line only.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> unitPriceIsRate() {
        return Optional.ofNullable(unitPriceIsRate);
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
        DocumentLine that = (DocumentLine) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(billing, that.billing)
                && Objects.equals(credits, that.credits)
                && Objects.equals(description, that.description)
                && Objects.equals(dimensions, that.dimensions)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(listUnitPrice, that.listUnitPrice)
                && Objects.equals(name, that.name)
                && Objects.equals(product, that.product)
                && Objects.equals(prorated, that.prorated)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(subLines, that.subLines)
                && Objects.equals(tax, that.tax)
                && Objects.equals(taxRate, that.taxRate)
                && Objects.equals(taxableAmount, that.taxableAmount)
                && Objects.equals(total, that.total)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(unitPriceIsRate, that.unitPriceIsRate)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                billing,
                credits,
                description,
                dimensions,
                endDate,
                id,
                kind,
                listUnitPrice,
                name,
                product,
                prorated,
                quantity,
                startDate,
                subLines,
                tax,
                taxRate,
                taxableAmount,
                total,
                unitPrice,
                unitPriceIsRate,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DocumentLine{"
                + "amount="
                + amount
                + ", billing="
                + billing
                + ", credits="
                + credits
                + ", description="
                + description
                + ", dimensions="
                + dimensions
                + ", endDate="
                + endDate
                + ", id="
                + id
                + ", kind="
                + kind
                + ", listUnitPrice="
                + listUnitPrice
                + ", name="
                + name
                + ", product="
                + product
                + ", prorated="
                + prorated
                + ", quantity="
                + quantity
                + ", startDate="
                + startDate
                + ", subLines="
                + subLines
                + ", tax="
                + tax
                + ", taxRate="
                + taxRate
                + ", taxableAmount="
                + taxableAmount
                + ", total="
                + total
                + ", unitPrice="
                + unitPrice
                + ", unitPriceIsRate="
                + unitPriceIsRate
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DocumentLine}. */
    public static final class Builder {
        private Long amount;
        private LineBilling billing;
        private LineCredits credits;
        private String description;
        private Map<String, String> dimensions;
        private LocalDate endDate;
        private String id;
        private LineKind kind;
        private BigDecimal listUnitPrice;
        private String name;
        private ProductRef product;
        private Boolean prorated;
        private BigDecimal quantity;
        private LocalDate startDate;
        private List<SubLine> subLines;
        private Long tax;
        private BigDecimal taxRate;
        private Long taxableAmount;
        private Long total;
        private BigDecimal unitPrice;
        private Boolean unitPriceIsRate;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * In minor units, before discounts and tax.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * How the charge it bills recurs; absent on a line written by hand.
         *
         * @param billing the value
         * @return this builder
         */
        public Builder billing(LineBilling billing) {
            this.billing = billing;
            return this;
        }

        /**
         * How the charge it bills recurs; absent on a line written by hand.
         *
         * @param billing the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder billing(String billing) {
            return billing(LineBilling.of(billing));
        }

        /**
         * The credit unit its usage is priced in, and what the customer's credits covered.
         *
         * @param credits the value
         * @return this builder
         */
        public Builder credits(LineCredits credits) {
            this.credits = credits;
            return this;
        }

        /**
         * Printed under its name; absent when blank.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The values of the dimensions a usage line is grouped by.
         *
         * @param dimensions the value
         * @return this builder
         */
        public Builder dimensions(Map<String, String> dimensions) {
            this.dimensions = Utils.mutableMap(dimensions);
            return this;
        }

        /**
         * Puts an entry in {@code dimensions}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putDimensionsItem(String key, String item) {
            if (this.dimensions == null) {
                this.dimensions = new LinkedHashMap<>();
            }
            this.dimensions.put(key, item);
            return this;
        }

        /**
         * The day after the last it bills: the period is <code>[start_date, end_date)</code>.
         *
         * @param endDate the value
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = endDate;
            return this;
        }

        /**
         * Its id within its document: a credit note names the invoice lines it credits by it, and a
         * draft's edit the lines it keeps. A preview's lines have ids of their own, never issued.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * What the line bills.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(LineKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * What the line bills.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(LineKind.of(kind));
        }

        /**
         * What one unit costs for a whole period, in the currency's major unit: <code>unit_price
         * </code> on a line billed whole; absent on a prorated line whose units are not all priced
         * alike.
         *
         * @param listUnitPrice the value
         * @return this builder
         */
        public Builder listUnitPrice(BigDecimal listUnitPrice) {
            this.listUnitPrice = listUnitPrice;
            return this;
        }

        /**
         * As printed: the charge's name, or the name a line written by hand was given.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The product billed; absent on a line written by hand.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * Billed for part of its period only (a change mid-period, a first period started late).
         *
         * @param prorated the value
         * @return this builder
         */
        public Builder prorated(Boolean prorated) {
            this.prorated = prorated;
            return this;
        }

        /**
         * Absent on a line its <code>sub_lines</code> add up (tiers, packages, dimension rates).
         *
         * @param quantity the value
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = quantity;
            return this;
        }

        /**
         * The first day the line bills.
         *
         * @param startDate the value
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = startDate;
            return this;
        }

        /**
         * Tiers, packages or dimension rates the line adds up.
         *
         * @param subLines the value
         * @return this builder
         */
        public Builder subLines(List<SubLine> subLines) {
            this.subLines = Utils.mutableList(subLines);
            return this;
        }

        /**
         * Adds an item to {@code sub_lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSubLinesItem(SubLine item) {
            if (this.subLines == null) {
                this.subLines = new ArrayList<>();
            }
            this.subLines.add(item);
            return this;
        }

        /**
         * The tax on <code>taxable_amount</code>, in minor units.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(Long tax) {
            this.tax = tax;
            return this;
        }

        /**
         * A percentage as a decimal string: <code>"20"</code> is 20%.
         *
         * @param taxRate the value
         * @return this builder
         */
        public Builder taxRate(BigDecimal taxRate) {
            this.taxRate = taxRate;
            return this;
        }

        /**
         * What is taxed of <code>amount</code>, discounts and promotional credit taken off.
         *
         * @param taxableAmount the value
         * @return this builder
         */
        public Builder taxableAmount(Long taxableAmount) {
            this.taxableAmount = taxableAmount;
            return this;
        }

        /**
         * <code>taxable_amount + tax</code>.
         *
         * @param total the value
         * @return this builder
         */
        public Builder total(Long total) {
            this.total = total;
            return this;
        }

        /**
         * What each unit bills, in the currency's major unit: on a prorated line, <code>amount
         * </code> over <code>quantity</code>. Absent as <code>quantity</code> is.
         *
         * @param unitPrice the value
         * @return this builder
         */
        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = unitPrice;
            return this;
        }

        /**
         * <code>unit_price</code> is a rate of <code>quantity</code>, an amount of money: <code>
         * 0.029</code> bills 2.9% of it. Present on such a line only.
         *
         * @param unitPriceIsRate the value
         * @return this builder
         */
        public Builder unitPriceIsRate(Boolean unitPriceIsRate) {
            this.unitPriceIsRate = unitPriceIsRate;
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
         * The {@code DocumentLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DocumentLine build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(endDate, "end_date");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(prorated, "prorated");
            Utils.checkRequired(startDate, "start_date");
            Utils.checkRequired(tax, "tax");
            Utils.checkRequired(taxRate, "tax_rate");
            Utils.checkRequired(taxableAmount, "taxable_amount");
            Utils.checkRequired(total, "total");
            return new DocumentLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code DocumentLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DocumentLine fromJson(String json) {
        return Utils.parse(json, DocumentLine.class);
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
