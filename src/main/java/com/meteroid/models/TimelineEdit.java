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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TimelineEdit {
    @JsonProperty("months")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> months = JsonField.missing();

    @JsonProperty("ops")
    private List<TimelineOp> ops;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TimelineEdit() {}

    private TimelineEdit(Builder builder) {
        this.months = builder.months;
        this.ops = Utils.copyList(builder.ops);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TimelineEdit}.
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
        builder.months = months;
        builder.ops = Utils.mutableList(ops);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * How far the projection of a preview reads, 1 to 60 months; 12 by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> months() {
        return months.asOptional();
    }

    /**
     * The {@code ops} property.
     *
     * @return the value, never null
     */
    public List<TimelineOp> ops() {
        return Utils.required(ops, "ops");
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
        TimelineEdit that = (TimelineEdit) o;
        return Objects.equals(months, that.months)
                && Objects.equals(ops, that.ops)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(months, ops, additionalProperties);
    }

    @Override
    public String toString() {
        return "TimelineEdit{"
                + "months="
                + months
                + ", ops="
                + ops
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TimelineEdit}. */
    public static final class Builder {
        private JsonField<Integer> months = JsonField.missing();
        private List<TimelineOp> ops;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * How far the projection of a preview reads, 1 to 60 months; 12 by default.
         *
         * @param months the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder months(Integer months) {
            this.months = JsonField.ofNullable(months);
            return this;
        }

        /**
         * The {@code ops} property.
         *
         * @param ops the value
         * @return this builder
         */
        public Builder ops(List<TimelineOp> ops) {
            this.ops = Utils.mutableList(ops);
            return this;
        }

        /**
         * Adds an item to {@code ops}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOpsItem(TimelineOp item) {
            if (this.ops == null) {
                this.ops = new ArrayList<>();
            }
            this.ops.add(item);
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
         * The {@code TimelineEdit}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TimelineEdit build() {
            Utils.checkRequired(ops, "ops");
            return new TimelineEdit(this);
        }
    }

    /**
     * Parse {@code json} as {@code TimelineEdit}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelineEdit fromJson(String json) {
        return Utils.parse(json, TimelineEdit.class);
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
