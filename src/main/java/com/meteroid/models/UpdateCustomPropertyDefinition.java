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
 * A merge patch: a field left out is unchanged, <code>null</code> clears it. The key, the entity
 * type and the type are fixed.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateCustomPropertyDefinition {
    @JsonProperty("config")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CustomPropertyConfig> config = JsonField.missing();

    @JsonProperty("default_value")
    private Object defaultValue;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("display_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> displayOrder = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("required")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> required = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCustomPropertyDefinition() {}

    private UpdateCustomPropertyDefinition(Builder builder) {
        this.config = builder.config;
        this.defaultValue = builder.defaultValue;
        this.description = builder.description;
        this.displayOrder = builder.displayOrder;
        this.name = builder.name;
        this.required = builder.required;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCustomPropertyDefinition}.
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
        builder.name = name;
        builder.required = required;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Replaces the config whole.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CustomPropertyConfig> config() {
        return config.asOptional();
    }

    /**
     * The value a resource created without one gets; <code>null</code> removes it.
     *
     * @return the value, empty when unset
     */
    public Optional<Object> defaultValue() {
        return Optional.ofNullable(defaultValue);
    }

    /**
     * What the property is for; <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Where the dashboard shows it, lowest first.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> displayOrder() {
        return displayOrder.asOptional();
    }

    /**
     * The property's name.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * A resource of its type is refused without a value.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> required() {
        return required.asOptional();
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
        UpdateCustomPropertyDefinition that = (UpdateCustomPropertyDefinition) o;
        return Objects.equals(config, that.config)
                && Objects.equals(defaultValue, that.defaultValue)
                && Objects.equals(description, that.description)
                && Objects.equals(displayOrder, that.displayOrder)
                && Objects.equals(name, that.name)
                && Objects.equals(required, that.required)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                config,
                defaultValue,
                description,
                displayOrder,
                name,
                required,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCustomPropertyDefinition{"
                + "config="
                + config
                + ", defaultValue="
                + defaultValue
                + ", description="
                + description
                + ", displayOrder="
                + displayOrder
                + ", name="
                + name
                + ", required="
                + required
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateCustomPropertyDefinition}. */
    public static final class Builder {
        private JsonField<CustomPropertyConfig> config = JsonField.missing();
        private Object defaultValue;
        private JsonField<String> description = JsonField.missing();
        private JsonField<Integer> displayOrder = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<Boolean> required = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Replaces the config whole.
         *
         * @param config the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder config(CustomPropertyConfig config) {
            this.config = JsonField.ofNullable(config);
            return this;
        }

        /**
         * The value a resource created without one gets; <code>null</code> removes it.
         *
         * @param defaultValue the value
         * @return this builder
         */
        public Builder defaultValue(Object defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }

        /**
         * What the property is for; <code>null</code> removes it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Where the dashboard shows it, lowest first.
         *
         * @param displayOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder displayOrder(Integer displayOrder) {
            this.displayOrder = JsonField.ofNullable(displayOrder);
            return this;
        }

        /**
         * The property's name.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * A resource of its type is refused without a value.
         *
         * @param required the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = JsonField.ofNullable(required);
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
         * The {@code UpdateCustomPropertyDefinition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCustomPropertyDefinition build() {
            return new UpdateCustomPropertyDefinition(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCustomPropertyDefinition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateCustomPropertyDefinition fromJson(String json) {
        return Utils.parse(json, UpdateCustomPropertyDefinition.class);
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
