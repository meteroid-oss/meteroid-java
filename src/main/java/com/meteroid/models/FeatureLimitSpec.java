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
 * How a <code>LIMIT</code> feature is counted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class FeatureLimitSpec {
    @JsonProperty("counted_by")
    private LimitCountedBy countedBy;

    @JsonProperty("credit_unit_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> creditUnitId = JsonField.missing();

    @JsonProperty("metric_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> metricId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private FeatureLimitSpec() {}

    private FeatureLimitSpec(Builder builder) {
        this.countedBy = builder.countedBy;
        this.creditUnitId = builder.creditUnitId;
        this.metricId = builder.metricId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code FeatureLimitSpec}.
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
        builder.countedBy = countedBy;
        builder.creditUnitId = creditUnitId;
        builder.metricId = metricId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counted_by} property.
     *
     * @return the value, never null
     */
    public LimitCountedBy countedBy() {
        return Utils.required(countedBy, "counted_by");
    }

    /**
     * <code>CREDITS</code> only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> creditUnitId() {
        return creditUnitId.asOptional();
    }

    /**
     * The {@code metric_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> metricId() {
        return metricId.asOptional();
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
        FeatureLimitSpec that = (FeatureLimitSpec) o;
        return Objects.equals(countedBy, that.countedBy)
                && Objects.equals(creditUnitId, that.creditUnitId)
                && Objects.equals(metricId, that.metricId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(countedBy, creditUnitId, metricId, additionalProperties);
    }

    @Override
    public String toString() {
        return "FeatureLimitSpec{"
                + "countedBy="
                + countedBy
                + ", creditUnitId="
                + creditUnitId
                + ", metricId="
                + metricId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link FeatureLimitSpec}. */
    public static final class Builder {
        private LimitCountedBy countedBy;
        private JsonField<String> creditUnitId = JsonField.missing();
        private JsonField<String> metricId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counted_by} property.
         *
         * @param countedBy the value
         * @return this builder
         */
        public Builder countedBy(LimitCountedBy countedBy) {
            this.countedBy = countedBy;
            return this;
        }

        /**
         * <code>CREDITS</code> only.
         *
         * @param creditUnitId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnitId(String creditUnitId) {
            this.creditUnitId = JsonField.ofNullable(creditUnitId);
            return this;
        }

        /**
         * The {@code metric_id} property.
         *
         * @param metricId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder metricId(String metricId) {
            this.metricId = JsonField.ofNullable(metricId);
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
         * The {@code FeatureLimitSpec}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public FeatureLimitSpec build() {
            Utils.checkRequired(countedBy, "counted_by");
            return new FeatureLimitSpec(this);
        }
    }

    /**
     * Parse {@code json} as {@code FeatureLimitSpec}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static FeatureLimitSpec fromJson(String json) {
        return Utils.parse(json, FeatureLimitSpec.class);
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
