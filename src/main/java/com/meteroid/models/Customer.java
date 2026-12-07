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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A customer: who is billed, in one currency, with its addresses, tax and invoicing settings.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Customer {
    @JsonProperty("acquisition")
    private Acquisition acquisition;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    private OffsetDateTime archivedAt;

    @JsonProperty("billing_address")
    private Address billingAddress;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("email")
    private String email;

    @JsonProperty("external_id")
    private String externalId;

    @JsonProperty("first_name")
    private String firstName;

    @JsonProperty("id")
    private String id;

    @JsonProperty("invoicing")
    private CustomerInvoicing invoicing;

    @JsonProperty("last_name")
    private String lastName;

    @JsonProperty("name")
    private String name;

    @JsonProperty("phone")
    private String phone;

    @JsonProperty("shipping_address")
    private ShippingAddress shippingAddress;

    @JsonProperty("tax")
    private CustomerTax tax;

    @JsonProperty("type")
    private CustomerKind type;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Customer() {}

    private Customer(Builder builder) {
        this.acquisition = builder.acquisition;
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.billingAddress = builder.billingAddress;
        this.createdAt = builder.createdAt;
        this.currency = builder.currency;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.email = builder.email;
        this.externalId = builder.externalId;
        this.firstName = builder.firstName;
        this.id = builder.id;
        this.invoicing = builder.invoicing;
        this.lastName = builder.lastName;
        this.name = builder.name;
        this.phone = builder.phone;
        this.shippingAddress = builder.shippingAddress;
        this.tax = builder.tax;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Customer}.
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
        builder.acquisition = acquisition;
        builder.archived = archived;
        builder.archivedAt = archivedAt;
        builder.billingAddress = billingAddress;
        builder.createdAt = createdAt;
        builder.currency = currency;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.email = email;
        builder.externalId = externalId;
        builder.firstName = firstName;
        builder.id = id;
        builder.invoicing = invoicing;
        builder.lastName = lastName;
        builder.name = name;
        builder.phone = phone;
        builder.shippingAddress = shippingAddress;
        builder.tax = tax;
        builder.type = type;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where the customer came from; absent when nothing was recorded.
     *
     * @return the value, empty when unset
     */
    public Optional<Acquisition> acquisition() {
        return Optional.ofNullable(acquisition);
    }

    /**
     * Archived: kept, with what is linked to it, but left out of lists unless asked.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * When it was archived; absent on a live customer.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * The address printed on its invoices, which its tax is computed from.
     *
     * @return the value, empty when unset
     */
    public Optional<Address> billingAddress() {
        return Optional.ofNullable(billingAddress);
    }

    /**
     * When it was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What the customer is billed in (ISO 4217); absent until its first subscription, invoice or
     * wallet credit sets it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> currency() {
        return Optional.ofNullable(currency);
    }

    /**
     * Values of the tenant's customer properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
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
     * The integrator's own id, unique per tenant; paths take it as the id does.
     *
     * @return the value, empty when unset
     */
    public Optional<String> externalId() {
        return Optional.ofNullable(externalId);
    }

    /**
     * The person's given name; with <code>last_name</code>, an individual's name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> firstName() {
        return Optional.ofNullable(firstName);
    }

    /**
     * The customer's id; paths take it, or the external id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * How the customer's invoices are issued and sent.
     *
     * @return the value, never null
     */
    public CustomerInvoicing invoicing() {
        return Utils.required(invoicing, "invoicing");
    }

    /**
     * The person's family name; with <code>first_name</code>, an individual's name.
     *
     * @return the value, empty when unset
     */
    public Optional<String> lastName() {
        return Optional.ofNullable(lastName);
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
     * The customer's phone number, as written.
     *
     * @return the value, empty when unset
     */
    public Optional<String> phone() {
        return Optional.ofNullable(phone);
    }

    /**
     * Where goods are shipped.
     *
     * @return the value, empty when unset
     */
    public Optional<ShippingAddress> shippingAddress() {
        return Optional.ofNullable(shippingAddress);
    }

    /**
     * How the customer is taxed, and the identifiers its invoices carry.
     *
     * @return the value, never null
     */
    public CustomerTax tax() {
        return Utils.required(tax, "tax");
    }

    /**
     * A company or a person.
     *
     * @return the value, never null
     */
    public CustomerKind type() {
        return Utils.required(type, "type");
    }

    /**
     * When it last changed.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        Customer that = (Customer) o;
        return Objects.equals(acquisition, that.acquisition)
                && Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(billingAddress, that.billingAddress)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(email, that.email)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(id, that.id)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(name, that.name)
                && Objects.equals(phone, that.phone)
                && Objects.equals(shippingAddress, that.shippingAddress)
                && Objects.equals(tax, that.tax)
                && Objects.equals(type, that.type)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acquisition,
                archived,
                archivedAt,
                billingAddress,
                createdAt,
                currency,
                customProperties,
                email,
                externalId,
                firstName,
                id,
                invoicing,
                lastName,
                name,
                phone,
                shippingAddress,
                tax,
                type,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Customer{"
                + "acquisition="
                + acquisition
                + ", archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", billingAddress="
                + billingAddress
                + ", createdAt="
                + createdAt
                + ", currency="
                + currency
                + ", customProperties="
                + customProperties
                + ", email="
                + email
                + ", externalId="
                + externalId
                + ", firstName="
                + firstName
                + ", id="
                + id
                + ", invoicing="
                + invoicing
                + ", lastName="
                + lastName
                + ", name="
                + name
                + ", phone="
                + phone
                + ", shippingAddress="
                + shippingAddress
                + ", tax="
                + tax
                + ", type="
                + type
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Customer}. */
    public static final class Builder {
        private Acquisition acquisition;
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private Address billingAddress;
        private OffsetDateTime createdAt;
        private String currency;
        private Map<String, Object> customProperties;
        private String email;
        private String externalId;
        private String firstName;
        private String id;
        private CustomerInvoicing invoicing;
        private String lastName;
        private String name;
        private String phone;
        private ShippingAddress shippingAddress;
        private CustomerTax tax;
        private CustomerKind type;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where the customer came from; absent when nothing was recorded.
         *
         * @param acquisition the value
         * @return this builder
         */
        public Builder acquisition(Acquisition acquisition) {
            this.acquisition = acquisition;
            return this;
        }

        /**
         * Archived: kept, with what is linked to it, but left out of lists unless asked.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * When it was archived; absent on a live customer.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * The address printed on its invoices, which its tax is computed from.
         *
         * @param billingAddress the value
         * @return this builder
         */
        public Builder billingAddress(Address billingAddress) {
            this.billingAddress = billingAddress;
            return this;
        }

        /**
         * When it was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What the customer is billed in (ISO 4217); absent until its first subscription, invoice
         * or wallet credit sets it.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * Values of the tenant's customer properties, by key.
         *
         * @param customProperties the value
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = Utils.mutableMap(customProperties);
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            if (this.customProperties == null) {
                this.customProperties = new LinkedHashMap<>();
            }
            this.customProperties.put(key, item);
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
         * The integrator's own id, unique per tenant; paths take it as the id does.
         *
         * @param externalId the value
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = externalId;
            return this;
        }

        /**
         * The person's given name; with <code>last_name</code>, an individual's name.
         *
         * @param firstName the value
         * @return this builder
         */
        public Builder firstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        /**
         * The customer's id; paths take it, or the external id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * How the customer's invoices are issued and sent.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(CustomerInvoicing invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The person's family name; with <code>first_name</code>, an individual's name.
         *
         * @param lastName the value
         * @return this builder
         */
        public Builder lastName(String lastName) {
            this.lastName = lastName;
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
         * The customer's phone number, as written.
         *
         * @param phone the value
         * @return this builder
         */
        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        /**
         * Where goods are shipped.
         *
         * @param shippingAddress the value
         * @return this builder
         */
        public Builder shippingAddress(ShippingAddress shippingAddress) {
            this.shippingAddress = shippingAddress;
            return this;
        }

        /**
         * How the customer is taxed, and the identifiers its invoices carry.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(CustomerTax tax) {
            this.tax = tax;
            return this;
        }

        /**
         * A company or a person.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CustomerKind type) {
            this.type = type;
            return this;
        }

        /**
         * A company or a person.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CustomerKind.of(type));
        }

        /**
         * When it last changed.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code Customer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Customer build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(invoicing, "invoicing");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(tax, "tax");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Customer(this);
        }
    }

    /**
     * Parse {@code json} as {@code Customer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Customer fromJson(String json) {
        return Utils.parse(json, Customer.class);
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
