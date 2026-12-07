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

/**
 * It moves to <code>plan</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class SwitchWithoutPaymentMethod {
    @JsonProperty("plan")
    private PlanRef plan;

    @JsonProperty("type")
    private String type = "switch";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private SwitchWithoutPaymentMethod() {}

    private SwitchWithoutPaymentMethod(Builder builder) {
        this.plan = builder.plan;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code SwitchWithoutPaymentMethod}.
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
        builder.plan = plan;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The plan switched to, at its version.
     *
     * @return the value, never null
     */
    public PlanRef plan() {
        return Utils.required(plan, "plan");
    }

    /**
     * <code>switch</code>: names this variant of <code>TrialMissingPaymentMethod</code>.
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
        SwitchWithoutPaymentMethod that = (SwitchWithoutPaymentMethod) o;
        return Objects.equals(plan, that.plan)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(plan, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "SwitchWithoutPaymentMethod{"
                + "plan="
                + plan
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link SwitchWithoutPaymentMethod}. */
    public static final class Builder {
        private PlanRef plan;
        private String type = "switch";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The plan switched to, at its version.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * <code>switch</code>: names this variant of <code>TrialMissingPaymentMethod</code>.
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
         * The {@code SwitchWithoutPaymentMethod}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public SwitchWithoutPaymentMethod build() {
            Utils.checkRequired(plan, "plan");
            Utils.checkRequired(type, "type");
            return new SwitchWithoutPaymentMethod(this);
        }
    }

    /**
     * Parse {@code json} as {@code SwitchWithoutPaymentMethod}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static SwitchWithoutPaymentMethod fromJson(String json) {
        return Utils.parse(json, SwitchWithoutPaymentMethod.class);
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
