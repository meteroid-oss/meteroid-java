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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An offer the cancel flow makes for the reasons naming it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class RetentionOfferDefinition {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime archivedAt;

    @JsonProperty("coupon")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private CouponRef coupon;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("id")
    private String id;

    @JsonProperty("kind")
    private RetentionOfferKind kind;

    @JsonProperty("offer")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OfferRef offer;

    @JsonProperty("plan")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private PlanRef plan;

    @JsonProperty("title")
    private String title;

    @JsonProperty("unavailable")
    private Boolean unavailable;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private RetentionOfferDefinition() {}

    private RetentionOfferDefinition(Builder builder) {
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.coupon = builder.coupon;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.id = builder.id;
        this.kind = builder.kind;
        this.offer = builder.offer;
        this.plan = builder.plan;
        this.title = builder.title;
        this.unavailable = builder.unavailable;
        this.updatedAt = builder.updatedAt;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code RetentionOfferDefinition}.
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
        builder.archived = archived;
        builder.archivedAt = archivedAt;
        builder.coupon = coupon;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.id = id;
        builder.kind = kind;
        builder.offer = offer;
        builder.plan = plan;
        builder.title = title;
        builder.unavailable = unavailable;
        builder.updatedAt = updatedAt;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code archived} property.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * The {@code archived_at} property.
     *
     * @return the value, empty when null
     */
    public Optional<OffsetDateTime> archivedAt() {
        return Optional.ofNullable(archivedAt);
    }

    /**
     * A <code>coupon</code> offer's coupon.
     *
     * @return the value, empty when null
     */
    public Optional<CouponRef> coupon() {
        return Optional.ofNullable(coupon);
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, never null
     */
    public String description() {
        return Utils.required(description, "description");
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
     * Fixed once created.
     *
     * @return the value, never null
     */
    public RetentionOfferKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * A <code>catalog_offer</code> offer's offer, or the offer a <code>coupon</code> offer's coupon
     * gives.
     *
     * @return the value, empty when null
     */
    public Optional<OfferRef> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * A <code>plan_change</code> offer's plan, with the option it moves to; no option: the
     * subscription's own when sold in its currency, else the one billing on the same period, else
     * the first.
     *
     * @return the value, empty when null
     */
    public Optional<PlanRef> plan() {
        return Optional.ofNullable(plan);
    }

    /**
     * What the customer reads first.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * Its coupon or offer is archived, or its plan no longer sells its option: the flow skips it.
     *
     * @return the value, never null
     */
    public Boolean unavailable() {
        return Utils.required(unavailable, "unavailable");
    }

    /**
     * The {@code updated_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime updatedAt() {
        return Utils.required(updatedAt, "updated_at");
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
        RetentionOfferDefinition that = (RetentionOfferDefinition) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(coupon, that.coupon)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(id, that.id)
                && Objects.equals(kind, that.kind)
                && Objects.equals(offer, that.offer)
                && Objects.equals(plan, that.plan)
                && Objects.equals(title, that.title)
                && Objects.equals(unavailable, that.unavailable)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                archivedAt,
                coupon,
                createdAt,
                description,
                id,
                kind,
                offer,
                plan,
                title,
                unavailable,
                updatedAt,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "RetentionOfferDefinition{"
                + "archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", coupon="
                + coupon
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", id="
                + id
                + ", kind="
                + kind
                + ", offer="
                + offer
                + ", plan="
                + plan
                + ", title="
                + title
                + ", unavailable="
                + unavailable
                + ", updatedAt="
                + updatedAt
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link RetentionOfferDefinition}. */
    public static final class Builder {
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private CouponRef coupon;
        private OffsetDateTime createdAt;
        private String description;
        private String id;
        private RetentionOfferKind kind;
        private OfferRef offer;
        private PlanRef plan;
        private String title;
        private Boolean unavailable;
        private OffsetDateTime updatedAt;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code archived} property.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * The {@code archived_at} property.
         *
         * @param archivedAt the value
         * @return this builder
         */
        public Builder archivedAt(OffsetDateTime archivedAt) {
            this.archivedAt = archivedAt;
            return this;
        }

        /**
         * A <code>coupon</code> offer's coupon.
         *
         * @param coupon the value
         * @return this builder
         */
        public Builder coupon(CouponRef coupon) {
            this.coupon = coupon;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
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
         * Fixed once created.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RetentionOfferKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * Fixed once created.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(RetentionOfferKind.of(kind));
        }

        /**
         * A <code>catalog_offer</code> offer's offer, or the offer a <code>coupon</code> offer's
         * coupon gives.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(OfferRef offer) {
            this.offer = offer;
            return this;
        }

        /**
         * A <code>plan_change</code> offer's plan, with the option it moves to; no option: the
         * subscription's own when sold in its currency, else the one billing on the same period,
         * else the first.
         *
         * @param plan the value
         * @return this builder
         */
        public Builder plan(PlanRef plan) {
            this.plan = plan;
            return this;
        }

        /**
         * What the customer reads first.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * Its coupon or offer is archived, or its plan no longer sells its option: the flow skips
         * it.
         *
         * @param unavailable the value
         * @return this builder
         */
        public Builder unavailable(Boolean unavailable) {
            this.unavailable = unavailable;
            return this;
        }

        /**
         * The {@code updated_at} property.
         *
         * @param updatedAt the value
         * @return this builder
         */
        public Builder updatedAt(OffsetDateTime updatedAt) {
            this.updatedAt = updatedAt;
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
         * The {@code RetentionOfferDefinition}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public RetentionOfferDefinition build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(description, "description");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(title, "title");
            Utils.checkRequired(unavailable, "unavailable");
            Utils.checkRequired(updatedAt, "updated_at");
            return new RetentionOfferDefinition(this);
        }
    }

    /**
     * Parse {@code json} as {@code RetentionOfferDefinition}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static RetentionOfferDefinition fromJson(String json) {
        return Utils.parse(json, RetentionOfferDefinition.class);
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
