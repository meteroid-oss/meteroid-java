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
 * A customer as written: the body of <code>POST /customers</code>, and what a merge patch of <code>
 * PATCH /customers/{id_or_external_id}</code> applies to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCustomer {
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
    private CustomerInvoicingInput invoicing;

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

    @JsonProperty("signup")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SignupInput> signup = JsonField.missing();

    @JsonProperty("tax")
    private CustomerTaxInput tax;

    @JsonProperty("type")
    private CustomerKind type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCustomer() {}

    private CreateCustomer(Builder builder) {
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
        this.signup = builder.signup;
        this.tax = builder.tax;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCustomer}.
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
        builder.signup = signup;
        builder.tax = tax;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where the customer came from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Acquisition> acquisition() {
        return acquisition.asOptional();
    }

    /**
     * The address printed on its invoices; an individual needs one with a <code>country</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Address> billingAddress() {
        return billingAddress.asOptional();
    }

    /**
     * One of the tenant's currencies (ISO 4217), read in upper case. Omitted: the customer's first
     * subscription, invoice or wallet credit sets it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * Values of the tenant's customer properties, by key, checked against their definitions (<code>
     * GET /custom-property-definitions</code>).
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
     * The integrator's own id, unique per tenant (<code>409 code_taken</code> when another customer
     * has it), which paths then take. 1 to 255 bytes, never starting like a customer id (<code>cus_
     * </code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalId() {
        return externalId.asOptional();
    }

    /**
     * The person's given name; required, with <code>last_name</code>, for an individual.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> firstName() {
        return firstName.asOptional();
    }

    /**
     * How its invoices are issued and sent; the tenant's default invoicing entity when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<CustomerInvoicingInput> invoicing() {
        return Optional.ofNullable(invoicing);
    }

    /**
     * The person's family name; required, with <code>first_name</code>, for an individual.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> lastName() {
        return lastName.asOptional();
    }

    /**
     * Required for a company, 1 to 255 characters; a person's is made of <code>first_name</code>
     * and <code>last_name</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The customer's phone number, kept as written.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> phone() {
        return phone.asOptional();
    }

    /**
     * Where goods are shipped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ShippingAddress> shippingAddress() {
        return shippingAddress.asOptional();
    }

    /**
     * On creation only: subscribes the customer to a product family's sign-up plan, both written or
     * neither. Needs the portal self-service feature, and a restricted key the subscriptions write
     * permission as well.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SignupInput> signup() {
        return signup.asOptional();
    }

    /**
     * How the customer is taxed; taxable, with no identifier, when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<CustomerTaxInput> tax() {
        return Optional.ofNullable(tax);
    }

    /**
     * A company or a person; <code>company</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<CustomerKind> type() {
        return Optional.ofNullable(type);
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
        CreateCustomer that = (CreateCustomer) o;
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
                && Objects.equals(signup, that.signup)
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
                signup,
                tax,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCustomer{"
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
                + ", signup="
                + signup
                + ", tax="
                + tax
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCustomer}. */
    public static final class Builder {
        private JsonField<Acquisition> acquisition = JsonField.missing();
        private JsonField<Address> billingAddress = JsonField.missing();
        private JsonField<String> currency = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private JsonField<String> email = JsonField.missing();
        private JsonField<String> externalId = JsonField.missing();
        private JsonField<String> firstName = JsonField.missing();
        private CustomerInvoicingInput invoicing;
        private JsonField<String> lastName = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> phone = JsonField.missing();
        private JsonField<ShippingAddress> shippingAddress = JsonField.missing();
        private JsonField<SignupInput> signup = JsonField.missing();
        private CustomerTaxInput tax;
        private CustomerKind type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where the customer came from.
         *
         * @param acquisition the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder acquisition(Acquisition acquisition) {
            this.acquisition = JsonField.ofNullable(acquisition);
            return this;
        }

        /**
         * The address printed on its invoices; an individual needs one with a <code>country</code>.
         *
         * @param billingAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingAddress(Address billingAddress) {
            this.billingAddress = JsonField.ofNullable(billingAddress);
            return this;
        }

        /**
         * One of the tenant's currencies (ISO 4217), read in upper case. Omitted: the customer's
         * first subscription, invoice or wallet credit sets it.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * Values of the tenant's customer properties, by key, checked against their definitions (
         * <code>GET /custom-property-definitions</code>).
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
         * The integrator's own id, unique per tenant (<code>409 code_taken</code> when another
         * customer has it), which paths then take. 1 to 255 bytes, never starting like a customer
         * id (<code>cus_</code>).
         *
         * @param externalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = JsonField.ofNullable(externalId);
            return this;
        }

        /**
         * The person's given name; required, with <code>last_name</code>, for an individual.
         *
         * @param firstName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder firstName(String firstName) {
            this.firstName = JsonField.ofNullable(firstName);
            return this;
        }

        /**
         * How its invoices are issued and sent; the tenant's default invoicing entity when left
         * out.
         *
         * @param invoicing the value
         * @return this builder
         */
        public Builder invoicing(CustomerInvoicingInput invoicing) {
            this.invoicing = invoicing;
            return this;
        }

        /**
         * The person's family name; required, with <code>first_name</code>, for an individual.
         *
         * @param lastName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastName(String lastName) {
            this.lastName = JsonField.ofNullable(lastName);
            return this;
        }

        /**
         * Required for a company, 1 to 255 characters; a person's is made of <code>first_name
         * </code> and <code>last_name</code>.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The customer's phone number, kept as written.
         *
         * @param phone the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phone(String phone) {
            this.phone = JsonField.ofNullable(phone);
            return this;
        }

        /**
         * Where goods are shipped.
         *
         * @param shippingAddress the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder shippingAddress(ShippingAddress shippingAddress) {
            this.shippingAddress = JsonField.ofNullable(shippingAddress);
            return this;
        }

        /**
         * On creation only: subscribes the customer to a product family's sign-up plan, both
         * written or neither. Needs the portal self-service feature, and a restricted key the
         * subscriptions write permission as well.
         *
         * @param signup the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder signup(SignupInput signup) {
            this.signup = JsonField.ofNullable(signup);
            return this;
        }

        /**
         * How the customer is taxed; taxable, with no identifier, when left out.
         *
         * @param tax the value
         * @return this builder
         */
        public Builder tax(CustomerTaxInput tax) {
            this.tax = tax;
            return this;
        }

        /**
         * A company or a person; <code>company</code> by default.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CustomerKind type) {
            this.type = type;
            return this;
        }

        /**
         * A company or a person; <code>company</code> by default.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CustomerKind.of(type));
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
         * The {@code CreateCustomer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCustomer build() {
            return new CreateCustomer(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCustomer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCustomer fromJson(String json) {
        return Utils.parse(json, CreateCustomer.class);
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
