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

/**
 * What the edit bills, nothing written.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TimelinePreview {
    @JsonProperty("projection")
    private ProjectionOut projection;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TimelinePreview() {}

    private TimelinePreview(Builder builder) {
        this.projection = builder.projection;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TimelinePreview}.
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
        builder.projection = projection;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code projection} property.
     *
     * @return the value, never null
     */
    public ProjectionOut projection() {
        return Utils.required(projection, "projection");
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
        TimelinePreview that = (TimelinePreview) o;
        return Objects.equals(projection, that.projection)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projection, additionalProperties);
    }

    @Override
    public String toString() {
        return "TimelinePreview{"
                + "projection="
                + projection
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TimelinePreview}. */
    public static final class Builder {
        private ProjectionOut projection;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code projection} property.
         *
         * @param projection the value
         * @return this builder
         */
        public Builder projection(ProjectionOut projection) {
            this.projection = projection;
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
         * The {@code TimelinePreview}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TimelinePreview build() {
            Utils.checkRequired(projection, "projection");
            return new TimelinePreview(this);
        }
    }

    /**
     * Parse {@code json} as {@code TimelinePreview}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelinePreview fromJson(String json) {
        return Utils.parse(json, TimelinePreview.class);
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
