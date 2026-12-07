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

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A plan's start offer: what a subscription created on the plan is given unless it asks another
 * offer or none, once per what <code>eligibility</code> says (R-188). It reads at <code>
 * GET /offers/{id}</code> too.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanOffer {
    @JsonProperty("catalog")
    private Boolean catalog;

    @JsonProperty("code")
    private String code;

    @JsonProperty("eligibility")
    private OfferEligibility eligibility;

    @JsonProperty("grants")
    private List<OfferGrant> grants;

    @JsonProperty("id")
    private String id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.ALWAYS)
    private OfferTrial trial;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanOffer() {}

    private PlanOffer(Builder builder) {
        this.catalog = builder.catalog;
        this.code = builder.code;
        this.eligibility = builder.eligibility;
        this.grants = Utils.copyList(builder.grants);
        this.id = builder.id;
        this.name = builder.name;
        this.trial = builder.trial;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanOffer}.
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
        builder.catalog = catalog;
        builder.code = code;
        builder.eligibility = eligibility;
        builder.grants = Utils.mutableList(grants);
        builder.id = id;
        builder.name = name;
        builder.trial = trial;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A catalog offer the plan names; false for the plan's own.
     *
     * @return the value, never null
     */
    public Boolean catalog() {
        return Utils.required(catalog, "catalog");
    }

    /**
     * Its code: a catalog offer's names it in <code>offer</code>.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code eligibility} property.
     *
     * @return the value, never null
     */
    public OfferEligibility eligibility() {
        return Utils.required(eligibility, "eligibility");
    }

    /**
     * What it gives beside its trial.
     *
     * @return the value, never null
     */
    public List<OfferGrant> grants() {
        return Utils.required(grants, "grants");
    }

    /**
     * The offer's id.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * Its name.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Its trial; null when it gives none.
     *
     * @return the value, empty when null
     */
    public Optional<OfferTrial> trial() {
        return Optional.ofNullable(trial);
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
        PlanOffer that = (PlanOffer) o;
        return Objects.equals(catalog, that.catalog)
                && Objects.equals(code, that.code)
                && Objects.equals(eligibility, that.eligibility)
                && Objects.equals(grants, that.grants)
                && Objects.equals(id, that.id)
                && Objects.equals(name, that.name)
                && Objects.equals(trial, that.trial)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                catalog, code, eligibility, grants, id, name, trial, additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanOffer{"
                + "catalog="
                + catalog
                + ", code="
                + code
                + ", eligibility="
                + eligibility
                + ", grants="
                + grants
                + ", id="
                + id
                + ", name="
                + name
                + ", trial="
                + trial
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanOffer}. */
    public static final class Builder {
        private Boolean catalog;
        private String code;
        private OfferEligibility eligibility;
        private List<OfferGrant> grants;
        private String id;
        private String name;
        private OfferTrial trial;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A catalog offer the plan names; false for the plan's own.
         *
         * @param catalog the value
         * @return this builder
         */
        public Builder catalog(Boolean catalog) {
            this.catalog = catalog;
            return this;
        }

        /**
         * Its code: a catalog offer's names it in <code>offer</code>.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code eligibility} property.
         *
         * @param eligibility the value
         * @return this builder
         */
        public Builder eligibility(OfferEligibility eligibility) {
            this.eligibility = eligibility;
            return this;
        }

        /**
         * What it gives beside its trial.
         *
         * @param grants the value
         * @return this builder
         */
        public Builder grants(List<OfferGrant> grants) {
            this.grants = Utils.mutableList(grants);
            return this;
        }

        /**
         * Adds an item to {@code grants}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGrantsItem(OfferGrant item) {
            if (this.grants == null) {
                this.grants = new ArrayList<>();
            }
            this.grants.add(item);
            return this;
        }

        /**
         * The offer's id.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * Its name.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Its trial; null when it gives none.
         *
         * @param trial the value
         * @return this builder
         */
        public Builder trial(OfferTrial trial) {
            this.trial = trial;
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
         * The {@code PlanOffer}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanOffer build() {
            Utils.checkRequired(catalog, "catalog");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(eligibility, "eligibility");
            Utils.checkRequired(grants, "grants");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(name, "name");
            return new PlanOffer(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanOffer}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PlanOffer fromJson(String json) {
        return Utils.parse(json, PlanOffer.class);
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
