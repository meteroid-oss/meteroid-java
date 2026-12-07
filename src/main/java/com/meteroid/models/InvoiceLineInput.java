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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A line written by hand: <code>quantity × unit_price</code>, taxed at <code>tax_rate</code>. On a
 * tax-inclusive invoice the price includes the tax.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvoiceLineInput {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> endDate = JsonField.missing();

    @JsonProperty("id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> id = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("quantity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> quantity = JsonField.missing();

    @JsonProperty("start_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> startDate = JsonField.missing();

    @JsonProperty("tax_rate")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> taxRate = JsonField.missing();

    @JsonProperty("unit_price")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> unitPrice = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvoiceLineInput() {}

    private InvoiceLineInput(Builder builder) {
        this.description = builder.description;
        this.endDate = builder.endDate;
        this.id = builder.id;
        this.name = builder.name;
        this.quantity = builder.quantity;
        this.startDate = builder.startDate;
        this.taxRate = builder.taxRate;
        this.unitPrice = builder.unitPrice;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvoiceLineInput}.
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
        builder.description = description;
        builder.endDate = endDate;
        builder.id = id;
        builder.name = name;
        builder.quantity = quantity;
        builder.startDate = startDate;
        builder.taxRate = taxRate;
        builder.unitPrice = unitPrice;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Printed under its name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The day after the last it bills; <code>start_date</code> on a new line when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> endDate() {
        return endDate.asOptional();
    }

    /**
     * Editing a draft, the <code>id</code> of one of its lines: the line is kept (the charge it
     * bills, its product), what is sent replacing its value and what is left out keeping it. A line
     * of sub-lines (tiers, packages) keeps its quantity and price. Left out: a new line, which
     * needs <code>name</code>, <code>quantity</code> and <code>unit_price</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> id() {
        return id.asOptional();
    }

    /**
     * As printed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * A decimal string.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> quantity() {
        return quantity.asOptional();
    }

    /**
     * The days it bills, <code>end_date</code> exclusive; the invoice's date on a new line when
     * left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> startDate() {
        return startDate.asOptional();
    }

    /**
     * A percentage, <code>20</code> for 20%, from 0 to below 100; 0 on a new line when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> taxRate() {
        return taxRate.asOptional();
    }

    /**
     * In the currency's major unit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> unitPrice() {
        return unitPrice.asOptional();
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
        InvoiceLineInput that = (InvoiceLineInput) o;
        return Objects.equals(description, that.description)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(startDate, that.startDate)
                && Objects.equals(taxRate, that.taxRate)
                && Objects.equals(unitPrice, that.unitPrice)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                endDate,
                id,
                name,
                quantity,
                startDate,
                taxRate,
                unitPrice,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InvoiceLineInput{"
                + "description="
                + description
                + ", endDate="
                + endDate
                + ", id="
                + id
                + ", name="
                + name
                + ", quantity="
                + quantity
                + ", startDate="
                + startDate
                + ", taxRate="
                + taxRate
                + ", unitPrice="
                + unitPrice
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvoiceLineInput}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<LocalDate> endDate = JsonField.missing();
        private JsonField<String> id = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<BigDecimal> quantity = JsonField.missing();
        private JsonField<LocalDate> startDate = JsonField.missing();
        private JsonField<BigDecimal> taxRate = JsonField.missing();
        private JsonField<BigDecimal> unitPrice = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Printed under its name.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The day after the last it bills; <code>start_date</code> on a new line when left out.
         *
         * @param endDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = JsonField.ofNullable(endDate);
            return this;
        }

        /**
         * Editing a draft, the <code>id</code> of one of its lines: the line is kept (the charge it
         * bills, its product), what is sent replacing its value and what is left out keeping it. A
         * line of sub-lines (tiers, packages) keeps its quantity and price. Left out: a new line,
         * which needs <code>name</code>, <code>quantity</code> and <code>unit_price</code>.
         *
         * @param id the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder id(String id) {
            this.id = JsonField.ofNullable(id);
            return this;
        }

        /**
         * As printed.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * A decimal string.
         *
         * @param quantity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = JsonField.ofNullable(quantity);
            return this;
        }

        /**
         * The days it bills, <code>end_date</code> exclusive; the invoice's date on a new line when
         * left out.
         *
         * @param startDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder startDate(LocalDate startDate) {
            this.startDate = JsonField.ofNullable(startDate);
            return this;
        }

        /**
         * A percentage, <code>20</code> for 20%, from 0 to below 100; 0 on a new line when left
         * out.
         *
         * @param taxRate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder taxRate(BigDecimal taxRate) {
            this.taxRate = JsonField.ofNullable(taxRate);
            return this;
        }

        /**
         * In the currency's major unit.
         *
         * @param unitPrice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitPrice(BigDecimal unitPrice) {
            this.unitPrice = JsonField.ofNullable(unitPrice);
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
         * The {@code InvoiceLineInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvoiceLineInput build() {
            return new InvoiceLineInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvoiceLineInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static InvoiceLineInput fromJson(String json) {
        return Utils.parse(json, InvoiceLineInput.class);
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
