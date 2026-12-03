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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * A change to an event, queued: metering applies it asynchronously, in order with the event's other
 * copies.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class EventChangeResponse {
    @JsonProperty("ingested_at")
    private OffsetDateTime ingestedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private EventChangeResponse() {}

    private EventChangeResponse(Builder builder) {
        this.ingestedAt = builder.ingestedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code EventChangeResponse}.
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
        builder.ingestedAt = ingestedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * RFC 3339 stamp of the queued change, with nanoseconds. Changes to the same event resolve by
     * this stamp: the latest wins.
     *
     * @return the value, never null
     */
    public OffsetDateTime ingestedAt() {
        return Utils.required(ingestedAt, "ingested_at");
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
        EventChangeResponse that = (EventChangeResponse) o;
        return Objects.equals(ingestedAt, that.ingestedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(ingestedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "EventChangeResponse{"
                + "ingestedAt="
                + ingestedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link EventChangeResponse}. */
    public static final class Builder {
        private OffsetDateTime ingestedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * RFC 3339 stamp of the queued change, with nanoseconds. Changes to the same event resolve
         * by this stamp: the latest wins.
         *
         * @param ingestedAt the value
         * @return this builder
         */
        public Builder ingestedAt(OffsetDateTime ingestedAt) {
            this.ingestedAt = ingestedAt;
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
         * The {@code EventChangeResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public EventChangeResponse build() {
            Utils.checkRequired(ingestedAt, "ingested_at");
            return new EventChangeResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code EventChangeResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static EventChangeResponse fromJson(String json) {
        return Utils.parse(json, EventChangeResponse.class);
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
