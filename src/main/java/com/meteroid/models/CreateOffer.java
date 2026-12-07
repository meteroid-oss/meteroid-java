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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateOffer {
    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("eligibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferEligibility> eligibility = JsonField.missing();

    @JsonProperty("grants")
    private List<OfferGrantInput> grants;

    @JsonProperty("name")
    private String name;

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferTrialInput> trial = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateOffer() {}

    private CreateOffer(Builder builder) {
        this.code = builder.code;
        this.description = builder.description;
        this.eligibility = builder.eligibility;
        this.grants = Utils.copyList(builder.grants);
        this.name = builder.name;
        this.trial = builder.trial;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateOffer}.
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
        builder.eligibility = eligibility;
        builder.grants = Utils.mutableList(grants);
        builder.name = name;
        builder.trial = trial;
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
     * 1,000 characters at most.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * <code>{"once_per": "offer"}</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferEligibility> eligibility() {
        return eligibility.asOptional();
    }

    /**
     * 50 at most. An offer gives a trial, grants or both.
     *
     * @return the value, empty when unset
     */
    public Optional<List<OfferGrantInput>> grants() {
        return Optional.ofNullable(grants);
    }

    /**
     * 1 to 200 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Left out, the offer gives its grants only.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferTrialInput> trial() {
        return trial.asOptional();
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
        CreateOffer that = (CreateOffer) o;
        return Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(grants, that.grants)
                && Objects.equals(name, that.name)
                && Objects.equals(trial, that.trial)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                code, description, eligibility, grants, name, trial, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateOffer{"
                + "code="
                + code
                + ", description="
                + description
                + ", eligibility="
                + eligibility
                + ", grants="
                + grants
                + ", name="
                + name
                + ", trial="
                + trial
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateOffer}. */
    public static final class Builder {
        private JsonField<String> code = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<OfferEligibility> eligibility = JsonField.missing();
        private List<OfferGrantInput> grants;
        private String name;
        private JsonField<OfferTrialInput> trial = JsonField.missing();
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
         * 1,000 characters at most.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * <code>{"once_per": "offer"}</code> when left out.
         *
         * @param eligibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibility(OfferEligibility eligibility) {
            this.eligibility = JsonField.ofNullable(eligibility);
            return this;
        }

        /**
         * 50 at most. An offer gives a trial, grants or both.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<OfferGrantInput> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(OfferGrantInput item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * 1 to 200 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Left out, the offer gives its grants only.
         *
         * @param trial the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trial(OfferTrialInput trial) {
            this.trial = JsonField.ofNullable(trial);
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
         * The {@code CreateOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateOffer build() {
            Utils.checkRequired(name, "name");
            return new CreateOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateOffer fromJson(String json) {
        return Utils.parse(json, CreateOffer.class);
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
