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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch: a field left out is unchanged, <code>null</code> clears it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateSubscription {
    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("end_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> endDate = JsonField.missing();

    @JsonProperty("entitlement_overrides")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EntitlementInput>> entitlementOverrides = JsonField.missing();

    @JsonProperty("external_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> externalId = JsonField.missing();

    @JsonProperty("invoicing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<InvoicingPatch> invoicing = JsonField.missing();

    @JsonProperty("payment_methods")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<PaymentMethods> paymentMethods = JsonField.missing();

    @JsonProperty("resource")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ResourceName> resource = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateSubscription() {}

    private UpdateSubscription(Builder builder) {
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.endDate = builder.endDate;
        this.entitlementOverrides = builder.entitlementOverrides.map(Utils::copyList);
        this.externalId = builder.externalId;
        this.invoicing = builder.invoicing;
        this.paymentMethods = builder.paymentMethods;
        this.resource = builder.resource;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateSubscription}.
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
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.endDate = endDate;
        builder.entitlementOverrides = entitlementOverrides.map(Utils::mutableList);
        builder.externalId = externalId;
        builder.invoicing = invoicing;
        builder.paymentMethods = paymentMethods;
        builder.resource = resource;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Merged into the subscription's, validated against the tenant's custom property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * The day it stops renewing and completes; <code>null</code>: it renews until cancelled. Only
     * what is not billed yet moves: a date after today that cuts no period already billed (a date
     * inside one is a cancellation on that date: <code>POST …/cancel</code>). Refused while a
     * cancellation is scheduled, or a change on or after the date.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> endDate() {
        return endDate.asOptional();
    }

    /**
     * The subscription's own entitlement rows, written whole (<code>set</code> only): a row read
     * back the same keeps its id and history, one changed gets a successor, one left out is
     * revoked. <code>[]</code> revokes them all.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EntitlementInput>> entitlementOverrides() {
        return entitlementOverrides.asOptional();
    }

    /**
     * The integrator's own id, unique per tenant; <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> externalId() {
        return externalId.asOptional();
    }

    /**
     * Its invoicing terms from now on, merged field by field.
     *
     * @return the value, empty when unset or null
     */
    public Optional<InvoicingPatch> invoicing() {
        return invoicing.asOptional();
    }

    /**
     * How its invoices are paid from now on, replaced whole; <code>null</code>: as its invoicing
     * entity offers.
     *
     * @return the value, empty when unset or null
     */
    public Optional<PaymentMethods> paymentMethods() {
        return paymentMethods.asOptional();
    }

    /**
     * A stored resource of the customer to subscribe for, <code>{"id": …}</code> or <code>
     * {"type": …, "key": …}</code>; <code>null</code>: the whole customer. Only before the
     * subscription is active.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ResourceName> resource() {
        return resource.asOptional();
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
        UpdateSubscription that = (UpdateSubscription) o;
        return Objects.equals(customProperties, that.customProperties)
                && Objects.equals(endDate, that.endDate)
                && Objects.equals(entitlementOverrides, that.entitlementOverrides)
                && Objects.equals(externalId, that.externalId)
                && Objects.equals(invoicing, that.invoicing)
                && Objects.equals(paymentMethods, that.paymentMethods)
                && Objects.equals(resource, that.resource)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customProperties,
                endDate,
                entitlementOverrides,
                externalId,
                invoicing,
                paymentMethods,
                resource,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateSubscription{"
                + "customProperties="
                + customProperties
                + ", endDate="
                + endDate
                + ", entitlementOverrides="
                + entitlementOverrides
                + ", externalId="
                + externalId
                + ", invoicing="
                + invoicing
                + ", paymentMethods="
                + paymentMethods
                + ", resource="
                + resource
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateSubscription}. */
    public static final class Builder {
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private JsonField<LocalDate> endDate = JsonField.missing();
        private JsonField<List<EntitlementInput>> entitlementOverrides = JsonField.missing();
        private JsonField<String> externalId = JsonField.missing();
        private JsonField<InvoicingPatch> invoicing = JsonField.missing();
        private JsonField<PaymentMethods> paymentMethods = JsonField.missing();
        private JsonField<ResourceName> resource = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Merged into the subscription's, validated against the tenant's custom property
         * definitions.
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
         * The day it stops renewing and completes; <code>null</code>: it renews until cancelled.
         * Only what is not billed yet moves: a date after today that cuts no period already billed
         * (a date inside one is a cancellation on that date: <code>POST …/cancel</code>). Refused
         * while a cancellation is scheduled, or a change on or after the date.
         *
         * @param endDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder endDate(LocalDate endDate) {
            this.endDate = JsonField.ofNullable(endDate);
            return this;
        }

        /**
         * The subscription's own entitlement rows, written whole (<code>set</code> only): a row
         * read back the same keeps its id and history, one changed gets a successor, one left out
         * is revoked. <code>[]</code> revokes them all.
         *
         * @param entitlementOverrides the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlementOverrides(List<EntitlementInput> entitlementOverrides) {
            this.entitlementOverrides =
                    JsonField.ofNullable(Utils.mutableList(entitlementOverrides));
            return this;
        }

        /**
         * Adds an item to {@code entitlement_overrides}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementOverridesItem(EntitlementInput item) {
            List<EntitlementInput> items = this.entitlementOverrides.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.entitlementOverrides = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The integrator's own id, unique per tenant; <code>null</code> clears it.
         *
         * @param externalId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder externalId(String externalId) {
            this.externalId = JsonField.ofNullable(externalId);
            return this;
        }

        /**
         * Its invoicing terms from now on, merged field by field.
         *
         * @param invoicing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder invoicing(InvoicingPatch invoicing) {
            this.invoicing = JsonField.ofNullable(invoicing);
            return this;
        }

        /**
         * How its invoices are paid from now on, replaced whole; <code>null</code>: as its
         * invoicing entity offers.
         *
         * @param paymentMethods the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder paymentMethods(PaymentMethods paymentMethods) {
            this.paymentMethods = JsonField.ofNullable(paymentMethods);
            return this;
        }

        /**
         * A stored resource of the customer to subscribe for, <code>{"id": …}</code> or <code>
         * {"type": …, "key": …}</code>; <code>null</code>: the whole customer. Only before the
         * subscription is active.
         *
         * @param resource the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resource(ResourceName resource) {
            this.resource = JsonField.ofNullable(resource);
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
         * The {@code UpdateSubscription}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateSubscription build() {
            return new UpdateSubscription(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateSubscription}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateSubscription fromJson(String json) {
        return Utils.parse(json, UpdateSubscription.class);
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
