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

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * A JSON merge patch of an invoice: its custom properties at any status; its lines, memo, purchase
 * order and due date while it is a draft.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class UpdateInvoice {
    @JsonProperty("auto_collection")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> autoCollection = JsonField.missing();

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("due_date")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<LocalDate> dueDate = JsonField.missing();

    @JsonProperty("lines")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<InvoiceLineInput>> lines = JsonField.missing();

    @JsonProperty("memo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memo = JsonField.missing();

    @JsonProperty("purchase_order")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> purchaseOrder = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private UpdateInvoice() {}

    private UpdateInvoice(Builder builder) {
        this.autoCollection = builder.autoCollection;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.dueDate = builder.dueDate;
        this.lines = builder.lines.map(Utils::copyList);
        this.memo = builder.memo;
        this.purchaseOrder = builder.purchaseOrder;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code UpdateInvoice}.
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
        builder.autoCollection = autoCollection;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.dueDate = dueDate;
        builder.lines = lines.map(Utils::mutableList);
        builder.memo = memo;
        builder.purchaseOrder = purchaseOrder;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A draft's or an unpaid issued invoice's. <code>false</code>: no automatic charge is made,
     * neither its first nor a retry; set back to <code>true</code>, its next attempt is planned as
     * the dunning policy would have.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> autoCollection() {
        return autoCollection.asOptional();
    }

    /**
     * Merged into the invoice's: a key sent <code>null</code> is removed. Validated against the
     * tenant's invoice custom property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * A draft's; <code>null</code>: its net terms from the day it is issued.
     *
     * @return the value, empty when unset or null
     */
    public Optional<LocalDate> dueDate() {
        return dueDate.asOptional();
    }

    /**
     * A draft's lines, all of them (a list replaces): a line kept is named by its <code>id</code>,
     * a line left out is removed, a line without an <code>id</code> is added. The draft then
     * finalizes from these lines as written, no longer priced again from the usage.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<InvoiceLineInput>> lines() {
        return lines.asOptional();
    }

    /**
     * A draft's; <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memo() {
        return memo.asOptional();
    }

    /**
     * A draft's; <code>null</code> clears it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> purchaseOrder() {
        return purchaseOrder.asOptional();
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
        UpdateInvoice that = (UpdateInvoice) o;
        return Objects.equals(autoCollection, that.autoCollection)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(dueDate, that.dueDate)
                && Objects.equals(lines, that.lines)
                && Objects.equals(memo, that.memo)
                && Objects.equals(purchaseOrder, that.purchaseOrder)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                autoCollection,
                customProperties,
                dueDate,
                lines,
                memo,
                purchaseOrder,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "UpdateInvoice{"
                + "autoCollection="
                + autoCollection
                + ", customProperties="
                + customProperties
                + ", dueDate="
                + dueDate
                + ", lines="
                + lines
                + ", memo="
                + memo
                + ", purchaseOrder="
                + purchaseOrder
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link UpdateInvoice}. */
    public static final class Builder {
        private JsonField<Boolean> autoCollection = JsonField.missing();
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private JsonField<LocalDate> dueDate = JsonField.missing();
        private JsonField<List<InvoiceLineInput>> lines = JsonField.missing();
        private JsonField<String> memo = JsonField.missing();
        private JsonField<String> purchaseOrder = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A draft's or an unpaid issued invoice's. <code>false</code>: no automatic charge is made,
         * neither its first nor a retry; set back to <code>true</code>, its next attempt is planned
         * as the dunning policy would have.
         *
         * @param autoCollection the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder autoCollection(Boolean autoCollection) {
            this.autoCollection = JsonField.ofNullable(autoCollection);
            return this;
        }

        /**
         * Merged into the invoice's: a key sent <code>null</code> is removed. Validated against the
         * tenant's invoice custom property definitions.
         *
         * @param customProperties the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder customProperties(Map<String, Object> customProperties) {
            this.customProperties = JsonField.ofNullable(Utils.mutableMap(customProperties));
            return this;
        }

        /**
         * Puts an entry in {@code custom_properties}.
         *
         * @param key the key
         * @param item the item
         * @return this builder
         */
        public Builder putCustomPropertiesItem(String key, Object item) {
            Map<String, Object> items = this.customProperties.orNull();
            if (items == null) {
                items = new LinkedHashMap<>();
                this.customProperties = JsonField.ofNullable(items);
            }
            items.put(key, item);
            return this;
        }

        /**
         * A draft's; <code>null</code>: its net terms from the day it is issued.
         *
         * @param dueDate the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder dueDate(LocalDate dueDate) {
            this.dueDate = JsonField.ofNullable(dueDate);
            return this;
        }

        /**
         * A draft's lines, all of them (a list replaces): a line kept is named by its <code>id
         * </code>, a line left out is removed, a line without an <code>id</code> is added. The
         * draft then finalizes from these lines as written, no longer priced again from the usage.
         *
         * @param lines the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lines(List<InvoiceLineInput> lines) {
            this.lines = JsonField.ofNullable(Utils.mutableList(lines));
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(InvoiceLineInput item) {
            List<InvoiceLineInput> items = this.lines.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.lines = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * A draft's; <code>null</code> clears it.
         *
         * @param memo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = JsonField.ofNullable(memo);
            return this;
        }

        /**
         * A draft's; <code>null</code> clears it.
         *
         * @param purchaseOrder the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder purchaseOrder(String purchaseOrder) {
            this.purchaseOrder = JsonField.ofNullable(purchaseOrder);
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
         * The {@code UpdateInvoice}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public UpdateInvoice build() {
            return new UpdateInvoice(this);
        }
    }

    /**
     * Parse {@code json} as {@code UpdateInvoice}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static UpdateInvoice fromJson(String json) {
        return Utils.parse(json, UpdateInvoice.class);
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
