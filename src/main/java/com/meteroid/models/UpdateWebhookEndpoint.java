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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A merge patch: a field left out is unchanged, <code>null</code> clears it; <code>event_types
 * </code> and <code>headers</code> replace the lists. Enabling an endpoint again resets its failure
 * count.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateWebhookEndpoint {
    @JsonProperty("api_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> apiVersion = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("disabled")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> disabled = JsonField.missing();

    @JsonProperty("event_types")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EventType>> eventTypes = JsonField.missing();

    @JsonProperty("headers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<WebhookHeaderInput>> headers = JsonField.missing();

    @JsonProperty("rate_limit_per_sec")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> rateLimitPerSec = JsonField.missing();

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateWebhookEndpoint() {}

    private UpdateWebhookEndpoint(Builder builder) {
        this.apiVersion = builder.apiVersion;
        this.description = builder.description;
        this.disabled = builder.disabled;
        this.eventTypes = builder.eventTypes.map(Utils::copyList);
        this.headers = builder.headers.map(Utils::copyList);
        this.rateLimitPerSec = builder.rateLimitPerSec;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateWebhookEndpoint}.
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
        builder.description = description;
        builder.disabled = disabled;
        builder.eventTypes = eventTypes.map(Utils::mutableList);
        builder.headers = headers.map(Utils::mutableList);
        builder.rateLimitPerSec = rateLimitPerSec;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Pins its payloads to a published version (<code>2026-12-04</code>), from its next event on;
     * it cannot be removed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> apiVersion() {
        return apiVersion.asOptional();
    }

    /**
     * <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * <code>true</code> disables it (<code>disabled_reason: manual</code>); <code>false</code>
     * enables it again and resets its failure count.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> disabled() {
        return disabled.asOptional();
    }

    /**
     * Replaces the list; empty receives every event type of its <code>api_version</code> but the
     * beta ones (API v1's event types with no <code>api_version</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EventType>> eventTypes() {
        return eventTypes.asOptional();
    }

    /**
     * Replaces the list; a sensitive header sent without a value keeps the one it has.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<WebhookHeaderInput>> headers() {
        return headers.asOptional();
    }

    /**
     * 1 to 1000; <code>null</code> removes the limit.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> rateLimitPerSec() {
        return rateLimitPerSec.asOptional();
    }

    /**
     * Another HTTPS URL, checked as on create.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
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
        UpdateWebhookEndpoint that = (UpdateWebhookEndpoint) o;
        return Objects.equals(apiVersion, that.apiVersion)
                && Objects.equals(description, that.description)
                && Objects.equals(disabled, that.disabled)
                && Objects.equals(eventTypes, that.eventTypes)
                && Objects.equals(headers, that.headers)
                && Objects.equals(rateLimitPerSec, that.rateLimitPerSec)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                apiVersion,
                description,
                disabled,
                eventTypes,
                headers,
                rateLimitPerSec,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateWebhookEndpoint{"
                + "apiVersion="
                + apiVersion
                + ", description="
                + description
                + ", disabled="
                + disabled
                + ", eventTypes="
                + eventTypes
                + ", headers="
                + headers
                + ", rateLimitPerSec="
                + rateLimitPerSec
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateWebhookEndpoint}. */
    public static final class Builder {
        private JsonField<String> apiVersion = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<Boolean> disabled = JsonField.missing();
        private JsonField<List<EventType>> eventTypes = JsonField.missing();
        private JsonField<List<WebhookHeaderInput>> headers = JsonField.missing();
        private JsonField<Integer> rateLimitPerSec = JsonField.missing();
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Pins its payloads to a published version (<code>2026-12-04</code>), from its next event
         * on; it cannot be removed.
         *
         * @param apiVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder apiVersion(String apiVersion) {
            this.apiVersion = JsonField.ofNullable(apiVersion);
            return this;
        }

        /**
         * <code>null</code> clears it.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * <code>true</code> disables it (<code>disabled_reason: manual</code>); <code>false</code>
         * enables it again and resets its failure count.
         *
         * @param disabled the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder disabled(Boolean disabled) {
            this.disabled = JsonField.ofNullable(disabled);
            return this;
        }

        /**
         * Replaces the list; empty receives every event type of its <code>api_version</code> but
         * the beta ones (API v1's event types with no <code>api_version</code>).
         *
         * @param eventTypes the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eventTypes(List<EventType> eventTypes) {
            this.eventTypes = JsonField.ofNullable(Utils.mutableList(eventTypes));
            return this;
        }

        /**
         * Adds an item to {@code event_types}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEventTypesItem(EventType item) {
            List<EventType> items = this.eventTypes.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.eventTypes = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Replaces the list; a sensitive header sent without a value keeps the one it has.
         *
         * @param headers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder headers(List<WebhookHeaderInput> headers) {
            this.headers = JsonField.ofNullable(Utils.mutableList(headers));
            return this;
        }

        /**
         * Adds an item to {@code headers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addHeadersItem(WebhookHeaderInput item) {
            List<WebhookHeaderInput> items = this.headers.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.headers = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * 1 to 1000; <code>null</code> removes the limit.
         *
         * @param rateLimitPerSec the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder rateLimitPerSec(Integer rateLimitPerSec) {
            this.rateLimitPerSec = JsonField.ofNullable(rateLimitPerSec);
            return this;
        }

        /**
         * Another HTTPS URL, checked as on create.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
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
         * The {@code UpdateWebhookEndpoint}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateWebhookEndpoint build() {
            return new UpdateWebhookEndpoint(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateWebhookEndpoint}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateWebhookEndpoint fromJson(String json) {
        return Utils.parse(json, UpdateWebhookEndpoint.class);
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
