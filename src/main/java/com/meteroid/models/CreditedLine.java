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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An invoice line credited, by exactly one of <code>quantity</code>, <code>amount</code> and <code>
 * sub_lines</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreditedLine {
    @JsonProperty("amount")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Long> amount = JsonField.missing();

    @JsonProperty("line")
    private String line;

    @JsonProperty("quantity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> quantity = JsonField.missing();

    @JsonProperty("sub_lines")
    private List<CreditedSubLine> subLines;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreditedLine() {}

    private CreditedLine(Builder builder) {
        this.amount = builder.amount;
        this.line = builder.line;
        this.quantity = builder.quantity;
        this.subLines = Utils.copyList(builder.subLines);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreditedLine}.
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
        builder.line = line;
        builder.quantity = quantity;
        builder.subLines = Utils.mutableList(subLines);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * An amount credited before tax, in minor units, at most what is left of the line: for a line
     * no unit price expresses (a minimum's shortfall, usage priced in credits).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Long> amount() {
        return amount.asOptional();
    }

    /**
     * The invoice line, by its <code>id</code> (<code>lines[].id</code> of the invoice).
     *
     * @return the value, never null
     */
    public String line() {
        return Utils.required(line, "line");
    }

    /**
     * Units credited at the line's unit price; a line priced by tiers, a volume or a package
     * credits what its model priced less what it prices the units kept. The note's line keeps the
     * invoice line's <code>quantity</code> and reads the rate that amounts to: 2 of 3 units at
     * 11.99 read <code>quantity</code> 3 at <code>unit_price</code> 7.99333…, 23.98 in all.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> quantity() {
        return quantity.asOptional();
    }

    /**
     * Sub-lines credited; the line's other sub-lines are not.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditedSubLine>> subLines() {
        return Optional.ofNullable(subLines);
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
        CreditedLine that = (CreditedLine) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(line, that.line)
                && Objects.equals(quantity, that.quantity)
                && Objects.equals(subLines, that.subLines)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, line, quantity, subLines, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreditedLine{"
                + "amount="
                + amount
                + ", line="
                + line
                + ", quantity="
                + quantity
                + ", subLines="
                + subLines
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreditedLine}. */
    public static final class Builder {
        private JsonField<Long> amount = JsonField.missing();
        private String line;
        private JsonField<BigDecimal> quantity = JsonField.missing();
        private List<CreditedSubLine> subLines;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * An amount credited before tax, in minor units, at most what is left of the line: for a
         * line no unit price expresses (a minimum's shortfall, usage priced in credits).
         *
         * @param amount the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = JsonField.ofNullable(amount);
            return this;
        }

        /**
         * The invoice line, by its <code>id</code> (<code>lines[].id</code> of the invoice).
         *
         * @param line the value
         * @return this builder
         */
        public Builder line(String line) {
            this.line = line;
            return this;
        }

        /**
         * Units credited at the line's unit price; a line priced by tiers, a volume or a package
         * credits what its model priced less what it prices the units kept. The note's line keeps
         * the invoice line's <code>quantity</code> and reads the rate that amounts to: 2 of 3 units
         * at 11.99 read <code>quantity</code> 3 at <code>unit_price</code> 7.99333…, 23.98 in all.
         *
         * @param quantity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder quantity(BigDecimal quantity) {
            this.quantity = JsonField.ofNullable(quantity);
            return this;
        }

        /**
         * Sub-lines credited; the line's other sub-lines are not.
         *
         * @param subLines the value
         * @return this builder
         */
        public Builder subLines(List<CreditedSubLine> subLines) {
            this.subLines = Utils.mutableList(subLines);
            return this;
        }

        /**
         * Adds an item to {@code sub_lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSubLinesItem(CreditedSubLine item) {
            if (this.subLines == null) {
                this.subLines = new ArrayList<>();
            }
            this.subLines.add(item);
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
         * The {@code CreditedLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreditedLine build() {
            Utils.checkRequired(line, "line");
            return new CreditedLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreditedLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreditedLine fromJson(String json) {
        return Utils.parse(json, CreditedLine.class);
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
