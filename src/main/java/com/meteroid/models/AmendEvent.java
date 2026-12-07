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
import com.meteroid.internal.Utils;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * The event to amend, by its customer, and what replaces its timestamp and properties.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AmendEvent {
    @JsonProperty("allow_backfilling")
    private Boolean allowBackfilling;

    @JsonProperty("customer")
    private String customer;

    @JsonProperty("properties")
    private Map<String, AmendEventProperties> properties;

    @JsonProperty("timestamp")
    private OffsetDateTime timestamp;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AmendEvent() {}

    private AmendEvent(Builder builder) {
        this.allowBackfilling = builder.allowBackfilling;
        this.customer = builder.customer;
        this.properties = Utils.copyMap(builder.properties);
        this.timestamp = builder.timestamp;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AmendEvent}.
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
        builder.allowBackfilling = allowBackfilling;
        builder.customer = customer;
        builder.properties = Utils.mutableMap(properties);
        builder.timestamp = timestamp;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Accept a timestamp up to 13 months in the past, not 24 hours. <code>false</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> allowBackfilling() {
        return Optional.ofNullable(allowBackfilling);
    }

    /**
     * The event's customer: its Meteroid id or its external id.
     *
     * @return the value, never null
     */
    public String customer() {
        return Utils.required(customer, "customer");
    }

    /**
     * The corrected properties, as an ingested event's: they replace the stored ones.
     *
     * @return the value, never null
     */
    public Map<String, AmendEventProperties> properties() {
        return Utils.required(properties, "properties");
    }

    /**
     * RFC 3339. Between 24 hours ago and 1 hour from now, or up to 13 months ago with <code>
     * allow_backfilling</code>.
     *
     * @return the value, never null
     */
    public OffsetDateTime timestamp() {
        return Utils.required(timestamp, "timestamp");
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
        AmendEvent that = (AmendEvent) o;
        return Objects.equals(allowBackfilling, that.allowBackfilling)
                && Objects.equals(customer, that.customer)
                && Objects.equals(properties, that.properties)
                && Objects.equals(timestamp, that.timestamp)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                allowBackfilling, customer, properties, timestamp, additionalProperties);
    }

    @Override
    public String toString() {
        return "AmendEvent{"
                + "allowBackfilling="
                + allowBackfilling
                + ", customer="
                + customer
                + ", properties="
                + properties
                + ", timestamp="
                + timestamp
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AmendEvent}. */
    public static final class Builder {
        private Boolean allowBackfilling;
        private String customer;
        private Map<String, AmendEventProperties> properties;
        private OffsetDateTime timestamp;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Accept a timestamp up to 13 months in the past, not 24 hours. <code>false</code> by
         * default.
         *
         * @param allowBackfilling the value
         * @return this builder
         */
        public Builder allowBackfilling(Boolean allowBackfilling) {
            this.allowBackfilling = allowBackfilling;
            return this;
        }

        /**
         * The event's customer: its Meteroid id or its external id.
         *
         * @param customer the value
         * @return this builder
         */
        public Builder customer(String customer) {
            this.customer = customer;
            return this;
        }

        /**
         * The corrected properties, as an ingested event's: they replace the stored ones.
         *
         * @param properties the value
         * @return this builder
         */
        public Builder properties(Map<String, AmendEventProperties> properties) {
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
        public Builder putPropertiesItem(String key, AmendEventProperties item) {
            if (this.properties == null) {
                this.properties = new LinkedHashMap<>();
            }
            this.properties.put(key, item);
            return this;
        }

        /**
         * RFC 3339. Between 24 hours ago and 1 hour from now, or up to 13 months ago with <code>
         * allow_backfilling</code>.
         *
         * @param timestamp the value
         * @return this builder
         */
        public Builder timestamp(OffsetDateTime timestamp) {
            this.timestamp = timestamp;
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
         * The {@code AmendEvent}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AmendEvent build() {
            Utils.checkRequired(customer, "customer");
            Utils.checkRequired(properties, "properties");
            Utils.checkRequired(timestamp, "timestamp");
            return new AmendEvent(this);
        }
    }

    /**
     * Parse {@code json} as {@code AmendEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AmendEvent fromJson(String json) {
        return Utils.parse(json, AmendEvent.class);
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
    @JsonDeserialize(using = AmendEventProperties.Deserializer.class)
    public abstract static class AmendEventProperties {
        private AmendEventProperties() {}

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
        public static AmendEventProperties ofString(String value) {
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
        public static AmendEventProperties ofNumber(Double value) {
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
        public static AmendEventProperties ofBoolean(Boolean value) {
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
        public static final class OfString extends AmendEventProperties {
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
                return "AmendEventProperties.OfString{" + value + "}";
            }
        }

        /** The {@code number} variant. */
        public static final class OfNumber extends AmendEventProperties {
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
                return "AmendEventProperties.OfNumber{" + value + "}";
            }
        }

        /** The {@code boolean} variant. */
        public static final class OfBoolean extends AmendEventProperties {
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
                return "AmendEventProperties.OfBoolean{" + value + "}";
            }
        }

        static final class Deserializer extends Utils.UnionDeserializer<AmendEventProperties> {
            private static final long serialVersionUID = 1L;

            Deserializer() {
                super(AmendEventProperties.class);
            }

            @Override
            protected AmendEventProperties decode(JsonNode node, DeserializationContext ctxt)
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
