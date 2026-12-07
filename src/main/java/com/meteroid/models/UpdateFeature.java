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
 * A merge patch of the feature as written. The code never changes.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateFeature {
    @JsonProperty("applies_per")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appliesPer = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("defaults")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EntitlementInput>> defaults = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> group = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UpdateFeatureType> type = JsonField.missing();

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateFeature() {}

    private UpdateFeature(Builder builder) {
        this.appliesPer = builder.appliesPer;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.defaults = builder.defaults.map(Utils::copyList);
        this.description = builder.description;
        this.group = builder.group;
        this.name = builder.name;
        this.product = builder.product;
        this.type = builder.type;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateFeature}.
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
        builder.appliesPer = appliesPer;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.defaults = defaults.map(Utils::mutableList);
        builder.description = description;
        builder.group = group;
        builder.name = name;
        builder.product = product;
        builder.type = type;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>null</code>: the customer. Refused while the feature has rows, or counts reported by
     * your app.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appliesPer() {
        return appliesPer.asOptional();
    }

    /**
     * Merged by key: <code>null</code> removes a property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * Replaces the default rows; <code>[]</code> removes them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EntitlementInput>> defaults() {
        return defaults.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> group() {
        return group.asOptional();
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
     * <code>null</code>: every product's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * The {@code type} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UpdateFeatureType> type() {
        return type.asOptional();
    }

    /**
     * The {@code unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unit() {
        return unit.asOptional();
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
        UpdateFeature that = (UpdateFeature) o;
        return Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(defaults, that.defaults)
                && Objects.equals(description, that.description)
                && Objects.equals(group, that.group)
                && Objects.equals(name, that.name)
                && Objects.equals(product, that.product)
                && Objects.equals(type, that.type)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesPer,
                customProperties,
                defaults,
                description,
                group,
                name,
                product,
                type,
                unit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateFeature{"
                + "appliesPer="
                + appliesPer
                + ", customProperties="
                + customProperties
                + ", defaults="
                + defaults
                + ", description="
                + description
                + ", group="
                + group
                + ", name="
                + name
                + ", product="
                + product
                + ", type="
                + type
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateFeature}. */
    public static final class Builder {
        private JsonField<String> appliesPer = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private JsonField<List<EntitlementInput>> defaults = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> group = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<String> product = JsonField.missing();
        private JsonField<UpdateFeatureType> type = JsonField.missing();
        private JsonField<String> unit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>null</code>: the customer. Refused while the feature has rows, or counts reported
         * by your app.
         *
         * @param appliesPer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliesPer(String appliesPer) {
            this.appliesPer = JsonField.ofNullable(appliesPer);
            return this;
        }

        /**
         * Merged by key: <code>null</code> removes a property.
         *
         * @param customProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = JsonField.ofNullable(Utils.mutableMap(customProperties));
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
            Map<String, Object> items = this.customProperties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.customProperties = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * Replaces the default rows; <code>[]</code> removes them.
         *
         * @param defaults the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder defaults(List<EntitlementInput> defaults) {
            this.defaults = JsonField.ofNullable(Utils.mutableList(defaults));
            return this;
        }

        /**
         * Adds an item to {@code defaults}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDefaultsItem(EntitlementInput item) {
            List<EntitlementInput> items = this.defaults.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.defaults = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * <code>null</code> removes it.
         *
         * @param group the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder group(String group) {
            this.group = JsonField.ofNullable(group);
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
         * <code>null</code>: every product's.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder type(UpdateFeatureType type) {
            this.type = JsonField.ofNullable(type);
            return this;
        }

        /**
         * The {@code unit} property.
         *
         * @param unit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = JsonField.ofNullable(unit);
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
         * The {@code UpdateFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateFeature build() {
            return new UpdateFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateFeature fromJson(String json) {
        return Utils.parse(json, UpdateFeature.class);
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
