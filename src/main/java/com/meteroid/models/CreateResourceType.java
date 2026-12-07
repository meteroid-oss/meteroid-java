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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A resource type to create.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateResourceType {
    @JsonProperty("attributes")
    private Map<String, List<String>> attributes;

    @JsonProperty("code")
    private String code;

    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("name")
    private String name;

    @JsonProperty("plural_name")
    private String pluralName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateResourceType() {}

    private CreateResourceType(Builder builder) {
        this.attributes = Utils.copyMap(builder.attributes);
        this.code = builder.code;
        this.keys = Utils.copyList(builder.keys);
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateResourceType}.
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
        builder.attributes = Utils.mutableMap(attributes);
        builder.code = code;
        builder.keys = Utils.mutableList(keys);
        builder.name = name;
        builder.pluralName = pluralName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Each attribute with its closed list of values; none when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, List<String>>> attributes() {
        return Optional.ofNullable(attributes);
    }

    /**
     * Lowercase letters, digits and underscores (<code>site</code>); immutable.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * At least one, the canonical first (<code>["site_id", "website_id"]</code>). A key another
     * type holds is <code>409 code_taken</code> at <code>/keys</code>.
     *
     * @return the value, never null
     */
    public List<String> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * What one is called (<code>Site</code>), 1 to 255 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * What several are called (<code>Sites</code>).
     *
     * @return the value, never null
     */
    public String pluralName() {
        return Utils.required(pluralName, "plural_name");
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
        CreateResourceType that = (CreateResourceType) o;
        return Objects.equals(attributes, that.attributes)
                && Objects.equals(code, that.code)
                && Objects.equals(keys, that.keys)
                && Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributes, code, keys, name, pluralName, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateResourceType{"
                + "attributes="
                + attributes
                + ", code="
                + code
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

    /** Builds {@link CreateResourceType}. */
    public static final class Builder {
        private Map<String, List<String>> attributes;
        private String code;
        private List<String> keys;
        private String name;
        private String pluralName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Each attribute with its closed list of values; none when left out.
         *
         * @param attributes the value
         * @return this builder
         */
        public Builder attributes(Map<String, List<String>> attributes) {
            this.attributes = Utils.mutableMap(attributes);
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
            if (this.attributes == null) {
                this.attributes = new LinkedHashMap<>();
            }
            this.attributes.put(key, item);
            return this;
        }

        /**
         * Lowercase letters, digits and underscores (<code>site</code>); immutable.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * At least one, the canonical first (<code>["site_id", "website_id"]</code>). A key another
         * type holds is <code>409 code_taken</code> at <code>/keys</code>.
         *
         * @param keys the value
         * @return this builder
         */
        public Builder keys(List<String> keys) {
            this.keys = Utils.mutableList(keys);
            return this;
        }

        /**
         * Adds an item to {@code keys}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addKeysItem(String item) {
            if (this.keys == null) {
                this.keys = new ArrayList<>();
            }
            this.keys.add(item);
            return this;
        }

        /**
         * What one is called (<code>Site</code>), 1 to 255 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * What several are called (<code>Sites</code>).
         *
         * @param pluralName the value
         * @return this builder
         */
        public Builder pluralName(String pluralName) {
            this.pluralName = pluralName;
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
         * The {@code CreateResourceType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateResourceType build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(pluralName, "plural_name");
            return new CreateResourceType(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateResourceType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateResourceType fromJson(String json) {
        return Utils.parse(json, CreateResourceType.class);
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
