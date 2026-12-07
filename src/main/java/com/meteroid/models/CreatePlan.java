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
 * A plan to create, with its first version as a draft.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePlan {
    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("draft")
    private PlanDraft draft;

    @JsonProperty("family")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> family = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("sold_for")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> soldFor = JsonField.missing();

    @JsonProperty("type")
    private PlanType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePlan() {}

    private CreatePlan(Builder builder) {
        this.code = builder.code;
        this.description = builder.description;
        this.draft = builder.draft;
        this.family = builder.family;
        this.name = builder.name;
        this.soldFor = builder.soldFor;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePlan}.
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
        builder.description = description;
        builder.draft = draft;
        builder.family = family;
        builder.name = name;
        builder.soldFor = soldFor;
        builder.type = type;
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
     * 4,096 characters at most.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The first version, a draft.
     *
     * @return the value, never null
     */
    public PlanDraft draft() {
        return Utils.required(draft, "draft");
    }

    /**
     * The product family, by code or id; the default family when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> family() {
        return family.asOptional();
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
     * The resource type its subscriptions are for, by code or id; none: the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> soldFor() {
        return soldFor.asOptional();
    }

    /**
     * <code>standard</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanType> type() {
        return Optional.ofNullable(type);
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
        CreatePlan that = (CreatePlan) o;
        return Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(draft, that.draft)
                && Objects.equals(family, that.family)
                && Objects.equals(name, that.name)
                && Objects.equals(soldFor, that.soldFor)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code, description, draft, family, name, soldFor, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePlan{"
                + "code="
                + code
                + ", description="
                + description
                + ", draft="
                + draft
                + ", family="
                + family
                + ", name="
                + name
                + ", soldFor="
                + soldFor
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatePlan}. */
    public static final class Builder {
        private JsonField<String> code = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private PlanDraft draft;
        private JsonField<String> family = JsonField.missing();
        private String name;
        private JsonField<String> soldFor = JsonField.missing();
        private PlanType type;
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
         * The first version, a draft.
         *
         * @param draft the value
         * @return this builder
         */
        public Builder draft(PlanDraft draft) {
            this.draft = draft;
            return this;
        }

        /**
         * The product family, by code or id; the default family when left out.
         *
         * @param family the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder family(String family) {
            this.family = JsonField.ofNullable(family);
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
         * The resource type its subscriptions are for, by code or id; none: the customer.
         *
         * @param soldFor the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder soldFor(String soldFor) {
            this.soldFor = JsonField.ofNullable(soldFor);
            return this;
        }

        /**
         * <code>standard</code> when left out.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(PlanType type) {
            this.type = type;
            return this;
        }

        /**
         * <code>standard</code> when left out.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(PlanType.of(type));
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
         * The {@code CreatePlan}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePlan build() {
            Utils.checkRequired(draft, "draft");
            Utils.checkRequired(name, "name");
            return new CreatePlan(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePlan}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreatePlan fromJson(String json) {
        return Utils.parse(json, CreatePlan.class);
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
