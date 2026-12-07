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
 * A page of <code>CustomPropertyDefinition</code> items, by cursor: pass <code>next_cursor</code>
 * as <code>after</code> for the next.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomPropertyDefinitionList {
    @JsonProperty("data")
    private List<CustomPropertyDefinition> data;

    @JsonProperty("has_more")
    private Boolean hasMore;

    @JsonProperty("next_cursor")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String nextCursor;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomPropertyDefinitionList() {}

    private CustomPropertyDefinitionList(Builder builder) {
        this.data = Utils.copyList(builder.data);
        this.hasMore = builder.hasMore;
        this.nextCursor = builder.nextCursor;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomPropertyDefinitionList}.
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
        builder.data = Utils.mutableList(data);
        builder.hasMore = hasMore;
        builder.nextCursor = nextCursor;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The items of the page, in the list's order.
     *
     * @return the value, never null
     */
    public List<CustomPropertyDefinition> data() {
        return Utils.required(data, "data");
    }

    /**
     * Whether another page follows: <code>next_cursor</code> is set when it does.
     *
     * @return the value, never null
     */
    public Boolean hasMore() {
        return Utils.required(hasMore, "has_more");
    }

    /**
     * Pass it as <code>after</code> for the next page; null on the last.
     *
     * @return the value, empty when null
     */
    public Optional<String> nextCursor() {
        return Optional.ofNullable(nextCursor);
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
        CustomPropertyDefinitionList that = (CustomPropertyDefinitionList) o;
        return Objects.equals(data, that.data)
                && Objects.equals(hasMore, that.hasMore)
                && Objects.equals(nextCursor, that.nextCursor)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(data, hasMore, nextCursor, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomPropertyDefinitionList{"
                + "data="
                + data
                + ", hasMore="
                + hasMore
                + ", nextCursor="
                + nextCursor
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomPropertyDefinitionList}. */
    public static final class Builder {
        private List<CustomPropertyDefinition> data;
        private Boolean hasMore;
        private String nextCursor;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The items of the page, in the list's order.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(List<CustomPropertyDefinition> data) {
            this.data = Utils.mutableList(data);
            return this;
        }

        /**
         * Adds an item to {@code data}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDataItem(CustomPropertyDefinition item) {
            if (this.data == null) {
                this.data = new ArrayList<>();
            }
            this.data.add(item);
            return this;
        }

        /**
         * Whether another page follows: <code>next_cursor</code> is set when it does.
         *
         * @param hasMore the value
         * @return this builder
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * Pass it as <code>after</code> for the next page; null on the last.
         *
         * @param nextCursor the value
         * @return this builder
         */
        public Builder nextCursor(String nextCursor) {
            this.nextCursor = nextCursor;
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
         * The {@code CustomPropertyDefinitionList}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomPropertyDefinitionList build() {
            Utils.checkRequired(data, "data");
            Utils.checkRequired(hasMore, "has_more");
            return new CustomPropertyDefinitionList(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomPropertyDefinitionList}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomPropertyDefinitionList fromJson(String json) {
        return Utils.parse(json, CustomPropertyDefinitionList.class);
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
