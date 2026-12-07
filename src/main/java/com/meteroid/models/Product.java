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
 * What is sold. A product has no price of its own: each charge naming it says how it bills.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Product {
    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("code")
    private String code;

    @JsonProperty("color")
    private String color;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("entitlements")
    private List<Entitlement> entitlements;

    @JsonProperty("family")
    private ProductFamilyRef family;

    @JsonProperty("icon")
    private String icon;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Product() {}

    private Product(Builder builder) {
        this.archived = builder.archived;
        this.code = builder.code;
        this.color = builder.color;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.family = builder.family;
        this.icon = builder.icon;
        this.id = builder.id;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Product}.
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
        builder.code = code;
        builder.color = color;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.family = family;
        builder.icon = icon;
        builder.id = id;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Off the catalog for new charges; the charges billing it keep billing it.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * Unique per tenant, immutable; paths and charges take it in place of the id.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * A color token the dashboard shows it in.
     *
     * @return the value, empty when unset
     */
    public Optional<String> color() {
        return Optional.ofNullable(color);
    }

    /**
     * When the product was created.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * What the product is, in the tenant's words.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * The default rows of its features, canonical.
     *
     * @return the value, never null
     */
    public List<Entitlement> entitlements() {
        return Utils.required(entitlements, "entitlements");
    }

    /**
     * The product family it is in.
     *
     * @return the value, never null
     */
    public ProductFamilyRef family() {
        return Utils.required(family, "family");
    }

    /**
     * A lucide icon name the dashboard shows it with.
     *
     * @return the value, empty when unset
     */
    public Optional<String> icon() {
        return Optional.ofNullable(icon);
    }

    /**
     * The product's id, <code>prd_…</code>.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * What it is called: a charge billing it takes this name unless it has its own.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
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
        Product that = (Product) o;
        return Objects.equals(archived, that.archived)
                && Objects.equals(code, that.code)
                && Objects.equals(color, that.color)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(family, that.family)
                && Objects.equals(icon, that.icon)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                archived,
                code,
                color,
                createdAt,
                description,
                entitlements,
                family,
                icon,
                id,
                name,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Product{"
                + "archived="
                + archived
                + ", code="
                + code
                + ", color="
                + color
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", entitlements="
                + entitlements
                + ", family="
                + family
                + ", icon="
                + icon
                + ", id="
                + id
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Product}. */
    public static final class Builder {
        private Boolean archived;
        private String code;
        private String color;
        private OffsetDateTime createdAt;
        private String description;
        private List<Entitlement> entitlements;
        private ProductFamilyRef family;
        private String icon;
        private String id;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Off the catalog for new charges; the charges billing it keep billing it.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * Unique per tenant, immutable; paths and charges take it in place of the id.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * A color token the dashboard shows it in.
         *
         * @param color the value
         * @return this builder
         */
        public Builder color(String color) {
            this.color = color;
            return this;
        }

        /**
         * When the product was created.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * What the product is, in the tenant's words.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The default rows of its features, canonical.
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
         * The product family it is in.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(ProductFamilyRef family) {
            this.family = family;
            return this;
        }

        /**
         * A lucide icon name the dashboard shows it with.
         *
         * @param icon the value
         * @return this builder
         */
        public Builder icon(String icon) {
            this.icon = icon;
            return this;
        }

        /**
         * The product's id, <code>prd_…</code>.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * What it is called: a charge billing it takes this name unless it has its own.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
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
         * The {@code Product}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Product build() {
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(entitlements, "entitlements");
            Utils.checkRequired(family, "family");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            return new Product(this);
        }
    }

    /**
     * Parse {@code json} as {@code Product}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Product fromJson(String json) {
        return Utils.parse(json, Product.class);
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
