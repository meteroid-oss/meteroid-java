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
 * Whether the cancel flow runs, and how long a customer offered to stay waits for another offer.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionSettings {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("offer_cooldown_days")
    private Integer offerCooldownDays;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionSettings() {}

    private RetentionSettings(Builder builder) {
        this.enabled = builder.enabled;
        this.offerCooldownDays = builder.offerCooldownDays;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionSettings}.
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
        builder.enabled = enabled;
        builder.offerCooldownDays = offerCooldownDays;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The flow runs for a cancelling subscription; <code>false</code>: it is cancelled directly.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * Days after a customer was offered to stay before they may be offered again, 0 to 3650.
     *
     * @return the value, never null
     */
    public Integer offerCooldownDays() {
        return Utils.required(offerCooldownDays, "offer_cooldown_days");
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
        RetentionSettings that = (RetentionSettings) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(offerCooldownDays, that.offerCooldownDays)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, offerCooldownDays, additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionSettings{"
                + "enabled="
                + enabled
                + ", offerCooldownDays="
                + offerCooldownDays
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionSettings}. */
    public static final class Builder {
        private Boolean enabled;
        private Integer offerCooldownDays;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The flow runs for a cancelling subscription; <code>false</code>: it is cancelled
         * directly.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * Days after a customer was offered to stay before they may be offered again, 0 to 3650.
         *
         * @param offerCooldownDays the value
         * @return this builder
         */
        public Builder offerCooldownDays(Integer offerCooldownDays) {
            this.offerCooldownDays = offerCooldownDays;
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
         * The {@code RetentionSettings}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionSettings build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(offerCooldownDays, "offer_cooldown_days");
            return new RetentionSettings(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionSettings}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionSettings fromJson(String json) {
        return Utils.parse(json, RetentionSettings.class);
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
