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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An entry of the timeline a change rewrites, and what the change does to it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TimelineEntry {
    @JsonProperty("date")
    private LocalDate date;

    @JsonProperty("details")
    private List<String> details;

    @JsonProperty("effect")
    private TimelineChangeEffect effect;

    @JsonProperty("label")
    private String label;

    @JsonProperty("owner_id")
    private String ownerId;

    @JsonProperty("owner_type")
    private TimelineOwnerType ownerType;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TimelineEntry() {}

    private TimelineEntry(Builder builder) {
        this.date = builder.date;
        this.details = Utils.copyList(builder.details);
        this.effect = builder.effect;
        this.label = builder.label;
        this.ownerId = builder.ownerId;
        this.ownerType = builder.ownerType;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TimelineEntry}.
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
        builder.date = date;
        builder.details = Utils.mutableList(details);
        builder.effect = effect;
        builder.label = label;
        builder.ownerId = ownerId;
        builder.ownerType = ownerType;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code date} property.
     *
     * @return the value, never null
     */
    public LocalDate date() {
        return Utils.required(date, "date");
    }

    /**
     * The inactive terms, or why it was dropped.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> details() {
        return Optional.ofNullable(details);
    }

    /**
     * The {@code effect} property.
     *
     * @return the value, never null
     */
    public TimelineChangeEffect effect() {
        return Utils.required(effect, "effect");
    }

    /**
     * The {@code label} property.
     *
     * @return the value, never null
     */
    public String label() {
        return Utils.required(label, "label");
    }

    /**
     * The {@code owner_id} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> ownerId() {
        return Optional.ofNullable(ownerId);
    }

    /**
     * The {@code owner_type} property.
     *
     * @return the value, never null
     */
    public TimelineOwnerType ownerType() {
        return Utils.required(ownerType, "owner_type");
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
        TimelineEntry that = (TimelineEntry) o;
        return Objects.equals(date, that.date)
                && Objects.equals(details, that.details)
                && Objects.equals(effect, that.effect)
                && Objects.equals(label, that.label)
                && Objects.equals(ownerId, that.ownerId)
                && Objects.equals(ownerType, that.ownerType)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, details, effect, label, ownerId, ownerType, additionalProperties);
    }

    @Override
    public String toString() {
        return "TimelineEntry{"
                + "date="
                + date
                + ", details="
                + details
                + ", effect="
                + effect
                + ", label="
                + label
                + ", ownerId="
                + ownerId
                + ", ownerType="
                + ownerType
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TimelineEntry}. */
    public static final class Builder {
        private LocalDate date;
        private List<String> details;
        private TimelineChangeEffect effect;
        private String label;
        private String ownerId;
        private TimelineOwnerType ownerType;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code date} property.
         *
         * @param date the value
         * @return this builder
         */
        public Builder date(LocalDate date) {
            this.date = date;
            return this;
        }

        /**
         * The inactive terms, or why it was dropped.
         *
         * @param details the value
         * @return this builder
         */
        public Builder details(List<String> details) {
            this.details = Utils.mutableList(details);
            return this;
        }

        /**
         * Adds an item to {@code details}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDetailsItem(String item) {
            if (this.details == null) {
                this.details = new ArrayList<>();
            }
            this.details.add(item);
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value
         * @return this builder
         */
        public Builder effect(TimelineChangeEffect effect) {
            this.effect = effect;
            return this;
        }

        /**
         * The {@code effect} property.
         *
         * @param effect the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder effect(String effect) {
            return effect(TimelineChangeEffect.of(effect));
        }

        /**
         * The {@code label} property.
         *
         * @param label the value
         * @return this builder
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * The {@code owner_id} property.
         *
         * @param ownerId the value
         * @return this builder
         */
        public Builder ownerId(String ownerId) {
            this.ownerId = ownerId;
            return this;
        }

        /**
         * The {@code owner_type} property.
         *
         * @param ownerType the value
         * @return this builder
         */
        public Builder ownerType(TimelineOwnerType ownerType) {
            this.ownerType = ownerType;
            return this;
        }

        /**
         * The {@code owner_type} property.
         *
         * @param ownerType the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder ownerType(String ownerType) {
            return ownerType(TimelineOwnerType.of(ownerType));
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
         * The {@code TimelineEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TimelineEntry build() {
            Utils.checkRequired(date, "date");
            Utils.checkRequired(effect, "effect");
            Utils.checkRequired(label, "label");
            Utils.checkRequired(ownerType, "owner_type");
            return new TimelineEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code TimelineEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelineEntry fromJson(String json) {
        return Utils.parse(json, TimelineEntry.class);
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
