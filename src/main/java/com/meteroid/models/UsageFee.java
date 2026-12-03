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
public final class UsageFee {
    @JsonProperty("credit_unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeeCreditUnit> creditUnit = JsonField.missing();

    @JsonProperty("metric_id")
    private String metricId;

    @JsonProperty("model")
    private UsagePricingModel model;

    @JsonProperty("type")
    private String type = "USAGE";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UsageFee() {}

    private UsageFee(Builder builder) {
        this.creditUnit = builder.creditUnit;
        this.metricId = builder.metricId;
        this.model = builder.model;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UsageFee}.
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
        builder.creditUnit = creditUnit;
        builder.metricId = metricId;
        builder.model = model;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Set when the usage is priced in a credit unit: the model's amounts are then numbers of
     * credits, drawn from the customer's balance in that unit before anything is billed in money.
     * Taken from the plan; read-only here.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeeCreditUnit> creditUnit() {
        return creditUnit.asOptional();
    }

    /**
     * The {@code metric_id} property.
     *
     * @return the value, never null
     */
    public String metricId() {
        return Utils.required(metricId, "metric_id");
    }

    /**
     * The {@code model} property.
     *
     * @return the value, never null
     */
    public UsagePricingModel model() {
        return Utils.required(model, "model");
    }

    /**
     * The {@code type} property.
     *
     * @return the value, never null
     */
    public String type() {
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
        UsageFee that = (UsageFee) o;
        return Objects.equals(creditUnit, that.creditUnit)
                && Objects.equals(metricId, that.metricId)
                && Objects.equals(model, that.model)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(creditUnit, metricId, model, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "UsageFee{"
                + "creditUnit="
                + creditUnit
                + ", metricId="
                + metricId
                + ", model="
                + model
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UsageFee}. */
    public static final class Builder {
        private JsonField<FeeCreditUnit> creditUnit = JsonField.missing();
        private String metricId;
        private UsagePricingModel model;
        private String type = "USAGE";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Set when the usage is priced in a credit unit: the model's amounts are then numbers of
         * credits, drawn from the customer's balance in that unit before anything is billed in
         * money. Taken from the plan; read-only here.
         *
         * @param creditUnit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditUnit(FeeCreditUnit creditUnit) {
            this.creditUnit = JsonField.ofNullable(creditUnit);
            return this;
        }

        /**
         * The {@code metric_id} property.
         *
         * @param metricId the value
         * @return this builder
         */
        public Builder metricId(String metricId) {
            this.metricId = metricId;
            return this;
        }

        /**
         * The {@code model} property.
         *
         * @param model the value
         * @return this builder
         */
        public Builder model(UsagePricingModel model) {
            this.model = model;
            return this;
        }

        /**
         * The {@code type} property.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code UsageFee}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UsageFee build() {
            Utils.checkRequired(metricId, "metric_id");
            Utils.checkRequired(model, "model");
            Utils.checkRequired(type, "type");
            return new UsageFee(this);
        }
    }

    /**
     * Parse {@code json} as {@code UsageFee}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UsageFee fromJson(String json) {
        return Utils.parse(json, UsageFee.class);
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
