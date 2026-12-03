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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateFeatureRequest {
    @JsonProperty("code")
    private String code;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlement")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<EntitlementValue> entitlement = JsonField.missing();

    @JsonProperty("feature_type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureType> featureType = JsonField.missing();

    @JsonProperty("kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureKind> kind = JsonField.missing();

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

    @JsonProperty("product_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> productId = JsonField.missing();

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeatureValueSpec> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateFeatureRequest() {}

    private CreateFeatureRequest(Builder builder) {
        this.code = builder.code;
        this.description = builder.description;
        this.entitlement = builder.entitlement;
        this.featureType = builder.featureType;
        this.kind = builder.kind;
        this.level = builder.level;
        this.limit = builder.limit;
        this.name = builder.name;
        this.policy = builder.policy;
        this.productId = builder.productId;
        this.unit = builder.unit;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateFeatureRequest}.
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
        builder.description = description;
        builder.entitlement = entitlement;
        builder.featureType = featureType;
        builder.kind = kind;
        builder.level = level;
        builder.limit = limit;
        builder.name = name;
        builder.policy = policy;
        builder.productId = productId;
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
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Feature-level (default) entitlement, applied to all subscriptions as the lowest-priority.
     *
     * @return the value, empty when unset or null
     */
    public Optional<EntitlementValue> entitlement() {
        return entitlement.asOptional();
    }

    /**
     * Deprecated: send <code>kind</code>. <code>METERED</code> is a <code>LIMIT</code> counted from
     * events, a <code>CONFIG</code> boolean is <code>BOOLEAN</code>, any other <code>CONFIG</code>
     * a <code>VALUE</code> (<code>MAP</code> is <code>JSON</code>). With <code>kind</code>, both
     * must agree.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureType> featureType() {
        return featureType.asOptional();
    }

    /**
     * Fixed at creation. Required, unless the deprecated <code>feature_type</code> is sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeatureKind> kind() {
        return kind.asOptional();
    }

    /**
     * The resource type the feature applies per (<code>rty_…</code>). Omit for the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> level() {
        return level.asOptional();
    }

    /**
     * <code>LIMIT</code> only.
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
     * Limits only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeaturePolicy> policy() {
        return policy.asOptional();
    }

    /**
     * Product this feature belongs to. Omit for a tenant-global feature.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> productId() {
        return productId.asOptional();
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
     * <code>VALUE</code> only.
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
        CreateFeatureRequest that = (CreateFeatureRequest) o;
        return Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlement, that.entitlement)
                && Objects.equals(featureType, that.featureType)
                && Objects.equals(kind, that.kind)
                && Objects.equals(level, that.level)
                && Objects.equals(limit, that.limit)
                && Objects.equals(name, that.name)
                && Objects.equals(policy, that.policy)
                && Objects.equals(productId, that.productId)
                && Objects.equals(unit, that.unit)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code,
                description,
                entitlement,
                featureType,
                kind,
                level,
                limit,
                name,
                policy,
                productId,
                unit,
                value,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateFeatureRequest{"
                + "code="
                + code
                + ", description="
                + description
                + ", entitlement="
                + entitlement
                + ", featureType="
                + featureType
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
                + ", productId="
                + productId
                + ", unit="
                + unit
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateFeatureRequest}. */
    public static final class Builder {
        private String code;
        private JsonField<String> description = JsonField.missing();
        private JsonField<EntitlementValue> entitlement = JsonField.missing();
        private JsonField<FeatureType> featureType = JsonField.missing();
        private JsonField<FeatureKind> kind = JsonField.missing();
        private JsonField<String> level = JsonField.missing();
        private JsonField<FeatureLimitSpec> limit = JsonField.missing();
        private String name;
        private JsonField<FeaturePolicy> policy = JsonField.missing();
        private JsonField<String> productId = JsonField.missing();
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
         * Feature-level (default) entitlement, applied to all subscriptions as the lowest-priority.
         *
         * @param entitlement the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlement(EntitlementValue entitlement) {
            this.entitlement = JsonField.ofNullable(entitlement);
            return this;
        }

        /**
         * Deprecated: send <code>kind</code>. <code>METERED</code> is a <code>LIMIT</code> counted
         * from events, a <code>CONFIG</code> boolean is <code>BOOLEAN</code>, any other <code>
         * CONFIG</code> a <code>VALUE</code> (<code>MAP</code> is <code>JSON</code>). With <code>
         * kind</code>, both must agree.
         *
         * @param featureType the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder featureType(FeatureType featureType) {
            this.featureType = JsonField.ofNullable(featureType);
            return this;
        }

        /**
         * Fixed at creation. Required, unless the deprecated <code>feature_type</code> is sent.
         *
         * @param kind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder kind(FeatureKind kind) {
            this.kind = JsonField.ofNullable(kind);
            return this;
        }

        /**
         * The resource type the feature applies per (<code>rty_…</code>). Omit for the customer.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(String level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * <code>LIMIT</code> only.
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
         * Limits only.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(FeaturePolicy policy) {
            this.policy = JsonField.ofNullable(policy);
            return this;
        }

        /**
         * Product this feature belongs to. Omit for a tenant-global feature.
         *
         * @param productId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productId(String productId) {
            this.productId = JsonField.ofNullable(productId);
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
         * <code>VALUE</code> only.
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
         * The {@code CreateFeatureRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateFeatureRequest build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(name, "name");
            return new CreateFeatureRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateFeatureRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateFeatureRequest fromJson(String json) {
        return Utils.parse(json, CreateFeatureRequest.class);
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
