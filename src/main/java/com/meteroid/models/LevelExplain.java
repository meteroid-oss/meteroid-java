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
public final class LevelExplain {
    @JsonProperty("app_counts")
    private List<AppCountExplain> appCounts;

    @JsonProperty("candidates")
    private List<DecidingCandidate> candidates;

    @JsonProperty("contributions")
    private List<EntitlementContribution> contributions;

    @JsonProperty("credit_balance")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CreditBalanceExplain> creditBalance = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private LevelExplain() {}

    private LevelExplain(Builder builder) {
        this.appCounts = Utils.copyList(builder.appCounts);
        this.candidates = Utils.copyList(builder.candidates);
        this.contributions = Utils.copyList(builder.contributions);
        this.creditBalance = builder.creditBalance;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code LevelExplain}.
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
        builder.appCounts = Utils.mutableList(appCounts);
        builder.candidates = Utils.mutableList(candidates);
        builder.contributions = Utils.mutableList(contributions);
        builder.creditBalance = creditBalance;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code app_counts} property.
     *
     * @return the value, never null
     */
    public List<AppCountExplain> appCounts() {
        return Utils.required(appCounts, "app_counts");
    }

    /**
     * The {@code candidates} property.
     *
     * @return the value, never null
     */
    public List<DecidingCandidate> candidates() {
        return Utils.required(candidates, "candidates");
    }

    /**
     * The {@code contributions} property.
     *
     * @return the value, never null
     */
    public List<EntitlementContribution> contributions() {
        return Utils.required(contributions, "contributions");
    }

    /**
     * The {@code credit_balance} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CreditBalanceExplain> creditBalance() {
        return creditBalance.asOptional();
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
        LevelExplain that = (LevelExplain) o;
        return Objects.equals(appCounts, that.appCounts)
                && Objects.equals(candidates, that.candidates)
                && Objects.equals(contributions, that.contributions)
                && Objects.equals(creditBalance, that.creditBalance)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appCounts, candidates, contributions, creditBalance, additionalProperties);
    }

    @Override
    public String toString() {
        return "LevelExplain{"
                + "appCounts="
                + appCounts
                + ", candidates="
                + candidates
                + ", contributions="
                + contributions
                + ", creditBalance="
                + creditBalance
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link LevelExplain}. */
    public static final class Builder {
        private List<AppCountExplain> appCounts;
        private List<DecidingCandidate> candidates;
        private List<EntitlementContribution> contributions;
        private JsonField<CreditBalanceExplain> creditBalance = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code app_counts} property.
         *
         * @param appCounts the value
         * @return this builder
         */
        public Builder appCounts(List<AppCountExplain> appCounts) {
            this.appCounts = Utils.mutableList(appCounts);
            return this;
        }

        /**
         * Adds an item to {@code app_counts}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppCountsItem(AppCountExplain item) {
            if (this.appCounts == null) {
                this.appCounts = new ArrayList<>();
            }
            this.appCounts.add(item);
            return this;
        }

        /**
         * The {@code candidates} property.
         *
         * @param candidates the value
         * @return this builder
         */
        public Builder candidates(List<DecidingCandidate> candidates) {
            this.candidates = Utils.mutableList(candidates);
            return this;
        }

        /**
         * Adds an item to {@code candidates}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCandidatesItem(DecidingCandidate item) {
            if (this.candidates == null) {
                this.candidates = new ArrayList<>();
            }
            this.candidates.add(item);
            return this;
        }

        /**
         * The {@code contributions} property.
         *
         * @param contributions the value
         * @return this builder
         */
        public Builder contributions(List<EntitlementContribution> contributions) {
            this.contributions = Utils.mutableList(contributions);
            return this;
        }

        /**
         * Adds an item to {@code contributions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addContributionsItem(EntitlementContribution item) {
            if (this.contributions == null) {
                this.contributions = new ArrayList<>();
            }
            this.contributions.add(item);
            return this;
        }

        /**
         * The {@code credit_balance} property.
         *
         * @param creditBalance the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditBalance(CreditBalanceExplain creditBalance) {
            this.creditBalance = JsonField.ofNullable(creditBalance);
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
         * The {@code LevelExplain}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public LevelExplain build() {
            Utils.checkRequired(appCounts, "app_counts");
            Utils.checkRequired(candidates, "candidates");
            Utils.checkRequired(contributions, "contributions");
            return new LevelExplain(this);
        }
    }

    /**
     * Parse {@code json} as {@code LevelExplain}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static LevelExplain fromJson(String json) {
        return Utils.parse(json, LevelExplain.class);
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
