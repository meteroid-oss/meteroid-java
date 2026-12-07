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
 * A custom property: the key a resource's <code>custom_properties</code> holds its value under, and
 * what that value may be.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomPropertyDefinition {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    private OffsetDateTime archivedAt;

    @JsonProperty("config")
    private CustomPropertyConfig config;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("default_value")
    private Object defaultValue;

    @JsonProperty("description")
    private String description;

    @JsonProperty("display_order")
    private Integer displayOrder;

    @JsonProperty("entity_type")
    private CustomPropertyEntity entityType;

    @JsonProperty("id")
    private String id;

    @JsonProperty("key")
    private String key;

    @JsonProperty("name")
    private String name;

    @JsonProperty("required")
    private Boolean required;

    @JsonProperty("type")
    private CustomPropertyType type;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomPropertyDefinition() {}

    private CustomPropertyDefinition(Builder builder) {
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.config = builder.config;
        this.createdAt = builder.createdAt;
        this.defaultValue = builder.defaultValue;
        this.description = builder.description;
        this.displayOrder = builder.displayOrder;
        this.entityType = builder.entityType;
        this.id = builder.id;
        this.key = builder.key;
        this.name = builder.name;
        this.required = builder.required;
        this.type = builder.type;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomPropertyDefinition}.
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
        builder.config = config;
        builder.createdAt = createdAt;
        builder.defaultValue = defaultValue;
        builder.description = description;
        builder.displayOrder = displayOrder;
        builder.entityType = entityType;
        builder.id = id;
        builder.key = key;
        builder.name = name;
        builder.required = required;
        builder.type = type;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Archived: no longer checked on writes; the values held are kept.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * When it was archived; absent on a live definition.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * What a value is checked against, beside its type.
     *
     * @return the value, never null
     */
    public CustomPropertyConfig config() {
        return Utils.required(config, "config");
    }

    /**
     * When it was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The value a resource created without one gets.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> defaultValue() {
        return Optional.ofNullable(defaultValue);
    }

    /**
     * What the property is for.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * Where the dashboard shows it, lowest first.
     *
     * @return the value, never null
     */
    public Integer displayOrder() {
        return Utils.required(displayOrder, "display_order");
    }

    /**
     * The resource it applies to; immutable.
     *
     * @return the value, never null
     */
    public CustomPropertyEntity entityType() {
        return Utils.required(entityType, "entity_type");
    }

    /**
     * The definition's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Unique among the live definitions of its entity type, immutable.
     *
     * @return the value, never null
     */
    public String key() {
        return Utils.required(key, "key");
    }

    /**
     * The property's name, as the dashboard shows it.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * A resource of its type is refused without a value.
     *
     * @return the value, never null
     */
    public Boolean required() {
        return Utils.required(required, "required");
    }

    /**
     * Immutable.
     *
     * @return the value, never null
     */
    public CustomPropertyType type() {
        return Utils.required(type, "type");
    }

    /**
     * When it last changed; absent when it never did.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAt() {
        return Optional.ofNullable(updatedAt);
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
        CustomPropertyDefinition that = (CustomPropertyDefinition) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(config, that.config)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(defaultValue, that.defaultValue)
                && Objects.equals(description, that.description)
                && Objects.equals(displayOrder, that.displayOrder)
                && Objects.equals(entityType, that.entityType)
                && Objects.equals(id, that.id)
                && Objects.equals(key, that.key)
                && Objects.equals(name, that.name)
                && Objects.equals(required, that.required)
                && Objects.equals(type, that.type)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                archivedAt,
                config,
                createdAt,
                defaultValue,
                description,
                displayOrder,
                entityType,
                id,
                key,
                name,
                required,
                type,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomPropertyDefinition{"
                + "archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", config="
                + config
                + ", createdAt="
                + createdAt
                + ", defaultValue="
                + defaultValue
                + ", description="
                + description
                + ", displayOrder="
                + displayOrder
                + ", entityType="
                + entityType
                + ", id="
                + id
                + ", key="
                + key
                + ", name="
                + name
                + ", required="
                + required
                + ", type="
                + type
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomPropertyDefinition}. */
    public static final class Builder {
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private CustomPropertyConfig config;
        private OffsetDateTime createdAt;
        private Object defaultValue;
        private String description;
        private Integer displayOrder;
        private CustomPropertyEntity entityType;
        private String id;
        private String key;
        private String name;
        private Boolean required;
        private CustomPropertyType type;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Archived: no longer checked on writes; the values held are kept.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * When it was archived; absent on a live definition.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * What a value is checked against, beside its type.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(CustomPropertyConfig config) {
            this.config = config;
            return this;
        }

        /**
         * When it was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The value a resource created without one gets.
         *
         * @param defaultValue the value
         * @return this builder
         */
        public Builder defaultValue(Object defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        /**
         * What the property is for.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Where the dashboard shows it, lowest first.
         *
         * @param displayOrder the value
         * @return this builder
         */
        public Builder displayOrder(Integer displayOrder) {
            this.displayOrder = displayOrder;
            return this;
        }

        /**
         * The resource it applies to; immutable.
         *
         * @param entityType the value
         * @return this builder
         */
        public Builder entityType(CustomPropertyEntity entityType) {
            this.entityType = entityType;
            return this;
        }

        /**
         * The resource it applies to; immutable.
         *
         * @param entityType the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder entityType(String entityType) {
            return entityType(CustomPropertyEntity.of(entityType));
        }

        /**
         * The definition's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Unique among the live definitions of its entity type, immutable.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
            return this;
        }

        /**
         * The property's name, as the dashboard shows it.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * A resource of its type is refused without a value.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = required;
            return this;
        }

        /**
         * Immutable.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CustomPropertyType type) {
            this.type = type;
            return this;
        }

        /**
         * Immutable.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CustomPropertyType.of(type));
        }

        /**
         * When it last changed; absent when it never did.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code CustomPropertyDefinition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomPropertyDefinition build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(config, "config");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(displayOrder, "display_order");
            Utils.checkRequired(entityType, "entity_type");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(required, "required");
            Utils.checkRequired(type, "type");
            return new CustomPropertyDefinition(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomPropertyDefinition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomPropertyDefinition fromJson(String json) {
        return Utils.parse(json, CustomPropertyDefinition.class);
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
