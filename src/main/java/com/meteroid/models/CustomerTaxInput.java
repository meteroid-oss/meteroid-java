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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * How the customer is taxed, as written; every field may be left out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerTaxInput {
    @JsonProperty("custom_rates")
    private List<CustomTaxRate> customRates;

    @JsonProperty("exemption_reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> exemptionReason = JsonField.missing();

    @JsonProperty("legal_number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> legalNumber = JsonField.missing();

    @JsonProperty("status")
    private TaxStatus status;

    @JsonProperty("vat_number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> vatNumber = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerTaxInput() {}

    private CustomerTaxInput(Builder builder) {
        this.customRates = Utils.copyList(builder.customRates);
        this.exemptionReason = builder.exemptionReason;
        this.legalNumber = builder.legalNumber;
        this.status = builder.status;
        this.vatNumber = builder.vatNumber;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerTaxInput}.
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
        builder.customRates = Utils.mutableList(customRates);
        builder.exemptionReason = exemptionReason;
        builder.legalNumber = legalNumber;
        builder.status = status;
        builder.vatNumber = vatNumber;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Tax rates applied to the customer's invoices in place of the computed ones; none by default.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CustomTaxRate>> customRates() {
        return Optional.ofNullable(customRates);
    }

    /**
     * The legal mention printed on an exempt customer's invoices.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> exemptionReason() {
        return exemptionReason.asOptional();
    }

    /**
     * The national register identifier (SIREN/SIRET, HRB…), BT-47 of an e-invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> legalNumber() {
        return legalNumber.asOptional();
    }

    /**
     * How the customer's invoices are taxed; <code>taxable</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<TaxStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * The customer's VAT or tax identification number; an EU one is checked with VIES.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> vatNumber() {
        return vatNumber.asOptional();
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
        CustomerTaxInput that = (CustomerTaxInput) o;
        return Objects.equals(customRates, that.customRates)
                && Objects.equals(exemptionReason, that.exemptionReason)
                && Objects.equals(legalNumber, that.legalNumber)
                && Objects.equals(status, that.status)
                && Objects.equals(vatNumber, that.vatNumber)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customRates, exemptionReason, legalNumber, status, vatNumber, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerTaxInput{"
                + "customRates="
                + customRates
                + ", exemptionReason="
                + exemptionReason
                + ", legalNumber="
                + legalNumber
                + ", status="
                + status
                + ", vatNumber="
                + vatNumber
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerTaxInput}. */
    public static final class Builder {
        private List<CustomTaxRate> customRates;
        private JsonField<String> exemptionReason = JsonField.missing();
        private JsonField<String> legalNumber = JsonField.missing();
        private TaxStatus status;
        private JsonField<String> vatNumber = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Tax rates applied to the customer's invoices in place of the computed ones; none by
         * default.
         *
         * @param customRates the value
         * @return this builder
         */
        public Builder customRates(List<CustomTaxRate> customRates) {
            this.customRates = Utils.mutableList(customRates);
            return this;
        }

        /**
         * Adds an item to {@code custom_rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCustomRatesItem(CustomTaxRate item) {
            if (this.customRates == null) {
                this.customRates = new ArrayList<>();
            }
            this.customRates.add(item);
            return this;
        }

        /**
         * The legal mention printed on an exempt customer's invoices.
         *
         * @param exemptionReason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder exemptionReason(String exemptionReason) {
            this.exemptionReason = JsonField.ofNullable(exemptionReason);
            return this;
        }

        /**
         * The national register identifier (SIREN/SIRET, HRB…), BT-47 of an e-invoice.
         *
         * @param legalNumber the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder legalNumber(String legalNumber) {
            this.legalNumber = JsonField.ofNullable(legalNumber);
            return this;
        }

        /**
         * How the customer's invoices are taxed; <code>taxable</code> by default.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TaxStatus status) {
            this.status = status;
            return this;
        }

        /**
         * How the customer's invoices are taxed; <code>taxable</code> by default.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(TaxStatus.of(status));
        }

        /**
         * The customer's VAT or tax identification number; an EU one is checked with VIES.
         *
         * @param vatNumber the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder vatNumber(String vatNumber) {
            this.vatNumber = JsonField.ofNullable(vatNumber);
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
         * The {@code CustomerTaxInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerTaxInput build() {
            return new CustomerTaxInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerTaxInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerTaxInput fromJson(String json) {
        return Utils.parse(json, CustomerTaxInput.class);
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
