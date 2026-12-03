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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Feature {
    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("defaults")
    private List<Entitlement> defaults;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Entitlement> entitlement = JsonField.missing();

    @JsonProperty("feature_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureType> featureType = JsonField.missing();

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private FeatureKind kind;

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> level = JsonField.missing();

    @JsonProperty("limit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureLimitSpec> limit = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeaturePolicy> policy = JsonField.missing();

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementProductRef> product = JsonField.missing();

    @JsonProperty("status")
    private FeatureStatus status;

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureValueSpec> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Feature() {}

    private Feature(Builder builder) {
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.defaults = Utils.copyList(builder.defaults);
        this.description = builder.description;
        this.entitlement = builder.entitlement;
        this.featureType = builder.featureType;
        this.id = builder.id;
        this.kind = builder.kind;
        this.level = builder.level;
        this.limit = builder.limit;
        this.name = builder.name;
        this.policy = builder.policy;
        this.product = builder.product;
        this.status = builder.status;
        this.unit = builder.unit;
        this.value = builder.value;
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
        builder.code = code;
        builder.createdAt = createdAt;
        builder.defaults = Utils.mutableList(defaults);
        builder.description = description;
        builder.entitlement = entitlement;
        builder.featureType = featureType;
        builder.id = id;
        builder.kind = kind;
        builder.level = level;
        builder.limit = limit;
        builder.name = name;
        builder.policy = policy;
        builder.product = product;
        builder.status = status;
        builder.unit = unit;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Unique key used to reference this feature in your code. Cannot be changed after creation.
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
     * The feature's default rows, the lowest tier.
     *
     * @return the value, never null
     */
    public List<Entitlement> defaults() {
        return Utils.required(defaults, "defaults");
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
     * Deprecated: the first of <code>defaults</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Entitlement> entitlement() {
        return entitlement.asOptional();
    }

    /**
     * Deprecated: read <code>kind</code>; absent for a limit counted by your app or from a credit
     * balance. Removed once every client reads <code>kind</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureType> featureType() {
        return featureType.asOptional();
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
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public FeatureKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The resource type the feature applies per; absent: the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> level() {
        return level.asOptional();
    }

    /**
     * The {@code limit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureLimitSpec> limit() {
        return limit.asOptional();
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
     * The {@code policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeaturePolicy> policy() {
        return policy.asOptional();
    }

    /**
     * Product this feature belongs to.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementProductRef> product() {
        return product.asOptional();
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
     * The {@code unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unit() {
        return unit.asOptional();
    }

    /**
     * The {@code value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureValueSpec> value() {
        return value.asOptional();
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
        return Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(defaults, that.defaults)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlement, that.entitlement)
                && Objects.equals(featureType, that.featureType)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(level, that.level)
                && Objects.equals(limit, that.limit)
                && Objects.equals(name, that.name)
                && Objects.equals(policy, that.policy)
                && Objects.equals(product, that.product)
                && Objects.equals(status, that.status)
                && Objects.equals(unit, that.unit)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code,
                createdAt,
                defaults,
                description,
                entitlement,
                featureType,
                id,
                kind,
                level,
                limit,
                name,
                policy,
                product,
                status,
                unit,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Feature{"
                + "code="
                + code
                + ", createdAt="
                + createdAt
                + ", defaults="
                + defaults
                + ", description="
                + description
                + ", entitlement="
                + entitlement
                + ", featureType="
                + featureType
                + ", id="
                + id
                + ", kind="
                + kind
                + ", level="
                + level
                + ", limit="
                + limit
                + ", name="
                + name
                + ", policy="
                + policy
                + ", product="
                + product
                + ", status="
                + status
                + ", unit="
                + unit
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Feature}. */
    public static final class Builder {
        private String code;
        private OffsetDateTime createdAt;
        private List<Entitlement> defaults;
        private JsonField<String> description = JsonField.missing();
        private JsonField<Entitlement> entitlement = JsonField.missing();
        private JsonField<FeatureType> featureType = JsonField.missing();
        private String id;
        private FeatureKind kind;
        private JsonField<String> level = JsonField.missing();
        private JsonField<FeatureLimitSpec> limit = JsonField.missing();
        private String name;
        private JsonField<FeaturePolicy> policy = JsonField.missing();
        private JsonField<EntitlementProductRef> product = JsonField.missing();
        private FeatureStatus status;
        private JsonField<String> unit = JsonField.missing();
        private JsonField<FeatureValueSpec> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Unique key used to reference this feature in your code. Cannot be changed after creation.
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
         * The feature's default rows, the lowest tier.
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
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Deprecated: the first of <code>defaults</code>.
         *
         * @param entitlement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlement(Entitlement entitlement) {
            this.entitlement = JsonField.ofNullable(entitlement);
            return this;
        }

        /**
         * Deprecated: read <code>kind</code>; absent for a limit counted by your app or from a
         * credit balance. Removed once every client reads <code>kind</code>.
         *
         * @param featureType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder featureType(FeatureType featureType) {
            this.featureType = JsonField.ofNullable(featureType);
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
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(FeatureKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The resource type the feature applies per; absent: the customer.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(String level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * The {@code limit} property.
         *
         * @param limit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder limit(FeatureLimitSpec limit) {
            this.limit = JsonField.ofNullable(limit);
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
         * The {@code policy} property.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(FeaturePolicy policy) {
            this.policy = JsonField.ofNullable(policy);
            return this;
        }

        /**
         * Product this feature belongs to.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(EntitlementProductRef product) {
            this.product = JsonField.ofNullable(product);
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
         * The {@code value} property.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(FeatureValueSpec value) {
            this.value = JsonField.ofNullable(value);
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
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(defaults, "defaults");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(status, "status");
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
