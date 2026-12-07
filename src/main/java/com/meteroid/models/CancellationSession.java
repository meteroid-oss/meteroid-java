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
 * The flow started for a subscription.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CancellationSession {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("id")
    private String id;

    @JsonProperty("reasons")
    private List<CancellationReason> reasons;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CancellationSession() {}

    private CancellationSession(Builder builder) {
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.reasons = Utils.copyList(builder.reasons);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CancellationSession}.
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
        builder.id = id;
        builder.reasons = Utils.mutableList(reasons);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * <code>false</code> when there is no flow to run for this subscription: cancel it directly.
     *
     * @return the value, never null
     */
    public Boolean enabled() {
        return Utils.required(enabled, "enabled");
    }

    /**
     * The session (<code>rses_…</code>), when <code>enabled</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<String> id() {
        return Optional.ofNullable(id);
    }

    /**
     * Empty when <code>enabled</code> is false.
     *
     * @return the value, never null
     */
    public List<CancellationReason> reasons() {
        return Utils.required(reasons, "reasons");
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
        CancellationSession that = (CancellationSession) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(id, that.id)
                && Objects.equals(reasons, that.reasons)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, id, reasons, additionalProperties);
    }

    @Override
    public String toString() {
        return "CancellationSession{"
                + "enabled="
                + enabled
                + ", id="
                + id
                + ", reasons="
                + reasons
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CancellationSession}. */
    public static final class Builder {
        private Boolean enabled;
        private String id;
        private List<CancellationReason> reasons;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * <code>false</code> when there is no flow to run for this subscription: cancel it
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
         * The session (<code>rses_…</code>), when <code>enabled</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Empty when <code>enabled</code> is false.
         *
         * @param reasons the value
         * @return this builder
         */
        public Builder reasons(List<CancellationReason> reasons) {
            this.reasons = Utils.mutableList(reasons);
            return this;
        }

        /**
         * Adds an item to {@code reasons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addReasonsItem(CancellationReason item) {
            if (this.reasons == null) {
                this.reasons = new ArrayList<>();
            }
            this.reasons.add(item);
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
         * The {@code CancellationSession}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CancellationSession build() {
            Utils.checkRequired(enabled, "enabled");
            Utils.checkRequired(reasons, "reasons");
            return new CancellationSession(this);
        }
    }

    /**
     * Parse {@code json} as {@code CancellationSession}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CancellationSession fromJson(String json) {
        return Utils.parse(json, CancellationSession.class);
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
