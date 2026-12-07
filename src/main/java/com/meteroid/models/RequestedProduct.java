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
 * A product asked for, or a trial of it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RequestedProduct {
    @JsonProperty("id")
    private String id;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("trial_days")
    private Integer trialDays;

    @JsonProperty("type")
    private String type = "product";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RequestedProduct() {}

    private RequestedProduct(Builder builder) {
        this.id = builder.id;
        this.product = builder.product;
        this.trialDays = builder.trialDays;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RequestedProduct}.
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
        builder.id = id;
        builder.product = product;
        builder.trialDays = trialDays;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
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
     * The {@code product} property.
     *
     * @return the value, never null
     */
    public ProductRef product() {
        return Utils.required(product, "product");
    }

    /**
     * The {@code trial_days} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> trialDays() {
        return Optional.ofNullable(trialDays);
    }

    /**
     * <code>product</code>: names this variant of <code>FeatureRequestItem</code>.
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
        RequestedProduct that = (RequestedProduct) o;
        return Objects.equals(id, that.id)
                && Objects.equals(product, that.product)
                && Objects.equals(trialDays, that.trialDays)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, product, trialDays, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "RequestedProduct{"
                + "id="
                + id
                + ", product="
                + product
                + ", trialDays="
                + trialDays
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RequestedProduct}. */
    public static final class Builder {
        private String id;
        private ProductRef product;
        private Integer trialDays;
        private String type = "product";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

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
         * The {@code product} property.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * The {@code trial_days} property.
         *
         * @param trialDays the value
         * @return this builder
         */
        public Builder trialDays(Integer trialDays) {
            this.trialDays = trialDays;
            return this;
        }

        /**
         * <code>product</code>: names this variant of <code>FeatureRequestItem</code>.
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
         * The {@code RequestedProduct}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RequestedProduct build() {
            Utils.checkRequired(id, "id");
            Utils.checkRequired(product, "product");
            Utils.checkRequired(type, "type");
            return new RequestedProduct(this);
        }
    }

    /**
     * Parse {@code json} as {@code RequestedProduct}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RequestedProduct fromJson(String json) {
        return Utils.parse(json, RequestedProduct.class);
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
