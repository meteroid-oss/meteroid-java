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
 * Where the levels lead past their largest: sales.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LevelsMore {
    @JsonProperty("contact_url")
    private String contactUrl;

    @JsonProperty("plan_name")
    private String planName;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LevelsMore() {}

    private LevelsMore(Builder builder) {
        this.contactUrl = builder.contactUrl;
        this.planName = builder.planName;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LevelsMore}.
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
        builder.contactUrl = contactUrl;
        builder.planName = planName;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Where to contact sales.
     *
     * @return the value, empty when unset
     */
    public Optional<String> contactUrl() {
        return Optional.ofNullable(contactUrl);
    }

    /**
     * The sales-led plan of the ladder it leads to; none when it is the card's own.
     *
     * @return the value, empty when unset
     */
    public Optional<String> planName() {
        return Optional.ofNullable(planName);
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
        LevelsMore that = (LevelsMore) o;
        return Objects.equals(contactUrl, that.contactUrl)
                && Objects.equals(planName, that.planName)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contactUrl, planName, additionalProperties);
    }

    @Override
    public String toString() {
        return "LevelsMore{"
                + "contactUrl="
                + contactUrl
                + ", planName="
                + planName
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LevelsMore}. */
    public static final class Builder {
        private String contactUrl;
        private String planName;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Where to contact sales.
         *
         * @param contactUrl the value
         * @return this builder
         */
        public Builder contactUrl(String contactUrl) {
            this.contactUrl = contactUrl;
            return this;
        }

        /**
         * The sales-led plan of the ladder it leads to; none when it is the card's own.
         *
         * @param planName the value
         * @return this builder
         */
        public Builder planName(String planName) {
            this.planName = planName;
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
         * The {@code LevelsMore}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LevelsMore build() {
            return new LevelsMore(this);
        }
    }

    /**
     * Parse {@code json} as {@code LevelsMore}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LevelsMore fromJson(String json) {
        return Utils.parse(json, LevelsMore.class);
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
