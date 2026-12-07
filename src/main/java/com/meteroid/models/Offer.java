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
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * An offer: what a subscription is given beside its plan, a trial, grants or both. Its edits reach
 * the subscriptions given it later; those given it keep what they were given.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Offer {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("archived_at")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OffsetDateTime archivedAt;

    @JsonProperty("catalog")
    private Boolean catalog;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private String description;

    @JsonProperty("eligibility")
    private OfferEligibility eligibility;

    @JsonProperty("grants")
    private List<OfferGrant> grants;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OfferTrial trial;

    @JsonProperty("updated_at")
    private OffsetDateTime updatedAt;

    @JsonProperty("used_by")
    private OfferUsedBy usedBy;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Offer() {}

    private Offer(Builder builder) {
        this.archived = builder.archived;
        this.archivedAt = builder.archivedAt;
        this.catalog = builder.catalog;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.eligibility = builder.eligibility;
        this.grants = Utils.copyList(builder.grants);
        this.id = builder.id;
        this.name = builder.name;
        this.trial = builder.trial;
        this.updatedAt = builder.updatedAt;
        this.usedBy = builder.usedBy;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Offer}.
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
        builder.catalog = catalog;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.eligibility = eligibility;
        builder.grants = Utils.mutableList(grants);
        builder.id = id;
        builder.name = name;
        builder.trial = trial;
        builder.updatedAt = updatedAt;
        builder.usedBy = usedBy;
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
     * A catalog offer, listed and named by its code or id; <code>false</code>: a plan's own start
     * offer, or a discount coupon's, edited on its plan or coupon.
     *
     * @return the value, never null
     */
    public Boolean catalog() {
        return Utils.required(catalog, "catalog");
    }

    /**
     * Unique per tenant, immutable; paths and every body naming an offer take it in place of the
     * id.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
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
     * @return the value, empty when null
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * The {@code eligibility} property.
     *
     * @return the value, never null
     */
    public OfferEligibility eligibility() {
        return Utils.required(eligibility, "eligibility");
    }

    /**
     * In the order they were written.
     *
     * @return the value, never null
     */
    public List<OfferGrant> grants() {
        return Utils.required(grants, "grants");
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
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * <code>null</code>: it gives its grants only.
     *
     * @return the value, empty when null
     */
    public Optional<OfferTrial> trial() {
        return Optional.ofNullable(trial);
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
     * The {@code used_by} property.
     *
     * @return the value, never null
     */
    public OfferUsedBy usedBy() {
        return Utils.required(usedBy, "used_by");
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
        Offer that = (Offer) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(archivedAt, that.archivedAt)
                && Objects.equals(catalog, that.catalog)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(grants, that.grants)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(trial, that.trial)
                && Objects.equals(updatedAt, that.updatedAt)
                && Objects.equals(usedBy, that.usedBy)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                archivedAt,
                catalog,
                code,
                createdAt,
                description,
                eligibility,
                grants,
                id,
                name,
                trial,
                updatedAt,
                usedBy,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Offer{"
                + "archived="
                + archived
                + ", archivedAt="
                + archivedAt
                + ", catalog="
                + catalog
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", eligibility="
                + eligibility
                + ", grants="
                + grants
                + ", id="
                + id
                + ", name="
                + name
                + ", trial="
                + trial
                + ", updatedAt="
                + updatedAt
                + ", usedBy="
                + usedBy
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Offer}. */
    public static final class Builder {
        private Boolean archived;
        private OffsetDateTime archivedAt;
        private Boolean catalog;
        private String code;
        private OffsetDateTime createdAt;
        private String description;
        private OfferEligibility eligibility;
        private List<OfferGrant> grants;
        private String id;
        private String name;
        private OfferTrial trial;
        private OffsetDateTime updatedAt;
        private OfferUsedBy usedBy;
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
         * A catalog offer, listed and named by its code or id; <code>false</code>: a plan's own
         * start offer, or a discount coupon's, edited on its plan or coupon.
         *
         * @param catalog the value
         * @return this builder
         */
        public Builder catalog(Boolean catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * Unique per tenant, immutable; paths and every body naming an offer take it in place of
         * the id.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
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
         * The {@code eligibility} property.
         *
         * @param eligibility the value
         * @return this builder
         */
        public Builder eligibility(OfferEligibility eligibility) {
            this.eligibility = eligibility;
            return this;
        }

        /**
         * In the order they were written.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<OfferGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(OfferGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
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
         * <code>null</code>: it gives its grants only.
         *
         * @param trial the value
         * @return this builder
         */
        public Builder trial(OfferTrial trial) {
            this.trial = trial;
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
         * The {@code used_by} property.
         *
         * @param usedBy the value
         * @return this builder
         */
        public Builder usedBy(OfferUsedBy usedBy) {
            this.usedBy = usedBy;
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
         * The {@code Offer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Offer build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(catalog, "catalog");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(eligibility, "eligibility");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(updatedAt, "updated_at");
            Utils.checkRequired(usedBy, "used_by");
            return new Offer(this);
        }
    }

    /**
     * Parse {@code json} as {@code Offer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Offer fromJson(String json) {
        return Utils.parse(json, Offer.class);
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
