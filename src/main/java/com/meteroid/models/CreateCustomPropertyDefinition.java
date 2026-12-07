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
 * A custom property to define.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateCustomPropertyDefinition {
    @JsonProperty("config")
    private CustomPropertyConfig config;

    @JsonProperty("default_value")
    private Object defaultValue;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_order")
    private Integer displayOrder;

    @JsonProperty("entity_type")
    private CustomPropertyEntity entityType;

    @JsonProperty("key")
    private String key;

    @JsonProperty("name")
    private String name;

    @JsonProperty("required")
    private Boolean required;

    @JsonProperty("type")
    private CustomPropertyType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateCustomPropertyDefinition() {}

    private CreateCustomPropertyDefinition(Builder builder) {
        this.config = builder.config;
        this.defaultValue = builder.defaultValue;
        this.description = builder.description;
        this.displayOrder = builder.displayOrder;
        this.entityType = builder.entityType;
        this.key = builder.key;
        this.name = builder.name;
        this.required = builder.required;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateCustomPropertyDefinition}.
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
        builder.config = config;
        builder.defaultValue = defaultValue;
        builder.description = description;
        builder.displayOrder = displayOrder;
        builder.entityType = entityType;
        builder.key = key;
        builder.name = name;
        builder.required = required;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * What a value is checked against, beside its type; only the fields of the type are read.
     *
     * @return the value, empty when unset
     */
    public Optional<CustomPropertyConfig> config() {
        return Optional.ofNullable(config);
    }

    /**
     * The value a resource created without one gets, of the property's type.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> defaultValue() {
        return Optional.ofNullable(defaultValue);
    }

    /**
     * What the property is for.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Where the dashboard shows it, lowest first; 0 by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> displayOrder() {
        return Optional.ofNullable(displayOrder);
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
     * Letters, digits and <code>_</code>, at most 128; immutable.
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
     * A resource of its type is refused without a value; <code>false</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> required() {
        return Optional.ofNullable(required);
    }

    /**
     * What its value is; immutable.
     *
     * @return the value, never null
     */
    public CustomPropertyType type() {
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
        CreateCustomPropertyDefinition that = (CreateCustomPropertyDefinition) o;
        return Objects.equals(config, that.config)
                && Objects.equals(defaultValue, that.defaultValue)
                && Objects.equals(description, that.description)
                && Objects.equals(displayOrder, that.displayOrder)
                && Objects.equals(entityType, that.entityType)
                && Objects.equals(key, that.key)
                && Objects.equals(name, that.name)
                && Objects.equals(required, that.required)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                defaultValue,
                description,
                displayOrder,
                entityType,
                key,
                name,
                required,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateCustomPropertyDefinition{"
                + "config="
                + config
                + ", defaultValue="
                + defaultValue
                + ", description="
                + description
                + ", displayOrder="
                + displayOrder
                + ", entityType="
                + entityType
                + ", key="
                + key
                + ", name="
                + name
                + ", required="
                + required
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateCustomPropertyDefinition}. */
    public static final class Builder {
        private CustomPropertyConfig config;
        private Object defaultValue;
        private JsonField<String> description = JsonField.missing();
        private Integer displayOrder;
        private CustomPropertyEntity entityType;
        private String key;
        private String name;
        private Boolean required;
        private CustomPropertyType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * What a value is checked against, beside its type; only the fields of the type are read.
         *
         * @param config the value
         * @return this builder
         */
        public Builder config(CustomPropertyConfig config) {
            this.config = config;
            return this;
        }

        /**
         * The value a resource created without one gets, of the property's type.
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
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Where the dashboard shows it, lowest first; 0 by default.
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
         * Letters, digits and <code>_</code>, at most 128; immutable.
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
         * A resource of its type is refused without a value; <code>false</code> by default.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = required;
            return this;
        }

        /**
         * What its value is; immutable.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CustomPropertyType type) {
            this.type = type;
            return this;
        }

        /**
         * What its value is; immutable.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CustomPropertyType.of(type));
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
         * The {@code CreateCustomPropertyDefinition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateCustomPropertyDefinition build() {
            Utils.checkRequired(entityType, "entity_type");
            Utils.checkRequired(key, "key");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(type, "type");
            return new CreateCustomPropertyDefinition(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateCustomPropertyDefinition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateCustomPropertyDefinition fromJson(String json) {
        return Utils.parse(json, CreateCustomPropertyDefinition.class);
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
