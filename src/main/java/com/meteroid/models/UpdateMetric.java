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
 * A merge patch. The code, event code, aggregation, group, family and product never change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateMetric {
    @JsonProperty("amounts_in")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AmountsIn> amountsIn = JsonField.missing();

    @JsonProperty("attributed_to")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<AttributedTo> attributedTo = JsonField.missing();

    @JsonProperty("breakdown_by")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> breakdownBy = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("filters")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<Filter>> filters = JsonField.missing();

    @JsonProperty("measures")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MetricMeasure> measures = JsonField.missing();

    @JsonProperty("name")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> name = JsonField.missing();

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

    private UpdateMetric() {}

    private UpdateMetric(Builder builder) {
        this.amountsIn = builder.amountsIn;
        this.attributedTo = builder.attributedTo;
        this.breakdownBy = builder.breakdownBy;
        this.description = builder.description;
        this.filters = builder.filters.map(Utils::copyList);
        this.measures = builder.measures;
        this.name = builder.name;
        this.unitConversion = builder.unitConversion;
        this.unitPlural = builder.unitPlural;
        this.unitSingular = builder.unitSingular;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateMetric}.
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
        builder.amountsIn = amountsIn;
        builder.attributedTo = attributedTo;
        builder.breakdownBy = breakdownBy;
        builder.description = description;
        builder.filters = filters.map(Utils::mutableList);
        builder.measures = measures;
        builder.name = name;
        builder.unitConversion = unitConversion;
        builder.unitPlural = unitPlural;
        builder.unitSingular = unitSingular;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * For a metric of money only; sent alone, the metric stays one of money.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AmountsIn> amountsIn() {
        return amountsIn.asOptional();
    }

    /**
     * Applies to the periods not yet finalized: their draft invoices are recomputed. Fixed once a
     * subscription for a resource has invoiced the metric, refused while one is live.
     *
     * @return the value, empty when unset or null
     */
    public Optional<AttributedTo> attributedTo() {
        return attributedTo.asOptional();
    }

    /**
     * The event property each invoice line is broken down by; <code>null</code> removes it. Refused
     * (<code>403</code>) when usage breakdowns are not in the organization's plan.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> breakdownBy() {
        return breakdownBy.asOptional();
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
     * Replaces every filter; <code>[]</code> removes them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<Filter>> filters() {
        return filters.asOptional();
    }

    /**
     * Applies to the periods not yet finalized, as <code>unit_conversion</code> does.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MetricMeasure> measures() {
        return measures.asOptional();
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
     * <code>null</code> removes it: usage is then priced as aggregated.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UnitConversion> unitConversion() {
        return unitConversion.asOptional();
    }

    /**
     * Sent with <code>unit_singular</code>.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> unitPlural() {
        return unitPlural.asOptional();
    }

    /**
     * Sent with <code>unit_plural</code>; both <code>null</code> remove the unit.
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
        UpdateMetric that = (UpdateMetric) o;
        return Objects.equals(amountsIn, that.amountsIn)
                && Objects.equals(attributedTo, that.attributedTo)
                && Objects.equals(breakdownBy, that.breakdownBy)
                && Objects.equals(description, that.description)
                && Objects.equals(filters, that.filters)
                && Objects.equals(measures, that.measures)
                && Objects.equals(name, that.name)
                && Objects.equals(unitConversion, that.unitConversion)
                && Objects.equals(unitPlural, that.unitPlural)
                && Objects.equals(unitSingular, that.unitSingular)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                amountsIn,
                attributedTo,
                breakdownBy,
                description,
                filters,
                measures,
                name,
                unitConversion,
                unitPlural,
                unitSingular,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateMetric{"
                + "amountsIn="
                + amountsIn
                + ", attributedTo="
                + attributedTo
                + ", breakdownBy="
                + breakdownBy
                + ", description="
                + description
                + ", filters="
                + filters
                + ", measures="
                + measures
                + ", name="
                + name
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

    /** Builds {@link UpdateMetric}. */
    public static final class Builder {
        private JsonField<AmountsIn> amountsIn = JsonField.missing();
        private JsonField<AttributedTo> attributedTo = JsonField.missing();
        private JsonField<String> breakdownBy = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private JsonField<List<Filter>> filters = JsonField.missing();
        private JsonField<MetricMeasure> measures = JsonField.missing();
        private JsonField<String> name = JsonField.missing();
        private JsonField<UnitConversion> unitConversion = JsonField.missing();
        private JsonField<String> unitPlural = JsonField.missing();
        private JsonField<String> unitSingular = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * For a metric of money only; sent alone, the metric stays one of money.
         *
         * @param amountsIn the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder amountsIn(AmountsIn amountsIn) {
            this.amountsIn = JsonField.ofNullable(amountsIn);
            return this;
        }

        /**
         * Applies to the periods not yet finalized: their draft invoices are recomputed. Fixed once
         * a subscription for a resource has invoiced the metric, refused while one is live.
         *
         * @param attributedTo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder attributedTo(AttributedTo attributedTo) {
            this.attributedTo = JsonField.ofNullable(attributedTo);
            return this;
        }

        /**
         * The event property each invoice line is broken down by; <code>null</code> removes it.
         * Refused (<code>403</code>) when usage breakdowns are not in the organization's plan.
         *
         * @param breakdownBy the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder breakdownBy(String breakdownBy) {
            this.breakdownBy = JsonField.ofNullable(breakdownBy);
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
         * Replaces every filter; <code>[]</code> removes them.
         *
         * @param filters the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder filters(List<Filter> filters) {
            this.filters = JsonField.ofNullable(Utils.mutableList(filters));
            return this;
        }

        /**
         * Adds an item to {@code filters}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFiltersItem(Filter item) {
            List<Filter> items = this.filters.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.filters = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Applies to the periods not yet finalized, as <code>unit_conversion</code> does.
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
         * @param name the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder name(String name) {
            this.name = JsonField.ofNullable(name);
            return this;
        }

        /**
         * <code>null</code> removes it: usage is then priced as aggregated.
         *
         * @param unitConversion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitConversion(UnitConversion unitConversion) {
            this.unitConversion = JsonField.ofNullable(unitConversion);
            return this;
        }

        /**
         * Sent with <code>unit_singular</code>.
         *
         * @param unitPlural the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder unitPlural(String unitPlural) {
            this.unitPlural = JsonField.ofNullable(unitPlural);
            return this;
        }

        /**
         * Sent with <code>unit_plural</code>; both <code>null</code> remove the unit.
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
         * The {@code UpdateMetric}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateMetric build() {
            return new UpdateMetric(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateMetric}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateMetric fromJson(String json) {
        return Utils.parse(json, UpdateMetric.class);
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
