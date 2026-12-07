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
 * How the customer's invoices are issued and sent, as written; every field may be left out.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerInvoicingInput {
    @JsonProperty("buyer_reference")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> buyerReference = JsonField.missing();

    @JsonProperty("electronic_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ElectronicAddress> electronicAddress = JsonField.missing();

    @JsonProperty("emails")
    private List<String> emails;

    @JsonProperty("entity")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> entity = JsonField.missing();

    @JsonProperty("preferred_locales")
    private List<String> preferredLocales;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerInvoicingInput() {}

    private CustomerInvoicingInput(Builder builder) {
        this.buyerReference = builder.buyerReference;
        this.electronicAddress = builder.electronicAddress;
        this.emails = Utils.copyList(builder.emails);
        this.entity = builder.entity;
        this.preferredLocales = Utils.copyList(builder.preferredLocales);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerInvoicingInput}.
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
        builder.buyerReference = buyerReference;
        builder.electronicAddress = electronicAddress;
        builder.emails = Utils.mutableList(emails);
        builder.entity = entity;
        builder.preferredLocales = Utils.mutableList(preferredLocales);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The reference the customer routes invoices by (a Leitweg-ID), BT-10 of an e-invoice.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> buyerReference() {
        return buyerReference.asOptional();
    }

    /**
     * Where the customer receives e-invoices (BT-49).
     *
     * @return the value, empty when unset or null
     */
    public Optional<ElectronicAddress> electronicAddress() {
        return electronicAddress.asOptional();
    }

    /**
     * Where invoices are sent, beside <code>email</code>; blank ones are dropped.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> emails() {
        return Optional.ofNullable(emails);
    }

    /**
     * The invoicing entity, by id (<code>GET /api/v2/invoicing-entities</code>); the tenant's
     * default when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> entity() {
        return entity.asOptional();
    }

    /**
     * BCP 47 tags, most preferred first; one at least must be a language invoices are rendered in.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> preferredLocales() {
        return Optional.ofNullable(preferredLocales);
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
        CustomerInvoicingInput that = (CustomerInvoicingInput) o;
        return Objects.equals(buyerReference, that.buyerReference)
                && Objects.equals(electronicAddress, that.electronicAddress)
                && Objects.equals(emails, that.emails)
                && Objects.equals(entity, that.entity)
                && Objects.equals(preferredLocales, that.preferredLocales)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                buyerReference,
                electronicAddress,
                emails,
                entity,
                preferredLocales,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerInvoicingInput{"
                + "buyerReference="
                + buyerReference
                + ", electronicAddress="
                + electronicAddress
                + ", emails="
                + emails
                + ", entity="
                + entity
                + ", preferredLocales="
                + preferredLocales
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerInvoicingInput}. */
    public static final class Builder {
        private JsonField<String> buyerReference = JsonField.missing();
        private JsonField<ElectronicAddress> electronicAddress = JsonField.missing();
        private List<String> emails;
        private JsonField<String> entity = JsonField.missing();
        private List<String> preferredLocales;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The reference the customer routes invoices by (a Leitweg-ID), BT-10 of an e-invoice.
         *
         * @param buyerReference the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buyerReference(String buyerReference) {
            this.buyerReference = JsonField.ofNullable(buyerReference);
            return this;
        }

        /**
         * Where the customer receives e-invoices (BT-49).
         *
         * @param electronicAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder electronicAddress(ElectronicAddress electronicAddress) {
            this.electronicAddress = JsonField.ofNullable(electronicAddress);
            return this;
        }

        /**
         * Where invoices are sent, beside <code>email</code>; blank ones are dropped.
         *
         * @param emails the value
         * @return this builder
         */
        public Builder emails(List<String> emails) {
            this.emails = Utils.mutableList(emails);
            return this;
        }

        /**
         * Adds an item to {@code emails}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEmailsItem(String item) {
            if (this.emails == null) {
                this.emails = new ArrayList<>();
            }
            this.emails.add(item);
            return this;
        }

        /**
         * The invoicing entity, by id (<code>GET /api/v2/invoicing-entities</code>); the tenant's
         * default when left out.
         *
         * @param entity the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entity(String entity) {
            this.entity = JsonField.ofNullable(entity);
            return this;
        }

        /**
         * BCP 47 tags, most preferred first; one at least must be a language invoices are rendered
         * in.
         *
         * @param preferredLocales the value
         * @return this builder
         */
        public Builder preferredLocales(List<String> preferredLocales) {
            this.preferredLocales = Utils.mutableList(preferredLocales);
            return this;
        }

        /**
         * Adds an item to {@code preferred_locales}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPreferredLocalesItem(String item) {
            if (this.preferredLocales == null) {
                this.preferredLocales = new ArrayList<>();
            }
            this.preferredLocales.add(item);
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
         * The {@code CustomerInvoicingInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerInvoicingInput build() {
            return new CustomerInvoicingInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerInvoicingInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerInvoicingInput fromJson(String json) {
        return Utils.parse(json, CustomerInvoicingInput.class);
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
