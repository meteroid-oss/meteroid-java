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
 * A reason, last in the flow; 20 live at most.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateRetentionReason {
    @JsonProperty("label")
    private String label;

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> offer = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRetentionReason() {}

    private CreateRetentionReason(Builder builder) {
        this.label = builder.label;
        this.offer = builder.offer;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRetentionReason}.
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
        builder.label = label;
        builder.offer = offer;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * 1 to 120 characters.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * A live retention offer, by its id (<code>rofr_…</code>); none: the customer confirms the
     * cancellation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> offer() {
        return offer.asOptional();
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
        CreateRetentionReason that = (CreateRetentionReason) o;
        return Objects.equals(label, that.label)
                && Objects.equals(offer, that.offer)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, offer, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRetentionReason{"
                + "label="
                + label
                + ", offer="
                + offer
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateRetentionReason}. */
    public static final class Builder {
        private String label;
        private JsonField<String> offer = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * 1 to 120 characters.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * A live retention offer, by its id (<code>rofr_…</code>); none: the customer confirms the
         * cancellation.
         *
         * @param offer the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder offer(String offer) {
            this.offer = JsonField.ofNullable(offer);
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
         * The {@code CreateRetentionReason}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRetentionReason build() {
            Utils.checkRequired(label, "label");
            return new CreateRetentionReason(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRetentionReason}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateRetentionReason fromJson(String json) {
        return Utils.parse(json, CreateRetentionReason.class);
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
