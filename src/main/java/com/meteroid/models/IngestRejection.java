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
 * An event a batch was ingested without.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IngestRejection {
    @JsonProperty("event_id")
    private String eventId;

    @JsonProperty("index")
    private Long index;

    @JsonProperty("message")
    private String message;

    @JsonProperty("path")
    private String path;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IngestRejection() {}

    private IngestRejection(Builder builder) {
        this.eventId = builder.eventId;
        this.index = builder.index;
        this.message = builder.message;
        this.path = builder.path;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IngestRejection}.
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
        builder.eventId = eventId;
        builder.index = index;
        builder.message = message;
        builder.path = path;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The <code>event_id</code> it was sent with.
     *
     * @return the value, never null
     */
    public String eventId() {
        return Utils.required(eventId, "event_id");
    }

    /**
     * Its position in <code>events</code>.
     *
     * @return the value, never null
     */
    public Long index() {
        return Utils.required(index, "index");
    }

    /**
     * Why it is rejected.
     *
     * @return the value, never null
     */
    public String message() {
        return Utils.required(message, "message");
    }

    /**
     * A JSON pointer to what is refused: the event (<code>/events/3</code>) or one of its fields (
     * <code>/events/3/customer</code>).
     *
     * @return the value, never null
     */
    public String path() {
        return Utils.required(path, "path");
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
        IngestRejection that = (IngestRejection) o;
        return Objects.equals(eventId, that.eventId)
                && Objects.equals(index, that.index)
                && Objects.equals(message, that.message)
                && Objects.equals(path, that.path)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eventId, index, message, path, additionalProperties);
    }

    @Override
    public String toString() {
        return "IngestRejection{"
                + "eventId="
                + eventId
                + ", index="
                + index
                + ", message="
                + message
                + ", path="
                + path
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IngestRejection}. */
    public static final class Builder {
        private String eventId;
        private Long index;
        private String message;
        private String path;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The <code>event_id</code> it was sent with.
         *
         * @param eventId the value
         * @return this builder
         */
        public Builder eventId(String eventId) {
            this.eventId = eventId;
            return this;
        }

        /**
         * Its position in <code>events</code>.
         *
         * @param index the value
         * @return this builder
         */
        public Builder index(Long index) {
            this.index = index;
            return this;
        }

        /**
         * Why it is rejected.
         *
         * @param message the value
         * @return this builder
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * A JSON pointer to what is refused: the event (<code>/events/3</code>) or one of its
         * fields (<code>/events/3/customer</code>).
         *
         * @param path the value
         * @return this builder
         */
        public Builder path(String path) {
            this.path = path;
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
         * The {@code IngestRejection}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IngestRejection build() {
            Utils.checkRequired(eventId, "event_id");
            Utils.checkRequired(index, "index");
            Utils.checkRequired(message, "message");
            Utils.checkRequired(path, "path");
            return new IngestRejection(this);
        }
    }

    /**
     * Parse {@code json} as {@code IngestRejection}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IngestRejection fromJson(String json) {
        return Utils.parse(json, IngestRejection.class);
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
