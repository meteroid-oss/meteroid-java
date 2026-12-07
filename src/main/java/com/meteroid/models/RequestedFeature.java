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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A feature asked for: access, a trial, or more of a limit.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RequestedFeature {
    @JsonProperty("entitlement_id")
    private String entitlementId;

    @JsonProperty("feature")
    private FeatureRef feature;

    @JsonProperty("id")
    private String id;

    @JsonProperty("trial_days")
    private Integer trialDays;

    @JsonProperty("type")
    private String type = "feature";

    @JsonProperty("value")
    private String value;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequestedFeature() {}

    private RequestedFeature(Builder builder) {
        this.entitlementId = builder.entitlementId;
        this.feature = builder.feature;
        this.id = builder.id;
        this.trialDays = builder.trialDays;
        this.type = builder.type;
        this.value = builder.value;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequestedFeature}.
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
        builder.entitlementId = entitlementId;
        builder.feature = feature;
        builder.id = id;
        builder.trialDays = trialDays;
        builder.type = type;
        builder.value = value;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The customer override accepting the request granted for this feature.
     *
     * @return the value, empty when unset
     */
    public Optional<String> entitlementId() {
        return Optional.ofNullable(entitlementId);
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
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * A trial: the override granted ends after so many days.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> trialDays() {
        return Optional.ofNullable(trialDays);
    }

    /**
     * <code>feature</code>: names this variant of <code>FeatureRequestItem</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
    }

    /**
     * A limit (a decimal or <code>unlimited</code>) or a value; none asks for access.
     *
     * @return the value, empty when unset
     */
    public Optional<String> value() {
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
        RequestedFeature that = (RequestedFeature) o;
        return Objects.equals(entitlementId, that.entitlementId)
                && Objects.equals(feature, that.feature)
                && Objects.equals(id, that.id)
                && Objects.equals(trialDays, that.trialDays)
                && Objects.equals(type, that.type)
                && Objects.equals(value, that.value)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                entitlementId, feature, id, trialDays, type, value, additionalProperties);
    }

    @Override
    public String toString() {
        return "RequestedFeature{"
                + "entitlementId="
                + entitlementId
                + ", feature="
                + feature
                + ", id="
                + id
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

    /** Builds {@link RequestedFeature}. */
    public static final class Builder {
        private String entitlementId;
        private FeatureRef feature;
        private String id;
        private Integer trialDays;
        private String type = "feature";
        private String value;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The customer override accepting the request granted for this feature.
         *
         * @param entitlementId the value
         * @return this builder
         */
        public Builder entitlementId(String entitlementId) {
            this.entitlementId = entitlementId;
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
         * A trial: the override granted ends after so many days.
         *
         * @param trialDays the value
         * @return this builder
         */
        public Builder trialDays(Integer trialDays) {
            this.trialDays = trialDays;
            return this;
        }

        /**
         * <code>feature</code>: names this variant of <code>FeatureRequestItem</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        /**
         * A limit (a decimal or <code>unlimited</code>) or a value; none asks for access.
         *
         * @param value the value
         * @return this builder
         */
        public Builder value(String value) {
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
         * The {@code RequestedFeature}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequestedFeature build() {
            Utils.checkRequired(feature, "feature");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(type, "type");
            return new RequestedFeature(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequestedFeature}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RequestedFeature fromJson(String json) {
        return Utils.parse(json, RequestedFeature.class);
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
