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
public final class CreateRollout {
    @JsonProperty("currencies")
    private List<String> currencies;

    @JsonProperty("customers")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutCustomersInput> customers = JsonField.missing();

    @JsonProperty("index_percent")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BigDecimal> indexPercent = JsonField.missing();

    @JsonProperty("kind")
    private RolloutKind kind;

    @JsonProperty("name")
    private String name;

    @JsonProperty("retire_source")
    private Boolean retireSource;

    @JsonProperty("settings")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RolloutSettingsInput> settings = JsonField.missing();

    @JsonProperty("source_plan")
    private String sourcePlan;

    @JsonProperty("source_versions")
    private List<Integer> sourceVersions;

    @JsonProperty("target_plan")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> targetPlan = JsonField.missing();

    @JsonProperty("target_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> targetVersion = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateRollout() {}

    private CreateRollout(Builder builder) {
        this.currencies = Utils.copyList(builder.currencies);
        this.customers = builder.customers;
        this.indexPercent = builder.indexPercent;
        this.kind = builder.kind;
        this.name = builder.name;
        this.retireSource = builder.retireSource;
        this.settings = builder.settings;
        this.sourcePlan = builder.sourcePlan;
        this.sourceVersions = Utils.copyList(builder.sourceVersions);
        this.targetPlan = builder.targetPlan;
        this.targetVersion = builder.targetVersion;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateRollout}.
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
        builder.currencies = Utils.mutableList(currencies);
        builder.customers = customers;
        builder.indexPercent = indexPercent;
        builder.kind = kind;
        builder.name = name;
        builder.retireSource = retireSource;
        builder.settings = settings;
        builder.sourcePlan = sourcePlan;
        builder.sourceVersions = Utils.mutableList(sourceVersions);
        builder.targetPlan = targetPlan;
        builder.targetVersion = targetVersion;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Only the subscriptions in these currencies; empty: every currency.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> currencies() {
        return Optional.ofNullable(currencies);
    }

    /**
     * The {@code customers} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutCustomersInput> customers() {
        return customers.asOptional();
    }

    /**
     * An indexation's percent: more than -100, at most 100, not 0.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BigDecimal> indexPercent() {
        return indexPercent.asOptional();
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
     * 1 to 200 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * A plan move archiving its source plan when scheduled; false by default.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> retireSource() {
        return Optional.ofNullable(retireSource);
    }

    /**
     * The {@code settings} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RolloutSettingsInput> settings() {
        return settings.asOptional();
    }

    /**
     * The plan whose live subscriptions move, by id or code.
     *
     * @return the value, never null
     */
    public String sourcePlan() {
        return Utils.required(sourcePlan, "source_plan");
    }

    /**
     * Its versions whose subscriptions move; empty: every version but the target.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Integer>> sourceVersions() {
        return Optional.ofNullable(sourceVersions);
    }

    /**
     * A move's plan, by id or code: the source plan when left out (a version move).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> targetPlan() {
        return targetPlan.asOptional();
    }

    /**
     * A move's published version of <code>target_plan</code>; its latest when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> targetVersion() {
        return targetVersion.asOptional();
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
        CreateRollout that = (CreateRollout) o;
        return Objects.equals(currencies, that.currencies)
                && Objects.equals(customers, that.customers)
                && Objects.equals(indexPercent, that.indexPercent)
                && Objects.equals(kind, that.kind)
                && Objects.equals(name, that.name)
                && Objects.equals(retireSource, that.retireSource)
                && Objects.equals(settings, that.settings)
                && Objects.equals(sourcePlan, that.sourcePlan)
                && Objects.equals(sourceVersions, that.sourceVersions)
                && Objects.equals(targetPlan, that.targetPlan)
                && Objects.equals(targetVersion, that.targetVersion)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                currencies,
                customers,
                indexPercent,
                kind,
                name,
                retireSource,
                settings,
                sourcePlan,
                sourceVersions,
                targetPlan,
                targetVersion,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateRollout{"
                + "currencies="
                + currencies
                + ", customers="
                + customers
                + ", indexPercent="
                + indexPercent
                + ", kind="
                + kind
                + ", name="
                + name
                + ", retireSource="
                + retireSource
                + ", settings="
                + settings
                + ", sourcePlan="
                + sourcePlan
                + ", sourceVersions="
                + sourceVersions
                + ", targetPlan="
                + targetPlan
                + ", targetVersion="
                + targetVersion
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateRollout}. */
    public static final class Builder {
        private List<String> currencies;
        private JsonField<RolloutCustomersInput> customers = JsonField.missing();
        private JsonField<BigDecimal> indexPercent = JsonField.missing();
        private RolloutKind kind;
        private String name;
        private Boolean retireSource;
        private JsonField<RolloutSettingsInput> settings = JsonField.missing();
        private String sourcePlan;
        private List<Integer> sourceVersions;
        private JsonField<String> targetPlan = JsonField.missing();
        private JsonField<Integer> targetVersion = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Only the subscriptions in these currencies; empty: every currency.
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
         * The {@code customers} property.
         *
         * @param customers the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customers(RolloutCustomersInput customers) {
            this.customers = JsonField.ofNullable(customers);
            return this;
        }

        /**
         * An indexation's percent: more than -100, at most 100, not 0.
         *
         * @param indexPercent the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder indexPercent(BigDecimal indexPercent) {
            this.indexPercent = JsonField.ofNullable(indexPercent);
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
         * A plan move archiving its source plan when scheduled; false by default.
         *
         * @param retireSource the value
         * @return this builder
         */
        public Builder retireSource(Boolean retireSource) {
            this.retireSource = retireSource;
            return this;
        }

        /**
         * The {@code settings} property.
         *
         * @param settings the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder settings(RolloutSettingsInput settings) {
            this.settings = JsonField.ofNullable(settings);
            return this;
        }

        /**
         * The plan whose live subscriptions move, by id or code.
         *
         * @param sourcePlan the value
         * @return this builder
         */
        public Builder sourcePlan(String sourcePlan) {
            this.sourcePlan = sourcePlan;
            return this;
        }

        /**
         * Its versions whose subscriptions move; empty: every version but the target.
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
         * A move's plan, by id or code: the source plan when left out (a version move).
         *
         * @param targetPlan the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetPlan(String targetPlan) {
            this.targetPlan = JsonField.ofNullable(targetPlan);
            return this;
        }

        /**
         * A move's published version of <code>target_plan</code>; its latest when left out.
         *
         * @param targetVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder targetVersion(Integer targetVersion) {
            this.targetVersion = JsonField.ofNullable(targetVersion);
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
         * The {@code CreateRollout}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateRollout build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(sourcePlan, "source_plan");
            return new CreateRollout(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateRollout}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateRollout fromJson(String json) {
        return Utils.parse(json, CreateRollout.class);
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
