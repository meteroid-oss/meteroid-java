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
 * The full desired state of a draft.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanDraft {
    @JsonProperty("add_ons")
    private List<VersionAddOn> addOns;

    @JsonProperty("billing_cycles")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> billingCycles = JsonField.missing();

    @JsonProperty("charges")
    private List<Charge> charges;

    @JsonProperty("credit_rules")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<CreditRule>> creditRules = JsonField.missing();

    @JsonProperty("currency")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> currency = JsonField.missing();

    @JsonProperty("entitlements")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();

    @JsonProperty("minimum")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Minimum> minimum = JsonField.missing();

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("number")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> number = JsonField.missing();

    @JsonProperty("options")
    private List<OptionInput> options;

    @JsonProperty("phases")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<PlanPhase>> phases = JsonField.missing();

    @JsonProperty("status")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<VersionStatus> status = JsonField.missing();

    @JsonProperty("tax_inclusive")
    private Boolean taxInclusive;

    @JsonProperty("term")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<QuoteTerm> term = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanDraft() {}

    private PlanDraft(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.billingCycles = builder.billingCycles;
        this.charges = Utils.copyList(builder.charges);
        this.creditRules = builder.creditRules.map(Utils::copyList);
        this.currency = builder.currency;
        this.entitlements = builder.entitlements.map(Utils::copyList);
        this.minimum = builder.minimum;
        this.netTerms = builder.netTerms;
        this.number = builder.number;
        this.options = Utils.copyList(builder.options);
        this.phases = builder.phases.map(Utils::copyList);
        this.status = builder.status;
        this.taxInclusive = builder.taxInclusive;
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanDraft}.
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
        builder.addOns = Utils.mutableList(addOns);
        builder.billingCycles = billingCycles;
        builder.charges = Utils.mutableList(charges);
        builder.creditRules = creditRules.map(Utils::mutableList);
        builder.currency = currency;
        builder.entitlements = entitlements.map(Utils::mutableList);
        builder.minimum = minimum;
        builder.netTerms = netTerms;
        builder.number = number;
        builder.options = Utils.mutableList(options);
        builder.phases = phases.map(Utils::mutableList);
        builder.status = status;
        builder.taxInclusive = taxInclusive;
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-ons a subscription to the version may hold, 100 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<VersionAddOn>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * 1 or more; none: until cancelled.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> billingCycles() {
        return billingCycles.asOptional();
    }

    /**
     * What the version bills, 100 charges at most. Each price names an option by alias, or <code>*
     * </code> for every one.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Charge>> charges() {
        return Optional.ofNullable(charges);
    }

    /**
     * Read-only: taken and ignored, so a version read is written back as is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<CreditRule>> creditRules() {
        return creditRules.asOptional();
    }

    /**
     * The default currency; the first price's when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> currency() {
        return currency.asOptional();
    }

    /**
     * The version's rows (<code>set</code>); left out, those of the version replaced are carried
     * over, sent (even <code>[]</code>) they replace them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<EntitlementInput>> entitlements() {
        return entitlements.asOptional();
    }

    /**
     * A floor on what a subscription is billed each period, in the version's currency.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Minimum> minimum() {
        return minimum.asOptional();
    }

    /**
     * Days an invoice is due after it is issued, 0 to 365; 0 when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> netTerms() {
        return Optional.ofNullable(netTerms);
    }

    /**
     * The version's own, read-only: taken and ignored, so a version read is written back as is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> number() {
        return number.asOptional();
    }

    /**
     * One "Standard" option when left out; 20 at most.
     *
     * @return the value, empty when unset
     */
    public Optional<List<OptionInput>> options() {
        return Optional.ofNullable(options);
    }

    /**
     * Taken and ignored, so a version read is written back as is: written with <code>
     * PUT …/draft/phases</code>, and kept from the version the draft replaces.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<PlanPhase>> phases() {
        return phases.asOptional();
    }

    /**
     * The version's own, read-only: taken and ignored, so a version read is written back as is.
     *
     * @return the value, empty when unset or null
     */
    public Optional<VersionStatus> status() {
        return status.asOptional();
    }

    /**
     * Its prices include tax; <code>false</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> taxInclusive() {
        return Optional.ofNullable(taxInclusive);
    }

    /**
     * Taken and ignored, so a version read is written back as is: written with <code>
     * PUT …/draft/term</code>, and kept from the version the draft replaces.
     *
     * @return the value, empty when unset or null
     */
    public Optional<QuoteTerm> term() {
        return term.asOptional();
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
        PlanDraft that = (PlanDraft) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(billingCycles, that.billingCycles)
                && Objects.equals(charges, that.charges)
                && Objects.equals(creditRules, that.creditRules)
                && Objects.equals(currency, that.currency)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(minimum, that.minimum)
                && Objects.equals(netTerms, that.netTerms)
                && Objects.equals(number, that.number)
                && Objects.equals(options, that.options)
                && Objects.equals(phases, that.phases)
                && Objects.equals(status, that.status)
                && Objects.equals(taxInclusive, that.taxInclusive)
                && Objects.equals(term, that.term)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                billingCycles,
                charges,
                creditRules,
                currency,
                entitlements,
                minimum,
                netTerms,
                number,
                options,
                phases,
                status,
                taxInclusive,
                term,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PlanDraft{"
                + "addOns="
                + addOns
                + ", billingCycles="
                + billingCycles
                + ", charges="
                + charges
                + ", creditRules="
                + creditRules
                + ", currency="
                + currency
                + ", entitlements="
                + entitlements
                + ", minimum="
                + minimum
                + ", netTerms="
                + netTerms
                + ", number="
                + number
                + ", options="
                + options
                + ", phases="
                + phases
                + ", status="
                + status
                + ", taxInclusive="
                + taxInclusive
                + ", term="
                + term
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PlanDraft}. */
    public static final class Builder {
        private List<VersionAddOn> addOns;
        private JsonField<Integer> billingCycles = JsonField.missing();
        private List<Charge> charges;
        private JsonField<List<CreditRule>> creditRules = JsonField.missing();
        private JsonField<String> currency = JsonField.missing();
        private JsonField<List<EntitlementInput>> entitlements = JsonField.missing();
        private JsonField<Minimum> minimum = JsonField.missing();
        private Integer netTerms;
        private JsonField<Integer> number = JsonField.missing();
        private List<OptionInput> options;
        private JsonField<List<PlanPhase>> phases = JsonField.missing();
        private JsonField<VersionStatus> status = JsonField.missing();
        private Boolean taxInclusive;
        private JsonField<QuoteTerm> term = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-ons a subscription to the version may hold, 100 at most.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<VersionAddOn> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(VersionAddOn item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * 1 or more; none: until cancelled.
         *
         * @param billingCycles the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billingCycles(Integer billingCycles) {
            this.billingCycles = JsonField.ofNullable(billingCycles);
            return this;
        }

        /**
         * What the version bills, 100 charges at most. Each price names an option by alias, or
         * <code>*</code> for every one.
         *
         * @param charges the value
         * @return this builder
         */
        public Builder charges(List<Charge> charges) {
            this.charges = Utils.mutableList(charges);
            return this;
        }

        /**
         * Adds an item to {@code charges}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChargesItem(Charge item) {
            if (this.charges == null) {
                this.charges = new ArrayList<>();
            }
            this.charges.add(item);
            return this;
        }

        /**
         * Read-only: taken and ignored, so a version read is written back as is.
         *
         * @param creditRules the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditRules(List<CreditRule> creditRules) {
            this.creditRules = JsonField.ofNullable(Utils.mutableList(creditRules));
            return this;
        }

        /**
         * Adds an item to {@code credit_rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCreditRulesItem(CreditRule item) {
            List<CreditRule> items = this.creditRules.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.creditRules = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The default currency; the first price's when left out.
         *
         * @param currency the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = JsonField.ofNullable(currency);
            return this;
        }

        /**
         * The version's rows (<code>set</code>); left out, those of the version replaced are
         * carried over, sent (even <code>[]</code>) they replace them.
         *
         * @param entitlements the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder entitlements(List<EntitlementInput> entitlements) {
            this.entitlements = JsonField.ofNullable(Utils.mutableList(entitlements));
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(EntitlementInput item) {
            List<EntitlementInput> items = this.entitlements.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.entitlements = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * A floor on what a subscription is billed each period, in the version's currency.
         *
         * @param minimum the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder minimum(Minimum minimum) {
            this.minimum = JsonField.ofNullable(minimum);
            return this;
        }

        /**
         * Days an invoice is due after it is issued, 0 to 365; 0 when left out.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * The version's own, read-only: taken and ignored, so a version read is written back as is.
         *
         * @param number the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = JsonField.ofNullable(number);
            return this;
        }

        /**
         * One "Standard" option when left out; 20 at most.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<OptionInput> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(OptionInput item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * Taken and ignored, so a version read is written back as is: written with <code>
         * PUT …/draft/phases</code>, and kept from the version the draft replaces.
         *
         * @param phases the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder phases(List<PlanPhase> phases) {
            this.phases = JsonField.ofNullable(Utils.mutableList(phases));
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(PlanPhase item) {
            List<PlanPhase> items = this.phases.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.phases = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The version's own, read-only: taken and ignored, so a version read is written back as is.
         *
         * @param status the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder status(VersionStatus status) {
            this.status = JsonField.ofNullable(status);
            return this;
        }

        /**
         * Its prices include tax; <code>false</code> when left out.
         *
         * @param taxInclusive the value
         * @return this builder
         */
        public Builder taxInclusive(Boolean taxInclusive) {
            this.taxInclusive = taxInclusive;
            return this;
        }

        /**
         * Taken and ignored, so a version read is written back as is: written with <code>
         * PUT …/draft/term</code>, and kept from the version the draft replaces.
         *
         * @param term the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder term(QuoteTerm term) {
            this.term = JsonField.ofNullable(term);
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
         * The {@code PlanDraft}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanDraft build() {
            return new PlanDraft(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanDraft}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PlanDraft fromJson(String json) {
        return Utils.parse(json, PlanDraft.class);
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
