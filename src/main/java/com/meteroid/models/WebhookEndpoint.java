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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * Where Meteroid POSTs the signed payloads of the events it subscribes to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class WebhookEndpoint {
    @JsonProperty("api_version")
    private String apiVersion;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    private OffsetDateTime archivedAt;

    @JsonProperty("consecutive_failures")
    private Integer consecutiveFailures;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("disabled")
    private Boolean disabled;

    @JsonProperty("disabled_reason")
    private DisabledReason disabledReason;

    @JsonProperty("event_types")
    private List<EventType> eventTypes;

    @JsonProperty("headers")
    private List<WebhookHeader> headers;

    @JsonProperty("id")
    private String id;

    @JsonProperty("last_failure_at")
    private OffsetDateTime lastFailureAt;

    @JsonProperty("last_success_at")
    private OffsetDateTime lastSuccessAt;

    @JsonProperty("max_in_flight")
    private Integer maxInFlight;

    @JsonProperty("needs_setup")
    private Boolean needsSetup;

    @JsonProperty("paused_until")
    private OffsetDateTime pausedUntil;

    @JsonProperty("rate_limit_per_sec")
    private Integer rateLimitPerSec;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("url")
    private String url;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private WebhookEndpoint() {}

    private WebhookEndpoint(Builder builder) {
        this.apiVersion = builder.apiVersion;
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.consecutiveFailures = builder.consecutiveFailures;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.disabled = builder.disabled;
        this.disabledReason = builder.disabledReason;
        this.eventTypes = Utils.copyList(builder.eventTypes);
        this.headers = Utils.copyList(builder.headers);
        this.id = builder.id;
        this.lastFailureAt = builder.lastFailureAt;
        this.lastSuccessAt = builder.lastSuccessAt;
        this.maxInFlight = builder.maxInFlight;
        this.needsSetup = builder.needsSetup;
        this.pausedUntil = builder.pausedUntil;
        this.rateLimitPerSec = builder.rateLimitPerSec;
        this.updatedAt = builder.updatedAt;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code WebhookEndpoint}.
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
        builder.archived = archived;
        builder.archivedAt = archivedAt;
        builder.consecutiveFailures = consecutiveFailures;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.disabled = disabled;
        builder.disabledReason = disabledReason;
        builder.eventTypes = Utils.mutableList(eventTypes);
        builder.headers = Utils.mutableList(headers);
        builder.id = id;
        builder.lastFailureAt = lastFailureAt;
        builder.lastSuccessAt = lastSuccessAt;
        builder.maxInFlight = maxInFlight;
        builder.needsSetup = needsSetup;
        builder.pausedUntil = pausedUntil;
        builder.rateLimitPerSec = rateLimitPerSec;
        builder.updatedAt = updatedAt;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The API version its payloads are rendered at: the <code>Meteroid-Version</code> it was
     * created at, or the one a patch set: v2's envelopes, whose <code>data</code> reads as the
     * resource's v2 GET. Absent on an endpoint created through v1 (or the dashboard before it
     * pinned versions), which keeps v1's payloads. A pinned endpoint never changes shape: only a
     * patch moves it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> apiVersion() {
        return Optional.ofNullable(apiVersion);
    }

    /**
     * Archived (<code>POST …/archive</code>): it receives nothing more, and is read only in that
     * answer.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * When it was archived; absent on a live endpoint.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * Failures since the last success; 0 again on any 2xx.
     *
     * @return the value, never null
     */
    public Integer consecutiveFailures() {
        return Utils.required(consecutiveFailures, "consecutive_failures");
    }

    /**
     * When it was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What the endpoint is for, as the tenant wrote it.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * A disabled endpoint receives nothing: its deliveries are cancelled.
     *
     * @return the value, never null
     */
    public Boolean disabled() {
        return Utils.required(disabled, "disabled");
    }

    /**
     * Why it is disabled; absent while it is enabled.
     *
     * @return the value, empty when unset
     */
    public Optional<DisabledReason> disabledReason() {
        return Optional.ofNullable(disabledReason);
    }

    /**
     * The event types it receives, as a payload's <code>type</code> names them (<code>invoice.paid
     * </code>). Empty: every event type of its <code>api_version</code> but the beta ones, sent
     * only to endpoints naming them; with no <code>api_version</code> (API v1's payloads), API v1's
     * event types.
     *
     * @return the value, never null
     */
    public List<EventType> eventTypes() {
        return Utils.required(eventTypes, "event_types");
    }

    /**
     * The headers sent with every delivery, beside the signature's.
     *
     * @return the value, never null
     */
    public List<WebhookHeader> headers() {
        return Utils.required(headers, "headers");
    }

    /**
     * The endpoint's id, <code>whe_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * When a delivery to it last failed.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> lastFailureAt() {
        return Optional.ofNullable(lastFailureAt);
    }

    /**
     * When it last answered a delivery with a 2xx.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> lastSuccessAt() {
        return Optional.ofNullable(lastSuccessAt);
    }

    /**
     * Deliveries in flight at once, at most; set from the tenant's environment.
     *
     * @return the value, never null
     */
    public Integer maxInFlight() {
        return Utils.required(maxInFlight, "max_in_flight");
    }

    /**
     * A sensitive header waits for its value: the endpoint cannot be enabled before.
     *
     * @return the value, never null
     */
    public Boolean needsSetup() {
        return Utils.required(needsSetup, "needs_setup");
    }

    /**
     * Unreachable several times in a row: nothing is sent before then, then one delivery at a time
     * until it answers.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> pausedUntil() {
        return Optional.ofNullable(pausedUntil);
    }

    /**
     * Deliveries started per second, at most.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> rateLimitPerSec() {
        return Optional.ofNullable(rateLimitPerSec);
    }

    /**
     * When it last changed; absent if it never did.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> updatedAt() {
        return Optional.ofNullable(updatedAt);
    }

    /**
     * The HTTPS URL deliveries are POSTed to.
     *
     * @return the value, never null
     */
    public String url() {
        return Utils.required(url, "url");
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
        WebhookEndpoint that = (WebhookEndpoint) o;
        return Objects.equals(apiVersion, that.apiVersion)
                && Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(consecutiveFailures, that.consecutiveFailures)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(disabled, that.disabled)
                && Objects.equals(disabledReason, that.disabledReason)
                && Objects.equals(eventTypes, that.eventTypes)
                && Objects.equals(headers, that.headers)
                && Objects.equals(id, that.id)
                && Objects.equals(lastFailureAt, that.lastFailureAt)
                && Objects.equals(lastSuccessAt, that.lastSuccessAt)
                && Objects.equals(maxInFlight, that.maxInFlight)
                && Objects.equals(needsSetup, that.needsSetup)
                && Objects.equals(pausedUntil, that.pausedUntil)
                && Objects.equals(rateLimitPerSec, that.rateLimitPerSec)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiVersion,
                archived,
                archivedAt,
                consecutiveFailures,
                createdAt,
                description,
                disabled,
                disabledReason,
                eventTypes,
                headers,
                id,
                lastFailureAt,
                lastSuccessAt,
                maxInFlight,
                needsSetup,
                pausedUntil,
                rateLimitPerSec,
                updatedAt,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "WebhookEndpoint{"
                + "apiVersion="
                + apiVersion
                + ", archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", consecutiveFailures="
                + consecutiveFailures
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", disabled="
                + disabled
                + ", disabledReason="
                + disabledReason
                + ", eventTypes="
                + eventTypes
                + ", headers="
                + headers
                + ", id="
                + id
                + ", lastFailureAt="
                + lastFailureAt
                + ", lastSuccessAt="
                + lastSuccessAt
                + ", maxInFlight="
                + maxInFlight
                + ", needsSetup="
                + needsSetup
                + ", pausedUntil="
                + pausedUntil
                + ", rateLimitPerSec="
                + rateLimitPerSec
                + ", updatedAt="
                + updatedAt
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link WebhookEndpoint}. */
    public static final class Builder {
        private String apiVersion;
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private Integer consecutiveFailures;
        private OffsetDateTime createdAt;
        private String description;
        private Boolean disabled;
        private DisabledReason disabledReason;
        private List<EventType> eventTypes;
        private List<WebhookHeader> headers;
        private String id;
        private OffsetDateTime lastFailureAt;
        private OffsetDateTime lastSuccessAt;
        private Integer maxInFlight;
        private Boolean needsSetup;
        private OffsetDateTime pausedUntil;
        private Integer rateLimitPerSec;
        private OffsetDateTime updatedAt;
        private String url;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The API version its payloads are rendered at: the <code>Meteroid-Version</code> it was
         * created at, or the one a patch set: v2's envelopes, whose <code>data</code> reads as the
         * resource's v2 GET. Absent on an endpoint created through v1 (or the dashboard before it
         * pinned versions), which keeps v1's payloads. A pinned endpoint never changes shape: only
         * a patch moves it.
         *
         * @param apiVersion the value
         * @return this builder
         */
        public Builder apiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }

        /**
         * Archived (<code>POST …/archive</code>): it receives nothing more, and is read only in
         * that answer.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * When it was archived; absent on a live endpoint.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * Failures since the last success; 0 again on any 2xx.
         *
         * @param consecutiveFailures the value
         * @return this builder
         */
        public Builder consecutiveFailures(Integer consecutiveFailures) {
            this.consecutiveFailures = consecutiveFailures;
            return this;
        }

        /**
         * When it was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What the endpoint is for, as the tenant wrote it.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * A disabled endpoint receives nothing: its deliveries are cancelled.
         *
         * @param disabled the value
         * @return this builder
         */
        public Builder disabled(Boolean disabled) {
            this.disabled = disabled;
            return this;
        }

        /**
         * Why it is disabled; absent while it is enabled.
         *
         * @param disabledReason the value
         * @return this builder
         */
        public Builder disabledReason(DisabledReason disabledReason) {
            this.disabledReason = disabledReason;
            return this;
        }

        /**
         * Why it is disabled; absent while it is enabled.
         *
         * @param disabledReason the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder disabledReason(String disabledReason) {
            return disabledReason(DisabledReason.of(disabledReason));
        }

        /**
         * The event types it receives, as a payload's <code>type</code> names them (<code>
         * invoice.paid</code>). Empty: every event type of its <code>api_version</code> but the
         * beta ones, sent only to endpoints naming them; with no <code>api_version</code> (API v1's
         * payloads), API v1's event types.
         *
         * @param eventTypes the value
         * @return this builder
         */
        public Builder eventTypes(List<EventType> eventTypes) {
            this.eventTypes = Utils.mutableList(eventTypes);
            return this;
        }

        /**
         * Adds an item to {@code event_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventTypesItem(EventType item) {
            if (this.eventTypes == null) {
                this.eventTypes = new ArrayList<>();
            }
            this.eventTypes.add(item);
            return this;
        }

        /**
         * The headers sent with every delivery, beside the signature's.
         *
         * @param headers the value
         * @return this builder
         */
        public Builder headers(List<WebhookHeader> headers) {
            this.headers = Utils.mutableList(headers);
            return this;
        }

        /**
         * Adds an item to {@code headers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHeadersItem(WebhookHeader item) {
            if (this.headers == null) {
                this.headers = new ArrayList<>();
            }
            this.headers.add(item);
            return this;
        }

        /**
         * The endpoint's id, <code>whe_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * When a delivery to it last failed.
         *
         * @param lastFailureAt the value
         * @return this builder
         */
        public Builder lastFailureAt(OffsetDateTime lastFailureAt) {
            this.lastFailureAt = lastFailureAt;
            return this;
        }

        /**
         * When it last answered a delivery with a 2xx.
         *
         * @param lastSuccessAt the value
         * @return this builder
         */
        public Builder lastSuccessAt(OffsetDateTime lastSuccessAt) {
            this.lastSuccessAt = lastSuccessAt;
            return this;
        }

        /**
         * Deliveries in flight at once, at most; set from the tenant's environment.
         *
         * @param maxInFlight the value
         * @return this builder
         */
        public Builder maxInFlight(Integer maxInFlight) {
            this.maxInFlight = maxInFlight;
            return this;
        }

        /**
         * A sensitive header waits for its value: the endpoint cannot be enabled before.
         *
         * @param needsSetup the value
         * @return this builder
         */
        public Builder needsSetup(Boolean needsSetup) {
            this.needsSetup = needsSetup;
            return this;
        }

        /**
         * Unreachable several times in a row: nothing is sent before then, then one delivery at a
         * time until it answers.
         *
         * @param pausedUntil the value
         * @return this builder
         */
        public Builder pausedUntil(OffsetDateTime pausedUntil) {
            this.pausedUntil = pausedUntil;
            return this;
        }

        /**
         * Deliveries started per second, at most.
         *
         * @param rateLimitPerSec the value
         * @return this builder
         */
        public Builder rateLimitPerSec(Integer rateLimitPerSec) {
            this.rateLimitPerSec = rateLimitPerSec;
            return this;
        }

        /**
         * When it last changed; absent if it never did.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * The HTTPS URL deliveries are POSTed to.
         *
         * @param url the value
         * @return this builder
         */
        public Builder url(String url) {
            this.url = url;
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
         * The {@code WebhookEndpoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public WebhookEndpoint build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(consecutiveFailures, "consecutive_failures");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(disabled, "disabled");
            Utils.checkRequired(eventTypes, "event_types");
            Utils.checkRequired(headers, "headers");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(maxInFlight, "max_in_flight");
            Utils.checkRequired(needsSetup, "needs_setup");
            Utils.checkRequired(url, "url");
            return new WebhookEndpoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code WebhookEndpoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WebhookEndpoint fromJson(String json) {
        return Utils.parse(json, WebhookEndpoint.class);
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
