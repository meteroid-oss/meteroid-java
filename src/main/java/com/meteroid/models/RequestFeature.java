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
 * A feature: access with no <code>value</code>, or a limit (a decimal or <code>unlimited</code>) or
 * a value.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RequestFeature {
    @JsonProperty("feature")
    private String feature;

    @JsonProperty("trial_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> trialDays = JsonField.missing();

    @JsonProperty("type")
    private String type = "feature";

    @JsonProperty("value")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> value = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequestFeature() {}

    private RequestFeature(Builder builder) {
        this.feature = builder.feature;
        this.trialDays = builder.trialDays;
        this.type = builder.type;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequestFeature}.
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
        builder.feature = feature;
        builder.trialDays = trialDays;
        builder.type = type;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The feature, by code or id.
     *
     * @return the value, never null
     */
    public String feature() {
        return Utils.required(feature, "feature");
    }

    /**
     * Asks for a trial of so many days (1 to 365).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> trialDays() {
        return trialDays.asOptional();
    }

    /**
     * <code>feature</code>: names this variant of <code>CreateFeatureRequestItem</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * The {@code value} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> value() {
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
        RequestFeature that = (RequestFeature) o;
        return Objects.equals(feature, that.feature)
                && Objects.equals(trialDays, that.trialDays)
                && Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(feature, trialDays, type, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "RequestFeature{"
                + "feature="
                + feature
                + ", trialDays="
                + trialDays
                + ", type="
                + type
                + ", value="
                + value
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RequestFeature}. */
    public static final class Builder {
        private String feature;
        private JsonField<Integer> trialDays = JsonField.missing();
        private String type = "feature";
        private JsonField<String> value = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The feature, by code or id.
         *
         * @param feature the value
         * @return this builder
         */
        public Builder feature(String feature) {
            this.feature = feature;
            return this;
        }

        /**
         * Asks for a trial of so many days (1 to 365).
         *
         * @param trialDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trialDays(Integer trialDays) {
            this.trialDays = JsonField.ofNullable(trialDays);
            return this;
        }

        /**
         * <code>feature</code>: names this variant of <code>CreateFeatureRequestItem</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * The {@code value} property.
         *
         * @param value the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder value(String value) {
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
         * The {@code RequestFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequestFeature build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(type, "type");
            return new RequestFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequestFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RequestFeature fromJson(String json) {
        return Utils.parse(json, RequestFeature.class);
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
