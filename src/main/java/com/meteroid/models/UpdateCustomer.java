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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A JSON merge patch of a customer (RFC 7396): a field left out is unchanged, <code>null</code>
 * clears it, an object (an address, <code>tax</code>, <code>invoicing</code>, <code>
 * custom_properties</code>) is merged field by field, a list is replaced. Every field of the
 * customer as written may be sent.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateCustomer {
    @JsonProperty("acquisition")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Acquisition> acquisition = JsonField.missing();

    @JsonProperty("billing_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Address> billingAddress = JsonField.missing();

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("email")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> email = JsonField.missing();

    @JsonProperty("external_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalId = JsonField.missing();

    @JsonProperty("first_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> firstName = JsonField.missing();

    @JsonProperty("invoicing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomerInvoicingInput> invoicing = JsonField.missing();

    @JsonProperty("last_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> lastName = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("phone")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> phone = JsonField.missing();

    @JsonProperty("shipping_address")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ShippingAddress> shippingAddress = JsonField.missing();

    @JsonProperty("tax")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomerTaxInput> tax = JsonField.missing();

    @JsonProperty("type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomerKind> type = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCustomer() {}

    private UpdateCustomer(Builder builder) {
        this.acquisition = builder.acquisition;
        this.billingAddress = builder.billingAddress;
        this.currency = builder.currency;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.email = builder.email;
        this.externalId = builder.externalId;
        this.firstName = builder.firstName;
        this.invoicing = builder.invoicing;
        this.lastName = builder.lastName;
        this.name = builder.name;
        this.phone = builder.phone;
        this.shippingAddress = builder.shippingAddress;
        this.tax = builder.tax;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCustomer}.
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
        builder.billingAddress = billingAddress;
        builder.currency = currency;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.email = email;
        builder.externalId = externalId;
        builder.firstName = firstName;
        builder.invoicing = invoicing;
        builder.lastName = lastName;
        builder.name = name;
        builder.phone = phone;
        builder.shippingAddress = shippingAddress;
        builder.tax = tax;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Recorded as on create: a first touch already recorded is kept.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Acquisition> acquisition() {
        return acquisition.asOptional();
    }

    /**
     * Merged part by part; <code>null</code> removes the address.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Address> billingAddress() {
        return billingAddress.asOptional();
    }

    /**
     * One of the tenant's currencies (ISO 4217). Replaced only while the customer has no live
     * subscription, finalized invoice or credits in it; never removed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Merged by key: <code>null</code> removes a property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * The billing email.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> email() {
        return email.asOptional();
    }

    /**
     * The integrator's own id, unique per tenant; <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalId() {
        return externalId.asOptional();
    }

    /**
     * The person's given name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> firstName() {
        return firstName.asOptional();
    }

    /**
     * Merged field by field; <code>emails</code> and <code>preferred_locales</code> are replaced.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomerInvoicingInput> invoicing() {
        return invoicing.asOptional();
    }

    /**
     * The person's family name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastName() {
        return lastName.asOptional();
    }

    /**
     * A company's name, 1 to 255 characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The customer's phone number.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phone() {
        return phone.asOptional();
    }

    /**
     * Merged field by field; <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ShippingAddress> shippingAddress() {
        return shippingAddress.asOptional();
    }

    /**
     * Merged field by field; <code>custom_rates</code> is replaced.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomerTaxInput> tax() {
        return tax.asOptional();
    }

    /**
     * A company or a person.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomerKind> type() {
        return type.asOptional();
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
        UpdateCustomer that = (UpdateCustomer) o;
        return Objects.equals(acquisition, that.acquisition)
                && Objects.equals(billingAddress, that.billingAddress)
                && Objects.equals(currency, that.currency)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(email, that.email)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(firstName, that.firstName)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(lastName, that.lastName)
                && Objects.equals(name, that.name)
                && Objects.equals(phone, that.phone)
                && Objects.equals(shippingAddress, that.shippingAddress)
                && Objects.equals(tax, that.tax)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                acquisition,
                billingAddress,
                currency,
                customProperties,
                email,
                externalId,
                firstName,
                invoicing,
                lastName,
                name,
                phone,
                shippingAddress,
                tax,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCustomer{"
                + "acquisition="
                + acquisition
                + ", billingAddress="
                + billingAddress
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
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateCustomer}. */
    public static final class Builder {
        private JsonField<Acquisition> acquisition = JsonField.missing();
        private JsonField<Address> billingAddress = JsonField.missing();
        private JsonField<String> currency = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private JsonField<String> email = JsonField.missing();
        private JsonField<String> externalId = JsonField.missing();
        private JsonField<String> firstName = JsonField.missing();
        private JsonField<CustomerInvoicingInput> invoicing = JsonField.missing();
        private JsonField<String> lastName = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> phone = JsonField.missing();
        private JsonField<ShippingAddress> shippingAddress = JsonField.missing();
        private JsonField<CustomerTaxInput> tax = JsonField.missing();
        private JsonField<CustomerKind> type = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Recorded as on create: a first touch already recorded is kept.
         *
         * @param acquisition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acquisition(Acquisition acquisition) {
            this.acquisition = JsonField.ofNullable(acquisition);
            return this;
        }

        /**
         * Merged part by part; <code>null</code> removes the address.
         *
         * @param billingAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingAddress(Address billingAddress) {
            this.billingAddress = JsonField.ofNullable(billingAddress);
            return this;
        }

        /**
         * One of the tenant's currencies (ISO 4217). Replaced only while the customer has no live
         * subscription, finalized invoice or credits in it; never removed.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Merged by key: <code>null</code> removes a property.
         *
         * @param customProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = JsonField.ofNullable(Utils.mutableMap(customProperties));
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
            Map<String, Object> items = this.customProperties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.customProperties = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The billing email.
         *
         * @param email the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder email(String email) {
            this.email = JsonField.ofNullable(email);
            return this;
        }

        /**
         * The integrator's own id, unique per tenant; <code>null</code> removes it.
         *
         * @param externalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = JsonField.ofNullable(externalId);
            return this;
        }

        /**
         * The person's given name.
         *
         * @param firstName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstName(String firstName) {
            this.firstName = JsonField.ofNullable(firstName);
            return this;
        }

        /**
         * Merged field by field; <code>emails</code> and <code>preferred_locales</code> are
         * replaced.
         *
         * @param invoicing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invoicing(CustomerInvoicingInput invoicing) {
            this.invoicing = JsonField.ofNullable(invoicing);
            return this;
        }

        /**
         * The person's family name.
         *
         * @param lastName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastName(String lastName) {
            this.lastName = JsonField.ofNullable(lastName);
            return this;
        }

        /**
         * A company's name, 1 to 255 characters.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The customer's phone number.
         *
         * @param phone the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phone(String phone) {
            this.phone = JsonField.ofNullable(phone);
            return this;
        }

        /**
         * Merged field by field; <code>null</code> removes it.
         *
         * @param shippingAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder shippingAddress(ShippingAddress shippingAddress) {
            this.shippingAddress = JsonField.ofNullable(shippingAddress);
            return this;
        }

        /**
         * Merged field by field; <code>custom_rates</code> is replaced.
         *
         * @param tax the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tax(CustomerTaxInput tax) {
            this.tax = JsonField.ofNullable(tax);
            return this;
        }

        /**
         * A company or a person.
         *
         * @param type the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder type(CustomerKind type) {
            this.type = JsonField.ofNullable(type);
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
         * The {@code UpdateCustomer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCustomer build() {
            return new UpdateCustomer(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCustomer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateCustomer fromJson(String json) {
        return Utils.parse(json, UpdateCustomer.class);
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
