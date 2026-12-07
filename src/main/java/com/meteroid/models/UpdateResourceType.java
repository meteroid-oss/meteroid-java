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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch: a field left out is unchanged; the lists replace. No field can be cleared.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateResourceType {
    @JsonProperty("attributes")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, List<String>>> attributes = JsonField.missing();

    @JsonProperty("keys")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> keys = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("plural_name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> pluralName = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateResourceType() {}

    private UpdateResourceType(Builder builder) {
        this.attributes = builder.attributes.map(Utils::copyMap);
        this.keys = builder.keys.map(Utils::copyList);
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateResourceType}.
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
        builder.attributes = attributes.map(Utils::mutableMap);
        builder.keys = keys.map(Utils::mutableList);
        builder.name = name;
        builder.pluralName = pluralName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Removing a value a resource or a row's condition uses is refused, the uses listed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, List<String>>> attributes() {
        return attributes.asOptional();
    }

    /**
     * The same clash check as on create; refused while a subscription for one of the type's
     * resources prices a metric.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> keys() {
        return keys.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code plural_name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> pluralName() {
        return pluralName.asOptional();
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
        UpdateResourceType that = (UpdateResourceType) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(keys, that.keys)
                && Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributes, keys, name, pluralName, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateResourceType{"
                + "attributes="
                + attributes
                + ", keys="
                + keys
                + ", name="
                + name
                + ", pluralName="
                + pluralName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateResourceType}. */
    public static final class Builder {
        private JsonField<Map<String, List<String>>> attributes = JsonField.missing();
        private JsonField<List<String>> keys = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> pluralName = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Removing a value a resource or a row's condition uses is refused, the uses listed.
         *
         * @param attributes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributes(Map<String, List<String>> attributes) {
            this.attributes = JsonField.ofNullable(Utils.mutableMap(attributes));
            return this;
        }

        /**
         * Puts an entry in {@code attributes}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putAttributesItem(String key, List<String> item) {
            Map<String, List<String>> items = this.attributes.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.attributes = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * The same clash check as on create; refused while a subscription for one of the type's
         * resources prices a metric.
         *
         * @param keys the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = JsonField.ofNullable(Utils.mutableList(keys));
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            List<String> items = this.keys.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.keys = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code plural_name} property.
         *
         * @param pluralName the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder pluralName(String pluralName) {
            this.pluralName = JsonField.ofNullable(pluralName);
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
         * The {@code UpdateResourceType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateResourceType build() {
            return new UpdateResourceType(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateResourceType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateResourceType fromJson(String json) {
        return Utils.parse(json, UpdateResourceType.class);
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
