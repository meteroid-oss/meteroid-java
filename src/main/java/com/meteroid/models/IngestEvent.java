// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.meteroid.internal.JsonField;
import com.meteroid.internal.Utils;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One usage event.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IngestEvent {
    @JsonProperty("code")
    private String code;

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("event_id")
    private String eventId;

    @JsonProperty("properties")
    private Map<String, IngestEventProperties> properties;

    @JsonProperty("timestamp")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> timestamp = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IngestEvent() {}

    private IngestEvent(Builder builder) {
        this.code = builder.code;
        this.customer = builder.customer;
        this.eventId = builder.eventId;
        this.properties = Utils.copyMap(builder.properties);
        this.timestamp = builder.timestamp;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IngestEvent}.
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
        builder.customer = customer;
        builder.eventId = eventId;
        builder.properties = Utils.mutableMap(properties);
        builder.timestamp = timestamp;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The event code (<code>api_calls</code>): every metric of this <code>event_code</code> reads
     * the event.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The customer: its Meteroid id, or its external id.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * 1 to 255 characters; a UUID or ULID is recommended. An event is deduplicated by its <code>
     * event_id</code> and <code>customer</code>: the first copy received is kept, later copies are
     * ignored.
     *
     * @return the value, never null
     */
    public String eventId() {
        return Utils.required(eventId, "event_id");
    }

    /**
     * What metrics filter, group and aggregate by.
     *
     * @return the value, empty when unset
     */
    public Optional<Map<String, IngestEventProperties>> properties() {
        return Optional.ofNullable(properties);
    }

    /**
     * RFC 3339; the time it is received when left out. Between 24 hours ago and 1 hour from now, or
     * up to 13 months ago with <code>allow_backfilling</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> timestamp() {
        return timestamp.asOptional();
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
        IngestEvent that = (IngestEvent) o;
        return Objects.equals(code, that.code)
                && Objects.equals(customer, that.customer)
                && Objects.equals(eventId, that.eventId)
                && Objects.equals(properties, that.properties)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, customer, eventId, properties, timestamp, additionalProperties);
    }

    @Override
    public String toString() {
        return "IngestEvent{"
                + "code="
                + code
                + ", customer="
                + customer
                + ", eventId="
                + eventId
                + ", properties="
                + properties
                + ", timestamp="
                + timestamp
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IngestEvent}. */
    public static final class Builder {
        private String code;
        private String customer;
        private String eventId;
        private Map<String, IngestEventProperties> properties;
        private JsonField<OffsetDateTime> timestamp = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The event code (<code>api_calls</code>): every metric of this <code>event_code</code>
         * reads the event.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The customer: its Meteroid id, or its external id.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * 1 to 255 characters; a UUID or ULID is recommended. An event is deduplicated by its
         * <code>event_id</code> and <code>customer</code>: the first copy received is kept, later
         * copies are ignored.
         *
         * @param eventId the value
         * @return this builder
         */
        public Builder eventId(String eventId) {
            this.eventId = eventId;
            return this;
        }

        /**
         * What metrics filter, group and aggregate by.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(Map<String, IngestEventProperties> properties) {
            this.properties = Utils.mutableMap(properties);
            return this;
        }

        /**
         * Puts an entry in {@code properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putPropertiesItem(String key, IngestEventProperties item) {
            if (this.properties == null) {
                this.properties = new LinkedHashMap<>();
            }
            this.properties.put(key, item);
            return this;
        }

        /**
         * RFC 3339; the time it is received when left out. Between 24 hours ago and 1 hour from
         * now, or up to 13 months ago with <code>allow_backfilling</code>.
         *
         * @param timestamp the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = JsonField.ofNullable(timestamp);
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
         * The {@code IngestEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IngestEvent build() {
            Utils.checkRequired(code, "code");
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(eventId, "event_id");
            return new IngestEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code IngestEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IngestEvent fromJson(String json) {
        return Utils.parse(json, IngestEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /**
     * One of a JSON string, a JSON number or a JSON boolean, told apart by JSON type: {@code of...}
     * builds one, {@code is...} and {@code as...} read it, and so does {@link #accept} with a
     * {@link Visitor}.
     */
    @JsonDeserialize(using = IngestEventProperties.Deserializer.class)
    public abstract static class IngestEventProperties {
        private IngestEventProperties() {}

        /**
         * The value, as sent.
         *
         * @return the value of the variant
         */
        @JsonValue
        public abstract Object getValue();

        /**
         * Calls the method of {@code visitor} for this variant.
         *
         * @param <R> the result type
         * @param visitor the visitor
         * @return the result of the visitor
         */
        public abstract <R> R accept(Visitor<R> visitor);

        /**
         * A function of each variant, called by {@link #accept}.
         *
         * @param <R> the result type
         */
        public interface Visitor<R> {
            /**
             * Visits the {@code string} variant.
             *
             * @param value the value
             * @return the result
             */
            R visitString(String value);

            /**
             * Visits the {@code number} variant.
             *
             * @param value the value
             * @return the result
             */
            R visitNumber(Double value);

            /**
             * Visits the {@code boolean} variant.
             *
             * @param value the value
             * @return the result
             */
            R visitBoolean(Boolean value);
        }

        /**
         * The {@code string} variant.
         *
         * @param value the value
         * @return the union holding it
         */
        public static IngestEventProperties ofString(String value) {
            return new OfString(Objects.requireNonNull(value, "value"));
        }

        /**
         * Whether this is the {@code string} variant.
         *
         * @return whether it is
         */
        public boolean isString() {
            return this instanceof OfString;
        }

        /**
         * The value of the {@code string} variant.
         *
         * @return the value
         * @throws IllegalStateException if this is another variant
         */
        public String asString() {
            if (this instanceof OfString) {
                return ((OfString) this).value;
            }
            throw new IllegalStateException("not the string variant: " + this);
        }

        /**
         * The {@code number} variant.
         *
         * @param value the value
         * @return the union holding it
         */
        public static IngestEventProperties ofNumber(Double value) {
            return new OfNumber(Objects.requireNonNull(value, "value"));
        }

        /**
         * Whether this is the {@code number} variant.
         *
         * @return whether it is
         */
        public boolean isNumber() {
            return this instanceof OfNumber;
        }

        /**
         * The value of the {@code number} variant.
         *
         * @return the value
         * @throws IllegalStateException if this is another variant
         */
        public Double asNumber() {
            if (this instanceof OfNumber) {
                return ((OfNumber) this).value;
            }
            throw new IllegalStateException("not the number variant: " + this);
        }

        /**
         * The {@code boolean} variant.
         *
         * @param value the value
         * @return the union holding it
         */
        public static IngestEventProperties ofBoolean(Boolean value) {
            return new OfBoolean(Objects.requireNonNull(value, "value"));
        }

        /**
         * Whether this is the {@code boolean} variant.
         *
         * @return whether it is
         */
        public boolean isBoolean() {
            return this instanceof OfBoolean;
        }

        /**
         * The value of the {@code boolean} variant.
         *
         * @return the value
         * @throws IllegalStateException if this is another variant
         */
        public Boolean asBoolean() {
            if (this instanceof OfBoolean) {
                return ((OfBoolean) this).value;
            }
            throw new IllegalStateException("not the boolean variant: " + this);
        }

        /** The {@code string} variant. */
        public static final class OfString extends IngestEventProperties {
            private final String value;

            private OfString(String value) {
                this.value = value;
            }

            @Override
            @JsonValue
            public String getValue() {
                return value;
            }

            @Override
            public <R> R accept(Visitor<R> visitor) {
                return visitor.visitString(value);
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof OfString && value.equals(((OfString) o).value);
            }

            @Override
            public int hashCode() {
                return value.hashCode();
            }

            @Override
            public String toString() {
                return "IngestEventProperties.OfString{" + value + "}";
            }
        }

        /** The {@code number} variant. */
        public static final class OfNumber extends IngestEventProperties {
            private final Double value;

            private OfNumber(Double value) {
                this.value = value;
            }

            @Override
            @JsonValue
            public Double getValue() {
                return value;
            }

            @Override
            public <R> R accept(Visitor<R> visitor) {
                return visitor.visitNumber(value);
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof OfNumber && value.equals(((OfNumber) o).value);
            }

            @Override
            public int hashCode() {
                return value.hashCode();
            }

            @Override
            public String toString() {
                return "IngestEventProperties.OfNumber{" + value + "}";
            }
        }

        /** The {@code boolean} variant. */
        public static final class OfBoolean extends IngestEventProperties {
            private final Boolean value;

            private OfBoolean(Boolean value) {
                this.value = value;
            }

            @Override
            @JsonValue
            public Boolean getValue() {
                return value;
            }

            @Override
            public <R> R accept(Visitor<R> visitor) {
                return visitor.visitBoolean(value);
            }

            @Override
            public boolean equals(Object o) {
                return o instanceof OfBoolean && value.equals(((OfBoolean) o).value);
            }

            @Override
            public int hashCode() {
                return value.hashCode();
            }

            @Override
            public String toString() {
                return "IngestEventProperties.OfBoolean{" + value + "}";
            }
        }

        static final class Deserializer extends Utils.UnionDeserializer<IngestEventProperties> {
            private static final long serialVersionUID = 1L;

            Deserializer() {
                super(IngestEventProperties.class);
            }

            @Override
            protected IngestEventProperties decode(JsonNode node, DeserializationContext ctxt)
                    throws IOException {
                if (node.isNumber()) {
                    return new OfNumber(read(node, ctxt, new TypeReference<Double>() {}));
                }
                if (node.isBoolean()) {
                    return new OfBoolean(read(node, ctxt, new TypeReference<Boolean>() {}));
                }
                if (node.isTextual()) {
                    return new OfString(read(node, ctxt, new TypeReference<String>() {}));
                }
                return null;
            }
        }
    }
}
