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
 * A charge sold beside a plan: one product, priced per currency and cadence, the subscription's
 * cadence picking its price. A plan version offers it (<code>add_ons</code>), a subscription holds
 * it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AddOn {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("charge")
    private Charge charge;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("entitlements")
    private List<Entitlement> entitlements;

    @JsonProperty("id")
    private String id;

    @JsonProperty("max_instances")
    private Integer maxInstances;

    @JsonProperty("name")
    private String name;

    @JsonProperty("self_serviceable")
    private Boolean selfServiceable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AddOn() {}

    private AddOn(Builder builder) {
        this.archived = builder.archived;
        this.charge = builder.charge;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.id = builder.id;
        this.maxInstances = builder.maxInstances;
        this.name = builder.name;
        this.selfServiceable = builder.selfServiceable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AddOn}.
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
        builder.charge = charge;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.id = id;
        builder.maxInstances = maxInstances;
        builder.name = name;
        builder.selfServiceable = selfServiceable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * No longer sold; the subscriptions holding it keep it.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * Its prices are each in every option (<code>*</code>).
     *
     * @return the value, never null
     */
    public Charge charge() {
        return Utils.required(charge, "charge");
    }

    /**
     * Unique per tenant, immutable; paths and plan versions take it in place of the id.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * When the add-on was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What the add-on is, in the tenant's words.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * Its rows, canonical; each counts per instance held (seats held for one sold per seat).
     *
     * @return the value, never null
     */
    public List<Entitlement> entitlements() {
        return Utils.required(entitlements, "entitlements");
    }

    /**
     * The add-on's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * How many a subscription may hold; none: no limit. One charging per seat is held once.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> maxInstances() {
        return Optional.ofNullable(maxInstances);
    }

    /**
     * What a buyer reads, on the portal, checkout and invoices.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Customers may add it themselves (portal, checkout).
     *
     * @return the value, never null
     */
    public Boolean selfServiceable() {
        return Utils.required(selfServiceable, "self_serviceable");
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
        AddOn that = (AddOn) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(charge, that.charge)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(id, that.id)
                && Objects.equals(maxInstances, that.maxInstances)
                && Objects.equals(name, that.name)
                && Objects.equals(selfServiceable, that.selfServiceable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                charge,
                code,
                createdAt,
                description,
                entitlements,
                id,
                maxInstances,
                name,
                selfServiceable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "AddOn{"
                + "archived="
                + archived
                + ", charge="
                + charge
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", entitlements="
                + entitlements
                + ", id="
                + id
                + ", maxInstances="
                + maxInstances
                + ", name="
                + name
                + ", selfServiceable="
                + selfServiceable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AddOn}. */
    public static final class Builder {
        private Boolean archived;
        private Charge charge;
        private String code;
        private OffsetDateTime createdAt;
        private String description;
        private List<Entitlement> entitlements;
        private String id;
        private Integer maxInstances;
        private String name;
        private Boolean selfServiceable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * No longer sold; the subscriptions holding it keep it.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * Its prices are each in every option (<code>*</code>).
         *
         * @param charge the value
         * @return this builder
         */
        public Builder charge(Charge charge) {
            this.charge = charge;
            return this;
        }

        /**
         * Unique per tenant, immutable; paths and plan versions take it in place of the id.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * When the add-on was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What the add-on is, in the tenant's words.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * Its rows, canonical; each counts per instance held (seats held for one sold per seat).
         *
         * @param entitlements the value
         * @return this builder
         */
        public Builder entitlements(List<Entitlement> entitlements) {
            this.entitlements = Utils.mutableList(entitlements);
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(Entitlement item) {
            if (this.entitlements == null) {
                this.entitlements = new ArrayList<>();
            }
            this.entitlements.add(item);
            return this;
        }

        /**
         * The add-on's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * How many a subscription may hold; none: no limit. One charging per seat is held once.
         *
         * @param maxInstances the value
         * @return this builder
         */
        public Builder maxInstances(Integer maxInstances) {
            this.maxInstances = maxInstances;
            return this;
        }

        /**
         * What a buyer reads, on the portal, checkout and invoices.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Customers may add it themselves (portal, checkout).
         *
         * @param selfServiceable the value
         * @return this builder
         */
        public Builder selfServiceable(Boolean selfServiceable) {
            this.selfServiceable = selfServiceable;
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
         * The {@code AddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AddOn build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(charge, "charge");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(entitlements, "entitlements");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(selfServiceable, "self_serviceable");
            return new AddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code AddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static AddOn fromJson(String json) {
        return Utils.parse(json, AddOn.class);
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
