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
import java.util.Optional;

/**
 * A version of a plan: its options, charges, terms and rows. A published version never changes; a
 * change is written in the draft and published as the next version.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PlanVersion {
    @JsonProperty("add_ons")
    private List<VersionAddOn> addOns;

    @JsonProperty("billing_cycles")
    private Integer billingCycles;

    @JsonProperty("charges")
    private List<Charge> charges;

    @JsonProperty("credit_rules")
    private List<CreditRule> creditRules;

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("entitlements")
    private List<Entitlement> entitlements;

    @JsonProperty("minimum")
    private Minimum minimum;

    @JsonProperty("net_terms")
    private Integer netTerms;

    @JsonProperty("number")
    private Integer number;

    @JsonProperty("options")
    private List<PlanOption> options;

    @JsonProperty("phases")
    private List<PlanPhase> phases;

    @JsonProperty("status")
    private VersionStatus status;

    @JsonProperty("tax_inclusive")
    private Boolean taxInclusive;

    @JsonProperty("term")
    private QuoteTerm term;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PlanVersion() {}

    private PlanVersion(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.billingCycles = builder.billingCycles;
        this.charges = Utils.copyList(builder.charges);
        this.creditRules = Utils.copyList(builder.creditRules);
        this.currency = builder.currency;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.minimum = builder.minimum;
        this.netTerms = builder.netTerms;
        this.number = builder.number;
        this.options = Utils.copyList(builder.options);
        this.phases = Utils.copyList(builder.phases);
        this.status = builder.status;
        this.taxInclusive = builder.taxInclusive;
        this.term = builder.term;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PlanVersion}.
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
        builder.creditRules = Utils.mutableList(creditRules);
        builder.currency = currency;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.minimum = minimum;
        builder.netTerms = netTerms;
        builder.number = number;
        builder.options = Utils.mutableList(options);
        builder.phases = Utils.mutableList(phases);
        builder.status = status;
        builder.taxInclusive = taxInclusive;
        builder.term = term;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The add-ons a subscription to the version may hold.
     *
     * @return the value, never null
     */
    public List<VersionAddOn> addOns() {
        return Utils.required(addOns, "add_ons");
    }

    /**
     * How many periods a subscription runs; none: until cancelled.
     *
     * @return the value, empty when unset
     */
    public Optional<Integer> billingCycles() {
        return Optional.ofNullable(billingCycles);
    }

    /**
     * What the version bills, in the order written, each charge in its canonical composition.
     *
     * @return the value, never null
     */
    public List<Charge> charges() {
        return Utils.required(charges, "charges");
    }

    /**
     * What usage priced in each credit unit its prices refer to does once the customer's credit in
     * it runs out. Read only.
     *
     * @return the value, empty when unset
     */
    public Optional<List<CreditRule>> creditRules() {
        return Optional.ofNullable(creditRules);
    }

    /**
     * The version's default currency: its minimum's, and what it is shown in first. Unused for a
     * plan that bills nothing (free, or nothing priced): it is sold in every currency.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
    }

    /**
     * The version's rows, canonical.
     *
     * @return the value, never null
     */
    public List<Entitlement> entitlements() {
        return Utils.required(entitlements, "entitlements");
    }

    /**
     * A floor on what a subscription is billed each period; none: no floor.
     *
     * @return the value, empty when unset
     */
    public Optional<Minimum> minimum() {
        return Optional.ofNullable(minimum);
    }

    /**
     * Days an invoice is due after it is issued.
     *
     * @return the value, never null
     */
    public Integer netTerms() {
        return Utils.required(netTerms, "net_terms");
    }

    /**
     * 1 for the first version, counting up.
     *
     * @return the value, never null
     */
    public Integer number() {
        return Utils.required(number, "number");
    }

    /**
     * By position; the first is the default.
     *
     * @return the value, never null
     */
    public List<PlanOption> options() {
        return Utils.required(options, "options");
    }

    /**
     * Its phase template: the price schedule a subscription to it follows from its billing start,
     * unless its creation states its own phases. Absent when none. Written with <code>
     * PUT /plans/{id_or_code}/draft/phases</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlanPhase>> phases() {
        return Optional.ofNullable(phases);
    }

    /**
     * Draft, active or superseded.
     *
     * @return the value, never null
     */
    public VersionStatus status() {
        return Utils.required(status, "status");
    }

    /**
     * Its prices include tax.
     *
     * @return the value, never null
     */
    public Boolean taxInclusive() {
        return Utils.required(taxInclusive, "tax_inclusive");
    }

    /**
     * The contract term a subscription to it signs, unless its creation states its own. Absent when
     * none. Written with <code>PUT /plans/{id_or_code}/draft/term</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<QuoteTerm> term() {
        return Optional.ofNullable(term);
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
        PlanVersion that = (PlanVersion) o;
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
        return "PlanVersion{"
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

    /** Builds {@link PlanVersion}. */
    public static final class Builder {
        private List<VersionAddOn> addOns;
        private Integer billingCycles;
        private List<Charge> charges;
        private List<CreditRule> creditRules;
        private String currency;
        private List<Entitlement> entitlements;
        private Minimum minimum;
        private Integer netTerms;
        private Integer number;
        private List<PlanOption> options;
        private List<PlanPhase> phases;
        private VersionStatus status;
        private Boolean taxInclusive;
        private QuoteTerm term;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The add-ons a subscription to the version may hold.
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
         * How many periods a subscription runs; none: until cancelled.
         *
         * @param billingCycles the value
         * @return this builder
         */
        public Builder billingCycles(Integer billingCycles) {
            this.billingCycles = billingCycles;
            return this;
        }

        /**
         * What the version bills, in the order written, each charge in its canonical composition.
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
         * What usage priced in each credit unit its prices refer to does once the customer's credit
         * in it runs out. Read only.
         *
         * @param creditRules the value
         * @return this builder
         */
        public Builder creditRules(List<CreditRule> creditRules) {
            this.creditRules = Utils.mutableList(creditRules);
            return this;
        }

        /**
         * Adds an item to {@code credit_rules}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCreditRulesItem(CreditRule item) {
            if (this.creditRules == null) {
                this.creditRules = new ArrayList<>();
            }
            this.creditRules.add(item);
            return this;
        }

        /**
         * The version's default currency: its minimum's, and what it is shown in first. Unused for
         * a plan that bills nothing (free, or nothing priced): it is sold in every currency.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
            return this;
        }

        /**
         * The version's rows, canonical.
         *
         * @param entitlements the value
         * @return this builder
         */
        public Builder entitlements(List<Entitlement> entitlements) {
            this.entitlements = Utils.mutableList(entitlements);
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(Entitlement item) {
            if (this.entitlements == null) {
                this.entitlements = new ArrayList<>();
            }
            this.entitlements.add(item);
            return this;
        }

        /**
         * A floor on what a subscription is billed each period; none: no floor.
         *
         * @param minimum the value
         * @return this builder
         */
        public Builder minimum(Minimum minimum) {
            this.minimum = minimum;
            return this;
        }

        /**
         * Days an invoice is due after it is issued.
         *
         * @param netTerms the value
         * @return this builder
         */
        public Builder netTerms(Integer netTerms) {
            this.netTerms = netTerms;
            return this;
        }

        /**
         * 1 for the first version, counting up.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = number;
            return this;
        }

        /**
         * By position; the first is the default.
         *
         * @param options the value
         * @return this builder
         */
        public Builder options(List<PlanOption> options) {
            this.options = Utils.mutableList(options);
            return this;
        }

        /**
         * Adds an item to {@code options}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addOptionsItem(PlanOption item) {
            if (this.options == null) {
                this.options = new ArrayList<>();
            }
            this.options.add(item);
            return this;
        }

        /**
         * Its phase template: the price schedule a subscription to it follows from its billing
         * start, unless its creation states its own phases. Absent when none. Written with <code>
         * PUT /plans/{id_or_code}/draft/phases</code>.
         *
         * @param phases the value
         * @return this builder
         */
        public Builder phases(List<PlanPhase> phases) {
            this.phases = Utils.mutableList(phases);
            return this;
        }

        /**
         * Adds an item to {@code phases}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addPhasesItem(PlanPhase item) {
            if (this.phases == null) {
                this.phases = new ArrayList<>();
            }
            this.phases.add(item);
            return this;
        }

        /**
         * Draft, active or superseded.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(VersionStatus status) {
            this.status = status;
            return this;
        }

        /**
         * Draft, active or superseded.
         *
         * @param status the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder status(String status) {
            return status(VersionStatus.of(status));
        }

        /**
         * Its prices include tax.
         *
         * @param taxInclusive the value
         * @return this builder
         */
        public Builder taxInclusive(Boolean taxInclusive) {
            this.taxInclusive = taxInclusive;
            return this;
        }

        /**
         * The contract term a subscription to it signs, unless its creation states its own. Absent
         * when none. Written with <code>PUT /plans/{id_or_code}/draft/term</code>.
         *
         * @param term the value
         * @return this builder
         */
        public Builder term(QuoteTerm term) {
            this.term = term;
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
         * The {@code PlanVersion}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PlanVersion build() {
            Utils.checkRequired(addOns, "add_ons");
            Utils.checkRequired(charges, "charges");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(entitlements, "entitlements");
            Utils.checkRequired(netTerms, "net_terms");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(options, "options");
            Utils.checkRequired(status, "status");
            Utils.checkRequired(taxInclusive, "tax_inclusive");
            return new PlanVersion(this);
        }
    }

    /**
     * Parse {@code json} as {@code PlanVersion}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PlanVersion fromJson(String json) {
        return Utils.parse(json, PlanVersion.class);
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
