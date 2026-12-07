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

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReportedMilestone {
    @JsonProperty("code")
    private String code;

    @JsonProperty("created")
    private Boolean created;

    @JsonProperty("reached_at")
    private OffsetDateTime reachedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReportedMilestone() {}

    private ReportedMilestone(Builder builder) {
        this.code = builder.code;
        this.created = builder.created;
        this.reachedAt = builder.reachedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReportedMilestone}.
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
        builder.code = code;
        builder.created = created;
        builder.reachedAt = reachedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code code} property.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * False when the customer had already reached it: the first stamp is kept.
     *
     * @return the value, never null
     */
    public Boolean created() {
        return Utils.required(created, "created");
    }

    /**
     * The {@code reached_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime reachedAt() {
        return Utils.required(reachedAt, "reached_at");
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
        ReportedMilestone that = (ReportedMilestone) o;
        return Objects.equals(code, that.code)
                && Objects.equals(created, that.created)
                && Objects.equals(reachedAt, that.reachedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, created, reachedAt, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReportedMilestone{"
                + "code="
                + code
                + ", created="
                + created
                + ", reachedAt="
                + reachedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReportedMilestone}. */
    public static final class Builder {
        private String code;
        private Boolean created;
        private OffsetDateTime reachedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code code} property.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * False when the customer had already reached it: the first stamp is kept.
         *
         * @param created the value
         * @return this builder
         */
        public Builder created(Boolean created) {
            this.created = created;
            return this;
        }

        /**
         * The {@code reached_at} property.
         *
         * @param reachedAt the value
         * @return this builder
         */
        public Builder reachedAt(OffsetDateTime reachedAt) {
            this.reachedAt = reachedAt;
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
         * The {@code ReportedMilestone}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReportedMilestone build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(created, "created");
            Utils.checkRequired(reachedAt, "reached_at");
            return new ReportedMilestone(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReportedMilestone}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ReportedMilestone fromJson(String json) {
        return Utils.parse(json, ReportedMilestone.class);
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
