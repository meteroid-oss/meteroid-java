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

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A price change carried to the live subscriptions of a plan's versions.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Rollout {
    @JsonProperty("counts")
    private RolloutCounts counts;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("currencies")
    private List<String> currencies;

    @JsonProperty("finished_at")
    private OffsetDateTime finishedAt;

    @JsonProperty("first_date")
    private LocalDate firstDate;

    @JsonProperty("id")
    private String id;

    @JsonProperty("index_percent")
    private BigDecimal indexPercent;

    @JsonProperty("kind")
    private RolloutKind kind;

    @JsonProperty("last_date")
    private LocalDate lastDate;

    @JsonProperty("name")
    private String name;

    @JsonProperty("retire_source")
    private Boolean retireSource;

    @JsonProperty("revision")
    private Integer revision;

    @JsonProperty("scheduled_at")
    private OffsetDateTime scheduledAt;

    @JsonProperty("settings")
    private RolloutSettings settings;

    @JsonProperty("source_plan")
    private PlanRef sourcePlan;

    @JsonProperty("source_versions")
    private List<Integer> sourceVersions;

    @JsonProperty("status")
    private RolloutStatus status;

    @JsonProperty("target_plan")
    private PlanRef targetPlan;

    @JsonProperty("totals")
    private List<RolloutTotal> totals;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Rollout() {}

    private Rollout(Builder builder) {
        this.counts = builder.counts;
        this.createdAt = builder.createdAt;
        this.currencies = Utils.copyList(builder.currencies);
        this.finishedAt = builder.finishedAt;
        this.firstDate = builder.firstDate;
        this.id = builder.id;
        this.indexPercent = builder.indexPercent;
        this.kind = builder.kind;
        this.lastDate = builder.lastDate;
        this.name = builder.name;
        this.retireSource = builder.retireSource;
        this.revision = builder.revision;
        this.scheduledAt = builder.scheduledAt;
        this.settings = builder.settings;
        this.sourcePlan = builder.sourcePlan;
        this.sourceVersions = Utils.copyList(builder.sourceVersions);
        this.status = builder.status;
        this.targetPlan = builder.targetPlan;
        this.totals = Utils.copyList(builder.totals);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Rollout}.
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
        builder.counts = counts;
        builder.createdAt = createdAt;
        builder.currencies = Utils.mutableList(currencies);
        builder.finishedAt = finishedAt;
        builder.firstDate = firstDate;
        builder.id = id;
        builder.indexPercent = indexPercent;
        builder.kind = kind;
        builder.lastDate = lastDate;
        builder.name = name;
        builder.retireSource = retireSource;
        builder.revision = revision;
        builder.scheduledAt = scheduledAt;
        builder.settings = settings;
        builder.sourcePlan = sourcePlan;
        builder.sourceVersions = Utils.mutableList(sourceVersions);
        builder.status = status;
        builder.targetPlan = targetPlan;
        builder.totals = Utils.mutableList(totals);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code counts} property.
     *
     * @return the value, never null
     */
    public RolloutCounts counts() {
        return Utils.required(counts, "counts");
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The currencies it is limited to; empty: every currency.
     *
     * @return the value, never null
     */
    public List<String> currencies() {
        return Utils.required(currencies, "currencies");
    }

    /**
     * The {@code finished_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> finishedAt() {
        return Optional.ofNullable(finishedAt);
    }

    /**
     * The first and last dates a subscription moves on.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> firstDate() {
        return Optional.ofNullable(firstDate);
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public String id() {
        return Utils.required(id, "id");
    }

    /**
     * The {@code index_percent} property.
     *
     * @return the value, empty when unset
     */
    public Optional<BigDecimal> indexPercent() {
        return Optional.ofNullable(indexPercent);
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public RolloutKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code last_date} property.
     *
     * @return the value, empty when unset
     */
    public Optional<LocalDate> lastDate() {
        return Optional.ofNullable(lastDate);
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
     * A plan move archiving its source plan when scheduled.
     *
     * @return the value, never null
     */
    public Boolean retireSource() {
        return Utils.required(retireSource, "retire_source");
    }

    /**
     * Bumped by each edit of its settings, its subscriptions prepared again.
     *
     * @return the value, never null
     */
    public Integer revision() {
        return Utils.required(revision, "revision");
    }

    /**
     * The {@code scheduled_at} property.
     *
     * @return the value, empty when unset
     */
    public Optional<OffsetDateTime> scheduledAt() {
        return Optional.ofNullable(scheduledAt);
    }

    /**
     * The {@code settings} property.
     *
     * @return the value, never null
     */
    public RolloutSettings settings() {
        return Utils.required(settings, "settings");
    }

    /**
     * The plan whose subscriptions move.
     *
     * @return the value, never null
     */
    public PlanRef sourcePlan() {
        return Utils.required(sourcePlan, "source_plan");
    }

    /**
     * The versions whose subscriptions move; empty: every version but the target.
     *
     * @return the value, never null
     */
    public List<Integer> sourceVersions() {
        return Utils.required(sourceVersions, "source_versions");
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public RolloutStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * What a move moves to, at its version.
     *
     * @return the value, empty when unset
     */
    public Optional<PlanRef> targetPlan() {
        return Optional.ofNullable(targetPlan);
    }

    /**
     * The {@code totals} property.
     *
     * @return the value, never null
     */
    public List<RolloutTotal> totals() {
        return Utils.required(totals, "totals");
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
        Rollout that = (Rollout) o;
        return Objects.equals(counts, that.counts)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(currencies, that.currencies)
                && Objects.equals(finishedAt, that.finishedAt)
                && Objects.equals(firstDate, that.firstDate)
                && Objects.equals(id, that.id)
                && Objects.equals(indexPercent, that.indexPercent)
                && Objects.equals(kind, that.kind)
                && Objects.equals(lastDate, that.lastDate)
                && Objects.equals(name, that.name)
                && Objects.equals(retireSource, that.retireSource)
                && Objects.equals(revision, that.revision)
                && Objects.equals(scheduledAt, that.scheduledAt)
                && Objects.equals(settings, that.settings)
                && Objects.equals(sourcePlan, that.sourcePlan)
                && Objects.equals(sourceVersions, that.sourceVersions)
                && Objects.equals(status, that.status)
                && Objects.equals(targetPlan, that.targetPlan)
                && Objects.equals(totals, that.totals)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                counts,
                createdAt,
                currencies,
                finishedAt,
                firstDate,
                id,
                indexPercent,
                kind,
                lastDate,
                name,
                retireSource,
                revision,
                scheduledAt,
                settings,
                sourcePlan,
                sourceVersions,
                status,
                targetPlan,
                totals,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Rollout{"
                + "counts="
                + counts
                + ", createdAt="
                + createdAt
                + ", currencies="
                + currencies
                + ", finishedAt="
                + finishedAt
                + ", firstDate="
                + firstDate
                + ", id="
                + id
                + ", indexPercent="
                + indexPercent
                + ", kind="
                + kind
                + ", lastDate="
                + lastDate
                + ", name="
                + name
                + ", retireSource="
                + retireSource
                + ", revision="
                + revision
                + ", scheduledAt="
                + scheduledAt
                + ", settings="
                + settings
                + ", sourcePlan="
                + sourcePlan
                + ", sourceVersions="
                + sourceVersions
                + ", status="
                + status
                + ", targetPlan="
                + targetPlan
                + ", totals="
                + totals
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Rollout}. */
    public static final class Builder {
        private RolloutCounts counts;
        private OffsetDateTime createdAt;
        private List<String> currencies;
        private OffsetDateTime finishedAt;
        private LocalDate firstDate;
        private String id;
        private BigDecimal indexPercent;
        private RolloutKind kind;
        private LocalDate lastDate;
        private String name;
        private Boolean retireSource;
        private Integer revision;
        private OffsetDateTime scheduledAt;
        private RolloutSettings settings;
        private PlanRef sourcePlan;
        private List<Integer> sourceVersions;
        private RolloutStatus status;
        private PlanRef targetPlan;
        private List<RolloutTotal> totals;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code counts} property.
         *
         * @param counts the value
         * @return this builder
         */
        public Builder counts(RolloutCounts counts) {
            this.counts = counts;
            return this;
        }

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The currencies it is limited to; empty: every currency.
         *
         * @param currencies the value
         * @return this builder
         */
        public Builder currencies(List<String> currencies) {
            this.currencies = Utils.mutableList(currencies);
            return this;
        }

        /**
         * Adds an item to {@code currencies}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCurrenciesItem(String item) {
            if (this.currencies == null) {
                this.currencies = new ArrayList<>();
            }
            this.currencies.add(item);
            return this;
        }

        /**
         * The {@code finished_at} property.
         *
         * @param finishedAt the value
         * @return this builder
         */
        public Builder finishedAt(OffsetDateTime finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * The first and last dates a subscription moves on.
         *
         * @param firstDate the value
         * @return this builder
         */
        public Builder firstDate(LocalDate firstDate) {
            this.firstDate = firstDate;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * The {@code index_percent} property.
         *
         * @param indexPercent the value
         * @return this builder
         */
        public Builder indexPercent(BigDecimal indexPercent) {
            this.indexPercent = indexPercent;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(RolloutKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder kind(String kind) {
            return kind(RolloutKind.of(kind));
        }

        /**
         * The {@code last_date} property.
         *
         * @param lastDate the value
         * @return this builder
         */
        public Builder lastDate(LocalDate lastDate) {
            this.lastDate = lastDate;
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
         * A plan move archiving its source plan when scheduled.
         *
         * @param retireSource the value
         * @return this builder
         */
        public Builder retireSource(Boolean retireSource) {
            this.retireSource = retireSource;
            return this;
        }

        /**
         * Bumped by each edit of its settings, its subscriptions prepared again.
         *
         * @param revision the value
         * @return this builder
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
            return this;
        }

        /**
         * The {@code scheduled_at} property.
         *
         * @param scheduledAt the value
         * @return this builder
         */
        public Builder scheduledAt(OffsetDateTime scheduledAt) {
            this.scheduledAt = scheduledAt;
            return this;
        }

        /**
         * The {@code settings} property.
         *
         * @param settings the value
         * @return this builder
         */
        public Builder settings(RolloutSettings settings) {
            this.settings = settings;
            return this;
        }

        /**
         * The plan whose subscriptions move.
         *
         * @param sourcePlan the value
         * @return this builder
         */
        public Builder sourcePlan(PlanRef sourcePlan) {
            this.sourcePlan = sourcePlan;
            return this;
        }

        /**
         * The versions whose subscriptions move; empty: every version but the target.
         *
         * @param sourceVersions the value
         * @return this builder
         */
        public Builder sourceVersions(List<Integer> sourceVersions) {
            this.sourceVersions = Utils.mutableList(sourceVersions);
            return this;
        }

        /**
         * Adds an item to {@code source_versions}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addSourceVersionsItem(Integer item) {
            if (this.sourceVersions == null) {
                this.sourceVersions = new ArrayList<>();
            }
            this.sourceVersions.add(item);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(RolloutStatus status) {
            this.status = status;
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(RolloutStatus.of(status));
        }

        /**
         * What a move moves to, at its version.
         *
         * @param targetPlan the value
         * @return this builder
         */
        public Builder targetPlan(PlanRef targetPlan) {
            this.targetPlan = targetPlan;
            return this;
        }

        /**
         * The {@code totals} property.
         *
         * @param totals the value
         * @return this builder
         */
        public Builder totals(List<RolloutTotal> totals) {
            this.totals = Utils.mutableList(totals);
            return this;
        }

        /**
         * Adds an item to {@code totals}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTotalsItem(RolloutTotal item) {
            if (this.totals == null) {
                this.totals = new ArrayList<>();
            }
            this.totals.add(item);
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
         * The {@code Rollout}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Rollout build() {
            Utils.checkRequired(counts, "counts");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(currencies, "currencies");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(retireSource, "retire_source");
            Utils.checkRequired(revision, "revision");
            Utils.checkRequired(settings, "settings");
            Utils.checkRequired(sourcePlan, "source_plan");
            Utils.checkRequired(sourceVersions, "source_versions");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(totals, "totals");
            return new Rollout(this);
        }
    }

    /**
     * Parse {@code json} as {@code Rollout}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Rollout fromJson(String json) {
        return Utils.parse(json, Rollout.class);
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
