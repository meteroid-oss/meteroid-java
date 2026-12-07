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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * What a buyer picks when buying the version ("Monthly", "Annual", "Startup").
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanOption {
    @JsonProperty("alias")
    private String alias;

    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("hidden")
    private Boolean hidden;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanOption() {}

    private PlanOption(Builder builder) {
        this.alias = builder.alias;
        this.default_ = builder.default_;
        this.hidden = builder.hidden;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanOption}.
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
        builder.alias = alias;
        builder.default_ = default_;
        builder.hidden = hidden;
        builder.name = name;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The handle prices and subscriptions name it by, kept across versions.
     *
     * @return the value, never null
     */
    public String alias() {
        return Utils.required(alias, "alias");
    }

    /**
     * Sold when no option is named; always the first, never hidden.
     *
     * @return the value, never null
     */
    public Boolean default_() {
        return Utils.required(default_, "default");
    }

    /**
     * Sold when named, never advertised (off the pricing page and the portal).
     *
     * @return the value, never null
     */
    public Boolean hidden() {
        return Utils.required(hidden, "hidden");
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
        PlanOption that = (PlanOption) o;
        return Objects.equals(alias, that.alias)
                && Objects.equals(default_, that.default_)
                && Objects.equals(hidden, that.hidden)
                && Objects.equals(name, that.name)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(alias, default_, hidden, name, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanOption{"
                + "alias="
                + alias
                + ", default_="
                + default_
                + ", hidden="
                + hidden
                + ", name="
                + name
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanOption}. */
    public static final class Builder {
        private String alias;
        private Boolean default_;
        private Boolean hidden;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The handle prices and subscriptions name it by, kept across versions.
         *
         * @param alias the value
         * @return this builder
         */
        public Builder alias(String alias) {
            this.alias = alias;
            return this;
        }

        /**
         * Sold when no option is named; always the first, never hidden.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(Boolean default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * Sold when named, never advertised (off the pricing page and the portal).
         *
         * @param hidden the value
         * @return this builder
         */
        public Builder hidden(Boolean hidden) {
            this.hidden = hidden;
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
         * The {@code PlanOption}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanOption build() {
            Utils.checkRequired(alias, "alias");
            Utils.checkRequired(default_, "default");
            Utils.checkRequired(hidden, "hidden");
            Utils.checkRequired(name, "name");
            return new PlanOption(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanOption}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PlanOption fromJson(String json) {
        return Utils.parse(json, PlanOption.class);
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
