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
 * A subscription including the feature at the level, with the value its rows give there.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DecidingCandidate {
    @JsonProperty("resource")
    private LevelResource resource;

    @JsonProperty("subscription")
    private SubscriptionRef subscription;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DecidingCandidate() {}

    private DecidingCandidate(Builder builder) {
        this.resource = builder.resource;
        this.subscription = builder.subscription;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DecidingCandidate}.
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
        builder.resource = resource;
        builder.subscription = subscription;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The resource it is for; absent for a subscription of the customer as a whole.
     *
     * @return the value, empty when unset
     */
    public Optional<LevelResource> resource() {
        return Optional.ofNullable(resource);
    }

    /**
     * The {@code subscription} property.
     *
     * @return the value, never null
     */
    public SubscriptionRef subscription() {
        return Utils.required(subscription, "subscription");
    }

    /**
     * The {@code value} property.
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
        DecidingCandidate that = (DecidingCandidate) o;
        return Objects.equals(resource, that.resource)
                && Objects.equals(subscription, that.subscription)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(resource, subscription, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "DecidingCandidate{"
                + "resource="
                + resource
                + ", subscription="
                + subscription
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DecidingCandidate}. */
    public static final class Builder {
        private LevelResource resource;
        private SubscriptionRef subscription;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The resource it is for; absent for a subscription of the customer as a whole.
         *
         * @param resource the value
         * @return this builder
         */
        public Builder resource(LevelResource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * The {@code subscription} property.
         *
         * @param subscription the value
         * @return this builder
         */
        public Builder subscription(SubscriptionRef subscription) {
            this.subscription = subscription;
            return this;
        }

        /**
         * The {@code value} property.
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
         * The {@code DecidingCandidate}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DecidingCandidate build() {
            Utils.checkRequired(subscription, "subscription");
            return new DecidingCandidate(this);
        }
    }

    /**
     * Parse {@code json} as {@code DecidingCandidate}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static DecidingCandidate fromJson(String json) {
        return Utils.parse(json, DecidingCandidate.class);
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
