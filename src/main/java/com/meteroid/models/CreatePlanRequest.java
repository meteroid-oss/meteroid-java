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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreatePlanRequest {
    @JsonProperty("add_ons")
    private List<PlanAddOnInput> addOns;

    @JsonProperty("billing")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<BillingConfig> billing = JsonField.missing();

    @JsonProperty("components")
    private List<PriceComponentInput> components;

    @JsonProperty("credit_exhausted_rule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<CreditExhaustedRule> creditExhaustedRule = JsonField.missing();

    @JsonProperty("currency")
    private String currency;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlements")
    private List<EntitlementSpecRequest> entitlements;

    @JsonProperty("name")
    private String name;

    @JsonProperty("plan_type")
    private PlanTypeEnum planType;

    @JsonProperty("product_family_id")
    private String productFamilyId;

    @JsonProperty("self_service_rank")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> selfServiceRank = JsonField.missing();

    @JsonProperty("sold_for_resource_type_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> soldForResourceTypeId = JsonField.missing();

    @JsonProperty("status")
    private PlanStatusEnum status;

    @JsonProperty("tax_inclusive")
    private Boolean taxInclusive;

    @JsonProperty("trial")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TrialConfig> trial = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreatePlanRequest() {}

    private CreatePlanRequest(Builder builder) {
        this.addOns = Utils.copyList(builder.addOns);
        this.billing = builder.billing;
        this.components = Utils.copyList(builder.components);
        this.creditExhaustedRule = builder.creditExhaustedRule;
        this.currency = builder.currency;
        this.description = builder.description;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.name = builder.name;
        this.planType = builder.planType;
        this.productFamilyId = builder.productFamilyId;
        this.selfServiceRank = builder.selfServiceRank;
        this.soldForResourceTypeId = builder.soldForResourceTypeId;
        this.status = builder.status;
        this.taxInclusive = builder.taxInclusive;
        this.trial = builder.trial;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreatePlanRequest}.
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
        builder.billing = billing;
        builder.components = Utils.mutableList(components);
        builder.creditExhaustedRule = creditExhaustedRule;
        builder.currency = currency;
        builder.description = description;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.name = name;
        builder.planType = planType;
        builder.productFamilyId = productFamilyId;
        builder.selfServiceRank = selfServiceRank;
        builder.soldForResourceTypeId = soldForResourceTypeId;
        builder.status = status;
        builder.taxInclusive = taxInclusive;
        builder.trial = trial;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code add_ons} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlanAddOnInput>> addOns() {
        return Optional.ofNullable(addOns);
    }

    /**
     * The {@code billing} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<BillingConfig> billing() {
        return billing.asOptional();
    }

    /**
     * The {@code components} property.
     *
     * @return the value, never null
     */
    public List<PriceComponentInput> components() {
        return Utils.required(components, "components");
    }

    /**
     * What usage does once the credit it draws on runs out. Omitted, the version takes the default
     * when it is published: <code>pause</code> when it grants credit or prices usage in a credit
     * unit, <code>invoice</code> otherwise.
     *
     * @return the value, empty when unset or null
     */
    public Optional<CreditExhaustedRule> creditExhaustedRule() {
        return creditExhaustedRule.asOptional();
    }

    /**
     * The {@code currency} property.
     *
     * @return the value, never null
     */
    public String currency() {
        return Utils.required(currency, "currency");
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
     * Entitlements to attach to this plan's version. Replacing a published plan creates a new
     * version, and entitlements belong to a version, so passing them here keeps them attached to
     * whichever version the call produces.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EntitlementSpecRequest>> entitlements() {
        return Optional.ofNullable(entitlements);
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
     * The {@code plan_type} property.
     *
     * @return the value, never null
     */
    public PlanTypeEnum planType() {
        return Utils.required(planType, "plan_type");
    }

    /**
     * The {@code product_family_id} property.
     *
     * @return the value, never null
     */
    public String productFamilyId() {
        return Utils.required(productFamilyId, "product_family_id");
    }

    /**
     * The {@code self_service_rank} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> selfServiceRank() {
        return selfServiceRank.asOptional();
    }

    /**
     * The resource type its subscriptions are for; omit for the customer.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> soldForResourceTypeId() {
        return soldForResourceTypeId.asOptional();
    }

    /**
     * The {@code status} property.
     *
     * @return the value, never null
     */
    public PlanStatusEnum status() {
        return Utils.required(status, "status");
    }

    /**
     * The plan's amounts are quoted tax-included ("9.99 incl. VAT"): tax is carved out of them at
     * invoice time instead of being added on top, so the customer pays the quoted price whatever
     * rate applies. A customer who bears no tax (reverse charge, exempt, export) still pays it in
     * full. Defaults to <code>false</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> taxInclusive() {
        return Optional.ofNullable(taxInclusive);
    }

    /**
     * The {@code trial} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TrialConfig> trial() {
        return trial.asOptional();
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
        CreatePlanRequest that = (CreatePlanRequest) o;
        return Objects.equals(addOns, that.addOns)
                && Objects.equals(billing, that.billing)
                && Objects.equals(components, that.components)
                && Objects.equals(creditExhaustedRule, that.creditExhaustedRule)
                && Objects.equals(currency, that.currency)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(name, that.name)
                && Objects.equals(planType, that.planType)
                && Objects.equals(productFamilyId, that.productFamilyId)
                && Objects.equals(selfServiceRank, that.selfServiceRank)
                && Objects.equals(soldForResourceTypeId, that.soldForResourceTypeId)
                && Objects.equals(status, that.status)
                && Objects.equals(taxInclusive, that.taxInclusive)
                && Objects.equals(trial, that.trial)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addOns,
                billing,
                components,
                creditExhaustedRule,
                currency,
                description,
                entitlements,
                name,
                planType,
                productFamilyId,
                selfServiceRank,
                soldForResourceTypeId,
                status,
                taxInclusive,
                trial,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreatePlanRequest{"
                + "addOns="
                + addOns
                + ", billing="
                + billing
                + ", components="
                + components
                + ", creditExhaustedRule="
                + creditExhaustedRule
                + ", currency="
                + currency
                + ", description="
                + description
                + ", entitlements="
                + entitlements
                + ", name="
                + name
                + ", planType="
                + planType
                + ", productFamilyId="
                + productFamilyId
                + ", selfServiceRank="
                + selfServiceRank
                + ", soldForResourceTypeId="
                + soldForResourceTypeId
                + ", status="
                + status
                + ", taxInclusive="
                + taxInclusive
                + ", trial="
                + trial
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreatePlanRequest}. */
    public static final class Builder {
        private List<PlanAddOnInput> addOns;
        private JsonField<BillingConfig> billing = JsonField.missing();
        private List<PriceComponentInput> components;
        private JsonField<CreditExhaustedRule> creditExhaustedRule = JsonField.missing();
        private String currency;
        private JsonField<String> description = JsonField.missing();
        private List<EntitlementSpecRequest> entitlements;
        private String name;
        private PlanTypeEnum planType;
        private String productFamilyId;
        private JsonField<Integer> selfServiceRank = JsonField.missing();
        private JsonField<String> soldForResourceTypeId = JsonField.missing();
        private PlanStatusEnum status;
        private Boolean taxInclusive;
        private JsonField<TrialConfig> trial = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code add_ons} property.
         *
         * @param addOns the value
         * @return this builder
         */
        public Builder addOns(List<PlanAddOnInput> addOns) {
            this.addOns = Utils.mutableList(addOns);
            return this;
        }

        /**
         * Adds an item to {@code add_ons}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAddOnsItem(PlanAddOnInput item) {
            if (this.addOns == null) {
                this.addOns = new ArrayList<>();
            }
            this.addOns.add(item);
            return this;
        }

        /**
         * The {@code billing} property.
         *
         * @param billing the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder billing(BillingConfig billing) {
            this.billing = JsonField.ofNullable(billing);
            return this;
        }

        /**
         * The {@code components} property.
         *
         * @param components the value
         * @return this builder
         */
        public Builder components(List<PriceComponentInput> components) {
            this.components = Utils.mutableList(components);
            return this;
        }

        /**
         * Adds an item to {@code components}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addComponentsItem(PriceComponentInput item) {
            if (this.components == null) {
                this.components = new ArrayList<>();
            }
            this.components.add(item);
            return this;
        }

        /**
         * What usage does once the credit it draws on runs out. Omitted, the version takes the
         * default when it is published: <code>pause</code> when it grants credit or prices usage in
         * a credit unit, <code>invoice</code> otherwise.
         *
         * @param creditExhaustedRule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder creditExhaustedRule(CreditExhaustedRule creditExhaustedRule) {
            this.creditExhaustedRule = JsonField.ofNullable(creditExhaustedRule);
            return this;
        }

        /**
         * The {@code currency} property.
         *
         * @param currency the value
         * @return this builder
         */
        public Builder currency(String currency) {
            this.currency = currency;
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
         * Entitlements to attach to this plan's version. Replacing a published plan creates a new
         * version, and entitlements belong to a version, so passing them here keeps them attached
         * to whichever version the call produces.
         *
         * @param entitlements the value
         * @return this builder
         */
        public Builder entitlements(List<EntitlementSpecRequest> entitlements) {
            this.entitlements = Utils.mutableList(entitlements);
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(EntitlementSpecRequest item) {
            if (this.entitlements == null) {
                this.entitlements = new ArrayList<>();
            }
            this.entitlements.add(item);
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
         * The {@code plan_type} property.
         *
         * @param planType the value
         * @return this builder
         */
        public Builder planType(PlanTypeEnum planType) {
            this.planType = planType;
            return this;
        }

        /**
         * The {@code product_family_id} property.
         *
         * @param productFamilyId the value
         * @return this builder
         */
        public Builder productFamilyId(String productFamilyId) {
            this.productFamilyId = productFamilyId;
            return this;
        }

        /**
         * The {@code self_service_rank} property.
         *
         * @param selfServiceRank the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder selfServiceRank(Integer selfServiceRank) {
            this.selfServiceRank = JsonField.ofNullable(selfServiceRank);
            return this;
        }

        /**
         * The resource type its subscriptions are for; omit for the customer.
         *
         * @param soldForResourceTypeId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder soldForResourceTypeId(String soldForResourceTypeId) {
            this.soldForResourceTypeId = JsonField.ofNullable(soldForResourceTypeId);
            return this;
        }

        /**
         * The {@code status} property.
         *
         * @param status the value
         * @return this builder
         */
        public Builder status(PlanStatusEnum status) {
            this.status = status;
            return this;
        }

        /**
         * The plan's amounts are quoted tax-included ("9.99 incl. VAT"): tax is carved out of them
         * at invoice time instead of being added on top, so the customer pays the quoted price
         * whatever rate applies. A customer who bears no tax (reverse charge, exempt, export) still
         * pays it in full. Defaults to <code>false</code>.
         *
         * @param taxInclusive the value
         * @return this builder
         */
        public Builder taxInclusive(Boolean taxInclusive) {
            this.taxInclusive = taxInclusive;
            return this;
        }

        /**
         * The {@code trial} property.
         *
         * @param trial the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder trial(TrialConfig trial) {
            this.trial = JsonField.ofNullable(trial);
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
         * The {@code CreatePlanRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreatePlanRequest build() {
            Utils.checkRequired(components, "components");
            Utils.checkRequired(currency, "currency");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(planType, "plan_type");
            Utils.checkRequired(productFamilyId, "product_family_id");
            Utils.checkRequired(status, "status");
            return new CreatePlanRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreatePlanRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreatePlanRequest fromJson(String json) {
        return Utils.parse(json, CreatePlanRequest.class);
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
