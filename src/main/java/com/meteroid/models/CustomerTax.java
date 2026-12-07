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
 * How the customer is taxed, and the identifiers its invoices carry.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerTax {
    @JsonProperty("custom_rates")
    private List<CustomTaxRate> customRates;

    @JsonProperty("exemption_reason")
    private String exemptionReason;

    @JsonProperty("legal_number")
    private String legalNumber;

    @JsonProperty("status")
    private TaxStatus status;

    @JsonProperty("vat_number")
    private String vatNumber;

    @JsonProperty("vat_number_status")
    private VatNumberStatus vatNumberStatus;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerTax() {}

    private CustomerTax(Builder builder) {
        this.customRates = Utils.copyList(builder.customRates);
        this.exemptionReason = builder.exemptionReason;
        this.legalNumber = builder.legalNumber;
        this.status = builder.status;
        this.vatNumber = builder.vatNumber;
        this.vatNumberStatus = builder.vatNumberStatus;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerTax}.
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
        builder.vatNumberStatus = vatNumberStatus;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Tax rates applied to the customer's invoices in place of the computed ones; empty when the
     * computed ones apply.
     *
     * @return the value, never null
     */
    public List<CustomTaxRate> customRates() {
        return Utils.required(customRates, "custom_rates");
    }

    /**
     * The legal mention printed on an exempt customer's invoices.
     *
     * @return the value, empty when unset
     */
    public Optional<String> exemptionReason() {
        return Optional.ofNullable(exemptionReason);
    }

    /**
     * The national register identifier (SIREN/SIRET, HRB…), BT-47 of an e-invoice.
     *
     * @return the value, empty when unset
     */
    public Optional<String> legalNumber() {
        return Optional.ofNullable(legalNumber);
    }

    /**
     * How the customer's invoices are taxed.
     *
     * @return the value, never null
     */
    public TaxStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The customer's VAT or tax identification number, printed on its invoices.
     *
     * @return the value, empty when unset
     */
    public Optional<String> vatNumber() {
        return Optional.ofNullable(vatNumber);
    }

    /**
     * The VIES check of <code>vat_number</code>; absent when there is none to check.
     *
     * @return the value, empty when unset
     */
    public Optional<VatNumberStatus> vatNumberStatus() {
        return Optional.ofNullable(vatNumberStatus);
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
        CustomerTax that = (CustomerTax) o;
        return Objects.equals(customRates, that.customRates)
                && Objects.equals(exemptionReason, that.exemptionReason)
                && Objects.equals(legalNumber, that.legalNumber)
                && Objects.equals(status, that.status)
                && Objects.equals(vatNumber, that.vatNumber)
                && Objects.equals(vatNumberStatus, that.vatNumberStatus)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customRates,
                exemptionReason,
                legalNumber,
                status,
                vatNumber,
                vatNumberStatus,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerTax{"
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
                + ", vatNumberStatus="
                + vatNumberStatus
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerTax}. */
    public static final class Builder {
        private List<CustomTaxRate> customRates;
        private String exemptionReason;
        private String legalNumber;
        private TaxStatus status;
        private String vatNumber;
        private VatNumberStatus vatNumberStatus;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Tax rates applied to the customer's invoices in place of the computed ones; empty when
         * the computed ones apply.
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
         * @param exemptionReason the value
         * @return this builder
         */
        public Builder exemptionReason(String exemptionReason) {
            this.exemptionReason = exemptionReason;
            return this;
        }

        /**
         * The national register identifier (SIREN/SIRET, HRB…), BT-47 of an e-invoice.
         *
         * @param legalNumber the value
         * @return this builder
         */
        public Builder legalNumber(String legalNumber) {
            this.legalNumber = legalNumber;
            return this;
        }

        /**
         * How the customer's invoices are taxed.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(TaxStatus status) {
            this.status = status;
            return this;
        }

        /**
         * How the customer's invoices are taxed.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(TaxStatus.of(status));
        }

        /**
         * The customer's VAT or tax identification number, printed on its invoices.
         *
         * @param vatNumber the value
         * @return this builder
         */
        public Builder vatNumber(String vatNumber) {
            this.vatNumber = vatNumber;
            return this;
        }

        /**
         * The VIES check of <code>vat_number</code>; absent when there is none to check.
         *
         * @param vatNumberStatus the value
         * @return this builder
         */
        public Builder vatNumberStatus(VatNumberStatus vatNumberStatus) {
            this.vatNumberStatus = vatNumberStatus;
            return this;
        }

        /**
         * The VIES check of <code>vat_number</code>; absent when there is none to check.
         *
         * @param vatNumberStatus the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder vatNumberStatus(String vatNumberStatus) {
            return vatNumberStatus(VatNumberStatus.of(vatNumberStatus));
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
         * The {@code CustomerTax}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerTax build() {
            Utils.checkRequired(customRates, "custom_rates");
            Utils.checkRequired(status, "status");
            return new CustomerTax(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerTax}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerTax fromJson(String json) {
        return Utils.parse(json, CustomerTax.class);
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
