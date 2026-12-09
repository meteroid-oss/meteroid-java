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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A card's price as written: "0.7%", "of what you invoice".
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomCardPrice {
    @JsonProperty("amount")
    private String amount;

    @JsonProperty("detail")
    private String detail;

    @JsonProperty("detail_hint")
    private String detailHint;

    @JsonProperty("lines")
    private List<String> lines;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomCardPrice() {}

    private CustomCardPrice(Builder builder) {
        this.amount = builder.amount;
        this.detail = builder.detail;
        this.detailHint = builder.detailHint;
        this.lines = Utils.copyList(builder.lines);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomCardPrice}.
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
        builder.amount = amount;
        builder.detail = detail;
        builder.detailHint = detailHint;
        builder.lines = Utils.mutableList(lines);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The big figure: "0.7%", "€15,000", "Custom".
     *
     * @return the value, never null
     */
    public String amount() {
        return Utils.required(amount, "amount");
    }

    /**
     * The line under it: "per year · up to €3M a year".
     *
     * @return the value, empty when unset
     */
    public Optional<String> detail() {
        return Optional.ofNullable(detail);
    }

    /**
     * A tooltip on <code>detail</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> detailHint() {
        return Optional.ofNullable(detailHint);
    }

    /**
     * The lines below, in place of the computed extras.
     *
     * @return the value, never null
     */
    public List<String> lines() {
        return Utils.required(lines, "lines");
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
        CustomCardPrice that = (CustomCardPrice) o;
        return Objects.equals(amount, that.amount)
                && Objects.equals(detail, that.detail)
                && Objects.equals(detailHint, that.detailHint)
                && Objects.equals(lines, that.lines)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount, detail, detailHint, lines, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomCardPrice{"
                + "amount="
                + amount
                + ", detail="
                + detail
                + ", detailHint="
                + detailHint
                + ", lines="
                + lines
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomCardPrice}. */
    public static final class Builder {
        private String amount;
        private String detail;
        private String detailHint;
        private List<String> lines;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The big figure: "0.7%", "€15,000", "Custom".
         *
         * @param amount the value
         * @return this builder
         */
        public Builder amount(String amount) {
            this.amount = amount;
            return this;
        }

        /**
         * The line under it: "per year · up to €3M a year".
         *
         * @param detail the value
         * @return this builder
         */
        public Builder detail(String detail) {
            this.detail = detail;
            return this;
        }

        /**
         * A tooltip on <code>detail</code>.
         *
         * @param detailHint the value
         * @return this builder
         */
        public Builder detailHint(String detailHint) {
            this.detailHint = detailHint;
            return this;
        }

        /**
         * The lines below, in place of the computed extras.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<String> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(String item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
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
         * The {@code CustomCardPrice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomCardPrice build() {
            Utils.checkRequired(amount, "amount");
            Utils.checkRequired(lines, "lines");
            return new CustomCardPrice(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomCardPrice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomCardPrice fromJson(String json) {
        return Utils.parse(json, CustomCardPrice.class);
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
