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
 * A Segment <code>track</code> event; any other field Segment sends is ignored.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SegmentTrackEvent {
    @JsonProperty("context")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<SegmentContext> context = JsonField.missing();

    @JsonProperty("event")
    private String event;

    @JsonProperty("groupId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupId = JsonField.missing();

    @JsonProperty("messageId")
    private String messageId;

    @JsonProperty("properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> properties = JsonField.missing();

    @JsonProperty("timestamp")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> timestamp = JsonField.missing();

    @JsonProperty("type")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> type = JsonField.missing();

    @JsonProperty("userId")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> userId = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SegmentTrackEvent() {}

    private SegmentTrackEvent(Builder builder) {
        this.context = builder.context;
        this.event = builder.event;
        this.groupId = builder.groupId;
        this.messageId = builder.messageId;
        this.properties = builder.properties.map(Utils::copyMap);
        this.timestamp = builder.timestamp;
        this.type = builder.type;
        this.userId = builder.userId;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SegmentTrackEvent}.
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
        builder.context = context;
        builder.event = event;
        builder.groupId = groupId;
        builder.messageId = messageId;
        builder.properties = properties.map(Utils::mutableMap);
        builder.timestamp = timestamp;
        builder.type = type;
        builder.userId = userId;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Segment's context: only its <code>groupId</code> is read.
     *
     * @return the value, empty when unset or null
     */
    public Optional<SegmentContext> context() {
        return context.asOptional();
    }

    /**
     * The event's name, as written in Segment: the event code metrics read.
     *
     * @return the value, never null
     */
    public String event() {
        return Utils.required(event, "event");
    }

    /**
     * A group id mapped to the top level, read before <code>context.groupId</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupId() {
        return groupId.asOptional();
    }

    /**
     * Segment's id of the message: the event's <code>event_id</code>, so Segment's retries count
     * once.
     *
     * @return the value, never null
     */
    public String messageId() {
        return Utils.required(messageId, "messageId");
    }

    /**
     * Nested objects are flattened to dotted keys (<code>plan.tier</code>), arrays kept as JSON
     * text, nulls dropped.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> properties() {
        return properties.asOptional();
    }

    /**
     * RFC 3339; the time it is received when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> timestamp() {
        return timestamp.asOptional();
    }

    /**
     * <code>track</code>, when sent.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> type() {
        return type.asOptional();
    }

    /**
     * The user: the customer's alias with <code>customer=user</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> userId() {
        return userId.asOptional();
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
        SegmentTrackEvent that = (SegmentTrackEvent) o;
        return Objects.equals(context, that.context)
                && Objects.equals(event, that.event)
                && Objects.equals(groupId, that.groupId)
                && Objects.equals(messageId, that.messageId)
                && Objects.equals(properties, that.properties)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(type, that.type)
                && Objects.equals(userId, that.userId)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                context,
                event,
                groupId,
                messageId,
                properties,
                timestamp,
                type,
                userId,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "SegmentTrackEvent{"
                + "context="
                + context
                + ", event="
                + event
                + ", groupId="
                + groupId
                + ", messageId="
                + messageId
                + ", properties="
                + properties
                + ", timestamp="
                + timestamp
                + ", type="
                + type
                + ", userId="
                + userId
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SegmentTrackEvent}. */
    public static final class Builder {
        private JsonField<SegmentContext> context = JsonField.missing();
        private String event;
        private JsonField<String> groupId = JsonField.missing();
        private String messageId;
        private JsonField<Map<String, Object>> properties = JsonField.missing();
        private JsonField<String> timestamp = JsonField.missing();
        private JsonField<String> type = JsonField.missing();
        private JsonField<String> userId = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Segment's context: only its <code>groupId</code> is read.
         *
         * @param context the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder context(SegmentContext context) {
            this.context = JsonField.ofNullable(context);
            return this;
        }

        /**
         * The event's name, as written in Segment: the event code metrics read.
         *
         * @param event the value
         * @return this builder
         */
        public Builder event(String event) {
            this.event = event;
            return this;
        }

        /**
         * A group id mapped to the top level, read before <code>context.groupId</code>.
         *
         * @param groupId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupId(String groupId) {
            this.groupId = JsonField.ofNullable(groupId);
            return this;
        }

        /**
         * Segment's id of the message: the event's <code>event_id</code>, so Segment's retries
         * count once.
         *
         * @param messageId the value
         * @return this builder
         */
        public Builder messageId(String messageId) {
            this.messageId = messageId;
            return this;
        }

        /**
         * Nested objects are flattened to dotted keys (<code>plan.tier</code>), arrays kept as JSON
         * text, nulls dropped.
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
         * RFC 3339; the time it is received when left out.
         *
         * @param timestamp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timestamp(String timestamp) {
            this.timestamp = JsonField.ofNullable(timestamp);
            return this;
        }

        /**
         * <code>track</code>, when sent.
         *
         * @param type the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder type(String type) {
            this.type = JsonField.ofNullable(type);
            return this;
        }

        /**
         * The user: the customer's alias with <code>customer=user</code>.
         *
         * @param userId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder userId(String userId) {
            this.userId = JsonField.ofNullable(userId);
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
         * The {@code SegmentTrackEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SegmentTrackEvent build() {
            Utils.checkRequired(event, "event");
            Utils.checkRequired(messageId, "messageId");
            return new SegmentTrackEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code SegmentTrackEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SegmentTrackEvent fromJson(String json) {
        return Utils.parse(json, SegmentTrackEvent.class);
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
