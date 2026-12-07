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
 * An add-on to create: a priced charge, with what it grants.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateAddOn {
    @JsonProperty("charge")
    private Charge charge;

    @JsonProperty("code")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> code = JsonField.missing();

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("entitlements")
    private List<EntitlementInput> entitlements;

    @JsonProperty("max_instances")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> maxInstances = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("self_serviceable")
    private Boolean selfServiceable;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateAddOn() {}

    private CreateAddOn(Builder builder) {
        this.charge = builder.charge;
        this.code = builder.code;
        this.description = builder.description;
        this.entitlements = Utils.copyList(builder.entitlements);
        this.maxInstances = builder.maxInstances;
        this.name = builder.name;
        this.selfServiceable = builder.selfServiceable;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateAddOn}.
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
        builder.charge = charge;
        builder.code = code;
        builder.description = description;
        builder.entitlements = Utils.mutableList(entitlements);
        builder.maxInstances = maxInstances;
        builder.name = name;
        builder.selfServiceable = selfServiceable;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * A priced charge (a quantity or a preset, and a price at least): one price per currency and
     * cadence, each <code>*</code>. How it bills never changes once created.
     *
     * @return the value, never null
     */
    public Charge charge() {
        return Utils.required(charge, "charge");
    }

    /**
     * Unique per tenant, immutable; the name's slug when left out.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> code() {
        return code.asOptional();
    }

    /**
     * 4,096 characters at most.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Its rows; <code>add</code> by default when it is bought several times or per seat, else
     * <code>raise_to</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<EntitlementInput>> entitlements() {
        return Optional.ofNullable(entitlements);
    }

    /**
     * How many a subscription may hold, 1 or more; none: no limit. One charging per seat is held
     * once.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> maxInstances() {
        return maxInstances.asOptional();
    }

    /**
     * 1 to 255 characters.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Customers may add it themselves (portal, checkout); <code>false</code> when left out.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> selfServiceable() {
        return Optional.ofNullable(selfServiceable);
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
        CreateAddOn that = (CreateAddOn) o;
        return Objects.equals(charge, that.charge)
                && Objects.equals(code, that.code)
                && Objects.equals(description, that.description)
                && Objects.equals(entitlements, that.entitlements)
                && Objects.equals(maxInstances, that.maxInstances)
                && Objects.equals(name, that.name)
                && Objects.equals(selfServiceable, that.selfServiceable)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                charge,
                code,
                description,
                entitlements,
                maxInstances,
                name,
                selfServiceable,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateAddOn{"
                + "charge="
                + charge
                + ", code="
                + code
                + ", description="
                + description
                + ", entitlements="
                + entitlements
                + ", maxInstances="
                + maxInstances
                + ", name="
                + name
                + ", selfServiceable="
                + selfServiceable
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateAddOn}. */
    public static final class Builder {
        private Charge charge;
        private JsonField<String> code = JsonField.missing();
        private JsonField<String> description = JsonField.missing();
        private List<EntitlementInput> entitlements;
        private JsonField<Integer> maxInstances = JsonField.missing();
        private String name;
        private Boolean selfServiceable;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * A priced charge (a quantity or a preset, and a price at least): one price per currency
         * and cadence, each <code>*</code>. How it bills never changes once created.
         *
         * @param charge the value
         * @return this builder
         */
        public Builder charge(Charge charge) {
            this.charge = charge;
            return this;
        }

        /**
         * Unique per tenant, immutable; the name's slug when left out.
         *
         * @param code the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder code(String code) {
            this.code = JsonField.ofNullable(code);
            return this;
        }

        /**
         * 4,096 characters at most.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Its rows; <code>add</code> by default when it is bought several times or per seat, else
         * <code>raise_to</code>.
         *
         * @param entitlements the value
         * @return this builder
         */
        public Builder entitlements(List<EntitlementInput> entitlements) {
            this.entitlements = Utils.mutableList(entitlements);
            return this;
        }

        /**
         * Adds an item to {@code entitlements}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addEntitlementsItem(EntitlementInput item) {
            if (this.entitlements == null) {
                this.entitlements = new ArrayList<>();
            }
            this.entitlements.add(item);
            return this;
        }

        /**
         * How many a subscription may hold, 1 or more; none: no limit. One charging per seat is
         * held once.
         *
         * @param maxInstances the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder maxInstances(Integer maxInstances) {
            this.maxInstances = JsonField.ofNullable(maxInstances);
            return this;
        }

        /**
         * 1 to 255 characters.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Customers may add it themselves (portal, checkout); <code>false</code> when left out.
         *
         * @param selfServiceable the value
         * @return this builder
         */
        public Builder selfServiceable(Boolean selfServiceable) {
            this.selfServiceable = selfServiceable;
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
         * The {@code CreateAddOn}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateAddOn build() {
            Utils.checkRequired(charge, "charge");
            Utils.checkRequired(name, "name");
            return new CreateAddOn(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateAddOn}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static CreateAddOn fromJson(String json) {
        return Utils.parse(json, CreateAddOn.class);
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
