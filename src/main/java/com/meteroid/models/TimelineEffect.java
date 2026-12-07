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

/**
 * A subscription's timeline written again over a change.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class TimelineEffect {
    @JsonProperty("entries")
    private List<TimelineEntry> entries;

    @JsonProperty("invoices_after")
    private List<TimelineInvoice> invoicesAfter;

    @JsonProperty("invoices_before")
    private List<TimelineInvoice> invoicesBefore;

    @JsonProperty("total_after")
    private Long totalAfter;

    @JsonProperty("total_before")
    private Long totalBefore;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private TimelineEffect() {}

    private TimelineEffect(Builder builder) {
        this.entries = Utils.copyList(builder.entries);
        this.invoicesAfter = Utils.copyList(builder.invoicesAfter);
        this.invoicesBefore = Utils.copyList(builder.invoicesBefore);
        this.totalAfter = builder.totalAfter;
        this.totalBefore = builder.totalBefore;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code TimelineEffect}.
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
        builder.entries = Utils.mutableList(entries);
        builder.invoicesAfter = Utils.mutableList(invoicesAfter);
        builder.invoicesBefore = Utils.mutableList(invoicesBefore);
        builder.totalAfter = totalAfter;
        builder.totalBefore = totalBefore;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code entries} property.
     *
     * @return the value, never null
     */
    public List<TimelineEntry> entries() {
        return Utils.required(entries, "entries");
    }

    /**
     * The same with the change.
     *
     * @return the value, never null
     */
    public List<TimelineInvoice> invoicesAfter() {
        return Utils.required(invoicesAfter, "invoices_after");
    }

    /**
     * The invoices ahead without the change, fixed fees before tax and credits.
     *
     * @return the value, never null
     */
    public List<TimelineInvoice> invoicesBefore() {
        return Utils.required(invoicesBefore, "invoices_before");
    }

    /**
     * The {@code total_after} property.
     *
     * @return the value, never null
     */
    public Long totalAfter() {
        return Utils.required(totalAfter, "total_after");
    }

    /**
     * The {@code total_before} property.
     *
     * @return the value, never null
     */
    public Long totalBefore() {
        return Utils.required(totalBefore, "total_before");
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
        TimelineEffect that = (TimelineEffect) o;
        return Objects.equals(entries, that.entries)
                && Objects.equals(invoicesAfter, that.invoicesAfter)
                && Objects.equals(invoicesBefore, that.invoicesBefore)
                && Objects.equals(totalAfter, that.totalAfter)
                && Objects.equals(totalBefore, that.totalBefore)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                entries,
                invoicesAfter,
                invoicesBefore,
                totalAfter,
                totalBefore,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "TimelineEffect{"
                + "entries="
                + entries
                + ", invoicesAfter="
                + invoicesAfter
                + ", invoicesBefore="
                + invoicesBefore
                + ", totalAfter="
                + totalAfter
                + ", totalBefore="
                + totalBefore
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link TimelineEffect}. */
    public static final class Builder {
        private List<TimelineEntry> entries;
        private List<TimelineInvoice> invoicesAfter;
        private List<TimelineInvoice> invoicesBefore;
        private Long totalAfter;
        private Long totalBefore;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code entries} property.
         *
         * @param entries the value
         * @return this builder
         */
        public Builder entries(List<TimelineEntry> entries) {
            this.entries = Utils.mutableList(entries);
            return this;
        }

        /**
         * Adds an item to {@code entries}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntriesItem(TimelineEntry item) {
            if (this.entries == null) {
                this.entries = new ArrayList<>();
            }
            this.entries.add(item);
            return this;
        }

        /**
         * The same with the change.
         *
         * @param invoicesAfter the value
         * @return this builder
         */
        public Builder invoicesAfter(List<TimelineInvoice> invoicesAfter) {
            this.invoicesAfter = Utils.mutableList(invoicesAfter);
            return this;
        }

        /**
         * Adds an item to {@code invoices_after}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvoicesAfterItem(TimelineInvoice item) {
            if (this.invoicesAfter == null) {
                this.invoicesAfter = new ArrayList<>();
            }
            this.invoicesAfter.add(item);
            return this;
        }

        /**
         * The invoices ahead without the change, fixed fees before tax and credits.
         *
         * @param invoicesBefore the value
         * @return this builder
         */
        public Builder invoicesBefore(List<TimelineInvoice> invoicesBefore) {
            this.invoicesBefore = Utils.mutableList(invoicesBefore);
            return this;
        }

        /**
         * Adds an item to {@code invoices_before}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addInvoicesBeforeItem(TimelineInvoice item) {
            if (this.invoicesBefore == null) {
                this.invoicesBefore = new ArrayList<>();
            }
            this.invoicesBefore.add(item);
            return this;
        }

        /**
         * The {@code total_after} property.
         *
         * @param totalAfter the value
         * @return this builder
         */
        public Builder totalAfter(Long totalAfter) {
            this.totalAfter = totalAfter;
            return this;
        }

        /**
         * The {@code total_before} property.
         *
         * @param totalBefore the value
         * @return this builder
         */
        public Builder totalBefore(Long totalBefore) {
            this.totalBefore = totalBefore;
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
         * The {@code TimelineEffect}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public TimelineEffect build() {
            Utils.checkRequired(entries, "entries");
            Utils.checkRequired(invoicesAfter, "invoices_after");
            Utils.checkRequired(invoicesBefore, "invoices_before");
            Utils.checkRequired(totalAfter, "total_after");
            Utils.checkRequired(totalBefore, "total_before");
            return new TimelineEffect(this);
        }
    }

    /**
     * Parse {@code json} as {@code TimelineEffect}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static TimelineEffect fromJson(String json) {
        return Utils.parse(json, TimelineEffect.class);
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
