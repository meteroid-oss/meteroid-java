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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What usage is measured by: the usage events carrying <code>event_code</code>, filtered, then
 * aggregated per period.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Metric {
    @JsonProperty("aggregation")
    private Aggregation aggregation;

    @JsonProperty("aggregation_key")
    private String aggregationKey;

    @JsonProperty("amounts_in")
    private AmountsIn amountsIn;

    @JsonProperty("archived")
    private Boolean archived;

    @JsonProperty("attributed_to")
    private AttributedTo attributedTo;

    @JsonProperty("breakdown_by")
    private String breakdownBy;

    @JsonProperty("code")
    private String code;

    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("description")
    private String description;

    @JsonProperty("event_code")
    private String eventCode;

    @JsonProperty("family")
    private ProductFamilyRef family;

    @JsonProperty("filters")
    private List<Filter> filters;

    @JsonProperty("group_by")
    private String groupBy;

    @JsonProperty("id")
    private String id;

    @JsonProperty("measures")
    private MetricMeasure measures;

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    private ProductRef product;

    @JsonProperty("unit_conversion")
    private UnitConversion unitConversion;

    @JsonProperty("unit_plural")
    private String unitPlural;

    @JsonProperty("unit_singular")
    private String unitSingular;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Metric() {}

    private Metric(Builder builder) {
        this.aggregation = builder.aggregation;
        this.aggregationKey = builder.aggregationKey;
        this.amountsIn = builder.amountsIn;
        this.archived = builder.archived;
        this.attributedTo = builder.attributedTo;
        this.breakdownBy = builder.breakdownBy;
        this.code = builder.code;
        this.createdAt = builder.createdAt;
        this.description = builder.description;
        this.eventCode = builder.eventCode;
        this.family = builder.family;
        this.filters = Utils.copyList(builder.filters);
        this.groupBy = builder.groupBy;
        this.id = builder.id;
        this.measures = builder.measures;
        this.name = builder.name;
        this.product = builder.product;
        this.unitConversion = builder.unitConversion;
        this.unitPlural = builder.unitPlural;
        this.unitSingular = builder.unitSingular;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Metric}.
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
        builder.aggregation = aggregation;
        builder.aggregationKey = aggregationKey;
        builder.amountsIn = amountsIn;
        builder.archived = archived;
        builder.attributedTo = attributedTo;
        builder.breakdownBy = breakdownBy;
        builder.code = code;
        builder.createdAt = createdAt;
        builder.description = description;
        builder.eventCode = eventCode;
        builder.family = family;
        builder.filters = Utils.mutableList(filters);
        builder.groupBy = groupBy;
        builder.id = id;
        builder.measures = measures;
        builder.name = name;
        builder.product = product;
        builder.unitConversion = unitConversion;
        builder.unitPlural = unitPlural;
        builder.unitSingular = unitSingular;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code aggregation} property.
     *
     * @return the value, never null
     */
    public Aggregation aggregation() {
        return Utils.required(aggregation, "aggregation");
    }

    /**
     * The event property aggregated, for all but a count.
     *
     * @return the value, empty when unset
     */
    public Optional<String> aggregationKey() {
        return Optional.ofNullable(aggregationKey);
    }

    /**
     * For a metric of money only.
     *
     * @return the value, empty when unset
     */
    public Optional<AmountsIn> amountsIn() {
        return Optional.ofNullable(amountsIn);
    }

    /**
     * Archived: off the catalog for new uses; what already names it keeps billing.
     *
     * @return the value, never null
     */
    public Boolean archived() {
        return Utils.required(archived, "archived");
    }

    /**
     * Whose subscriptions bill its events.
     *
     * @return the value, never null
     */
    public AttributedTo attributedTo() {
        return Utils.required(attributedTo, "attributed_to");
    }

    /**
     * The event property each invoice line is broken down by, still priced on its total.
     *
     * @return the value, empty when unset
     */
    public Optional<String> breakdownBy() {
        return Optional.ofNullable(breakdownBy);
    }

    /**
     * Unique per tenant, immutable: what paths and references name the metric by.
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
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
     * The {@code description} property.
     *
     * @return the value, empty when unset
     */
    public Optional<String> description() {
        return Optional.ofNullable(description);
    }

    /**
     * The code the usage events it reads carry; several metrics may read one.
     *
     * @return the value, never null
     */
    public String eventCode() {
        return Utils.required(eventCode, "event_code");
    }

    /**
     * The {@code family} property.
     *
     * @return the value, never null
     */
    public ProductFamilyRef family() {
        return Utils.required(family, "family");
    }

    /**
     * Only the events matching every one count; empty counts them all.
     *
     * @return the value, never null
     */
    public List<Filter> filters() {
        return Utils.required(filters, "filters");
    }

    /**
     * The event property whose values are billed as lines of their own, each priced alone.
     *
     * @return the value, empty when unset
     */
    public Optional<String> groupBy() {
        return Optional.ofNullable(groupBy);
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
     * The {@code measures} property.
     *
     * @return the value, never null
     */
    public MetricMeasure measures() {
        return Utils.required(measures, "measures");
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
     * The product it measures.
     *
     * @return the value, empty when unset
     */
    public Optional<ProductRef> product() {
        return Optional.ofNullable(product);
    }

    /**
     * How usage is scaled before it is priced; absent when it is priced as aggregated.
     *
     * @return the value, empty when unset
     */
    public Optional<UnitConversion> unitConversion() {
        return Optional.ofNullable(unitConversion);
    }

    /**
     * What several units are called (<code>tokens</code>); absent without a unit.
     *
     * @return the value, empty when unset
     */
    public Optional<String> unitPlural() {
        return Optional.ofNullable(unitPlural);
    }

    /**
     * What one unit is called (<code>token</code>); absent without a unit.
     *
     * @return the value, empty when unset
     */
    public Optional<String> unitSingular() {
        return Optional.ofNullable(unitSingular);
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
        Metric that = (Metric) o;
        return Objects.equals(aggregation, that.aggregation)
                && Objects.equals(aggregationKey, that.aggregationKey)
                && Objects.equals(amountsIn, that.amountsIn)
                && Objects.equals(archived, that.archived)
                && Objects.equals(attributedTo, that.attributedTo)
                && Objects.equals(breakdownBy, that.breakdownBy)
                && Objects.equals(code, that.code)
                && Objects.equals(createdAt, that.createdAt)
                && Objects.equals(description, that.description)
                && Objects.equals(eventCode, that.eventCode)
                && Objects.equals(family, that.family)
                && Objects.equals(filters, that.filters)
                && Objects.equals(groupBy, that.groupBy)
                && Objects.equals(id, that.id)
                && Objects.equals(measures, that.measures)
                && Objects.equals(name, that.name)
                && Objects.equals(product, that.product)
                && Objects.equals(unitConversion, that.unitConversion)
                && Objects.equals(unitPlural, that.unitPlural)
                && Objects.equals(unitSingular, that.unitSingular)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                aggregation,
                aggregationKey,
                amountsIn,
                archived,
                attributedTo,
                breakdownBy,
                code,
                createdAt,
                description,
                eventCode,
                family,
                filters,
                groupBy,
                id,
                measures,
                name,
                product,
                unitConversion,
                unitPlural,
                unitSingular,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Metric{"
                + "aggregation="
                + aggregation
                + ", aggregationKey="
                + aggregationKey
                + ", amountsIn="
                + amountsIn
                + ", archived="
                + archived
                + ", attributedTo="
                + attributedTo
                + ", breakdownBy="
                + breakdownBy
                + ", code="
                + code
                + ", createdAt="
                + createdAt
                + ", description="
                + description
                + ", eventCode="
                + eventCode
                + ", family="
                + family
                + ", filters="
                + filters
                + ", groupBy="
                + groupBy
                + ", id="
                + id
                + ", measures="
                + measures
                + ", name="
                + name
                + ", product="
                + product
                + ", unitConversion="
                + unitConversion
                + ", unitPlural="
                + unitPlural
                + ", unitSingular="
                + unitSingular
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Metric}. */
    public static final class Builder {
        private Aggregation aggregation;
        private String aggregationKey;
        private AmountsIn amountsIn;
        private Boolean archived;
        private AttributedTo attributedTo;
        private String breakdownBy;
        private String code;
        private OffsetDateTime createdAt;
        private String description;
        private String eventCode;
        private ProductFamilyRef family;
        private List<Filter> filters;
        private String groupBy;
        private String id;
        private MetricMeasure measures;
        private String name;
        private ProductRef product;
        private UnitConversion unitConversion;
        private String unitPlural;
        private String unitSingular;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code aggregation} property.
         *
         * @param aggregation the value
         * @return this builder
         */
        public Builder aggregation(Aggregation aggregation) {
            this.aggregation = aggregation;
            return this;
        }

        /**
         * The {@code aggregation} property.
         *
         * @param aggregation the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder aggregation(String aggregation) {
            return aggregation(Aggregation.of(aggregation));
        }

        /**
         * The event property aggregated, for all but a count.
         *
         * @param aggregationKey the value
         * @return this builder
         */
        public Builder aggregationKey(String aggregationKey) {
            this.aggregationKey = aggregationKey;
            return this;
        }

        /**
         * For a metric of money only.
         *
         * @param amountsIn the value
         * @return this builder
         */
        public Builder amountsIn(AmountsIn amountsIn) {
            this.amountsIn = amountsIn;
            return this;
        }

        /**
         * For a metric of money only.
         *
         * @param amountsIn the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder amountsIn(String amountsIn) {
            return amountsIn(AmountsIn.of(amountsIn));
        }

        /**
         * Archived: off the catalog for new uses; what already names it keeps billing.
         *
         * @param archived the value
         * @return this builder
         */
        public Builder archived(Boolean archived) {
            this.archived = archived;
            return this;
        }

        /**
         * Whose subscriptions bill its events.
         *
         * @param attributedTo the value
         * @return this builder
         */
        public Builder attributedTo(AttributedTo attributedTo) {
            this.attributedTo = attributedTo;
            return this;
        }

        /**
         * The event property each invoice line is broken down by, still priced on its total.
         *
         * @param breakdownBy the value
         * @return this builder
         */
        public Builder breakdownBy(String breakdownBy) {
            this.breakdownBy = breakdownBy;
            return this;
        }

        /**
         * Unique per tenant, immutable: what paths and references name the metric by.
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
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
         * The {@code description} property.
         *
         * @param description the value
         * @return this builder
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * The code the usage events it reads carry; several metrics may read one.
         *
         * @param eventCode the value
         * @return this builder
         */
        public Builder eventCode(String eventCode) {
            this.eventCode = eventCode;
            return this;
        }

        /**
         * The {@code family} property.
         *
         * @param family the value
         * @return this builder
         */
        public Builder family(ProductFamilyRef family) {
            this.family = family;
            return this;
        }

        /**
         * Only the events matching every one count; empty counts them all.
         *
         * @param filters the value
         * @return this builder
         */
        public Builder filters(List<Filter> filters) {
            this.filters = Utils.mutableList(filters);
            return this;
        }

        /**
         * Adds an item to {@code filters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFiltersItem(Filter item) {
            if (this.filters == null) {
                this.filters = new ArrayList<>();
            }
            this.filters.add(item);
            return this;
        }

        /**
         * The event property whose values are billed as lines of their own, each priced alone.
         *
         * @param groupBy the value
         * @return this builder
         */
        public Builder groupBy(String groupBy) {
            this.groupBy = groupBy;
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
         * The {@code measures} property.
         *
         * @param measures the value
         * @return this builder
         */
        public Builder measures(MetricMeasure measures) {
            this.measures = measures;
            return this;
        }

        /**
         * The {@code measures} property.
         *
         * @param measures the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder measures(String measures) {
            return measures(MetricMeasure.of(measures));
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
         * The product it measures.
         *
         * @param product the value
         * @return this builder
         */
        public Builder product(ProductRef product) {
            this.product = product;
            return this;
        }

        /**
         * How usage is scaled before it is priced; absent when it is priced as aggregated.
         *
         * @param unitConversion the value
         * @return this builder
         */
        public Builder unitConversion(UnitConversion unitConversion) {
            this.unitConversion = unitConversion;
            return this;
        }

        /**
         * What several units are called (<code>tokens</code>); absent without a unit.
         *
         * @param unitPlural the value
         * @return this builder
         */
        public Builder unitPlural(String unitPlural) {
            this.unitPlural = unitPlural;
            return this;
        }

        /**
         * What one unit is called (<code>token</code>); absent without a unit.
         *
         * @param unitSingular the value
         * @return this builder
         */
        public Builder unitSingular(String unitSingular) {
            this.unitSingular = unitSingular;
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
         * The {@code Metric}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Metric build() {
            Utils.checkRequired(aggregation, "aggregation");
            Utils.checkRequired(archived, "archived");
            Utils.checkRequired(attributedTo, "attributed_to");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(eventCode, "event_code");
            Utils.checkRequired(family, "family");
            Utils.checkRequired(filters, "filters");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(measures, "measures");
            Utils.checkRequired(name, "name");
            return new Metric(this);
        }
    }

    /**
     * Parse {@code json} as {@code Metric}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static Metric fromJson(String json) {
        return Utils.parse(json, Metric.class);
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
