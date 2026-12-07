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

/**
 * A merge patch: a field left out is unchanged, <code>null</code> clears it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateProduct {
    @JsonProperty("color")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> color = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlements")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateProduct() {}

    private UpdateProduct(Builder builder) {
        this.color = builder.color;
        this.description = builder.description;
        this.entitlements = builder.entitlements.map(Utils::copyList);
        this.icon = builder.icon;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateProduct}.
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
        builder.color = color;
        builder.description = description;
        builder.entitlements = entitlements.map(Utils::mutableList);
        builder.icon = icon;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A color token (<code>slate</code>, <code>blue</code>, <code>green</code>, <code>amber</code>,
     * <code>red</code>, <code>violet</code>, <code>pink</code>, <code>teal</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> color() {
        return color.asOptional();
    }

    /**
     * 4,096 characters at most.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The default rows of its features, replaced together: each names one of its features, and one
     * of its features left out loses its defaults. Features are made with their product (<code>
     * POST /features</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EntitlementInput>> entitlements() {
        return entitlements.asOptional();
    }

    /**
     * A lucide icon name the dashboard ships (<code>box</code>, <code>cpu</code>, <code>users
     * </code>…).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> icon() {
        return icon.asOptional();
    }

    /**
     * 1 to 255 characters; it cannot be cleared.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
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
        UpdateProduct that = (UpdateProduct) o;
        return Objects.equals(color, that.color)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(icon, that.icon)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(color, description, entitlements, icon, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateProduct{"
                + "color="
                + color
                + ", description="
                + description
                + ", entitlements="
                + entitlements
                + ", icon="
                + icon
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateProduct}. */
    public static final class Builder {
        private JsonField<String> color = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();
        private JsonField<String> icon = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A color token (<code>slate</code>, <code>blue</code>, <code>green</code>, <code>amber
         * </code>, <code>red</code>, <code>violet</code>, <code>pink</code>, <code>teal</code>).
         *
         * @param color the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder color(String color) {
            this.color = JsonField.ofNullable(color);
            return this;
        }

        /**
         * 4,096 characters at most.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The default rows of its features, replaced together: each names one of its features, and
         * one of its features left out loses its defaults. Features are made with their product (
         * <code>POST /features</code>).
         *
         * @param entitlements the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlements(List<EntitlementInput> entitlements) {
            this.entitlements = JsonField.ofNullable(Utils.mutableList(entitlements));
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(EntitlementInput item) {
            List<EntitlementInput> items = this.entitlements.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.entitlements = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * A lucide icon name the dashboard ships (<code>box</code>, <code>cpu</code>, <code>users
         * </code>…).
         *
         * @param icon the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder icon(String icon) {
            this.icon = JsonField.ofNullable(icon);
            return this;
        }

        /**
         * 1 to 255 characters; it cannot be cleared.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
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
         * The {@code UpdateProduct}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateProduct build() {
            return new UpdateProduct(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateProduct}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateProduct fromJson(String json) {
        return Utils.parse(json, UpdateProduct.class);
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
