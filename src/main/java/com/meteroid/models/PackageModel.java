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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Units sold by packages, a started one billed whole.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PackageModel {
    @JsonProperty("package_price")
    private BigDecimal packagePrice;

    @JsonProperty("package_size")
    private Long packageSize;

    @JsonProperty("type")
    private String type = "package";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PackageModel() {}

    private PackageModel(Builder builder) {
        this.packagePrice = builder.packagePrice;
        this.packageSize = builder.packageSize;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PackageModel}.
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
        builder.packagePrice = packagePrice;
        builder.packageSize = packageSize;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Per package, a decimal string in the currency's major unit.
     *
     * @return the value, never null
     */
    public BigDecimal packagePrice() {
        return Utils.required(packagePrice, "package_price");
    }

    /**
     * Units a package holds, 1 or more.
     *
     * @return the value, never null
     */
    public Long packageSize() {
        return Utils.required(packageSize, "package_size");
    }

    /**
     * <code>package</code>: names this variant of <code>PriceModel</code>.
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
        PackageModel that = (PackageModel) o;
        return Objects.equals(packagePrice, that.packagePrice)
                && Objects.equals(packageSize, that.packageSize)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(packagePrice, packageSize, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PackageModel{"
                + "packagePrice="
                + packagePrice
                + ", packageSize="
                + packageSize
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PackageModel}. */
    public static final class Builder {
        private BigDecimal packagePrice;
        private Long packageSize;
        private String type = "package";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Per package, a decimal string in the currency's major unit.
         *
         * @param packagePrice the value
         * @return this builder
         */
        public Builder packagePrice(BigDecimal packagePrice) {
            this.packagePrice = packagePrice;
            return this;
        }

        /**
         * Units a package holds, 1 or more.
         *
         * @param packageSize the value
         * @return this builder
         */
        public Builder packageSize(Long packageSize) {
            this.packageSize = packageSize;
            return this;
        }

        /**
         * <code>package</code>: names this variant of <code>PriceModel</code>.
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
         * The {@code PackageModel}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PackageModel build() {
            Utils.checkRequired(packagePrice, "package_price");
            Utils.checkRequired(packageSize, "package_size");
            Utils.checkRequired(type, "type");
            return new PackageModel(this);
        }
    }

    /**
     * Parse {@code json} as {@code PackageModel}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PackageModel fromJson(String json) {
        return Utils.parse(json, PackageModel.class);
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
