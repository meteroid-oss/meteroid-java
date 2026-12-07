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
 * What the change behind an <code>*.updated</code> event replaced, beside its <code>data</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviousAttributes {
    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviousAttributes() {}

    private PreviousAttributes(Builder builder) {
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviousAttributes}.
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
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The previous value of each custom property the change set, replaced or removed (<code>null
     * </code> where it was unset).
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, Object>> customProperties() {
        return Optional.ofNullable(customProperties);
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
        PreviousAttributes that = (PreviousAttributes) o;
        return Objects.equals(customProperties, that.customProperties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customProperties, additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviousAttributes{"
                + "customProperties="
                + customProperties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviousAttributes}. */
    public static final class Builder {
        private Map<String, Object> customProperties;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The previous value of each custom property the change set, replaced or removed (<code>
         * null</code> where it was unset).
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
         * The {@code PreviousAttributes}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviousAttributes build() {
            return new PreviousAttributes(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviousAttributes}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PreviousAttributes fromJson(String json) {
        return Utils.parse(json, PreviousAttributes.class);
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
