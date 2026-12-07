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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What the customer may do with the subscription in the customer portal, by action; an action left
 * out is as the portal policy sets it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PortalActions {
    @JsonProperty("add_seats")
    private PortalAccess addSeats;

    @JsonProperty("buy_add_ons")
    private PortalAccess buyAddOns;

    @JsonProperty("cancel")
    private PortalAccess cancel;

    @JsonProperty("change_levels")
    private PortalAccess changeLevels;

    @JsonProperty("downgrade")
    private PortalAccess downgrade;

    @JsonProperty("remove_add_ons")
    private PortalAccess removeAddOns;

    @JsonProperty("remove_seats")
    private PortalAccess removeSeats;

    @JsonProperty("switch_option")
    private PortalAccess switchOption;

    @JsonProperty("upgrade")
    private PortalAccess upgrade;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PortalActions() {}

    private PortalActions(Builder builder) {
        this.addSeats = builder.addSeats;
        this.buyAddOns = builder.buyAddOns;
        this.cancel = builder.cancel;
        this.changeLevels = builder.changeLevels;
        this.downgrade = builder.downgrade;
        this.removeAddOns = builder.removeAddOns;
        this.removeSeats = builder.removeSeats;
        this.switchOption = builder.switchOption;
        this.upgrade = builder.upgrade;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PortalActions}.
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
        builder.addSeats = addSeats;
        builder.buyAddOns = buyAddOns;
        builder.cancel = cancel;
        builder.changeLevels = changeLevels;
        builder.downgrade = downgrade;
        builder.removeAddOns = removeAddOns;
        builder.removeSeats = removeSeats;
        builder.switchOption = switchOption;
        builder.upgrade = upgrade;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Adding seats.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> addSeats() {
        return Optional.ofNullable(addSeats);
    }

    /**
     * Buying an add-on, or more of one.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> buyAddOns() {
        return Optional.ofNullable(buyAddOns);
    }

    /**
     * Cancelling the subscription.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> cancel() {
        return Optional.ofNullable(cancel);
    }

    /**
     * Changing the level of a usage-levels charge; a lower level is a downgrade too.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> changeLevels() {
        return Optional.ofNullable(changeLevels);
    }

    /**
     * Changing to a lower plan.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> downgrade() {
        return Optional.ofNullable(downgrade);
    }

    /**
     * Removing an add-on, or some of it.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> removeAddOns() {
        return Optional.ofNullable(removeAddOns);
    }

    /**
     * Removing seats.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> removeSeats() {
        return Optional.ofNullable(removeSeats);
    }

    /**
     * Changing to another option of its plan, e.g. monthly to annual.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> switchOption() {
        return Optional.ofNullable(switchOption);
    }

    /**
     * Changing to a higher plan.
     *
     * @return the value, empty when unset
     */
    public Optional<PortalAccess> upgrade() {
        return Optional.ofNullable(upgrade);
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
        PortalActions that = (PortalActions) o;
        return Objects.equals(addSeats, that.addSeats)
                && Objects.equals(buyAddOns, that.buyAddOns)
                && Objects.equals(cancel, that.cancel)
                && Objects.equals(changeLevels, that.changeLevels)
                && Objects.equals(downgrade, that.downgrade)
                && Objects.equals(removeAddOns, that.removeAddOns)
                && Objects.equals(removeSeats, that.removeSeats)
                && Objects.equals(switchOption, that.switchOption)
                && Objects.equals(upgrade, that.upgrade)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                addSeats,
                buyAddOns,
                cancel,
                changeLevels,
                downgrade,
                removeAddOns,
                removeSeats,
                switchOption,
                upgrade,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PortalActions{"
                + "addSeats="
                + addSeats
                + ", buyAddOns="
                + buyAddOns
                + ", cancel="
                + cancel
                + ", changeLevels="
                + changeLevels
                + ", downgrade="
                + downgrade
                + ", removeAddOns="
                + removeAddOns
                + ", removeSeats="
                + removeSeats
                + ", switchOption="
                + switchOption
                + ", upgrade="
                + upgrade
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PortalActions}. */
    public static final class Builder {
        private PortalAccess addSeats;
        private PortalAccess buyAddOns;
        private PortalAccess cancel;
        private PortalAccess changeLevels;
        private PortalAccess downgrade;
        private PortalAccess removeAddOns;
        private PortalAccess removeSeats;
        private PortalAccess switchOption;
        private PortalAccess upgrade;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Adding seats.
         *
         * @param addSeats the value
         * @return this builder
         */
        public Builder addSeats(PortalAccess addSeats) {
            this.addSeats = addSeats;
            return this;
        }

        /**
         * Adding seats.
         *
         * @param addSeats the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder addSeats(String addSeats) {
            return addSeats(PortalAccess.of(addSeats));
        }

        /**
         * Buying an add-on, or more of one.
         *
         * @param buyAddOns the value
         * @return this builder
         */
        public Builder buyAddOns(PortalAccess buyAddOns) {
            this.buyAddOns = buyAddOns;
            return this;
        }

        /**
         * Buying an add-on, or more of one.
         *
         * @param buyAddOns the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder buyAddOns(String buyAddOns) {
            return buyAddOns(PortalAccess.of(buyAddOns));
        }

        /**
         * Cancelling the subscription.
         *
         * @param cancel the value
         * @return this builder
         */
        public Builder cancel(PortalAccess cancel) {
            this.cancel = cancel;
            return this;
        }

        /**
         * Cancelling the subscription.
         *
         * @param cancel the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder cancel(String cancel) {
            return cancel(PortalAccess.of(cancel));
        }

        /**
         * Changing the level of a usage-levels charge; a lower level is a downgrade too.
         *
         * @param changeLevels the value
         * @return this builder
         */
        public Builder changeLevels(PortalAccess changeLevels) {
            this.changeLevels = changeLevels;
            return this;
        }

        /**
         * Changing the level of a usage-levels charge; a lower level is a downgrade too.
         *
         * @param changeLevels the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder changeLevels(String changeLevels) {
            return changeLevels(PortalAccess.of(changeLevels));
        }

        /**
         * Changing to a lower plan.
         *
         * @param downgrade the value
         * @return this builder
         */
        public Builder downgrade(PortalAccess downgrade) {
            this.downgrade = downgrade;
            return this;
        }

        /**
         * Changing to a lower plan.
         *
         * @param downgrade the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder downgrade(String downgrade) {
            return downgrade(PortalAccess.of(downgrade));
        }

        /**
         * Removing an add-on, or some of it.
         *
         * @param removeAddOns the value
         * @return this builder
         */
        public Builder removeAddOns(PortalAccess removeAddOns) {
            this.removeAddOns = removeAddOns;
            return this;
        }

        /**
         * Removing an add-on, or some of it.
         *
         * @param removeAddOns the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder removeAddOns(String removeAddOns) {
            return removeAddOns(PortalAccess.of(removeAddOns));
        }

        /**
         * Removing seats.
         *
         * @param removeSeats the value
         * @return this builder
         */
        public Builder removeSeats(PortalAccess removeSeats) {
            this.removeSeats = removeSeats;
            return this;
        }

        /**
         * Removing seats.
         *
         * @param removeSeats the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder removeSeats(String removeSeats) {
            return removeSeats(PortalAccess.of(removeSeats));
        }

        /**
         * Changing to another option of its plan, e.g. monthly to annual.
         *
         * @param switchOption the value
         * @return this builder
         */
        public Builder switchOption(PortalAccess switchOption) {
            this.switchOption = switchOption;
            return this;
        }

        /**
         * Changing to another option of its plan, e.g. monthly to annual.
         *
         * @param switchOption the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder switchOption(String switchOption) {
            return switchOption(PortalAccess.of(switchOption));
        }

        /**
         * Changing to a higher plan.
         *
         * @param upgrade the value
         * @return this builder
         */
        public Builder upgrade(PortalAccess upgrade) {
            this.upgrade = upgrade;
            return this;
        }

        /**
         * Changing to a higher plan.
         *
         * @param upgrade the value, known to this version of the SDK or not
         * @return this builder
         */
        public Builder upgrade(String upgrade) {
            return upgrade(PortalAccess.of(upgrade));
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
         * The {@code PortalActions}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PortalActions build() {
            return new PortalActions(this);
        }
    }

    /**
     * Parse {@code json} as {@code PortalActions}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static PortalActions fromJson(String json) {
        return Utils.parse(json, PortalActions.class);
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
