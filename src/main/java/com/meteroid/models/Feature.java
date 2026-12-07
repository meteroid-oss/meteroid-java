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
 * What a customer may use: on or off, a value or a limit, checked by its <code>code</code> and
 * granted by its default rows and those of plans, add-ons, subscriptions and customers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Feature {
    @JsonProperty("applies_per")
    private ResourceTypeRef appliesPer;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("defaults")
    private List<Entitlement> defaults;

    @JsonProperty("description")
    private String description;

    @JsonProperty("group")
    private String group;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("status")
    private FeatureStatus status;

    @JsonProperty("type")
    private FeatureType type;

    @JsonProperty("unit")
    private String unit;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Feature() {}

    private Feature(Builder builder) {
        this.appliesPer = builder.appliesPer;
        this.archived = builder.archived;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.defaults = Utils.copyList(builder.defaults);
        this.description = builder.description;
        this.group = builder.group;
        this.id = builder.id;
        this.name = builder.name;
        this.product = builder.product;
        this.status = builder.status;
        this.type = builder.type;
        this.unit = builder.unit;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Feature}.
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
        builder.archived = archived;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.defaults = Utils.mutableList(defaults);
        builder.description = description;
        builder.group = group;
        builder.id = id;
        builder.name = name;
        builder.product = product;
        builder.status = status;
        builder.type = type;
        builder.unit = unit;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The resource type it applies per (each site has its own value); none: the customer as a
     * whole. A customer is entitled only where a row gives a value at this level.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceTypeRef> appliesPer() {
        return Optional.ofNullable(appliesPer);
    }

    /**
     * <code>status</code> is <code>archived</code>, as every archivable resource says it.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * What an application checks; unique among live features, immutable.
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
     * Values of the tenant's feature properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The feature's default rows, before any plan applies: each reaches the customers holding its
     * product (<code>reach: held</code>) or every customer (<code>reach: everyone</code>).
     *
     * @return the value, never null
     */
    public List<Entitlement> defaults() {
        return Utils.required(defaults, "defaults");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * Features of one product sharing a group are listed together, as one row.
     *
     * @return the value, empty when unset
     */
    public Optional<String> group() {
        return Optional.ofNullable(group);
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The product it belongs to; none: every product's.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public FeatureStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public FeatureType type() {
        return Utils.required(type, "type");
    }

    /**
     * What a number or a limit counts (<code>projects</code>, <code>requests per minute</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<String> unit() {
        return Optional.ofNullable(unit);
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        Feature that = (Feature) o;
        return Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(defaults, that.defaults)
                && Objects.equals(description, that.description)
                && Objects.equals(group, that.group)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(product, that.product)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(unit, that.unit)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesPer,
                archived,
                code,
                createdAt,
                customProperties,
                defaults,
                description,
                group,
                id,
                name,
                product,
                status,
                type,
                unit,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Feature{"
                + "appliesPer="
                + appliesPer
                + ", archived="
                + archived
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", customProperties="
                + customProperties
                + ", defaults="
                + defaults
                + ", description="
                + description
                + ", group="
                + group
                + ", id="
                + id
                + ", name="
                + name
                + ", product="
                + product
                + ", status="
                + status
                + ", type="
                + type
                + ", unit="
                + unit
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Feature}. */
    public static final class Builder {
        private ResourceTypeRef appliesPer;
        private Boolean archived;
        private String code;
        private OffsetDateTime createdAt;
        private Map<String, Object> customProperties;
        private List<Entitlement> defaults;
        private String description;
        private String group;
        private String id;
        private String name;
        private ProductRef product;
        private FeatureStatus status;
        private FeatureType type;
        private String unit;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The resource type it applies per (each site has its own value); none: the customer as a
         * whole. A customer is entitled only where a row gives a value at this level.
         *
         * @param appliesPer the value
         * @return this builder
         */
        public Builder appliesPer(ResourceTypeRef appliesPer) {
            this.appliesPer = appliesPer;
            return this;
        }

        /**
         * <code>status</code> is <code>archived</code>, as every archivable resource says it.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * What an application checks; unique among live features, immutable.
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
         * Values of the tenant's feature properties, by key.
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
         * The feature's default rows, before any plan applies: each reaches the customers holding
         * its product (<code>reach: held</code>) or every customer (<code>reach: everyone</code>).
         *
         * @param defaults the value
         * @return this builder
         */
        public Builder defaults(List<Entitlement> defaults) {
            this.defaults = Utils.mutableList(defaults);
            return this;
        }

        /**
         * Adds an item to {@code defaults}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDefaultsItem(Entitlement item) {
            if (this.defaults == null) {
                this.defaults = new ArrayList<>();
            }
            this.defaults.add(item);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Features of one product sharing a group are listed together, as one row.
         *
         * @param group the value
         * @return this builder
         */
        public Builder group(String group) {
            this.group = group;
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
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The product it belongs to; none: every product's.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(FeatureStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(FeatureStatus.of(status));
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(FeatureType type) {
            this.type = type;
            return this;
        }

        /**
         * What a number or a limit counts (<code>projects</code>, <code>requests per minute</code>
         * ).
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * The {@code updated_at} property.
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
         * The {@code Feature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Feature build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(defaults, "defaults");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            Utils.checkRequired(updatedAt, "updated_at");
            return new Feature(this);
        }
    }

    /**
     * Parse {@code json} as {@code Feature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Feature fromJson(String json) {
        return Utils.parse(json, Feature.class);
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
