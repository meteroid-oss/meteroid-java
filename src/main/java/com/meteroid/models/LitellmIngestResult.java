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

/**
 * What became of a batch of LiteLLM logging payloads.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class LitellmIngestResult {
    @JsonProperty("calls")
    private Long calls;

    @JsonProperty("events")
    private Long events;

    @JsonProperty("ignored")
    private Long ignored;

    @JsonProperty("rejected")
    private List<LitellmRejection> rejected;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LitellmIngestResult() {}

    private LitellmIngestResult(Builder builder) {
        this.calls = builder.calls;
        this.events = builder.events;
        this.ignored = builder.ignored;
        this.rejected = Utils.copyList(builder.rejected);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LitellmIngestResult}.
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
        builder.calls = calls;
        builder.events = events;
        builder.ignored = ignored;
        builder.rejected = Utils.mutableList(rejected);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The calls billed, each one event per token class with tokens.
     *
     * @return the value, never null
     */
    public Long calls() {
        return Utils.required(calls, "calls");
    }

    /**
     * The events accepted. A copy of an event already received counts: it is ignored when stored.
     *
     * @return the value, never null
     */
    public Long events() {
        return Utils.required(events, "events");
    }

    /**
     * Payloads with nothing to bill: failed calls, calls LiteLLM answered from its cache, and calls
     * with no tokens, units or cost.
     *
     * @return the value, never null
     */
    public Long ignored() {
        return Utils.required(ignored, "ignored");
    }

    /**
     * The {@code rejected} property.
     *
     * @return the value, never null
     */
    public List<LitellmRejection> rejected() {
        return Utils.required(rejected, "rejected");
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
        LitellmIngestResult that = (LitellmIngestResult) o;
        return Objects.equals(calls, that.calls)
                && Objects.equals(events, that.events)
                && Objects.equals(ignored, that.ignored)
                && Objects.equals(rejected, that.rejected)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(calls, events, ignored, rejected, additionalProperties);
    }

    @Override
    public String toString() {
        return "LitellmIngestResult{"
                + "calls="
                + calls
                + ", events="
                + events
                + ", ignored="
                + ignored
                + ", rejected="
                + rejected
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LitellmIngestResult}. */
    public static final class Builder {
        private Long calls;
        private Long events;
        private Long ignored;
        private List<LitellmRejection> rejected;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The calls billed, each one event per token class with tokens.
         *
         * @param calls the value
         * @return this builder
         */
        public Builder calls(Long calls) {
            this.calls = calls;
            return this;
        }

        /**
         * The events accepted. A copy of an event already received counts: it is ignored when
         * stored.
         *
         * @param events the value
         * @return this builder
         */
        public Builder events(Long events) {
            this.events = events;
            return this;
        }

        /**
         * Payloads with nothing to bill: failed calls, calls LiteLLM answered from its cache, and
         * calls with no tokens, units or cost.
         *
         * @param ignored the value
         * @return this builder
         */
        public Builder ignored(Long ignored) {
            this.ignored = ignored;
            return this;
        }

        /**
         * The {@code rejected} property.
         *
         * @param rejected the value
         * @return this builder
         */
        public Builder rejected(List<LitellmRejection> rejected) {
            this.rejected = Utils.mutableList(rejected);
            return this;
        }

        /**
         * Adds an item to {@code rejected}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRejectedItem(LitellmRejection item) {
            if (this.rejected == null) {
                this.rejected = new ArrayList<>();
            }
            this.rejected.add(item);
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
         * The {@code LitellmIngestResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LitellmIngestResult build() {
            Utils.checkRequired(calls, "calls");
            Utils.checkRequired(events, "events");
            Utils.checkRequired(ignored, "ignored");
            Utils.checkRequired(rejected, "rejected");
            return new LitellmIngestResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code LitellmIngestResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LitellmIngestResult fromJson(String json) {
        return Utils.parse(json, LitellmIngestResult.class);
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
