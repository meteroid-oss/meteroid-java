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
 * Events to ingest, 1 to 500 (the body 1 MB at most).
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IngestEvents {
    @JsonProperty("allow_backfilling")
    private Boolean allowBackfilling;

    @JsonProperty("allow_partial_failures")
    private Boolean allowPartialFailures;

    @JsonProperty("events")
    private List<IngestEvent> events;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IngestEvents() {}

    private IngestEvents(Builder builder) {
        this.allowBackfilling = builder.allowBackfilling;
        this.allowPartialFailures = builder.allowPartialFailures;
        this.events = Utils.copyList(builder.events);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IngestEvents}.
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
        builder.allowBackfilling = allowBackfilling;
        builder.allowPartialFailures = allowPartialFailures;
        builder.events = Utils.mutableList(events);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Accept timestamps up to 13 months in the past, not 24 hours. <code>false</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowBackfilling() {
        return Optional.ofNullable(allowBackfilling);
    }

    /**
     * Ingest the accepted events of a batch some events are rejected from, and answer which were.
     * <code>false</code> by default: one rejected event refuses the whole batch (<code>422</code>).
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowPartialFailures() {
        return Optional.ofNullable(allowPartialFailures);
    }

    /**
     * The events, 1 to 500.
     *
     * @return the value, never null
     */
    public List<IngestEvent> events() {
        return Utils.required(events, "events");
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
        IngestEvents that = (IngestEvents) o;
        return Objects.equals(allowBackfilling, that.allowBackfilling)
                && Objects.equals(allowPartialFailures, that.allowPartialFailures)
                && Objects.equals(events, that.events)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(allowBackfilling, allowPartialFailures, events, additionalProperties);
    }

    @Override
    public String toString() {
        return "IngestEvents{"
                + "allowBackfilling="
                + allowBackfilling
                + ", allowPartialFailures="
                + allowPartialFailures
                + ", events="
                + events
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IngestEvents}. */
    public static final class Builder {
        private Boolean allowBackfilling;
        private Boolean allowPartialFailures;
        private List<IngestEvent> events;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Accept timestamps up to 13 months in the past, not 24 hours. <code>false</code> by
         * default.
         *
         * @param allowBackfilling the value
         * @return this builder
         */
        public Builder allowBackfilling(Boolean allowBackfilling) {
            this.allowBackfilling = allowBackfilling;
            return this;
        }

        /**
         * Ingest the accepted events of a batch some events are rejected from, and answer which
         * were. <code>false</code> by default: one rejected event refuses the whole batch (<code>
         * 422</code>).
         *
         * @param allowPartialFailures the value
         * @return this builder
         */
        public Builder allowPartialFailures(Boolean allowPartialFailures) {
            this.allowPartialFailures = allowPartialFailures;
            return this;
        }

        /**
         * The events, 1 to 500.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(List<IngestEvent> events) {
            this.events = Utils.mutableList(events);
            return this;
        }

        /**
         * Adds an item to {@code events}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventsItem(IngestEvent item) {
            if (this.events == null) {
                this.events = new ArrayList<>();
            }
            this.events.add(item);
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
         * The {@code IngestEvents}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IngestEvents build() {
            Utils.checkRequired(events, "events");
            return new IngestEvents(this);
        }
    }

    /**
     * Parse {@code json} as {@code IngestEvents}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IngestEvents fromJson(String json) {
        return Utils.parse(json, IngestEvents.class);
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
