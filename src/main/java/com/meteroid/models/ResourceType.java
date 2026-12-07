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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a customer has several of (a site, a workspace): the keys identifying one, and the
 * attributes entitlement conditions read.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ResourceType {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    private OffsetDateTime archivedAt;

    @JsonProperty("attributes")
    private Map<String, List<String>> attributes;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private String id;

    @JsonProperty("keys")
    private List<String> keys;

    @JsonProperty("name")
    private String name;

    @JsonProperty("plural_name")
    private String pluralName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ResourceType() {}

    private ResourceType(Builder builder) {
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.attributes = Utils.copyMap(builder.attributes);
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.keys = Utils.copyList(builder.keys);
        this.name = builder.name;
        this.pluralName = builder.pluralName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ResourceType}.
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
        builder.archived = archived;
        builder.archivedAt = archivedAt;
        builder.attributes = Utils.mutableMap(attributes);
        builder.code = code;
        builder.createdAt = createdAt;
        builder.id = id;
        builder.keys = Utils.mutableList(keys);
        builder.name = name;
        builder.pluralName = pluralName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Archived: it still resolves in checks, and takes no new resource nor row.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * When it was archived; absent when it is not.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * Each attribute with its closed list of values.
     *
     * @return the value, never null
     */
    public Map<String, List<String>> attributes() {
        return Utils.required(attributes, "attributes");
    }

    /**
     * Immutable: conditions name attributes as <code></code>.&lt;attribute&gt;<code>, paths as
     * </code><code>=&lt;key&gt;</code>.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The identifying keys, the canonical one first, then its aliases.
     *
     * @return the value, never null
     */
    public List<String> keys() {
        return Utils.required(keys, "keys");
    }

    /**
     * What one is called (<code>Site</code>).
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
        ResourceType that = (ResourceType) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(attributes, that.attributes)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(keys, that.keys)
                && Objects.equals(name, that.name)
                && Objects.equals(pluralName, that.pluralName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                archivedAt,
                attributes,
                code,
                createdAt,
                id,
                keys,
                name,
                pluralName,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ResourceType{"
                + "archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", attributes="
                + attributes
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", id="
                + id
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

    /** Builds {@link ResourceType}. */
    public static final class Builder {
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private Map<String, List<String>> attributes;
        private String code;
        private OffsetDateTime createdAt;
        private String id;
        private List<String> keys;
        private String name;
        private String pluralName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Archived: it still resolves in checks, and takes no new resource nor row.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * When it was archived; absent when it is not.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * Each attribute with its closed list of values.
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
         * Immutable: conditions name attributes as <code></code>.&lt;attribute&gt;<code>, paths as
         * </code><code>=&lt;key&gt;</code>.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The identifying keys, the canonical one first, then its aliases.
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
         * What one is called (<code>Site</code>).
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
         * The {@code ResourceType}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ResourceType build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(attributes, "attributes");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(keys, "keys");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(pluralName, "plural_name");
            return new ResourceType(this);
        }
    }

    /**
     * Parse {@code json} as {@code ResourceType}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ResourceType fromJson(String json) {
        return Utils.parse(json, ResourceType.class);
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
