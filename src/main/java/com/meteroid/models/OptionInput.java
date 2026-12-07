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
 * An option of a draft: one way of buying the version ("Monthly", "Annual"), its prices named by
 * its <code>alias</code>. 20 a version at most.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class OptionInput {
    @JsonProperty("alias")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> alias = JsonField.missing();

    @JsonProperty("default")
    private Boolean default_;

    @JsonProperty("hidden")
    private Boolean hidden;

    @JsonProperty("name")
    private String name;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private OptionInput() {}

    private OptionInput(Builder builder) {
        this.alias = builder.alias;
        this.default_ = builder.default_;
        this.hidden = builder.hidden;
        this.name = builder.name;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code OptionInput}.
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
     * Lowercase letters, digits, <code>-</code> and <code>_</code>; the name's slug when left out.
     * Keep an option's alias from one version to the next: subscriptions name their option by it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> alias() {
        return alias.asOptional();
    }

    /**
     * One option at most; the first is the default when none says so.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> default_() {
        return Optional.ofNullable(default_);
    }

    /**
     * Sold when named, never advertised (off the pricing page and the portal); the default option
     * is never hidden.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> hidden() {
        return Optional.ofNullable(hidden);
    }

    /**
     * What a buyer reads, 1 to 255 characters.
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
        OptionInput that = (OptionInput) o;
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
        return "OptionInput{"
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

    /** Builds {@link OptionInput}. */
    public static final class Builder {
        private JsonField<String> alias = JsonField.missing();
        private Boolean default_;
        private Boolean hidden;
        private String name;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Lowercase letters, digits, <code>-</code> and <code>_</code>; the name's slug when left
         * out. Keep an option's alias from one version to the next: subscriptions name their option
         * by it.
         *
         * @param alias the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder alias(String alias) {
            this.alias = JsonField.ofNullable(alias);
            return this;
        }

        /**
         * One option at most; the first is the default when none says so.
         *
         * @param default_ the value
         * @return this builder
         */
        public Builder default_(Boolean default_) {
            this.default_ = default_;
            return this;
        }

        /**
         * Sold when named, never advertised (off the pricing page and the portal); the default
         * option is never hidden.
         *
         * @param hidden the value
         * @return this builder
         */
        public Builder hidden(Boolean hidden) {
            this.hidden = hidden;
            return this;
        }

        /**
         * What a buyer reads, 1 to 255 characters.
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
         * The {@code OptionInput}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public OptionInput build() {
            Utils.checkRequired(name, "name");
            return new OptionInput(this);
        }
    }

    /**
     * Parse {@code json} as {@code OptionInput}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static OptionInput fromJson(String json) {
        return Utils.parse(json, OptionInput.class);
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
