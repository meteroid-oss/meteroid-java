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
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One change of a rate card, from its activity.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RateCardChange {
    @JsonProperty("actor")
    private ChangeActor actor;

    @JsonProperty("effective_from")
    private LocalDate effectiveFrom;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private RateCardChangeKind kind;

    @JsonProperty("occurred_at")
    private OffsetDateTime occurredAt;

    @JsonProperty("rates")
    private List<RateChange> rates;

    @JsonProperty("withdrawn")
    private List<Rate> withdrawn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RateCardChange() {}

    private RateCardChange(Builder builder) {
        this.actor = builder.actor;
        this.effectiveFrom = builder.effectiveFrom;
        this.id = builder.id;
        this.kind = builder.kind;
        this.occurredAt = builder.occurredAt;
        this.rates = Utils.copyList(builder.rates);
        this.withdrawn = Utils.copyList(builder.withdrawn);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RateCardChange}.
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
        builder.actor = actor;
        builder.effectiveFrom = effectiveFrom;
        builder.id = id;
        builder.kind = kind;
        builder.occurredAt = occurredAt;
        builder.rates = Utils.mutableList(rates);
        builder.withdrawn = Utils.mutableList(withdrawn);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code actor} property.
     *
     * @return the value, never null
     */
    public ChangeActor actor() {
        return Utils.required(actor, "actor");
    }

    /**
     * The day a batch takes effect.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> effectiveFrom() {
        return Optional.ofNullable(effectiveFrom);
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RateCardChangeKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code occurred_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime occurredAt() {
        return Utils.required(occurredAt, "occurred_at");
    }

    /**
     * What a batch changed.
     *
     * @return the value, empty when unset
     */
    public Optional<List<RateChange>> rates() {
        return Optional.ofNullable(rates);
    }

    /**
     * Scheduled rates a batch withdrew before their day.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Rate>> withdrawn() {
        return Optional.ofNullable(withdrawn);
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
        RateCardChange that = (RateCardChange) o;
        return Objects.equals(actor, that.actor)
                && Objects.equals(effectiveFrom, that.effectiveFrom)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(occurredAt, that.occurredAt)
                && Objects.equals(rates, that.rates)
                && Objects.equals(withdrawn, that.withdrawn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                actor, effectiveFrom, id, kind, occurredAt, rates, withdrawn, additionalProperties);
    }

    @Override
    public String toString() {
        return "RateCardChange{"
                + "actor="
                + actor
                + ", effectiveFrom="
                + effectiveFrom
                + ", id="
                + id
                + ", kind="
                + kind
                + ", occurredAt="
                + occurredAt
                + ", rates="
                + rates
                + ", withdrawn="
                + withdrawn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RateCardChange}. */
    public static final class Builder {
        private ChangeActor actor;
        private LocalDate effectiveFrom;
        private String id;
        private RateCardChangeKind kind;
        private OffsetDateTime occurredAt;
        private List<RateChange> rates;
        private List<Rate> withdrawn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code actor} property.
         *
         * @param actor the value
         * @return this builder
         */
        public Builder actor(ChangeActor actor) {
            this.actor = actor;
            return this;
        }

        /**
         * The day a batch takes effect.
         *
         * @param effectiveFrom the value
         * @return this builder
         */
        public Builder effectiveFrom(LocalDate effectiveFrom) {
            this.effectiveFrom = effectiveFrom;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RateCardChangeKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(RateCardChangeKind.of(kind));
        }

        /**
         * The {@code occurred_at} property.
         *
         * @param occurredAt the value
         * @return this builder
         */
        public Builder occurredAt(OffsetDateTime occurredAt) {
            this.occurredAt = occurredAt;
            return this;
        }

        /**
         * What a batch changed.
         *
         * @param rates the value
         * @return this builder
         */
        public Builder rates(List<RateChange> rates) {
            this.rates = Utils.mutableList(rates);
            return this;
        }

        /**
         * Adds an item to {@code rates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRatesItem(RateChange item) {
            if (this.rates == null) {
                this.rates = new ArrayList<>();
            }
            this.rates.add(item);
            return this;
        }

        /**
         * Scheduled rates a batch withdrew before their day.
         *
         * @param withdrawn the value
         * @return this builder
         */
        public Builder withdrawn(List<Rate> withdrawn) {
            this.withdrawn = Utils.mutableList(withdrawn);
            return this;
        }

        /**
         * Adds an item to {@code withdrawn}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWithdrawnItem(Rate item) {
            if (this.withdrawn == null) {
                this.withdrawn = new ArrayList<>();
            }
            this.withdrawn.add(item);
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
         * The {@code RateCardChange}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RateCardChange build() {
            Utils.checkRequired(actor, "actor");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(occurredAt, "occurred_at");
            return new RateCardChange(this);
        }
    }

    /**
     * Parse {@code json} as {@code RateCardChange}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RateCardChange fromJson(String json) {
        return Utils.parse(json, RateCardChange.class);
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
