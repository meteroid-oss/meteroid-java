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
 * What this subscription's own rows grant on a level another subscription decides.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OwnGrant {
    @JsonProperty("deciding_plan_name")
    private String decidingPlanName;

    @JsonProperty("deciding_resource")
    private LevelResource decidingResource;

    @JsonProperty("deciding_subscription")
    private SubscriptionRef decidingSubscription;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OwnGrant() {}

    private OwnGrant(Builder builder) {
        this.decidingPlanName = builder.decidingPlanName;
        this.decidingResource = builder.decidingResource;
        this.decidingSubscription = builder.decidingSubscription;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OwnGrant}.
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
        builder.decidingPlanName = decidingPlanName;
        builder.decidingResource = decidingResource;
        builder.decidingSubscription = decidingSubscription;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The name of the deciding subscription's plan.
     *
     * @return the value, empty when unset
     */
    public Optional<String> decidingPlanName() {
        return Optional.ofNullable(decidingPlanName);
    }

    /**
     * The resource the deciding subscription is for; absent for a subscription of the customer as a
     * whole.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelResource> decidingResource() {
        return Optional.ofNullable(decidingResource);
    }

    /**
     * The {@code deciding_subscription} property.
     *
     * @return the value, never null
     */
    public SubscriptionRef decidingSubscription() {
        return Utils.required(decidingSubscription, "deciding_subscription");
    }

    /**
     * Absent when it includes the feature through its product alone.
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> value() {
        return Optional.ofNullable(value);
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
        OwnGrant that = (OwnGrant) o;
        return Objects.equals(decidingPlanName, that.decidingPlanName)
                && Objects.equals(decidingResource, that.decidingResource)
                && Objects.equals(decidingSubscription, that.decidingSubscription)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                decidingPlanName,
                decidingResource,
                decidingSubscription,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "OwnGrant{"
                + "decidingPlanName="
                + decidingPlanName
                + ", decidingResource="
                + decidingResource
                + ", decidingSubscription="
                + decidingSubscription
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link OwnGrant}. */
    public static final class Builder {
        private String decidingPlanName;
        private LevelResource decidingResource;
        private SubscriptionRef decidingSubscription;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The name of the deciding subscription's plan.
         *
         * @param decidingPlanName the value
         * @return this builder
         */
        public Builder decidingPlanName(String decidingPlanName) {
            this.decidingPlanName = decidingPlanName;
            return this;
        }

        /**
         * The resource the deciding subscription is for; absent for a subscription of the customer
         * as a whole.
         *
         * @param decidingResource the value
         * @return this builder
         */
        public Builder decidingResource(LevelResource decidingResource) {
            this.decidingResource = decidingResource;
            return this;
        }

        /**
         * The {@code deciding_subscription} property.
         *
         * @param decidingSubscription the value
         * @return this builder
         */
        public Builder decidingSubscription(SubscriptionRef decidingSubscription) {
            this.decidingSubscription = decidingSubscription;
            return this;
        }

        /**
         * Absent when it includes the feature through its product alone.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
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
         * The {@code OwnGrant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OwnGrant build() {
            Utils.checkRequired(decidingSubscription, "deciding_subscription");
            return new OwnGrant(this);
        }
    }

    /**
     * Parse {@code json} as {@code OwnGrant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OwnGrant fromJson(String json) {
        return Utils.parse(json, OwnGrant.class);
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
