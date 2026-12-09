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
 * A credit note an operator issues against a finalized invoice.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class IssueCreditNote {
    @JsonProperty("correction")
    private Boolean correction;

    @JsonProperty("custom_properties")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Map<String, Object>> customProperties = JsonField.missing();

    @JsonProperty("invoice")
    private String invoice;

    @JsonProperty("lines")
    private List<CreditedLine> lines;

    @JsonProperty("memo")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> memo = JsonField.missing();

    @JsonProperty("reason")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> reason = JsonField.missing();

    @JsonProperty("refund")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<RefundInput> refund = JsonField.missing();

    @JsonProperty("status")
    private IssuedStatus status;

    @JsonProperty("type")
    private CreditNoteType type;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private IssueCreditNote() {}

    private IssueCreditNote(Builder builder) {
        this.correction = builder.correction;
        this.customProperties = builder.customProperties.map(Utils::copyMap);
        this.invoice = builder.invoice;
        this.lines = Utils.copyList(builder.lines);
        this.memo = builder.memo;
        this.reason = builder.reason;
        this.refund = builder.refund;
        this.status = builder.status;
        this.type = builder.type;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code IssueCreditNote}.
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
        builder.correction = correction;
        builder.customProperties = customProperties.map(Utils::mutableMap);
        builder.invoice = invoice;
        builder.lines = Utils.mutableList(lines);
        builder.memo = memo;
        builder.reason = reason;
        builder.refund = refund;
        builder.status = status;
        builder.type = type;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * True when it corrects what was billed (days refunded by hand): counted like the notes
     * Meteroid issues for changes, so no later change gives it back again; it reads <code>
     * origin: correction</code>. False (by default), a goodwill credit, <code>origin: manual</code>
     * , which caps what a later change takes back.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> correction() {
        return Optional.ofNullable(correction);
    }

    /**
     * Validated against the tenant's credit note custom property definitions.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Map<String, Object>> customProperties() {
        return customProperties.asOptional();
    }

    /**
     * The invoice credited, by id.
     *
     * @return the value, never null
     */
    public String invoice() {
        return Utils.required(invoice, "invoice");
    }

    /**
     * The lines credited; none: every line of the invoice in full.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditedLine>> lines() {
        return Optional.ofNullable(lines);
    }

    /**
     * A note printed on it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> memo() {
        return memo.asOptional();
    }

    /**
     * Why it is issued.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> reason() {
        return reason.asOptional();
    }

    /**
     * With <code>type: refund</code> and <code>status: finalized</code>: the note's <code>refunded
     * </code> amount given back as it is issued. Without it, no money moves (<code>
     * refund_status: not_started</code>) until it is refunded from the dashboard.
     *
     * @return the value, empty when unset or null
     */
    public Optional<RefundInput> refund() {
        return refund.asOptional();
    }

    /**
     * <code>finalized</code> by default.
     *
     * @return the value, empty when unset
     */
    public Optional<IssuedStatus> status() {
        return Optional.ofNullable(status);
    }

    /**
     * How the credit goes back: to the customer's balance (by default), refunded, or the invoice's
     * debt cancelled.
     *
     * @return the value, empty when unset
     */
    public Optional<CreditNoteType> type() {
        return Optional.ofNullable(type);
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
        IssueCreditNote that = (IssueCreditNote) o;
        return Objects.equals(correction, that.correction)
                && Objects.equals(customProperties, that.customProperties)
                && Objects.equals(invoice, that.invoice)
                && Objects.equals(lines, that.lines)
                && Objects.equals(memo, that.memo)
                && Objects.equals(reason, that.reason)
                && Objects.equals(refund, that.refund)
                && Objects.equals(status, that.status)
                && Objects.equals(type, that.type)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                correction,
                customProperties,
                invoice,
                lines,
                memo,
                reason,
                refund,
                status,
                type,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "IssueCreditNote{"
                + "correction="
                + correction
                + ", customProperties="
                + customProperties
                + ", invoice="
                + invoice
                + ", lines="
                + lines
                + ", memo="
                + memo
                + ", reason="
                + reason
                + ", refund="
                + refund
                + ", status="
                + status
                + ", type="
                + type
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link IssueCreditNote}. */
    public static final class Builder {
        private Boolean correction;
        private JsonField<Map<String, Object>> customProperties = JsonField.missing();
        private String invoice;
        private List<CreditedLine> lines;
        private JsonField<String> memo = JsonField.missing();
        private JsonField<String> reason = JsonField.missing();
        private JsonField<RefundInput> refund = JsonField.missing();
        private IssuedStatus status;
        private CreditNoteType type;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * True when it corrects what was billed (days refunded by hand): counted like the notes
         * Meteroid issues for changes, so no later change gives it back again; it reads <code>
         * origin: correction</code>. False (by default), a goodwill credit, <code>origin: manual
         * </code>, which caps what a later change takes back.
         *
         * @param correction the value
         * @return this builder
         */
        public Builder correction(Boolean correction) {
            this.correction = correction;
            return this;
        }

        /**
         * Validated against the tenant's credit note custom property definitions.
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
         * The invoice credited, by id.
         *
         * @param invoice the value
         * @return this builder
         */
        public Builder invoice(String invoice) {
            this.invoice = invoice;
            return this;
        }

        /**
         * The lines credited; none: every line of the invoice in full.
         *
         * @param lines the value
         * @return this builder
         */
        public Builder lines(List<CreditedLine> lines) {
            this.lines = Utils.mutableList(lines);
            return this;
        }

        /**
         * Adds an item to {@code lines}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addLinesItem(CreditedLine item) {
            if (this.lines == null) {
                this.lines = new ArrayList<>();
            }
            this.lines.add(item);
            return this;
        }

        /**
         * A note printed on it.
         *
         * @param memo the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder memo(String memo) {
            this.memo = JsonField.ofNullable(memo);
            return this;
        }

        /**
         * Why it is issued.
         *
         * @param reason the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder reason(String reason) {
            this.reason = JsonField.ofNullable(reason);
            return this;
        }

        /**
         * With <code>type: refund</code> and <code>status: finalized</code>: the note's <code>
         * refunded</code> amount given back as it is issued. Without it, no money moves (<code>
         * refund_status: not_started</code>) until it is refunded from the dashboard.
         *
         * @param refund the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder refund(RefundInput refund) {
            this.refund = JsonField.ofNullable(refund);
            return this;
        }

        /**
         * <code>finalized</code> by default.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(IssuedStatus status) {
            this.status = status;
            return this;
        }

        /**
         * How the credit goes back: to the customer's balance (by default), refunded, or the
         * invoice's debt cancelled.
         *
         * @param type the value
         * @return this builder
         */
        public Builder type(CreditNoteType type) {
            this.type = type;
            return this;
        }

        /**
         * How the credit goes back: to the customer's balance (by default), refunded, or the
         * invoice's debt cancelled.
         *
         * @param type the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder type(String type) {
            return type(CreditNoteType.of(type));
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
         * The {@code IssueCreditNote}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public IssueCreditNote build() {
            Utils.checkRequired(invoice, "invoice");
            return new IssueCreditNote(this);
        }
    }

    /**
     * Parse {@code json} as {@code IssueCreditNote}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static IssueCreditNote fromJson(String json) {
        return Utils.parse(json, IssueCreditNote.class);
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
