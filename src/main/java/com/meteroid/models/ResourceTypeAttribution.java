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
 * The subscriptions for a resource of <code>resource_type</code> bill the usage of the events
 * naming it; the customer's bill the rest.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceTypeAttribution {
    @JsonProperty("property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> property = JsonField.missing();

    @JsonProperty("resource_type")
    private String resourceType;

    @JsonProperty("type")
    private String type = "resource_type";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceTypeAttribution() {}

    private ResourceTypeAttribution(Builder builder) {
        this.property = builder.property;
        this.resourceType = builder.resourceType;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceTypeAttribution}.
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
        builder.property = property;
        builder.resourceType = resourceType;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The event property holding the resource's key; none: the type's keys.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> property() {
        return property.asOptional();
    }

    /**
     * The resource type, by code (id or code on input).
     *
     * @return the value, never null
     */
    public String resourceType() {
        return Utils.required(resourceType, "resource_type");
    }

    /**
     * <code>resource_type</code>: names this variant of <code>AttributedTo</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        ResourceTypeAttribution that = (ResourceTypeAttribution) o;
        return Objects.equals(property, that.property)
                && Objects.equals(resourceType, that.resourceType)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(property, resourceType, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceTypeAttribution{"
                + "property="
                + property
                + ", resourceType="
                + resourceType
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ResourceTypeAttribution}. */
    public static final class Builder {
        private JsonField<String> property = JsonField.missing();
        private String resourceType;
        private String type = "resource_type";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The event property holding the resource's key; none: the type's keys.
         *
         * @param property the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder property(String property) {
            this.property = JsonField.ofNullable(property);
            return this;
        }

        /**
         * The resource type, by code (id or code on input).
         *
         * @param resourceType the value
         * @return this builder
         */
        public Builder resourceType(String resourceType) {
            this.resourceType = resourceType;
            return this;
        }

        /**
         * <code>resource_type</code>: names this variant of <code>AttributedTo</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code ResourceTypeAttribution}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceTypeAttribution build() {
            Utils.checkRequired(resourceType, "resource_type");
            Utils.checkRequired(type, "type");
            return new ResourceTypeAttribution(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceTypeAttribution}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ResourceTypeAttribution fromJson(String json) {
        return Utils.parse(json, ResourceTypeAttribution.class);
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
