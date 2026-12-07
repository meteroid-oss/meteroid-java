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

/**
 * The payload of <code>checkout_session.payment_kept_as_credit</code> in API v2's shape, sent to an
 * endpoint whose <code>api_version</code> is <code>2026-12-04</code> or later; <code>data</code> is
 * a <code>CheckoutPaymentKeptAsCreditEventData</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CheckoutSessionPaymentKeptAsCreditEvent {
    @JsonProperty("api_version")
    private String apiVersion;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("data")
    private CheckoutPaymentKeptAsCreditEventData data;

    @JsonProperty("id")
    private String id;

    @JsonProperty("type")
    private String type = "checkout_session.payment_kept_as_credit";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CheckoutSessionPaymentKeptAsCreditEvent() {}

    private CheckoutSessionPaymentKeptAsCreditEvent(Builder builder) {
        this.apiVersion = builder.apiVersion;
        this.createdAt = builder.createdAt;
        this.data = builder.data;
        this.id = builder.id;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CheckoutSessionPaymentKeptAsCreditEvent}.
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
        builder.apiVersion = apiVersion;
        builder.createdAt = createdAt;
        builder.data = data;
        builder.id = id;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The version the payload is rendered at: the endpoint's <code>api_version</code> when the
     * event was processed.
     *
     * @return the value, never null
     */
    public String apiVersion() {
        return Utils.required(apiVersion, "api_version");
    }

    /**
     * When the event was recorded.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code data} property.
     *
     * @return the value, never null
     */
    public CheckoutPaymentKeptAsCreditEventData data() {
        return Utils.required(data, "data");
    }

    /**
     * The event's id, also its <code>webhook-id</code> header: the same on every retry and to every
     * endpoint.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The event type, which tells the payloads of <code>WebhookEvent</code> apart.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        CheckoutSessionPaymentKeptAsCreditEvent that = (CheckoutSessionPaymentKeptAsCreditEvent) o;
        return Objects.equals(apiVersion, that.apiVersion)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(data, that.data)
                && Objects.equals(id, that.id)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(apiVersion, createdAt, data, id, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "CheckoutSessionPaymentKeptAsCreditEvent{"
                + "apiVersion="
                + apiVersion
                + ", createdAt="
                + createdAt
                + ", data="
                + data
                + ", id="
                + id
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CheckoutSessionPaymentKeptAsCreditEvent}. */
    public static final class Builder {
        private String apiVersion;
        private OffsetDateTime createdAt;
        private CheckoutPaymentKeptAsCreditEventData data;
        private String id;
        private String type = "checkout_session.payment_kept_as_credit";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The version the payload is rendered at: the endpoint's <code>api_version</code> when the
         * event was processed.
         *
         * @param apiVersion the value
         * @return this builder
         */
        public Builder apiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }

        /**
         * When the event was recorded.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code data} property.
         *
         * @param data the value
         * @return this builder
         */
        public Builder data(CheckoutPaymentKeptAsCreditEventData data) {
            this.data = data;
            return this;
        }

        /**
         * The event's id, also its <code>webhook-id</code> header: the same on every retry and to
         * every endpoint.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The event type, which tells the payloads of <code>WebhookEvent</code> apart.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code CheckoutSessionPaymentKeptAsCreditEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CheckoutSessionPaymentKeptAsCreditEvent build() {
            Utils.checkRequired(apiVersion, "api_version");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(data, "data");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(type, "type");
            return new CheckoutSessionPaymentKeptAsCreditEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code CheckoutSessionPaymentKeptAsCreditEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CheckoutSessionPaymentKeptAsCreditEvent fromJson(String json) {
        return Utils.parse(json, CheckoutSessionPaymentKeptAsCreditEvent.class);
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
