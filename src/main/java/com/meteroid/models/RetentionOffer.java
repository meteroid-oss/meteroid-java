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
 * An offer of the cancel flow, as the customer was shown it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionOffer {
    @JsonProperty("kind")
    private RetentionOfferKind kind;

    @JsonProperty("title")
    private String title;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionOffer() {}

    private RetentionOffer(Builder builder) {
        this.kind = builder.kind;
        this.title = builder.title;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionOffer}.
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
        builder.kind = kind;
        builder.title = title;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RetentionOfferKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code title} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> title() {
        return Optional.ofNullable(title);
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
        RetentionOffer that = (RetentionOffer) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(title, that.title)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, title, additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionOffer{"
                + "kind="
                + kind
                + ", title="
                + title
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionOffer}. */
    public static final class Builder {
        private RetentionOfferKind kind;
        private String title;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RetentionOfferKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(RetentionOfferKind.of(kind));
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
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
         * The {@code RetentionOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionOffer build() {
            Utils.checkRequired(kind, "kind");
            return new RetentionOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionOffer fromJson(String json) {
        return Utils.parse(json, RetentionOffer.class);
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
