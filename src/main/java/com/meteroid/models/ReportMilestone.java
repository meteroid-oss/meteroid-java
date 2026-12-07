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
 * A milestone your product reports.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReportMilestone {
    @JsonProperty("code")
    private String code;

    @JsonProperty("idempotency_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> idempotencyKey = JsonField.missing();

    @JsonProperty("occurred_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> occurredAt = JsonField.missing();

    @JsonProperty("properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> properties = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReportMilestone() {}

    private ReportMilestone(Builder builder) {
        this.code = builder.code;
        this.idempotencyKey = builder.idempotencyKey;
        this.occurredAt = builder.occurredAt;
        this.properties = builder.properties.map(Utils::copyMap);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReportMilestone}.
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
        builder.idempotencyKey = idempotencyKey;
        builder.occurredAt = occurredAt;
        builder.properties = properties.map(Utils::mutableMap);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The code of one of your <code>reported</code> milestones.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * Kept with the stamp, for your own reconciliation.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> idempotencyKey() {
        return idempotencyKey.asOptional();
    }

    /**
     * When it happened (RFC 3339); now when left out. Not in the future.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> occurredAt() {
        return occurredAt.asOptional();
    }

    /**
     * Kept with the stamp.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> properties() {
        return properties.asOptional();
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
        ReportMilestone that = (ReportMilestone) o;
        return Objects.equals(code, that.code)
                && Objects.equals(idempotencyKey, that.idempotencyKey)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(properties, that.properties)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, idempotencyKey, occurredAt, properties, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReportMilestone{"
                + "code="
                + code
                + ", idempotencyKey="
                + idempotencyKey
                + ", occurredAt="
                + occurredAt
                + ", properties="
                + properties
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReportMilestone}. */
    public static final class Builder {
        private String code;
        private JsonField<String> idempotencyKey = JsonField.missing();
        private JsonField<String> occurredAt = JsonField.missing();
        private JsonField<Map<String, Object>> properties = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The code of one of your <code>reported</code> milestones.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * Kept with the stamp, for your own reconciliation.
         *
         * @param idempotencyKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder idempotencyKey(String idempotencyKey) {
            this.idempotencyKey = JsonField.ofNullable(idempotencyKey);
            return this;
        }

        /**
         * When it happened (RFC 3339); now when left out. Not in the future.
         *
         * @param occurredAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder occurredAt(String occurredAt) {
            this.occurredAt = JsonField.ofNullable(occurredAt);
            return this;
        }

        /**
         * Kept with the stamp.
         *
         * @param properties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder properties(Map<String, Object> properties) {
            this.properties = JsonField.ofNullable(Utils.mutableMap(properties));
            return this;
        }

        /**
         * Puts an entry in {@code properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPropertiesItem(String key, Object item) {
            Map<String, Object> items = this.properties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.properties = JsonField.ofNullable(items);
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
         * The {@code ReportMilestone}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReportMilestone build() {
            Utils.checkRequired(code, "code");
            return new ReportMilestone(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReportMilestone}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static ReportMilestone fromJson(String json) {
        return Utils.parse(json, ReportMilestone.class);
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
