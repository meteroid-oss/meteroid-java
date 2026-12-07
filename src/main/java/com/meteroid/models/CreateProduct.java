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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A product to create; it grants nothing until its features are made (<code>POST /features</code>).
 * It takes no <code>entitlements</code>: they name its features, so they are set once those exist,
 * with <code>PATCH /products/{id_or_code}</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateProduct {
    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("color")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> color = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("family")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> family = JsonField.missing();

    @JsonProperty("icon")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> icon = JsonField.missing();

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateProduct() {}

    private CreateProduct(Builder builder) {
        this.code = builder.code;
        this.color = builder.color;
        this.description = builder.description;
        this.family = builder.family;
        this.icon = builder.icon;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateProduct}.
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
        builder.code = code;
        builder.color = color;
        builder.description = description;
        builder.family = family;
        builder.icon = icon;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Unique per tenant, immutable; the name's slug when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> code() {
        return code.asOptional();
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
     * The product family, by code or id, live; the default family when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> family() {
        return family.asOptional();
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
     * 1 to 255 characters.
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
        CreateProduct that = (CreateProduct) o;
        return Objects.equals(code, that.code)
                && Objects.equals(color, that.color)
                && Objects.equals(description, that.description)
                && Objects.equals(family, that.family)
                && Objects.equals(icon, that.icon)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, color, description, family, icon, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateProduct{"
                + "code="
                + code
                + ", color="
                + color
                + ", description="
                + description
                + ", family="
                + family
                + ", icon="
                + icon
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateProduct}. */
    public static final class Builder {
        private JsonField<String> code = JsonField.missing();
        private JsonField<String> color = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> family = JsonField.missing();
        private JsonField<String> icon = JsonField.missing();
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Unique per tenant, immutable; the name's slug when left out.
         *
         * @param code the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder code(String code) {
            this.code = JsonField.ofNullable(code);
            return this;
        }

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
         * The product family, by code or id, live; the default family when left out.
         *
         * @param family the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder family(String family) {
            this.family = JsonField.ofNullable(family);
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
         * 1 to 255 characters.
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
         * The {@code CreateProduct}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateProduct build() {
            Utils.checkRequired(name, "name");
            return new CreateProduct(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateProduct}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateProduct fromJson(String json) {
        return Utils.parse(json, CreateProduct.class);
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
