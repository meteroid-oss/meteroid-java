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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A legal entity the tenant invoices from: the seller its invoices and credit notes print, with its
 * own numbering, currency of account and payment providers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class InvoicingEntity {
    @JsonProperty("accounting_currency")
    private String accountingCurrency;

    @JsonProperty("address")
    private Address address;

    @JsonProperty("country")
    private String country;

    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("id")
    private String id;

    @JsonProperty("legal_name")
    private String legalName;

    @JsonProperty("legal_number")
    private String legalNumber;

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("vat_number")
    private String vatNumber;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private InvoicingEntity() {}

    private InvoicingEntity(Builder builder) {
        this.accountingCurrency = builder.accountingCurrency;
        this.address = builder.address;
        this.country = builder.country;
        this.default_ = builder.default_;
        this.id = builder.id;
        this.legalName = builder.legalName;
        this.legalNumber = builder.legalNumber;
        this.netTerms = builder.netTerms;
        this.vatNumber = builder.vatNumber;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code InvoicingEntity}.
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
        builder.accountingCurrency = accountingCurrency;
        builder.address = address;
        builder.country = country;
        builder.default_ = default_;
        builder.id = id;
        builder.legalName = legalName;
        builder.legalNumber = legalNumber;
        builder.netTerms = netTerms;
        builder.vatNumber = vatNumber;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * ISO 4217: the currency its books are kept in.
     *
     * @return the value, never null
     */
    public String accountingCurrency() {
        return Utils.required(accountingCurrency, "accounting_currency");
    }

    /**
     * Its address, as its documents print it.
     *
     * @return the value, never null
     */
    public Address address() {
        return Utils.required(address, "address");
    }

    /**
     * ISO 3166-1 alpha-2: where it is established, which its tax follows.
     *
     * @return the value, never null
     */
    public String country() {
        return Utils.required(country, "country");
    }

    /**
     * The tenant's default: the one a customer created without <code>invoicing.entity</code> is
     * invoiced from. One entity of a tenant exactly.
     *
     * @return the value, never null
     */
    public Boolean default_() {
        return Utils.required(default_, "default");
    }

    /**
     * Its id, <code>ive_…</code>: what a customer's <code>invoicing.entity</code> names.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The seller's legal name, as its documents print it.
     *
     * @return the value, never null
     */
    public String legalName() {
        return Utils.required(legalName, "legal_name");
    }

    /**
     * Its national register identifier (SIREN/SIRET, HRB…).
     *
     * @return the value, empty when unset
     */
    public Optional<String> legalNumber() {
        return Optional.ofNullable(legalNumber);
    }

    /**
     * Days an invoice is due after it is issued, unless its customer or subscription says
     * otherwise.
     *
     * @return the value, never null
     */
    public Integer netTerms() {
        return Utils.required(netTerms, "net_terms");
    }

    /**
     * Its VAT or tax registration number.
     *
     * @return the value, empty when unset
     */
    public Optional<String> vatNumber() {
        return Optional.ofNullable(vatNumber);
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
        InvoicingEntity that = (InvoicingEntity) o;
        return Objects.equals(accountingCurrency, that.accountingCurrency)
                && Objects.equals(address, that.address)
                && Objects.equals(country, that.country)
                && Objects.equals(default_, that.default_)
                && Objects.equals(id, that.id)
                && Objects.equals(legalName, that.legalName)
                && Objects.equals(legalNumber, that.legalNumber)
                && Objects.equals(netTerms, that.netTerms)
                && Objects.equals(vatNumber, that.vatNumber)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                accountingCurrency,
                address,
                country,
                default_,
                id,
                legalName,
                legalNumber,
                netTerms,
                vatNumber,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "InvoicingEntity{"
                + "accountingCurrency="
                + accountingCurrency
                + ", address="
                + address
                + ", country="
                + country
                + ", default_="
                + default_
                + ", id="
                + id
                + ", legalName="
                + legalName
                + ", legalNumber="
                + legalNumber
                + ", netTerms="
                + netTerms
                + ", vatNumber="
                + vatNumber
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link InvoicingEntity}. */
    public static final class Builder {
        private String accountingCurrency;
        private Address address;
        private String country;
        private Boolean default_;
        private String id;
        private String legalName;
        private String legalNumber;
        private Integer netTerms;
        private String vatNumber;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * ISO 4217: the currency its books are kept in.
         *
         * @param accountingCurrency the value
         * @return this builder
         */
        public Builder accountingCurrency(String accountingCurrency) {
            this.accountingCurrency = accountingCurrency;
            return this;
        }

        /**
         * Its address, as its documents print it.
         *
         * @param address the value
         * @return this builder
         */
        public Builder address(Address address) {
            this.address = address;
            return this;
        }

        /**
         * ISO 3166-1 alpha-2: where it is established, which its tax follows.
         *
         * @param country the value
         * @return this builder
         */
        public Builder country(String country) {
            this.country = country;
            return this;
        }

        /**
         * The tenant's default: the one a customer created without <code>invoicing.entity</code> is
         * invoiced from. One entity of a tenant exactly.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(Boolean default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * Its id, <code>ive_…</code>: what a customer's <code>invoicing.entity</code> names.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The seller's legal name, as its documents print it.
         *
         * @param legalName the value
         * @return this builder
         */
        public Builder legalName(String legalName) {
            this.legalName = legalName;
            return this;
        }

        /**
         * Its national register identifier (SIREN/SIRET, HRB…).
         *
         * @param legalNumber the value
         * @return this builder
         */
        public Builder legalNumber(String legalNumber) {
            this.legalNumber = legalNumber;
            return this;
        }

        /**
         * Days an invoice is due after it is issued, unless its customer or subscription says
         * otherwise.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * Its VAT or tax registration number.
         *
         * @param vatNumber the value
         * @return this builder
         */
        public Builder vatNumber(String vatNumber) {
            this.vatNumber = vatNumber;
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
         * The {@code InvoicingEntity}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public InvoicingEntity build() {
            Utils.checkRequired(accountingCurrency, "accounting_currency");
            Utils.checkRequired(address, "address");
            Utils.checkRequired(country, "country");
            Utils.checkRequired(default_, "default");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(legalName, "legal_name");
            Utils.checkRequired(netTerms, "net_terms");
            return new InvoicingEntity(this);
        }
    }

    /**
     * Parse {@code json} as {@code InvoicingEntity}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static InvoicingEntity fromJson(String json) {
        return Utils.parse(json, InvoicingEntity.class);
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
