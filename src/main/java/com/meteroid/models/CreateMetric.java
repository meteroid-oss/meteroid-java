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
 * A metric to create.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateMetric {
    @JsonProperty("aggregation")
    private Aggregation aggregation;

    @JsonProperty("aggregation_key")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> aggregationKey = JsonField.missing();

    @JsonProperty("amounts_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AmountsIn> amountsIn = JsonField.missing();

    @JsonProperty("attributed_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AttributedTo> attributedTo = JsonField.missing();

    @JsonProperty("breakdown_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> breakdownBy = JsonField.missing();

    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("event_code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> eventCode = JsonField.missing();

    @JsonProperty("family")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> family = JsonField.missing();

    @JsonProperty("filters")
    private List<Filter> filters;

    @JsonProperty("group_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> groupBy = JsonField.missing();

    @JsonProperty("measures")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MetricMeasure> measures = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("product")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> product = JsonField.missing();

    @JsonProperty("unit_conversion")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UnitConversion> unitConversion = JsonField.missing();

    @JsonProperty("unit_plural")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unitPlural = JsonField.missing();

    @JsonProperty("unit_singular")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> unitSingular = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateMetric() {}

    private CreateMetric(Builder builder) {
        this.aggregation = builder.aggregation;
        this.aggregationKey = builder.aggregationKey;
        this.amountsIn = builder.amountsIn;
        this.attributedTo = builder.attributedTo;
        this.breakdownBy = builder.breakdownBy;
        this.code = builder.code;
        this.description = builder.description;
        this.eventCode = builder.eventCode;
        this.family = builder.family;
        this.filters = Utils.copyList(builder.filters);
        this.groupBy = builder.groupBy;
        this.measures = builder.measures;
        this.name = builder.name;
        this.product = builder.product;
        this.unitConversion = builder.unitConversion;
        this.unitPlural = builder.unitPlural;
        this.unitSingular = builder.unitSingular;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateMetric}.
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
        builder.attributedTo = attributedTo;
        builder.breakdownBy = breakdownBy;
        builder.code = code;
        builder.description = description;
        builder.eventCode = eventCode;
        builder.family = family;
        builder.filters = Utils.mutableList(filters);
        builder.groupBy = groupBy;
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
     * Immutable.
     *
     * @return the value, never null
     */
    public Aggregation aggregation() {
        return Utils.required(aggregation, "aggregation");
    }

    /**
     * The event property aggregated; required but for a count.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> aggregationKey() {
        return aggregationKey.asOptional();
    }

    /**
     * For a metric of money only: <code>whole_units</code> when left out. A metric of money takes
     * no <code>unit_conversion</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AmountsIn> amountsIn() {
        return amountsIn.asOptional();
    }

    /**
     * The customer's own subscriptions when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AttributedTo> attributedTo() {
        return attributedTo.asOptional();
    }

    /**
     * The event property each invoice line is broken down by, still priced on its total; refused (
     * <code>403</code>) when usage breakdowns are not in the organization's plan.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> breakdownBy() {
        return breakdownBy.asOptional();
    }

    /**
     * Unique per tenant, immutable; the event code, made unique (<code>-2</code>, <code>-3</code>
     * …), when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> code() {
        return code.asOptional();
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * The code the usage events it reads carry, immutable; <code>code</code> when left out. Several
     * metrics may read one. One of <code>code</code> and <code>event_code</code> is sent at least.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> eventCode() {
        return eventCode.asOptional();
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
     * Only the events matching every one count; all of them when empty.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Filter>> filters() {
        return Optional.ofNullable(filters);
    }

    /**
     * The event property whose values are billed as lines of their own, each priced alone.
     * Immutable.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> groupBy() {
        return groupBy.asOptional();
    }

    /**
     * <code>quantity</code> when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MetricMeasure> measures() {
        return measures.asOptional();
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
     * The product it measures, by code or id.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> product() {
        return product.asOptional();
    }

    /**
     * Usage divided by a factor and rounded before it is priced; none by default.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UnitConversion> unitConversion() {
        return unitConversion.asOptional();
    }

    /**
     * What several units are called (<code>tokens</code>); sent with <code>unit_singular</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unitPlural() {
        return unitPlural.asOptional();
    }

    /**
     * What one unit is called (<code>token</code>); sent with <code>unit_plural</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unitSingular() {
        return unitSingular.asOptional();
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
        CreateMetric that = (CreateMetric) o;
        return Objects.equals(aggregation, that.aggregation)
                && Objects.equals(aggregationKey, that.aggregationKey)
                && Objects.equals(amountsIn, that.amountsIn)
                && Objects.equals(attributedTo, that.attributedTo)
                && Objects.equals(breakdownBy, that.breakdownBy)
                && Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(eventCode, that.eventCode)
                && Objects.equals(family, that.family)
                && Objects.equals(filters, that.filters)
                && Objects.equals(groupBy, that.groupBy)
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
                attributedTo,
                breakdownBy,
                code,
                description,
                eventCode,
                family,
                filters,
                groupBy,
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
        return "CreateMetric{"
                + "aggregation="
                + aggregation
                + ", aggregationKey="
                + aggregationKey
                + ", amountsIn="
                + amountsIn
                + ", attributedTo="
                + attributedTo
                + ", breakdownBy="
                + breakdownBy
                + ", code="
                + code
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

    /** Builds {@link CreateMetric}. */
    public static final class Builder {
        private Aggregation aggregation;
        private JsonField<String> aggregationKey = JsonField.missing();
        private JsonField<AmountsIn> amountsIn = JsonField.missing();
        private JsonField<AttributedTo> attributedTo = JsonField.missing();
        private JsonField<String> breakdownBy = JsonField.missing();
        private JsonField<String> code = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> eventCode = JsonField.missing();
        private JsonField<String> family = JsonField.missing();
        private List<Filter> filters;
        private JsonField<String> groupBy = JsonField.missing();
        private JsonField<MetricMeasure> measures = JsonField.missing();
        private String name;
        private JsonField<String> product = JsonField.missing();
        private JsonField<UnitConversion> unitConversion = JsonField.missing();
        private JsonField<String> unitPlural = JsonField.missing();
        private JsonField<String> unitSingular = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Immutable.
         *
         * @param aggregation the value
         * @return this builder
         */
        public Builder aggregation(Aggregation aggregation) {
            this.aggregation = aggregation;
            return this;
        }

        /**
         * Immutable.
         *
         * @param aggregation the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder aggregation(String aggregation) {
            return aggregation(Aggregation.of(aggregation));
        }

        /**
         * The event property aggregated; required but for a count.
         *
         * @param aggregationKey the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder aggregationKey(String aggregationKey) {
            this.aggregationKey = JsonField.ofNullable(aggregationKey);
            return this;
        }

        /**
         * For a metric of money only: <code>whole_units</code> when left out. A metric of money
         * takes no <code>unit_conversion</code>.
         *
         * @param amountsIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amountsIn(AmountsIn amountsIn) {
            this.amountsIn = JsonField.ofNullable(amountsIn);
            return this;
        }

        /**
         * The customer's own subscriptions when left out.
         *
         * @param attributedTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributedTo(AttributedTo attributedTo) {
            this.attributedTo = JsonField.ofNullable(attributedTo);
            return this;
        }

        /**
         * The event property each invoice line is broken down by, still priced on its total;
         * refused (<code>403</code>) when usage breakdowns are not in the organization's plan.
         *
         * @param breakdownBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder breakdownBy(String breakdownBy) {
            this.breakdownBy = JsonField.ofNullable(breakdownBy);
            return this;
        }

        /**
         * Unique per tenant, immutable; the event code, made unique (<code>-2</code>, <code>-3
         * </code>…), when left out.
         *
         * @param code the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder code(String code) {
            this.code = JsonField.ofNullable(code);
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * The code the usage events it reads carry, immutable; <code>code</code> when left out.
         * Several metrics may read one. One of <code>code</code> and <code>event_code</code> is
         * sent at least.
         *
         * @param eventCode the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder eventCode(String eventCode) {
            this.eventCode = JsonField.ofNullable(eventCode);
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
         * Only the events matching every one count; all of them when empty.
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
         * Immutable.
         *
         * @param groupBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder groupBy(String groupBy) {
            this.groupBy = JsonField.ofNullable(groupBy);
            return this;
        }

        /**
         * <code>quantity</code> when left out.
         *
         * @param measures the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder measures(MetricMeasure measures) {
            this.measures = JsonField.ofNullable(measures);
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
         * The product it measures, by code or id.
         *
         * @param product the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder product(String product) {
            this.product = JsonField.ofNullable(product);
            return this;
        }

        /**
         * Usage divided by a factor and rounded before it is priced; none by default.
         *
         * @param unitConversion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitConversion(UnitConversion unitConversion) {
            this.unitConversion = JsonField.ofNullable(unitConversion);
            return this;
        }

        /**
         * What several units are called (<code>tokens</code>); sent with <code>unit_singular</code>
         * .
         *
         * @param unitPlural the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitPlural(String unitPlural) {
            this.unitPlural = JsonField.ofNullable(unitPlural);
            return this;
        }

        /**
         * What one unit is called (<code>token</code>); sent with <code>unit_plural</code>.
         *
         * @param unitSingular the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitSingular(String unitSingular) {
            this.unitSingular = JsonField.ofNullable(unitSingular);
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
         * The {@code CreateMetric}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateMetric build() {
            Utils.checkRequired(aggregation, "aggregation");
            Utils.checkRequired(name, "name");
            return new CreateMetric(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateMetric}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateMetric fromJson(String json) {
        return Utils.parse(json, CreateMetric.class);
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
