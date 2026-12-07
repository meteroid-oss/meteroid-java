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
 * A feature as the customer may use it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerEntitlement {
    @JsonProperty("applies_per")
    private ResourceTypeRef appliesPer;

    @JsonProperty("custom_properties")
    private Map<String, Object> customProperties;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("included_by")
    private IncludedBy includedBy;

    @JsonProperty("levels")
    private List<EntitlementLevel> levels;

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("type")
    private FeatureKind type;

    @JsonProperty("unit")
    private String unit;

    @JsonProperty("value")
    private EntitlementValue value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerEntitlement() {}

    private CustomerEntitlement(Builder builder) {
        this.appliesPer = builder.appliesPer;
        this.customProperties = Utils.copyMap(builder.customProperties);
        this.feature = builder.feature;
        this.includedBy = builder.includedBy;
        this.levels = Utils.copyList(builder.levels);
        this.name = builder.name;
        this.product = builder.product;
        this.type = builder.type;
        this.unit = builder.unit;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerEntitlement}.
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
        builder.customProperties = Utils.mutableMap(customProperties);
        builder.feature = feature;
        builder.includedBy = includedBy;
        builder.levels = Utils.mutableList(levels);
        builder.name = name;
        builder.product = product;
        builder.type = type;
        builder.unit = unit;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The resource type the feature applies per; none: the customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceTypeRef> appliesPer() {
        return Optional.ofNullable(appliesPer);
    }

    /**
     * The feature's values of the tenant's feature properties, by key.
     *
     * @return the value, never null
     */
    public Map<String, Object> customProperties() {
        return Utils.required(customProperties, "custom_properties");
    }

    /**
     * The {@code feature} property.
     *
     * @return the value, never null
     */
    public FeatureRef feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * The {@code included_by} property.
     *
     * @return the value, never null
     */
    public IncludedBy includedBy() {
        return Utils.required(includedBy, "included_by");
    }

    /**
     * The primary level first.
     *
     * @return the value, never null
     */
    public List<EntitlementLevel> levels() {
        return Utils.required(levels, "levels");
    }

    /**
     * The feature's name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The product the feature belongs to; none for a feature of the whole catalog.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public FeatureKind type() {
        return Utils.required(type, "type");
    }

    /**
     * What a number or a limit counts.
     *
     * @return the value, empty when unset
     */
    public Optional<String> unit() {
        return Optional.ofNullable(unit);
    }

    /**
     * The primary level's value, capped by the other levels; absent: not entitled.
     *
     * @return the value, empty when unset
     */
    public Optional<EntitlementValue> value() {
        return Optional.ofNullable(value);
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
        CustomerEntitlement that = (CustomerEntitlement) o;
        return Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(feature, that.feature)
                && Objects.equals(includedBy, that.includedBy)
                && Objects.equals(levels, that.levels)
                && Objects.equals(name, that.name)
                && Objects.equals(product, that.product)
                && Objects.equals(type, that.type)
                && Objects.equals(unit, that.unit)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appliesPer,
                customProperties,
                feature,
                includedBy,
                levels,
                name,
                product,
                type,
                unit,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerEntitlement{"
                + "appliesPer="
                + appliesPer
                + ", customProperties="
                + customProperties
                + ", feature="
                + feature
                + ", includedBy="
                + includedBy
                + ", levels="
                + levels
                + ", name="
                + name
                + ", product="
                + product
                + ", type="
                + type
                + ", unit="
                + unit
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerEntitlement}. */
    public static final class Builder {
        private ResourceTypeRef appliesPer;
        private Map<String, Object> customProperties;
        private FeatureRef feature;
        private IncludedBy includedBy;
        private List<EntitlementLevel> levels;
        private String name;
        private ProductRef product;
        private FeatureKind type;
        private String unit;
        private EntitlementValue value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The resource type the feature applies per; none: the customer.
         *
         * @param appliesPer the value
         * @return this builder
         */
        public Builder appliesPer(ResourceTypeRef appliesPer) {
            this.appliesPer = appliesPer;
            return this;
        }

        /**
         * The feature's values of the tenant's feature properties, by key.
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
         * The {@code feature} property.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(FeatureRef feature) {
            this.feature = feature;
            return this;
        }

        /**
         * The {@code included_by} property.
         *
         * @param includedBy the value
         * @return this builder
         */
        public Builder includedBy(IncludedBy includedBy) {
            this.includedBy = includedBy;
            return this;
        }

        /**
         * The {@code included_by} property.
         *
         * @param includedBy the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder includedBy(String includedBy) {
            return includedBy(IncludedBy.of(includedBy));
        }

        /**
         * The primary level first.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(List<EntitlementLevel> levels) {
            this.levels = Utils.mutableList(levels);
            return this;
        }

        /**
         * Adds an item to {@code levels}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLevelsItem(EntitlementLevel item) {
            if (this.levels == null) {
                this.levels = new ArrayList<>();
            }
            this.levels.add(item);
            return this;
        }

        /**
         * The feature's name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The product the feature belongs to; none for a feature of the whole catalog.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(FeatureKind type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(FeatureKind.of(type));
        }

        /**
         * What a number or a limit counts.
         *
         * @param unit the value
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = unit;
            return this;
        }

        /**
         * The primary level's value, capped by the other levels; absent: not entitled.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(EntitlementValue value) {
            this.value = value;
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
         * The {@code CustomerEntitlement}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerEntitlement build() {
            Utils.checkRequired(customProperties, "custom_properties");
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(includedBy, "included_by");
            Utils.checkRequired(levels, "levels");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(type, "type");
            return new CustomerEntitlement(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerEntitlement}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerEntitlement fromJson(String json) {
        return Utils.parse(json, CustomerEntitlement.class);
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
