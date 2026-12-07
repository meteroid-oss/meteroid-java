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

/**
 * A JSON merge patch of a credit note: its custom properties.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateCreditNote {
    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateCreditNote() {}

    private UpdateCreditNote(Builder builder) {
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateCreditNote}.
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
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Merged into the note's: a key sent <code>null</code> is removed. Validated against the
     * tenant's credit note custom property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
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
        UpdateCreditNote that = (UpdateCreditNote) o;
        return Objects.equals(customProperties, that.customProperties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customProperties, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateCreditNote{"
                + "customProperties="
                + customProperties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateCreditNote}. */
    public static final class Builder {
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Merged into the note's: a key sent <code>null</code> is removed. Validated against the
         * tenant's credit note custom property definitions.
         *
         * @param customProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = JsonField.ofNullable(Utils.mutableMap(customProperties));
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            Map<String, Object> items = this.customProperties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.customProperties = JsonField.ofNullable(items);
            }
            items.put(key, item);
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
         * The {@code UpdateCreditNote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateCreditNote build() {
            return new UpdateCreditNote(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateCreditNote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateCreditNote fromJson(String json) {
        return Utils.parse(json, UpdateCreditNote.class);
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
