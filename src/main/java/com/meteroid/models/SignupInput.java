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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The sign-up plan a new customer starts on, in its currency (else the plan's): the plan a product
 * family's self-serve journey names, free or starting with a trial.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SignupInput {
    @JsonProperty("levels")
    private Map<String, BigDecimal> levels;

    @JsonProperty("product_family")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> productFamily = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SignupInput() {}

    private SignupInput(Builder builder) {
        this.levels = Utils.copyMap(builder.levels);
        this.productFamily = builder.productFamily;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SignupInput}.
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
        builder.levels = Utils.mutableMap(levels);
        builder.productFamily = productFamily;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The level of each usage-levels charge of the sign-up plan, by product code, as the usage it
     * includes: <code>{"api": "125000"}</code>. The lowest when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, BigDecimal>> levels() {
        return Optional.ofNullable(levels);
    }

    /**
     * The product family, by id or code. Left out, the only family with a sign-up plan; refused
     * when several have one, or none.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> productFamily() {
        return productFamily.asOptional();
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
        SignupInput that = (SignupInput) o;
        return Objects.equals(levels, that.levels)
                && Objects.equals(productFamily, that.productFamily)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(levels, productFamily, additionalProperties);
    }

    @Override
    public String toString() {
        return "SignupInput{"
                + "levels="
                + levels
                + ", productFamily="
                + productFamily
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SignupInput}. */
    public static final class Builder {
        private Map<String, BigDecimal> levels;
        private JsonField<String> productFamily = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The level of each usage-levels charge of the sign-up plan, by product code, as the usage
         * it includes: <code>{"api": "125000"}</code>. The lowest when left out.
         *
         * @param levels the value
         * @return this builder
         */
        public Builder levels(Map<String, BigDecimal> levels) {
            this.levels = Utils.mutableMap(levels);
            return this;
        }

        /**
         * Puts an entry in {@code levels}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putLevelsItem(String key, BigDecimal item) {
            if (this.levels == null) {
                this.levels = new LinkedHashMap<>();
            }
            this.levels.put(key, item);
            return this;
        }

        /**
         * The product family, by id or code. Left out, the only family with a sign-up plan; refused
         * when several have one, or none.
         *
         * @param productFamily the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder productFamily(String productFamily) {
            this.productFamily = JsonField.ofNullable(productFamily);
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
         * The {@code SignupInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SignupInput build() {
            return new SignupInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code SignupInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SignupInput fromJson(String json) {
        return Utils.parse(json, SignupInput.class);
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
