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
 * A customer or resource override with an end ends within a week (<code>
 * entitlement.override_ending_soon</code>) or has ended (<code>entitlement.override_ended</code>),
 * once per end.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OverrideEndingEventData {
    @JsonProperty("customer")
    private CustomerRef customer;

    @JsonProperty("effect")
    private String effect;

    @JsonProperty("entitlement_override")
    private String entitlementOverride;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("reason")
    private String reason;

    @JsonProperty("resource")
    private String resource;

    @JsonProperty("valid_until")
    private OffsetDateTime validUntil;

    @JsonProperty("value")
    private Map<String, Object> value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OverrideEndingEventData() {}

    private OverrideEndingEventData(Builder builder) {
        this.customer = builder.customer;
        this.effect = builder.effect;
        this.entitlementOverride = builder.entitlementOverride;
        this.feature = builder.feature;
        this.reason = builder.reason;
        this.resource = builder.resource;
        this.validUntil = builder.validUntil;
        this.value = Utils.copyMap(builder.value);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OverrideEndingEventData}.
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
        builder.customer = customer;
        builder.effect = effect;
        builder.entitlementOverride = entitlementOverride;
        builder.feature = feature;
        builder.reason = reason;
        builder.resource = resource;
        builder.validUntil = validUntil;
        builder.value = Utils.mutableMap(value);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code customer} property.
     *
     * @return the value, never null
     */
    public CustomerRef customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public String effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The override, as <code>/customers/{id}/entitlement-overrides/{id}</code> names it across its
     * edits.
     *
     * @return the value, never null
     */
    public String entitlementOverride() {
        return Utils.required(entitlementOverride, "entitlement_override");
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The {@code reason} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> reason() {
        return Optional.ofNullable(reason);
    }

    /**
     * The stored resource it overrides; absent for the whole customer.
     *
     * @return the value, empty when unset
     */
    public Optional<String> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * The {@code valid_until} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime validUntil() {
        return Utils.required(validUntil, "valid_until");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, never null
     */
    public Map<String, Object> value() {
        return Utils.required(value, "value");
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
        OverrideEndingEventData that = (OverrideEndingEventData) o;
        return Objects.equals(customer, that.customer)
                && Objects.equals(effect, that.effect)
                && Objects.equals(entitlementOverride, that.entitlementOverride)
                && Objects.equals(feature, that.feature)
                && Objects.equals(reason, that.reason)
                && Objects.equals(resource, that.resource)
                && Objects.equals(validUntil, that.validUntil)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                customer,
                effect,
                entitlementOverride,
                feature,
                reason,
                resource,
                validUntil,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OverrideEndingEventData{"
                + "customer="
                + customer
                + ", effect="
                + effect
                + ", entitlementOverride="
                + entitlementOverride
                + ", feature="
                + feature
                + ", reason="
                + reason
                + ", resource="
                + resource
                + ", validUntil="
                + validUntil
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OverrideEndingEventData}. */
    public static final class Builder {
        private CustomerRef customer;
        private String effect;
        private String entitlementOverride;
        private FeatureRef feature;
        private String reason;
        private String resource;
        private OffsetDateTime validUntil;
        private Map<String, Object> value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code customer} property.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(CustomerRef customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(String effect) {
            this.effect = effect;
            return this;
        }

        /**
         * The override, as <code>/customers/{id}/entitlement-overrides/{id}</code> names it across
         * its edits.
         *
         * @param entitlementOverride the value
         * @return this builder
         */
        public Builder entitlementOverride(String entitlementOverride) {
            this.entitlementOverride = entitlementOverride;
            return this;
        }

        /**
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The {@code reason} property.
         *
         * @param reason the value
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * The stored resource it overrides; absent for the whole customer.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(String resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The {@code valid_until} property.
         *
         * @param validUntil the value
         * @return this builder
         */
        public Builder validUntil(OffsetDateTime validUntil) {
            this.validUntil = validUntil;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(Map<String, Object> value) {
            this.value = Utils.mutableMap(value);
            return this;
        }

        /**
         * Puts an entry in {@code value}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putValueItem(String key, Object item) {
            if (this.value == null) {
                this.value = new LinkedHashMap<>();
            }
            this.value.put(key, item);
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
         * The {@code OverrideEndingEventData}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OverrideEndingEventData build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(entitlementOverride, "entitlement_override");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(validUntil, "valid_until");
            Utils.checkRequired(value, "value");
            return new OverrideEndingEventData(this);
        }
    }

    /**
     * Parse {@code json} as {@code OverrideEndingEventData}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OverrideEndingEventData fromJson(String json) {
        return Utils.parse(json, OverrideEndingEventData.class);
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
