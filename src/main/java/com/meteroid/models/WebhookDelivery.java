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
import java.util.Optional;

/**
 * One event queued for one endpoint.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WebhookDelivery {
    @JsonProperty("attempts")
    private Integer attempts;

    @JsonProperty("completed_at")
    private OffsetDateTime completedAt;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("endpoint")
    private String endpoint;

    @JsonProperty("event")
    private String event;

    @JsonProperty("event_type")
    private String eventType;

    @JsonProperty("id")
    private String id;

    @JsonProperty("last_error")
    private String lastError;

    @JsonProperty("last_response_status")
    private Integer lastResponseStatus;

    @JsonProperty("manual")
    private Boolean manual;

    @JsonProperty("next_attempt_at")
    private OffsetDateTime nextAttemptAt;

    @JsonProperty("status")
    private DeliveryStatus status;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WebhookDelivery() {}

    private WebhookDelivery(Builder builder) {
        this.attempts = builder.attempts;
        this.completedAt = builder.completedAt;
        this.createdAt = builder.createdAt;
        this.endpoint = builder.endpoint;
        this.event = builder.event;
        this.eventType = builder.eventType;
        this.id = builder.id;
        this.lastError = builder.lastError;
        this.lastResponseStatus = builder.lastResponseStatus;
        this.manual = builder.manual;
        this.nextAttemptAt = builder.nextAttemptAt;
        this.status = builder.status;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WebhookDelivery}.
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
        builder.attempts = attempts;
        builder.completedAt = completedAt;
        builder.createdAt = createdAt;
        builder.endpoint = endpoint;
        builder.event = event;
        builder.eventType = eventType;
        builder.id = id;
        builder.lastError = lastError;
        builder.lastResponseStatus = lastResponseStatus;
        builder.manual = manual;
        builder.nextAttemptAt = nextAttemptAt;
        builder.status = status;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Attempts made so far, the resends' included.
     *
     * @return the value, never null
     */
    public Integer attempts() {
        return Utils.required(attempts, "attempts");
    }

    /**
     * When it ended: succeeded, failed or cancelled.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> completedAt() {
        return Optional.ofNullable(completedAt);
    }

    /**
     * When it was queued.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The endpoint it is sent to.
     *
     * @return the value, never null
     */
    public String endpoint() {
        return Utils.required(endpoint, "endpoint");
    }

    /**
     * The event delivered: its payload's <code>id</code>.
     *
     * @return the value, never null
     */
    public String event() {
        return Utils.required(event, "event");
    }

    /**
     * Its payload's <code>type</code>.
     *
     * @return the value, never null
     */
    public String eventType() {
        return Utils.required(eventType, "event_type");
    }

    /**
     * The delivery's id, <code>whd_…</code>: the one <code>POST /webhooks/deliveries/{id}/resend
     * </code> takes.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Why the last attempt failed, when it did.
     *
     * @return the value, empty when unset
     */
    public Optional<String> lastError() {
        return Optional.ofNullable(lastError);
    }

    /**
     * The HTTP status of the last answer.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> lastResponseStatus() {
        return Optional.ofNullable(lastResponseStatus);
    }

    /**
     * Made by a resend or a test event.
     *
     * @return the value, never null
     */
    public Boolean manual() {
        return Utils.required(manual, "manual");
    }

    /**
     * When the next attempt is due; absent once the delivery ended.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> nextAttemptAt() {
        return Optional.ofNullable(nextAttemptAt);
    }

    /**
     * Where it is in its retry cycle.
     *
     * @return the value, never null
     */
    public DeliveryStatus status() {
        return Utils.required(status, "status");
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
        WebhookDelivery that = (WebhookDelivery) o;
        return Objects.equals(attempts, that.attempts)
                && Objects.equals(completedAt, that.completedAt)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(endpoint, that.endpoint)
                && Objects.equals(event, that.event)
                && Objects.equals(eventType, that.eventType)
                && Objects.equals(id, that.id)
                && Objects.equals(lastError, that.lastError)
                && Objects.equals(lastResponseStatus, that.lastResponseStatus)
                && Objects.equals(manual, that.manual)
                && Objects.equals(nextAttemptAt, that.nextAttemptAt)
                && Objects.equals(status, that.status)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                attempts,
                completedAt,
                createdAt,
                endpoint,
                event,
                eventType,
                id,
                lastError,
                lastResponseStatus,
                manual,
                nextAttemptAt,
                status,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WebhookDelivery{"
                + "attempts="
                + attempts
                + ", completedAt="
                + completedAt
                + ", createdAt="
                + createdAt
                + ", endpoint="
                + endpoint
                + ", event="
                + event
                + ", eventType="
                + eventType
                + ", id="
                + id
                + ", lastError="
                + lastError
                + ", lastResponseStatus="
                + lastResponseStatus
                + ", manual="
                + manual
                + ", nextAttemptAt="
                + nextAttemptAt
                + ", status="
                + status
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WebhookDelivery}. */
    public static final class Builder {
        private Integer attempts;
        private OffsetDateTime completedAt;
        private OffsetDateTime createdAt;
        private String endpoint;
        private String event;
        private String eventType;
        private String id;
        private String lastError;
        private Integer lastResponseStatus;
        private Boolean manual;
        private OffsetDateTime nextAttemptAt;
        private DeliveryStatus status;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Attempts made so far, the resends' included.
         *
         * @param attempts the value
         * @return this builder
         */
        public Builder attempts(Integer attempts) {
            this.attempts = attempts;
            return this;
        }

        /**
         * When it ended: succeeded, failed or cancelled.
         *
         * @param completedAt the value
         * @return this builder
         */
        public Builder completedAt(OffsetDateTime completedAt) {
            this.completedAt = completedAt;
            return this;
        }

        /**
         * When it was queued.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The endpoint it is sent to.
         *
         * @param endpoint the value
         * @return this builder
         */
        public Builder endpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }

        /**
         * The event delivered: its payload's <code>id</code>.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(String event) {
            this.event = event;
            return this;
        }

        /**
         * Its payload's <code>type</code>.
         *
         * @param eventType the value
         * @return this builder
         */
        public Builder eventType(String eventType) {
            this.eventType = eventType;
            return this;
        }

        /**
         * The delivery's id, <code>whd_…</code>: the one <code>
         * POST /webhooks/deliveries/{id}/resend</code> takes.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Why the last attempt failed, when it did.
         *
         * @param lastError the value
         * @return this builder
         */
        public Builder lastError(String lastError) {
            this.lastError = lastError;
            return this;
        }

        /**
         * The HTTP status of the last answer.
         *
         * @param lastResponseStatus the value
         * @return this builder
         */
        public Builder lastResponseStatus(Integer lastResponseStatus) {
            this.lastResponseStatus = lastResponseStatus;
            return this;
        }

        /**
         * Made by a resend or a test event.
         *
         * @param manual the value
         * @return this builder
         */
        public Builder manual(Boolean manual) {
            this.manual = manual;
            return this;
        }

        /**
         * When the next attempt is due; absent once the delivery ended.
         *
         * @param nextAttemptAt the value
         * @return this builder
         */
        public Builder nextAttemptAt(OffsetDateTime nextAttemptAt) {
            this.nextAttemptAt = nextAttemptAt;
            return this;
        }

        /**
         * Where it is in its retry cycle.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(DeliveryStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Where it is in its retry cycle.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(DeliveryStatus.of(status));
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
         * The {@code WebhookDelivery}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WebhookDelivery build() {
            Utils.checkRequired(attempts, "attempts");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(endpoint, "endpoint");
            Utils.checkRequired(event, "event");
            Utils.checkRequired(eventType, "event_type");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(manual, "manual");
            Utils.checkRequired(status, "status");
            return new WebhookDelivery(this);
        }
    }

    /**
     * Parse {@code json} as {@code WebhookDelivery}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WebhookDelivery fromJson(String json) {
        return Utils.parse(json, WebhookDelivery.class);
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
