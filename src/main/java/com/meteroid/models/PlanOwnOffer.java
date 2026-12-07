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
 * The plan's own start offer, written: each of <code>trial</code>, <code>grants</code> and <code>
 * eligibility</code> left out is kept as it is (an eligibility alone keeps the grants and their
 * ids). With neither a trial nor a grant once written, the plan has no start offer. Shared with
 * other plans, it is copied to this one.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanOwnOffer {
    @JsonProperty("eligibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferEligibility> eligibility = JsonField.missing();

    @JsonProperty("grants")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<OfferGrantInput>> grants = JsonField.missing();

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OfferTrialInput> trial = JsonField.missing();

    @JsonProperty("type")
    private String type = "own";

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanOwnOffer() {}

    private PlanOwnOffer(Builder builder) {
        this.eligibility = builder.eligibility;
        this.grants = builder.grants.map(Utils::copyList);
        this.trial = builder.trial;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanOwnOffer}.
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
        builder.eligibility = eligibility;
        builder.grants = grants.map(Utils::mutableList);
        builder.trial = trial;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whom it is given once; <code>product_family</code> for a new start offer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferEligibility> eligibility() {
        return eligibility.asOptional();
    }

    /**
     * Replaces its grants, 50 at most; <code>[]</code> removes them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<OfferGrantInput>> grants() {
        return grants.asOptional();
    }

    /**
     * Its trial; <code>null</code> removes it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OfferTrialInput> trial() {
        return trial.asOptional();
    }

    /**
     * <code>own</code>: names this variant of <code>PlanOfferInput</code>.
     *
     * @return the value, never null
     */
    public String type() {
        return Utils.required(type, "type");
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
        PlanOwnOffer that = (PlanOwnOffer) o;
        return Objects.equals(eligibility, that.eligibility)
                && Objects.equals(grants, that.grants)
                && Objects.equals(trial, that.trial)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(eligibility, grants, trial, type, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanOwnOffer{"
                + "eligibility="
                + eligibility
                + ", grants="
                + grants
                + ", trial="
                + trial
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanOwnOffer}. */
    public static final class Builder {
        private JsonField<OfferEligibility> eligibility = JsonField.missing();
        private JsonField<List<OfferGrantInput>> grants = JsonField.missing();
        private JsonField<OfferTrialInput> trial = JsonField.missing();
        private String type = "own";
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whom it is given once; <code>product_family</code> for a new start offer.
         *
         * @param eligibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eligibility(OfferEligibility eligibility) {
            this.eligibility = JsonField.ofNullable(eligibility);
            return this;
        }

        /**
         * Replaces its grants, 50 at most; <code>[]</code> removes them.
         *
         * @param grants the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder grants(List<OfferGrantInput> grants) {
            this.grants = JsonField.ofNullable(Utils.mutableList(grants));
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(OfferGrantInput item) {
            List<OfferGrantInput> items = this.grants.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.grants = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Its trial; <code>null</code> removes it.
         *
         * @param trial the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trial(OfferTrialInput trial) {
            this.trial = JsonField.ofNullable(trial);
            return this;
        }

        /**
         * <code>own</code>: names this variant of <code>PlanOfferInput</code>.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(String type) {
            this.type = type;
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
         * The {@code PlanOwnOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanOwnOffer build() {
            Utils.checkRequired(type, "type");
            return new PlanOwnOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanOwnOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PlanOwnOffer fromJson(String json) {
        return Utils.parse(json, PlanOwnOffer.class);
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
