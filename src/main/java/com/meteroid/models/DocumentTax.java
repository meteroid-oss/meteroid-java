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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One rate of the document's tax.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DocumentTax {
    @JsonProperty("amount")
    private Long amount;

    @JsonProperty("exemption")
    private TaxExemption exemption;

    @JsonProperty("exemption_reason")
    private String exemptionReason;

    @JsonProperty("name")
    private String name;

    @JsonProperty("rate")
    private BigDecimal rate;

    @JsonProperty("reference")
    private String reference;

    @JsonProperty("taxable_amount")
    private Long taxableAmount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DocumentTax() {}

    private DocumentTax(Builder builder) {
        this.amount = builder.amount;
        this.exemption = builder.exemption;
        this.exemptionReason = builder.exemptionReason;
        this.name = builder.name;
        this.rate = builder.rate;
        this.reference = builder.reference;
        this.taxableAmount = builder.taxableAmount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DocumentTax}.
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
        builder.exemption = exemption;
        builder.exemptionReason = exemptionReason;
        builder.name = name;
        builder.rate = rate;
        builder.reference = reference;
        builder.taxableAmount = taxableAmount;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The tax at this rate, in minor units: negative on a credit note.
     *
     * @return the value, never null
     */
    public Long amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * Why the rate is 0; absent on a tax applied.
     *
     * @return the value, empty when unset
     */
    public Optional<TaxExemption> exemption() {
        return Optional.ofNullable(exemption);
    }

    /**
     * The legal mention of the exemption.
     *
     * @return the value, empty when unset
     */
    public Optional<String> exemptionReason() {
        return Optional.ofNullable(exemptionReason);
    }

    /**
     * As printed (<code>VAT 20%</code>).
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * A percentage as a decimal string: <code>"20"</code> is 20%.
     *
     * @return the value, never null
     */
    public BigDecimal rate() {
        return Utils.required(rate, "rate");
    }

    /**
     * The rate's accounting code.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reference() {
        return Optional.ofNullable(reference);
    }

    /**
     * What the rate applies to, in minor units: negative on a credit note, and where credit or
     * proration lines net below zero.
     *
     * @return the value, never null
     */
    public Long taxableAmount() {
        return Utils.required(taxableAmount, "taxable_amount");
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
        DocumentTax that = (DocumentTax) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(exemption, that.exemption)
                && Objects.equals(exemptionReason, that.exemptionReason)
                && Objects.equals(name, that.name)
                && Objects.equals(rate, that.rate)
                && Objects.equals(reference, that.reference)
                && Objects.equals(taxableAmount, that.taxableAmount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amount,
                exemption,
                exemptionReason,
                name,
                rate,
                reference,
                taxableAmount,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "DocumentTax{"
                + "amount="
                + amount
                + ", exemption="
                + exemption
                + ", exemptionReason="
                + exemptionReason
                + ", name="
                + name
                + ", rate="
                + rate
                + ", reference="
                + reference
                + ", taxableAmount="
                + taxableAmount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DocumentTax}. */
    public static final class Builder {
        private Long amount;
        private TaxExemption exemption;
        private String exemptionReason;
        private String name;
        private BigDecimal rate;
        private String reference;
        private Long taxableAmount;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The tax at this rate, in minor units: negative on a credit note.
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(Long amount) {
            this.amount = amount;
            return this;
        }

        /**
         * Why the rate is 0; absent on a tax applied.
         *
         * @param exemption the value
         * @return this builder
         */
        public Builder exemption(TaxExemption exemption) {
            this.exemption = exemption;
            return this;
        }

        /**
         * Why the rate is 0; absent on a tax applied.
         *
         * @param exemption the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder exemption(String exemption) {
            return exemption(TaxExemption.of(exemption));
        }

        /**
         * The legal mention of the exemption.
         *
         * @param exemptionReason the value
         * @return this builder
         */
        public Builder exemptionReason(String exemptionReason) {
            this.exemptionReason = exemptionReason;
            return this;
        }

        /**
         * As printed (<code>VAT 20%</code>).
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * A percentage as a decimal string: <code>"20"</code> is 20%.
         *
         * @param rate the value
         * @return this builder
         */
        public Builder rate(BigDecimal rate) {
            this.rate = rate;
            return this;
        }

        /**
         * The rate's accounting code.
         *
         * @param reference the value
         * @return this builder
         */
        public Builder reference(String reference) {
            this.reference = reference;
            return this;
        }

        /**
         * What the rate applies to, in minor units: negative on a credit note, and where credit or
         * proration lines net below zero.
         *
         * @param taxableAmount the value
         * @return this builder
         */
        public Builder taxableAmount(Long taxableAmount) {
            this.taxableAmount = taxableAmount;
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
         * The {@code DocumentTax}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DocumentTax build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(rate, "rate");
            Utils.checkRequired(taxableAmount, "taxable_amount");
            return new DocumentTax(this);
        }
    }

    /**
     * Parse {@code json} as {@code DocumentTax}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DocumentTax fromJson(String json) {
        return Utils.parse(json, DocumentTax.class);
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
