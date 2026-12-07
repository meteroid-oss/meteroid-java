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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A step of the customer's way to its first payment.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AdoptionMilestone {
    @JsonProperty("applicable")
    private Boolean applicable;

    @JsonProperty("code")
    private String code;

    @JsonProperty("kind")
    private String kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("occurred_at")
    private String occurredAt;

    @JsonProperty("outside_definition")
    private Boolean outsideDefinition;

    @JsonProperty("required")
    private Boolean required;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AdoptionMilestone() {}

    private AdoptionMilestone(Builder builder) {
        this.applicable = builder.applicable;
        this.code = builder.code;
        this.kind = builder.kind;
        this.name = builder.name;
        this.occurredAt = builder.occurredAt;
        this.outsideDefinition = builder.outsideDefinition;
        this.required = builder.required;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AdoptionMilestone}.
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
        builder.applicable = applicable;
        builder.code = code;
        builder.kind = kind;
        builder.name = name;
        builder.occurredAt = occurredAt;
        builder.outsideDefinition = outsideDefinition;
        builder.required = required;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * False when the step cannot apply to the customer (no quote, no seats…): it is skipped.
     *
     * @return the value, never null
     */
    public Boolean applicable() {
        return Utils.required(applicable, "applicable");
    }

    /**
     * A built-in (<code>FIRST_INVOICE_PAID</code>) or one of yours by its code.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * <code>built_in</code>, <code>usage</code> or <code>reported</code>.
     *
     * @return the value, never null
     */
    public String kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * When it was first reached; absent when it was not.
     *
     * @return the value, empty when unset
     */
    public Optional<String> occurredAt() {
        return Optional.ofNullable(occurredAt);
    }

    /**
     * Recorded, but not one of the steps of your adoption definition.
     *
     * @return the value, never null
     */
    public Boolean outsideDefinition() {
        return Utils.required(outsideDefinition, "outside_definition");
    }

    /**
     * Missing it stops the customer there.
     *
     * @return the value, never null
     */
    public Boolean required() {
        return Utils.required(required, "required");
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
        AdoptionMilestone that = (AdoptionMilestone) o;
        return Objects.equals(applicable, that.applicable)
                && Objects.equals(code, that.code)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(outsideDefinition, that.outsideDefinition)
                && Objects.equals(required, that.required)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                applicable,
                code,
                kind,
                name,
                occurredAt,
                outsideDefinition,
                required,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AdoptionMilestone{"
                + "applicable="
                + applicable
                + ", code="
                + code
                + ", kind="
                + kind
                + ", name="
                + name
                + ", occurredAt="
                + occurredAt
                + ", outsideDefinition="
                + outsideDefinition
                + ", required="
                + required
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AdoptionMilestone}. */
    public static final class Builder {
        private Boolean applicable;
        private String code;
        private String kind;
        private String name;
        private String occurredAt;
        private Boolean outsideDefinition;
        private Boolean required;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * False when the step cannot apply to the customer (no quote, no seats…): it is skipped.
         *
         * @param applicable the value
         * @return this builder
         */
        public Builder applicable(Boolean applicable) {
            this.applicable = applicable;
            return this;
        }

        /**
         * A built-in (<code>FIRST_INVOICE_PAID</code>) or one of yours by its code.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <code>built_in</code>, <code>usage</code> or <code>reported</code>.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(String kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * When it was first reached; absent when it was not.
         *
         * @param occurredAt the value
         * @return this builder
         */
        public Builder occurredAt(String occurredAt) {
            this.occurredAt = occurredAt;
            return this;
        }

        /**
         * Recorded, but not one of the steps of your adoption definition.
         *
         * @param outsideDefinition the value
         * @return this builder
         */
        public Builder outsideDefinition(Boolean outsideDefinition) {
            this.outsideDefinition = outsideDefinition;
            return this;
        }

        /**
         * Missing it stops the customer there.
         *
         * @param required the value
         * @return this builder
         */
        public Builder required(Boolean required) {
            this.required = required;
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
         * The {@code AdoptionMilestone}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AdoptionMilestone build() {
            Utils.checkRequired(applicable, "applicable");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(outsideDefinition, "outside_definition");
            Utils.checkRequired(required, "required");
            return new AdoptionMilestone(this);
        }
    }

    /**
     * Parse {@code json} as {@code AdoptionMilestone}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AdoptionMilestone fromJson(String json) {
        return Utils.parse(json, AdoptionMilestone.class);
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
