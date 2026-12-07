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
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The last <code>set</code> of a count.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LastSet {
    @JsonProperty("at")
    private OffsetDateTime at;

    @JsonProperty("count")
    private BigDecimal count;

    @JsonProperty("key")
    private String key;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LastSet() {}

    private LastSet(Builder builder) {
        this.at = builder.at;
        this.count = builder.count;
        this.key = builder.key;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LastSet}.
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
        builder.at = at;
        builder.count = count;
        builder.key = key;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime at() {
        return Utils.required(at, "at");
    }

    /**
     * The {@code count} property.
     *
     * @return the value, never null
     */
    public BigDecimal count() {
        return Utils.required(count, "count");
    }

    /**
     * The {@code key} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> key() {
        return Optional.ofNullable(key);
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
        LastSet that = (LastSet) o;
        return Objects.equals(at, that.at)
                && Objects.equals(count, that.count)
                && Objects.equals(key, that.key)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(at, count, key, additionalProperties);
    }

    @Override
    public String toString() {
        return "LastSet{"
                + "at="
                + at
                + ", count="
                + count
                + ", key="
                + key
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LastSet}. */
    public static final class Builder {
        private OffsetDateTime at;
        private BigDecimal count;
        private String key;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code at} property.
         *
         * @param at the value
         * @return this builder
         */
        public Builder at(OffsetDateTime at) {
            this.at = at;
            return this;
        }

        /**
         * The {@code count} property.
         *
         * @param count the value
         * @return this builder
         */
        public Builder count(BigDecimal count) {
            this.count = count;
            return this;
        }

        /**
         * The {@code key} property.
         *
         * @param key the value
         * @return this builder
         */
        public Builder key(String key) {
            this.key = key;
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
         * The {@code LastSet}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LastSet build() {
            Utils.checkRequired(at, "at");
            Utils.checkRequired(count, "count");
            return new LastSet(this);
        }
    }

    /**
     * Parse {@code json} as {@code LastSet}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LastSet fromJson(String json) {
        return Utils.parse(json, LastSet.class);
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
