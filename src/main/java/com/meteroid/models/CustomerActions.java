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
 * What the customer may do from the quote's page; each true when left out. Restricting any needs
 * advanced quoting.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CustomerActions {
    @JsonProperty("change_requests")
    private Boolean changeRequests;

    @JsonProperty("decline")
    private Boolean decline;

    @JsonProperty("questions")
    private Boolean questions;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CustomerActions() {}

    private CustomerActions(Builder builder) {
        this.changeRequests = builder.changeRequests;
        this.decline = builder.decline;
        this.questions = builder.questions;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CustomerActions}.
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
        builder.changeRequests = changeRequests;
        builder.decline = decline;
        builder.questions = questions;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change_requests} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> changeRequests() {
        return Optional.ofNullable(changeRequests);
    }

    /**
     * The {@code decline} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> decline() {
        return Optional.ofNullable(decline);
    }

    /**
     * The {@code questions} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> questions() {
        return Optional.ofNullable(questions);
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
        CustomerActions that = (CustomerActions) o;
        return Objects.equals(changeRequests, that.changeRequests)
                && Objects.equals(decline, that.decline)
                && Objects.equals(questions, that.questions)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(changeRequests, decline, questions, additionalProperties);
    }

    @Override
    public String toString() {
        return "CustomerActions{"
                + "changeRequests="
                + changeRequests
                + ", decline="
                + decline
                + ", questions="
                + questions
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CustomerActions}. */
    public static final class Builder {
        private Boolean changeRequests;
        private Boolean decline;
        private Boolean questions;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change_requests} property.
         *
         * @param changeRequests the value
         * @return this builder
         */
        public Builder changeRequests(Boolean changeRequests) {
            this.changeRequests = changeRequests;
            return this;
        }

        /**
         * The {@code decline} property.
         *
         * @param decline the value
         * @return this builder
         */
        public Builder decline(Boolean decline) {
            this.decline = decline;
            return this;
        }

        /**
         * The {@code questions} property.
         *
         * @param questions the value
         * @return this builder
         */
        public Builder questions(Boolean questions) {
            this.questions = questions;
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
         * The {@code CustomerActions}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CustomerActions build() {
            return new CustomerActions(this);
        }
    }

    /**
     * Parse {@code json} as {@code CustomerActions}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CustomerActions fromJson(String json) {
        return Utils.parse(json, CustomerActions.class);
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
