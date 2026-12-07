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
 * What became of a batch: every event not in <code>rejected</code> is accepted.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IngestEventsResult {
    @JsonProperty("accepted")
    private Long accepted;

    @JsonProperty("rejected")
    private List<IngestRejection> rejected;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IngestEventsResult() {}

    private IngestEventsResult(Builder builder) {
        this.accepted = builder.accepted;
        this.rejected = Utils.copyList(builder.rejected);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IngestEventsResult}.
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
        builder.accepted = accepted;
        builder.rejected = Utils.mutableList(rejected);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How many events were accepted. A copy of an event already received counts: it is ignored when
     * stored.
     *
     * @return the value, never null
     */
    public Long accepted() {
        return Utils.required(accepted, "accepted");
    }

    /**
     * The events rejected, in the batch's order; empty when none is.
     *
     * @return the value, never null
     */
    public List<IngestRejection> rejected() {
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
        IngestEventsResult that = (IngestEventsResult) o;
        return Objects.equals(accepted, that.accepted)
                && Objects.equals(rejected, that.rejected)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accepted, rejected, additionalProperties);
    }

    @Override
    public String toString() {
        return "IngestEventsResult{"
                + "accepted="
                + accepted
                + ", rejected="
                + rejected
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IngestEventsResult}. */
    public static final class Builder {
        private Long accepted;
        private List<IngestRejection> rejected;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How many events were accepted. A copy of an event already received counts: it is ignored
         * when stored.
         *
         * @param accepted the value
         * @return this builder
         */
        public Builder accepted(Long accepted) {
            this.accepted = accepted;
            return this;
        }

        /**
         * The events rejected, in the batch's order; empty when none is.
         *
         * @param rejected the value
         * @return this builder
         */
        public Builder rejected(List<IngestRejection> rejected) {
            this.rejected = Utils.mutableList(rejected);
            return this;
        }

        /**
         * Adds an item to {@code rejected}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRejectedItem(IngestRejection item) {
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
         * The {@code IngestEventsResult}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IngestEventsResult build() {
            Utils.checkRequired(accepted, "accepted");
            Utils.checkRequired(rejected, "rejected");
            return new IngestEventsResult(this);
        }
    }

    /**
     * Parse {@code json} as {@code IngestEventsResult}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IngestEventsResult fromJson(String json) {
        return Utils.parse(json, IngestEventsResult.class);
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
