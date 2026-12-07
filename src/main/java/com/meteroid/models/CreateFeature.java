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
 * A feature to create, with its default rows.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateFeature {
    @JsonProperty("applies_per")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> appliesPer = JsonField.missing();

    @JsonProperty("code")
    private String code;

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("defaults")
    private List<EntitlementInput> defaults;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("group")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> group = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("type")
    private FeatureType type;

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateFeature() {}

    private CreateFeature(Builder builder) {
        this.appliesPer = builder.appliesPer;
        this.code = builder.code;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.defaults = Utils.copyList(builder.defaults);
        this.description = builder.description;
        this.group = builder.group;
        this.name = builder.name;
        this.product = builder.product;
        this.type = builder.type;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateFeature}.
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
        builder.code = code;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.defaults = Utils.mutableList(defaults);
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
     * A resource type, by code or id, for a value per resource (per site); none: the customer as a
     * whole.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> appliesPer() {
        return appliesPer.asOptional();
    }

    /**
     * Lowercase letters, digits, <code>-</code> and <code>_</code>, starting with a letter or a
     * digit; at most 128.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * Values of the tenant's feature properties, by key, checked against their definitions (<code>
     * GET /custom-property-definitions</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * The default rows, each naming this feature (its code), before any plan applies: where its
     * product is held, or for every customer with <code>reach: everyone</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EntitlementInput>> defaults() {
        return Optional.ofNullable(defaults);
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
     * Features of one product sharing a group are listed together, as one row; at most 64
     * characters.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> group() {
        return group.asOptional();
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
     * The product it belongs to, by code or id; none: every product's.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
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
     * A number's or a limit's.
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
        CreateFeature that = (CreateFeature) o;
        return Objects.equals(appliesPer, that.appliesPer)
                && Objects.equals(code, that.code)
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
                code,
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
        return "CreateFeature{"
                + "appliesPer="
                + appliesPer
                + ", code="
                + code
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

    /** Builds {@link CreateFeature}. */
    public static final class Builder {
        private JsonField<String> appliesPer = JsonField.missing();
        private String code;
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private List<EntitlementInput> defaults;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> group = JsonField.missing();
        private String name;
        private JsonField<String> product = JsonField.missing();
        private FeatureType type;
        private JsonField<String> unit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A resource type, by code or id, for a value per resource (per site); none: the customer
         * as a whole.
         *
         * @param appliesPer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder appliesPer(String appliesPer) {
            this.appliesPer = JsonField.ofNullable(appliesPer);
            return this;
        }

        /**
         * Lowercase letters, digits, <code>-</code> and <code>_</code>, starting with a letter or a
         * digit; at most 128.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Values of the tenant's feature properties, by key, checked against their definitions (
         * <code>GET /custom-property-definitions</code>).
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
         * The default rows, each naming this feature (its code), before any plan applies: where its
         * product is held, or for every customer with <code>reach: everyone</code>.
         *
         * @param defaults the value
         * @return this builder
         */
        public Builder defaults(List<EntitlementInput> defaults) {
            this.defaults = Utils.mutableList(defaults);
            return this;
        }

        /**
         * Adds an item to {@code defaults}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDefaultsItem(EntitlementInput item) {
            if (this.defaults == null) {
                this.defaults = new ArrayList<>();
            }
            this.defaults.add(item);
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
         * Features of one product sharing a group are listed together, as one row; at most 64
         * characters.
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
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The product it belongs to, by code or id; none: every product's.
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
         * @param type the value
         * @return this builder
         */
        public Builder type(FeatureType type) {
            this.type = type;
            return this;
        }

        /**
         * A number's or a limit's.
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
         * The {@code CreateFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateFeature build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(type, "type");
            return new CreateFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateFeature fromJson(String json) {
        return Utils.parse(json, CreateFeature.class);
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
