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
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AttributedToTypeVariant {
    @JsonProperty("kind")
    private String kind = "type";

    @JsonProperty("property")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> property = JsonField.missing();

    @JsonProperty("type_id")
    private String typeId;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AttributedToTypeVariant() {}

    private AttributedToTypeVariant(Builder builder) {
        this.kind = builder.kind;
        this.property = builder.property;
        this.typeId = builder.typeId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AttributedToTypeVariant}.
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
        builder.property = property;
        builder.typeId = typeId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code property} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> property() {
        return property.asOptional();
    }

    /**
     * The {@code type_id} property.
     *
     * @return the value, never null
     */
    public String typeId() {
        return Utils.required(typeId, "type_id");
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
        AttributedToTypeVariant that = (AttributedToTypeVariant) o;
        return Objects.equals(kind, that.kind)
                && Objects.equals(property, that.property)
                && Objects.equals(typeId, that.typeId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, property, typeId, additionalProperties);
    }

    @Override
    public String toString() {
        return "AttributedToTypeVariant{"
                + "kind="
                + kind
                + ", property="
                + property
                + ", typeId="
                + typeId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AttributedToTypeVariant}. */
    public static final class Builder {
        private String kind = "type";
        private JsonField<String> property = JsonField.missing();
        private String typeId;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code property} property.
         *
         * @param property the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder property(String property) {
            this.property = JsonField.ofNullable(property);
            return this;
        }

        /**
         * The {@code type_id} property.
         *
         * @param typeId the value
         * @return this builder
         */
        public Builder typeId(String typeId) {
            this.typeId = typeId;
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
         * The {@code AttributedToTypeVariant}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AttributedToTypeVariant build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(typeId, "type_id");
            return new AttributedToTypeVariant(this);
        }
    }

    /**
     * Parse {@code json} as {@code AttributedToTypeVariant}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AttributedToTypeVariant fromJson(String json) {
        return Utils.parse(json, AttributedToTypeVariant.class);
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
