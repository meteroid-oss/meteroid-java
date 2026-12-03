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
 * Partial update. Code, kind and product are immutable.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateFeatureRequest {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("higher_is_better")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> higherIsBetter = JsonField.missing();

    @JsonProperty("level")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> level = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

    @JsonProperty("policy")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<FeaturePolicy> policy = JsonField.missing();

    @JsonProperty("select_options")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> selectOptions = JsonField.missing();

    @JsonProperty("select_ordered")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> selectOrdered = JsonField.missing();

    @JsonProperty("unit")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unit = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateFeatureRequest() {}

    private UpdateFeatureRequest(Builder builder) {
        this.description = builder.description;
        this.higherIsBetter = builder.higherIsBetter;
        this.level = builder.level;
        this.name = builder.name;
        this.policy = builder.policy;
        this.selectOptions = builder.selectOptions.map(Utils::copyList);
        this.selectOrdered = builder.selectOrdered;
        this.unit = builder.unit;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateFeatureRequest}.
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
        builder.description = description;
        builder.higherIsBetter = higherIsBetter;
        builder.level = level;
        builder.name = name;
        builder.policy = policy;
        builder.selectOptions = selectOptions.map(Utils::mutableList);
        builder.selectOrdered = selectOrdered;
        builder.unit = unit;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Omit to leave unchanged; send <code>null</code> to clear.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Numbers only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> higherIsBetter() {
        return higherIsBetter.asOptional();
    }

    /**
     * Moves the rows on the feature's level with it. <code>null</code>: the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> level() {
        return level.asOptional();
    }

    /**
     * The {@code name} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> name() {
        return name.asOptional();
    }

    /**
     * The {@code policy} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<FeaturePolicy> policy() {
        return policy.asOptional();
    }

    /**
     * Selects only. An option a row still uses can't be removed.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> selectOptions() {
        return selectOptions.asOptional();
    }

    /**
     * The {@code select_ordered} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> selectOrdered() {
        return selectOrdered.asOptional();
    }

    /**
     * The {@code unit} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unit() {
        return unit.asOptional();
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
        UpdateFeatureRequest that = (UpdateFeatureRequest) o;
        return Objects.equals(description, that.description)
                && Objects.equals(higherIsBetter, that.higherIsBetter)
                && Objects.equals(level, that.level)
                && Objects.equals(name, that.name)
                && Objects.equals(policy, that.policy)
                && Objects.equals(selectOptions, that.selectOptions)
                && Objects.equals(selectOrdered, that.selectOrdered)
                && Objects.equals(unit, that.unit)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description,
                higherIsBetter,
                level,
                name,
                policy,
                selectOptions,
                selectOrdered,
                unit,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateFeatureRequest{"
                + "description="
                + description
                + ", higherIsBetter="
                + higherIsBetter
                + ", level="
                + level
                + ", name="
                + name
                + ", policy="
                + policy
                + ", selectOptions="
                + selectOptions
                + ", selectOrdered="
                + selectOrdered
                + ", unit="
                + unit
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateFeatureRequest}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private JsonField<Boolean> higherIsBetter = JsonField.missing();
        private JsonField<String> level = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<FeaturePolicy> policy = JsonField.missing();
        private JsonField<List<String>> selectOptions = JsonField.missing();
        private JsonField<Boolean> selectOrdered = JsonField.missing();
        private JsonField<String> unit = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Omit to leave unchanged; send <code>null</code> to clear.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Numbers only.
         *
         * @param higherIsBetter the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder higherIsBetter(Boolean higherIsBetter) {
            this.higherIsBetter = JsonField.ofNullable(higherIsBetter);
            return this;
        }

        /**
         * Moves the rows on the feature's level with it. <code>null</code>: the customer.
         *
         * @param level the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder level(String level) {
            this.level = JsonField.ofNullable(level);
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * The {@code policy} property.
         *
         * @param policy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder policy(FeaturePolicy policy) {
            this.policy = JsonField.ofNullable(policy);
            return this;
        }

        /**
         * Selects only. An option a row still uses can't be removed.
         *
         * @param selectOptions the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selectOptions(List<String> selectOptions) {
            this.selectOptions = JsonField.ofNullable(Utils.mutableList(selectOptions));
            return this;
        }

        /**
         * Adds an item to {@code select_options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSelectOptionsItem(String item) {
            List<String> items = this.selectOptions.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.selectOptions = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code select_ordered} property.
         *
         * @param selectOrdered the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selectOrdered(Boolean selectOrdered) {
            this.selectOrdered = JsonField.ofNullable(selectOrdered);
            return this;
        }

        /**
         * The {@code unit} property.
         *
         * @param unit the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unit(String unit) {
            this.unit = JsonField.ofNullable(unit);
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
         * The {@code UpdateFeatureRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateFeatureRequest build() {
            return new UpdateFeatureRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateFeatureRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateFeatureRequest fromJson(String json) {
        return Utils.parse(json, UpdateFeatureRequest.class);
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
