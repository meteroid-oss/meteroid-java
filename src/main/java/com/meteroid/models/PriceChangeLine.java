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

import java.math.BigDecimal;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * One of a subscription's prices, before and after a rollout's change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PriceChangeLine {
    @JsonProperty("change")
    private PriceLineChange change;

    @JsonProperty("current")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> current = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("new")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> new_ = JsonField.missing();

    @JsonProperty("usage")
    private Boolean usage;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PriceChangeLine() {}

    private PriceChangeLine(Builder builder) {
        this.change = builder.change;
        this.current = builder.current;
        this.name = builder.name;
        this.new_ = builder.new_;
        this.usage = builder.usage;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PriceChangeLine}.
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
        builder.change = change;
        builder.current = current;
        builder.name = name;
        builder.new_ = new_;
        builder.usage = usage;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code change} property.
     *
     * @return the value, never null
     */
    public PriceLineChange change() {
        return Utils.required(change, "change");
    }

    /**
     * The one amount it is priced by, in the currency's major unit; absent for tiers or packages,
     * for a price added (<code>current</code>) or removed (<code>new</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> current() {
        return current.asOptional();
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
     * The {@code new} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> new_() {
        return new_.asOptional();
    }

    /**
     * Billed by usage: its rate changes, the period amounts do not show it.
     *
     * @return the value, never null
     */
    public Boolean usage() {
        return Utils.required(usage, "usage");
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
        PriceChangeLine that = (PriceChangeLine) o;
        return Objects.equals(change, that.change)
                && Objects.equals(current, that.current)
                && Objects.equals(name, that.name)
                && Objects.equals(new_, that.new_)
                && Objects.equals(usage, that.usage)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(change, current, name, new_, usage, additionalProperties);
    }

    @Override
    public String toString() {
        return "PriceChangeLine{"
                + "change="
                + change
                + ", current="
                + current
                + ", name="
                + name
                + ", new_="
                + new_
                + ", usage="
                + usage
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PriceChangeLine}. */
    public static final class Builder {
        private PriceLineChange change;
        private JsonField<BigDecimal> current = JsonField.missing();
        private String name;
        private JsonField<BigDecimal> new_ = JsonField.missing();
        private Boolean usage;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code change} property.
         *
         * @param change the value
         * @return this builder
         */
        public Builder change(PriceLineChange change) {
            this.change = change;
            return this;
        }

        /**
         * The one amount it is priced by, in the currency's major unit; absent for tiers or
         * packages, for a price added (<code>current</code>) or removed (<code>new</code>).
         *
         * @param current the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder current(BigDecimal current) {
            this.current = JsonField.ofNullable(current);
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
         * The {@code new} property.
         *
         * @param new_ the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder new_(BigDecimal new_) {
            this.new_ = JsonField.ofNullable(new_);
            return this;
        }

        /**
         * Billed by usage: its rate changes, the period amounts do not show it.
         *
         * @param usage the value
         * @return this builder
         */
        public Builder usage(Boolean usage) {
            this.usage = usage;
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
         * The {@code PriceChangeLine}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PriceChangeLine build() {
            Utils.checkRequired(change, "change");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(usage, "usage");
            return new PriceChangeLine(this);
        }
    }

    /**
     * Parse {@code json} as {@code PriceChangeLine}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PriceChangeLine fromJson(String json) {
        return Utils.parse(json, PriceChangeLine.class);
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
