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
 * The customer a document is addressed to, as printed: as issued, or the live customer on a draft.
 * The customer itself is the document's <code>customer</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DocumentCustomer {
    @JsonProperty("billing_address")
    private Address billingAddress;

    @JsonProperty("email")
    private String email;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("vat_number")
    private String vatNumber;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DocumentCustomer() {}

    private DocumentCustomer(Builder builder) {
        this.billingAddress = builder.billingAddress;
        this.email = builder.email;
        this.externalId = builder.externalId;
        this.id = builder.id;
        this.name = builder.name;
        this.vatNumber = builder.vatNumber;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DocumentCustomer}.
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
        builder.billingAddress = billingAddress;
        builder.email = email;
        builder.externalId = externalId;
        builder.id = id;
        builder.name = name;
        builder.vatNumber = vatNumber;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * As the customer's own reads.
     *
     * @return the value, empty when unset
     */
    public Optional<Address> billingAddress() {
        return Optional.ofNullable(billingAddress);
    }

    /**
     * The billing email.
     *
     * @return the value, empty when unset
     */
    public Optional<String> email() {
        return Optional.ofNullable(email);
    }

    /**
     * The integrator's own id of the customer, which requests may name it by.
     *
     * @return the value, empty when unset
     */
    public Optional<String> externalId() {
        return Optional.ofNullable(externalId);
    }

    /**
     * The customer's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * A company's name, or a person's full name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The VAT number printed.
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
        DocumentCustomer that = (DocumentCustomer) o;
        return Objects.equals(billingAddress, that.billingAddress)
                && Objects.equals(email, that.email)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(vatNumber, that.vatNumber)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                billingAddress, email, externalId, id, name, vatNumber, additionalProperties);
    }

    @Override
    public String toString() {
        return "DocumentCustomer{"
                + "billingAddress="
                + billingAddress
                + ", email="
                + email
                + ", externalId="
                + externalId
                + ", id="
                + id
                + ", name="
                + name
                + ", vatNumber="
                + vatNumber
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DocumentCustomer}. */
    public static final class Builder {
        private Address billingAddress;
        private String email;
        private String externalId;
        private String id;
        private String name;
        private String vatNumber;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * As the customer's own reads.
         *
         * @param billingAddress the value
         * @return this builder
         */
        public Builder billingAddress(Address billingAddress) {
            this.billingAddress = billingAddress;
            return this;
        }

        /**
         * The billing email.
         *
         * @param email the value
         * @return this builder
         */
        public Builder email(String email) {
            this.email = email;
            return this;
        }

        /**
         * The integrator's own id of the customer, which requests may name it by.
         *
         * @param externalId the value
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        /**
         * The customer's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * A company's name, or a person's full name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The VAT number printed.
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
         * The {@code DocumentCustomer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DocumentCustomer build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            return new DocumentCustomer(this);
        }
    }

    /**
     * Parse {@code json} as {@code DocumentCustomer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DocumentCustomer fromJson(String json) {
        return Utils.parse(json, DocumentCustomer.class);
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
