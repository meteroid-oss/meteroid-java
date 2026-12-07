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
 * A plan: a price sheet sold in versions. Its live fields (name, description, listing) change in
 * place; what it bills is in its versions, written through a draft and published.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Plan {
    @JsonProperty("active_version")
    private Integer activeVersion;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("family")
    private ProductFamilyRef family;

    @JsonProperty("has_draft")
    private Boolean hasDraft;

    @JsonProperty("id")
    private String id;

    @JsonProperty("listing")
    private Listing listing;

    @JsonProperty("name")
    private String name;

    @JsonProperty("offer")
    private PlanOffer offer;

    @JsonProperty("sold_for")
    private ResourceTypeRef soldFor;

    @JsonProperty("status")
    private PlanStatus status;

    @JsonProperty("type")
    private PlanType type;

    @JsonProperty("version")
    private PlanVersion version;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Plan() {}

    private Plan(Builder builder) {
        this.activeVersion = builder.activeVersion;
        this.archived = builder.archived;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.family = builder.family;
        this.hasDraft = builder.hasDraft;
        this.id = builder.id;
        this.listing = builder.listing;
        this.name = builder.name;
        this.offer = builder.offer;
        this.soldFor = builder.soldFor;
        this.status = builder.status;
        this.type = builder.type;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Plan}.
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
        builder.activeVersion = activeVersion;
        builder.archived = archived;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.family = family;
        builder.hasDraft = hasDraft;
        builder.id = id;
        builder.listing = listing;
        builder.name = name;
        builder.offer = offer;
        builder.soldFor = soldFor;
        builder.status = status;
        builder.type = type;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The number of the version new subscriptions get.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> activeVersion() {
        return Optional.ofNullable(activeVersion);
    }

    /**
     * <code>status</code> is <code>archived</code>, as every archivable resource says it.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * Unique per tenant, immutable; paths take it in place of the id.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * When the plan was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What the plan is, in the tenant's words.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * The product family it is sold in.
     *
     * @return the value, never null
     */
    public ProductFamilyRef family() {
        return Utils.required(family, "family");
    }

    /**
     * A draft is being written: read it with <code>?version=draft</code>.
     *
     * @return the value, never null
     */
    public Boolean hasDraft() {
        return Utils.required(hasDraft, "has_draft");
    }

    /**
     * The plan's id, <code>plan_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * How it reads on its family's pricing page and self-serve ladder.
     *
     * @return the value, never null
     */
    public Listing listing() {
        return Utils.required(listing, "listing");
    }

    /**
     * What a buyer reads, on the pricing page, the portal and invoices.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Its start offer, the same on every version: a trial, grants or both; absent when it has none.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanOffer> offer() {
        return Optional.ofNullable(offer);
    }

    /**
     * The resource type its subscriptions are for; none: the customer.
     *
     * @return the value, empty when unset
     */
    public Optional<ResourceTypeRef> soldFor() {
        return Optional.ofNullable(soldFor);
    }

    /**
     * Draft, active, inactive or archived.
     *
     * @return the value, never null
     */
    public PlanStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Standard, free or custom.
     *
     * @return the value, never null
     */
    public PlanType type() {
        return Utils.required(type, "type");
    }

    /**
     * The version asked (<code>?version=</code>); left out of lists.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanVersion> version() {
        return Optional.ofNullable(version);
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
        Plan that = (Plan) o;
        return Objects.equals(activeVersion, that.activeVersion)
                && Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(family, that.family)
                && Objects.equals(hasDraft, that.hasDraft)
                && Objects.equals(id, that.id)
                && Objects.equals(listing, that.listing)
                && Objects.equals(name, that.name)
                && Objects.equals(offer, that.offer)
                && Objects.equals(soldFor, that.soldFor)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                activeVersion,
                archived,
                code,
                createdAt,
                description,
                family,
                hasDraft,
                id,
                listing,
                name,
                offer,
                soldFor,
                status,
                type,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Plan{"
                + "activeVersion="
                + activeVersion
                + ", archived="
                + archived
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", family="
                + family
                + ", hasDraft="
                + hasDraft
                + ", id="
                + id
                + ", listing="
                + listing
                + ", name="
                + name
                + ", offer="
                + offer
                + ", soldFor="
                + soldFor
                + ", status="
                + status
                + ", type="
                + type
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Plan}. */
    public static final class Builder {
        private Integer activeVersion;
        private Boolean archived;
        private String code;
        private OffsetDateTime createdAt;
        private String description;
        private ProductFamilyRef family;
        private Boolean hasDraft;
        private String id;
        private Listing listing;
        private String name;
        private PlanOffer offer;
        private ResourceTypeRef soldFor;
        private PlanStatus status;
        private PlanType type;
        private PlanVersion version;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The number of the version new subscriptions get.
         *
         * @param activeVersion the value
         * @return this builder
         */
        public Builder activeVersion(Integer activeVersion) {
            this.activeVersion = activeVersion;
            return this;
        }

        /**
         * <code>status</code> is <code>archived</code>, as every archivable resource says it.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * Unique per tenant, immutable; paths take it in place of the id.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * When the plan was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What the plan is, in the tenant's words.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The product family it is sold in.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(ProductFamilyRef family) {
            this.family = family;
            return this;
        }

        /**
         * A draft is being written: read it with <code>?version=draft</code>.
         *
         * @param hasDraft the value
         * @return this builder
         */
        public Builder hasDraft(Boolean hasDraft) {
            this.hasDraft = hasDraft;
            return this;
        }

        /**
         * The plan's id, <code>plan_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * How it reads on its family's pricing page and self-serve ladder.
         *
         * @param listing the value
         * @return this builder
         */
        public Builder listing(Listing listing) {
            this.listing = listing;
            return this;
        }

        /**
         * What a buyer reads, on the pricing page, the portal and invoices.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Its start offer, the same on every version: a trial, grants or both; absent when it has
         * none.
         *
         * @param offer the value
         * @return this builder
         */
        public Builder offer(PlanOffer offer) {
            this.offer = offer;
            return this;
        }

        /**
         * The resource type its subscriptions are for; none: the customer.
         *
         * @param soldFor the value
         * @return this builder
         */
        public Builder soldFor(ResourceTypeRef soldFor) {
            this.soldFor = soldFor;
            return this;
        }

        /**
         * Draft, active, inactive or archived.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(PlanStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Draft, active, inactive or archived.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(PlanStatus.of(status));
        }

        /**
         * Standard, free or custom.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(PlanType type) {
            this.type = type;
            return this;
        }

        /**
         * Standard, free or custom.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(PlanType.of(type));
        }

        /**
         * The version asked (<code>?version=</code>); left out of lists.
         *
         * @param version the value
         * @return this builder
         */
        public Builder version(PlanVersion version) {
            this.version = version;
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
         * The {@code Plan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Plan build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(family, "family");
            Utils.checkRequired(hasDraft, "has_draft");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(listing, "listing");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(type, "type");
            return new Plan(this);
        }
    }

    /**
     * Parse {@code json} as {@code Plan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Plan fromJson(String json) {
        return Utils.parse(json, Plan.class);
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
