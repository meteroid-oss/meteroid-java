// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;
import com.meteroid.internal.Utils;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Any event's payload, told apart by its <code>type</code>: what an endpoint receives, whichever
 * event types it subscribes to.
 *
 * <p>One of the variants below, told apart by {@code type}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = WebhookEvent.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = WebhookEvent.AddonArchived.class, name = "addon.archived"),
    @JsonSubTypes.Type(value = WebhookEvent.AddonCreated.class, name = "addon.created"),
    @JsonSubTypes.Type(value = WebhookEvent.AddonUpdated.class, name = "addon.updated"),
    @JsonSubTypes.Type(value = WebhookEvent.AlertTriggered.class, name = "alert.triggered"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CheckoutSessionPaymentKeptAsCredit.class,
            name = "checkout_session.payment_kept_as_credit"),
    @JsonSubTypes.Type(value = WebhookEvent.CouponArchived.class, name = "coupon.archived"),
    @JsonSubTypes.Type(value = WebhookEvent.CouponCreated.class, name = "coupon.created"),
    @JsonSubTypes.Type(value = WebhookEvent.CouponUpdated.class, name = "coupon.updated"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CreditGrantExpired.class,
            name = "credit_grant.expired"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CreditGrantUpdated.class,
            name = "credit_grant.updated"),
    @JsonSubTypes.Type(value = WebhookEvent.CreditNoteCreated.class, name = "credit_note.created"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CreditNoteFinalized.class,
            name = "credit_note.finalized"),
    @JsonSubTypes.Type(value = WebhookEvent.CreditNoteVoided.class, name = "credit_note.voided"),
    @JsonSubTypes.Type(value = WebhookEvent.CustomerCreated.class, name = "customer.created"),
    @JsonSubTypes.Type(value = WebhookEvent.CustomerUpdated.class, name = "customer.updated"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CustomerSignalEscalated.class,
            name = "customer_signal.escalated"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CustomerSignalRaised.class,
            name = "customer_signal.raised"),
    @JsonSubTypes.Type(
            value = WebhookEvent.CustomerSignalResolved.class,
            name = "customer_signal.resolved"),
    @JsonSubTypes.Type(
            value = WebhookEvent.EntitlementLimitReached.class,
            name = "entitlement.limit_reached"),
    @JsonSubTypes.Type(
            value = WebhookEvent.EntitlementOverrideEnded.class,
            name = "entitlement.override_ended"),
    @JsonSubTypes.Type(
            value = WebhookEvent.EntitlementOverrideEndingSoon.class,
            name = "entitlement.override_ending_soon"),
    @JsonSubTypes.Type(
            value = WebhookEvent.EntitlementUsageThresholdReached.class,
            name = "entitlement.usage_threshold_reached"),
    @JsonSubTypes.Type(
            value = WebhookEvent.FeatureRequestCreated.class,
            name = "feature_request.created"),
    @JsonSubTypes.Type(
            value = WebhookEvent.FeatureRequestResolved.class,
            name = "feature_request.resolved"),
    @JsonSubTypes.Type(
            value = WebhookEvent.InvoiceAccountingPdfGenerated.class,
            name = "invoice.accounting_pdf_generated"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoiceClosed.class, name = "invoice.closed"),
    @JsonSubTypes.Type(
            value = WebhookEvent.InvoiceConsolidated.class,
            name = "invoice.consolidated"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoiceCreated.class, name = "invoice.created"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoiceDeleted.class, name = "invoice.deleted"),
    @JsonSubTypes.Type(
            value = WebhookEvent.InvoiceFinalizeFailed.class,
            name = "invoice.finalize_failed"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoiceFinalized.class, name = "invoice.finalized"),
    @JsonSubTypes.Type(
            value = WebhookEvent.InvoiceMarkedUncollectible.class,
            name = "invoice.marked_uncollectible"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoicePaid.class, name = "invoice.paid"),
    @JsonSubTypes.Type(value = WebhookEvent.InvoiceVoided.class, name = "invoice.voided"),
    @JsonSubTypes.Type(value = WebhookEvent.MetricArchived.class, name = "metric.archived"),
    @JsonSubTypes.Type(value = WebhookEvent.MetricCreated.class, name = "metric.created"),
    @JsonSubTypes.Type(value = WebhookEvent.MetricUpdated.class, name = "metric.updated"),
    @JsonSubTypes.Type(value = WebhookEvent.OfferApplied.class, name = "offer.applied"),
    @JsonSubTypes.Type(value = WebhookEvent.OfferGrantEnded.class, name = "offer.grant_ended"),
    @JsonSubTypes.Type(value = WebhookEvent.PaymentFailed.class, name = "payment.failed"),
    @JsonSubTypes.Type(value = WebhookEvent.PaymentReinstated.class, name = "payment.reinstated"),
    @JsonSubTypes.Type(value = WebhookEvent.PaymentReversed.class, name = "payment.reversed"),
    @JsonSubTypes.Type(value = WebhookEvent.PaymentSucceeded.class, name = "payment.succeeded"),
    @JsonSubTypes.Type(value = WebhookEvent.PlanArchived.class, name = "plan.archived"),
    @JsonSubTypes.Type(value = WebhookEvent.PlanCreated.class, name = "plan.created"),
    @JsonSubTypes.Type(value = WebhookEvent.PlanPublished.class, name = "plan.published"),
    @JsonSubTypes.Type(value = WebhookEvent.ProductArchived.class, name = "product.archived"),
    @JsonSubTypes.Type(value = WebhookEvent.ProductCreated.class, name = "product.created"),
    @JsonSubTypes.Type(value = WebhookEvent.ProductUpdated.class, name = "product.updated"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteAccepted.class, name = "quote.accepted"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteCancelled.class, name = "quote.cancelled"),
    @JsonSubTypes.Type(
            value = WebhookEvent.QuoteConversionFailed.class,
            name = "quote.conversion_failed"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteConverted.class, name = "quote.converted"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteDeclined.class, name = "quote.declined"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteExpired.class, name = "quote.expired"),
    @JsonSubTypes.Type(value = WebhookEvent.QuoteSent.class, name = "quote.sent"),
    @JsonSubTypes.Type(value = WebhookEvent.RefundFailed.class, name = "refund.failed"),
    @JsonSubTypes.Type(value = WebhookEvent.RefundIssued.class, name = "refund.issued"),
    @JsonSubTypes.Type(value = WebhookEvent.RefundSettled.class, name = "refund.settled"),
    @JsonSubTypes.Type(
            value = WebhookEvent.RetentionContactRequested.class,
            name = "retention.contact_requested"),
    @JsonSubTypes.Type(
            value = WebhookEvent.RetentionSessionCompleted.class,
            name = "retention.session_completed"),
    @JsonSubTypes.Type(value = WebhookEvent.SpendLimitCleared.class, name = "spend_limit.cleared"),
    @JsonSubTypes.Type(value = WebhookEvent.SpendLimitReached.class, name = "spend_limit.reached"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SpendLimitThresholdReached.class,
            name = "spend_limit.threshold_reached"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionCancelled.class,
            name = "subscription.cancelled"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionCreated.class,
            name = "subscription.created"),
    @JsonSubTypes.Type(value = WebhookEvent.SubscriptionEnded.class, name = "subscription.ended"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionPriceChangeApplied.class,
            name = "subscription.price_change.applied"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionPriceChangeScheduled.class,
            name = "subscription.price_change.scheduled"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionPriceChangeWithdrawn.class,
            name = "subscription.price_change.withdrawn"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionRenewalUpcoming.class,
            name = "subscription.renewal_upcoming"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionTrialEnded.class,
            name = "subscription.trial_ended"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionTrialEndingSoon.class,
            name = "subscription.trial_ending_soon"),
    @JsonSubTypes.Type(
            value = WebhookEvent.SubscriptionUpdated.class,
            name = "subscription.updated"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletAutoTopUpCapReached.class,
            name = "wallet.auto_top_up_cap_reached"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletAutoTopUpConsentChanged.class,
            name = "wallet.auto_top_up_consent_changed"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletAutoTopUpFailed.class,
            name = "wallet.auto_top_up_failed"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletAutoTopUpSuspended.class,
            name = "wallet.auto_top_up_suspended"),
    @JsonSubTypes.Type(value = WebhookEvent.WalletBalanceLow.class, name = "wallet.balance_low"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletCreditRecovered.class,
            name = "wallet.credit_recovered"),
    @JsonSubTypes.Type(
            value = WebhookEvent.WalletCreditUnrecovered.class,
            name = "wallet.credit_unrecovered"),
    @JsonSubTypes.Type(value = WebhookEvent.WalletDebited.class, name = "wallet.debited"),
    @JsonSubTypes.Type(value = WebhookEvent.WalletDepleted.class, name = "wallet.depleted"),
    @JsonSubTypes.Type(value = WebhookEvent.WalletFunded.class, name = "wallet.funded"),
    @JsonSubTypes.Type(value = WebhookEvent.WalletRecovered.class, name = "wallet.recovered")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class WebhookEvent {

    private WebhookEvent() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code type} value
     */
    @JsonProperty("type")
    public abstract String type();

    /**
     * Whether this is the {@code addon.archived} variant.
     *
     * @return whether it is
     */
    public final boolean isAddonArchived() {
        return this instanceof AddonArchived;
    }

    /**
     * This value as the {@code addon.archived} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddonArchived asAddonArchived() {
        if (this instanceof AddonArchived) {
            return (AddonArchived) this;
        }
        throw new IllegalStateException("not the addon.archived variant: " + type());
    }

    /**
     * Whether this is the {@code addon.created} variant.
     *
     * @return whether it is
     */
    public final boolean isAddonCreated() {
        return this instanceof AddonCreated;
    }

    /**
     * This value as the {@code addon.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddonCreated asAddonCreated() {
        if (this instanceof AddonCreated) {
            return (AddonCreated) this;
        }
        throw new IllegalStateException("not the addon.created variant: " + type());
    }

    /**
     * Whether this is the {@code addon.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isAddonUpdated() {
        return this instanceof AddonUpdated;
    }

    /**
     * This value as the {@code addon.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AddonUpdated asAddonUpdated() {
        if (this instanceof AddonUpdated) {
            return (AddonUpdated) this;
        }
        throw new IllegalStateException("not the addon.updated variant: " + type());
    }

    /**
     * Whether this is the {@code alert.triggered} variant.
     *
     * @return whether it is
     */
    public final boolean isAlertTriggered() {
        return this instanceof AlertTriggered;
    }

    /**
     * This value as the {@code alert.triggered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final AlertTriggered asAlertTriggered() {
        if (this instanceof AlertTriggered) {
            return (AlertTriggered) this;
        }
        throw new IllegalStateException("not the alert.triggered variant: " + type());
    }

    /**
     * Whether this is the {@code checkout_session.payment_kept_as_credit} variant.
     *
     * @return whether it is
     */
    public final boolean isCheckoutSessionPaymentKeptAsCredit() {
        return this instanceof CheckoutSessionPaymentKeptAsCredit;
    }

    /**
     * This value as the {@code checkout_session.payment_kept_as_credit} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CheckoutSessionPaymentKeptAsCredit asCheckoutSessionPaymentKeptAsCredit() {
        if (this instanceof CheckoutSessionPaymentKeptAsCredit) {
            return (CheckoutSessionPaymentKeptAsCredit) this;
        }
        throw new IllegalStateException(
                "not the checkout_session.payment_kept_as_credit variant: " + type());
    }

    /**
     * Whether this is the {@code coupon.archived} variant.
     *
     * @return whether it is
     */
    public final boolean isCouponArchived() {
        return this instanceof CouponArchived;
    }

    /**
     * This value as the {@code coupon.archived} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CouponArchived asCouponArchived() {
        if (this instanceof CouponArchived) {
            return (CouponArchived) this;
        }
        throw new IllegalStateException("not the coupon.archived variant: " + type());
    }

    /**
     * Whether this is the {@code coupon.created} variant.
     *
     * @return whether it is
     */
    public final boolean isCouponCreated() {
        return this instanceof CouponCreated;
    }

    /**
     * This value as the {@code coupon.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CouponCreated asCouponCreated() {
        if (this instanceof CouponCreated) {
            return (CouponCreated) this;
        }
        throw new IllegalStateException("not the coupon.created variant: " + type());
    }

    /**
     * Whether this is the {@code coupon.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isCouponUpdated() {
        return this instanceof CouponUpdated;
    }

    /**
     * This value as the {@code coupon.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CouponUpdated asCouponUpdated() {
        if (this instanceof CouponUpdated) {
            return (CouponUpdated) this;
        }
        throw new IllegalStateException("not the coupon.updated variant: " + type());
    }

    /**
     * Whether this is the {@code credit_grant.expired} variant.
     *
     * @return whether it is
     */
    public final boolean isCreditGrantExpired() {
        return this instanceof CreditGrantExpired;
    }

    /**
     * This value as the {@code credit_grant.expired} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CreditGrantExpired asCreditGrantExpired() {
        if (this instanceof CreditGrantExpired) {
            return (CreditGrantExpired) this;
        }
        throw new IllegalStateException("not the credit_grant.expired variant: " + type());
    }

    /**
     * Whether this is the {@code credit_grant.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isCreditGrantUpdated() {
        return this instanceof CreditGrantUpdated;
    }

    /**
     * This value as the {@code credit_grant.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CreditGrantUpdated asCreditGrantUpdated() {
        if (this instanceof CreditGrantUpdated) {
            return (CreditGrantUpdated) this;
        }
        throw new IllegalStateException("not the credit_grant.updated variant: " + type());
    }

    /**
     * Whether this is the {@code credit_note.created} variant.
     *
     * @return whether it is
     */
    public final boolean isCreditNoteCreated() {
        return this instanceof CreditNoteCreated;
    }

    /**
     * This value as the {@code credit_note.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CreditNoteCreated asCreditNoteCreated() {
        if (this instanceof CreditNoteCreated) {
            return (CreditNoteCreated) this;
        }
        throw new IllegalStateException("not the credit_note.created variant: " + type());
    }

    /**
     * Whether this is the {@code credit_note.finalized} variant.
     *
     * @return whether it is
     */
    public final boolean isCreditNoteFinalized() {
        return this instanceof CreditNoteFinalized;
    }

    /**
     * This value as the {@code credit_note.finalized} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CreditNoteFinalized asCreditNoteFinalized() {
        if (this instanceof CreditNoteFinalized) {
            return (CreditNoteFinalized) this;
        }
        throw new IllegalStateException("not the credit_note.finalized variant: " + type());
    }

    /**
     * Whether this is the {@code credit_note.voided} variant.
     *
     * @return whether it is
     */
    public final boolean isCreditNoteVoided() {
        return this instanceof CreditNoteVoided;
    }

    /**
     * This value as the {@code credit_note.voided} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CreditNoteVoided asCreditNoteVoided() {
        if (this instanceof CreditNoteVoided) {
            return (CreditNoteVoided) this;
        }
        throw new IllegalStateException("not the credit_note.voided variant: " + type());
    }

    /**
     * Whether this is the {@code customer.created} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomerCreated() {
        return this instanceof CustomerCreated;
    }

    /**
     * This value as the {@code customer.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CustomerCreated asCustomerCreated() {
        if (this instanceof CustomerCreated) {
            return (CustomerCreated) this;
        }
        throw new IllegalStateException("not the customer.created variant: " + type());
    }

    /**
     * Whether this is the {@code customer.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomerUpdated() {
        return this instanceof CustomerUpdated;
    }

    /**
     * This value as the {@code customer.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CustomerUpdated asCustomerUpdated() {
        if (this instanceof CustomerUpdated) {
            return (CustomerUpdated) this;
        }
        throw new IllegalStateException("not the customer.updated variant: " + type());
    }

    /**
     * Whether this is the {@code customer_signal.escalated} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomerSignalEscalated() {
        return this instanceof CustomerSignalEscalated;
    }

    /**
     * This value as the {@code customer_signal.escalated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CustomerSignalEscalated asCustomerSignalEscalated() {
        if (this instanceof CustomerSignalEscalated) {
            return (CustomerSignalEscalated) this;
        }
        throw new IllegalStateException("not the customer_signal.escalated variant: " + type());
    }

    /**
     * Whether this is the {@code customer_signal.raised} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomerSignalRaised() {
        return this instanceof CustomerSignalRaised;
    }

    /**
     * This value as the {@code customer_signal.raised} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CustomerSignalRaised asCustomerSignalRaised() {
        if (this instanceof CustomerSignalRaised) {
            return (CustomerSignalRaised) this;
        }
        throw new IllegalStateException("not the customer_signal.raised variant: " + type());
    }

    /**
     * Whether this is the {@code customer_signal.resolved} variant.
     *
     * @return whether it is
     */
    public final boolean isCustomerSignalResolved() {
        return this instanceof CustomerSignalResolved;
    }

    /**
     * This value as the {@code customer_signal.resolved} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CustomerSignalResolved asCustomerSignalResolved() {
        if (this instanceof CustomerSignalResolved) {
            return (CustomerSignalResolved) this;
        }
        throw new IllegalStateException("not the customer_signal.resolved variant: " + type());
    }

    /**
     * Whether this is the {@code entitlement.limit_reached} variant.
     *
     * @return whether it is
     */
    public final boolean isEntitlementLimitReached() {
        return this instanceof EntitlementLimitReached;
    }

    /**
     * This value as the {@code entitlement.limit_reached} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EntitlementLimitReached asEntitlementLimitReached() {
        if (this instanceof EntitlementLimitReached) {
            return (EntitlementLimitReached) this;
        }
        throw new IllegalStateException("not the entitlement.limit_reached variant: " + type());
    }

    /**
     * Whether this is the {@code entitlement.override_ended} variant.
     *
     * @return whether it is
     */
    public final boolean isEntitlementOverrideEnded() {
        return this instanceof EntitlementOverrideEnded;
    }

    /**
     * This value as the {@code entitlement.override_ended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EntitlementOverrideEnded asEntitlementOverrideEnded() {
        if (this instanceof EntitlementOverrideEnded) {
            return (EntitlementOverrideEnded) this;
        }
        throw new IllegalStateException("not the entitlement.override_ended variant: " + type());
    }

    /**
     * Whether this is the {@code entitlement.override_ending_soon} variant.
     *
     * @return whether it is
     */
    public final boolean isEntitlementOverrideEndingSoon() {
        return this instanceof EntitlementOverrideEndingSoon;
    }

    /**
     * This value as the {@code entitlement.override_ending_soon} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EntitlementOverrideEndingSoon asEntitlementOverrideEndingSoon() {
        if (this instanceof EntitlementOverrideEndingSoon) {
            return (EntitlementOverrideEndingSoon) this;
        }
        throw new IllegalStateException(
                "not the entitlement.override_ending_soon variant: " + type());
    }

    /**
     * Whether this is the {@code entitlement.usage_threshold_reached} variant.
     *
     * @return whether it is
     */
    public final boolean isEntitlementUsageThresholdReached() {
        return this instanceof EntitlementUsageThresholdReached;
    }

    /**
     * This value as the {@code entitlement.usage_threshold_reached} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final EntitlementUsageThresholdReached asEntitlementUsageThresholdReached() {
        if (this instanceof EntitlementUsageThresholdReached) {
            return (EntitlementUsageThresholdReached) this;
        }
        throw new IllegalStateException(
                "not the entitlement.usage_threshold_reached variant: " + type());
    }

    /**
     * Whether this is the {@code feature_request.created} variant.
     *
     * @return whether it is
     */
    public final boolean isFeatureRequestCreated() {
        return this instanceof FeatureRequestCreated;
    }

    /**
     * This value as the {@code feature_request.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FeatureRequestCreated asFeatureRequestCreated() {
        if (this instanceof FeatureRequestCreated) {
            return (FeatureRequestCreated) this;
        }
        throw new IllegalStateException("not the feature_request.created variant: " + type());
    }

    /**
     * Whether this is the {@code feature_request.resolved} variant.
     *
     * @return whether it is
     */
    public final boolean isFeatureRequestResolved() {
        return this instanceof FeatureRequestResolved;
    }

    /**
     * This value as the {@code feature_request.resolved} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final FeatureRequestResolved asFeatureRequestResolved() {
        if (this instanceof FeatureRequestResolved) {
            return (FeatureRequestResolved) this;
        }
        throw new IllegalStateException("not the feature_request.resolved variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.accounting_pdf_generated} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceAccountingPdfGenerated() {
        return this instanceof InvoiceAccountingPdfGenerated;
    }

    /**
     * This value as the {@code invoice.accounting_pdf_generated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceAccountingPdfGenerated asInvoiceAccountingPdfGenerated() {
        if (this instanceof InvoiceAccountingPdfGenerated) {
            return (InvoiceAccountingPdfGenerated) this;
        }
        throw new IllegalStateException(
                "not the invoice.accounting_pdf_generated variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.closed} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceClosed() {
        return this instanceof InvoiceClosed;
    }

    /**
     * This value as the {@code invoice.closed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceClosed asInvoiceClosed() {
        if (this instanceof InvoiceClosed) {
            return (InvoiceClosed) this;
        }
        throw new IllegalStateException("not the invoice.closed variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.consolidated} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceConsolidated() {
        return this instanceof InvoiceConsolidated;
    }

    /**
     * This value as the {@code invoice.consolidated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceConsolidated asInvoiceConsolidated() {
        if (this instanceof InvoiceConsolidated) {
            return (InvoiceConsolidated) this;
        }
        throw new IllegalStateException("not the invoice.consolidated variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.created} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceCreated() {
        return this instanceof InvoiceCreated;
    }

    /**
     * This value as the {@code invoice.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceCreated asInvoiceCreated() {
        if (this instanceof InvoiceCreated) {
            return (InvoiceCreated) this;
        }
        throw new IllegalStateException("not the invoice.created variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.deleted} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceDeleted() {
        return this instanceof InvoiceDeleted;
    }

    /**
     * This value as the {@code invoice.deleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceDeleted asInvoiceDeleted() {
        if (this instanceof InvoiceDeleted) {
            return (InvoiceDeleted) this;
        }
        throw new IllegalStateException("not the invoice.deleted variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.finalize_failed} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceFinalizeFailed() {
        return this instanceof InvoiceFinalizeFailed;
    }

    /**
     * This value as the {@code invoice.finalize_failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceFinalizeFailed asInvoiceFinalizeFailed() {
        if (this instanceof InvoiceFinalizeFailed) {
            return (InvoiceFinalizeFailed) this;
        }
        throw new IllegalStateException("not the invoice.finalize_failed variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.finalized} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceFinalized() {
        return this instanceof InvoiceFinalized;
    }

    /**
     * This value as the {@code invoice.finalized} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceFinalized asInvoiceFinalized() {
        if (this instanceof InvoiceFinalized) {
            return (InvoiceFinalized) this;
        }
        throw new IllegalStateException("not the invoice.finalized variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.marked_uncollectible} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceMarkedUncollectible() {
        return this instanceof InvoiceMarkedUncollectible;
    }

    /**
     * This value as the {@code invoice.marked_uncollectible} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceMarkedUncollectible asInvoiceMarkedUncollectible() {
        if (this instanceof InvoiceMarkedUncollectible) {
            return (InvoiceMarkedUncollectible) this;
        }
        throw new IllegalStateException("not the invoice.marked_uncollectible variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.paid} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoicePaid() {
        return this instanceof InvoicePaid;
    }

    /**
     * This value as the {@code invoice.paid} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoicePaid asInvoicePaid() {
        if (this instanceof InvoicePaid) {
            return (InvoicePaid) this;
        }
        throw new IllegalStateException("not the invoice.paid variant: " + type());
    }

    /**
     * Whether this is the {@code invoice.voided} variant.
     *
     * @return whether it is
     */
    public final boolean isInvoiceVoided() {
        return this instanceof InvoiceVoided;
    }

    /**
     * This value as the {@code invoice.voided} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final InvoiceVoided asInvoiceVoided() {
        if (this instanceof InvoiceVoided) {
            return (InvoiceVoided) this;
        }
        throw new IllegalStateException("not the invoice.voided variant: " + type());
    }

    /**
     * Whether this is the {@code metric.archived} variant.
     *
     * @return whether it is
     */
    public final boolean isMetricArchived() {
        return this instanceof MetricArchived;
    }

    /**
     * This value as the {@code metric.archived} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final MetricArchived asMetricArchived() {
        if (this instanceof MetricArchived) {
            return (MetricArchived) this;
        }
        throw new IllegalStateException("not the metric.archived variant: " + type());
    }

    /**
     * Whether this is the {@code metric.created} variant.
     *
     * @return whether it is
     */
    public final boolean isMetricCreated() {
        return this instanceof MetricCreated;
    }

    /**
     * This value as the {@code metric.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final MetricCreated asMetricCreated() {
        if (this instanceof MetricCreated) {
            return (MetricCreated) this;
        }
        throw new IllegalStateException("not the metric.created variant: " + type());
    }

    /**
     * Whether this is the {@code metric.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isMetricUpdated() {
        return this instanceof MetricUpdated;
    }

    /**
     * This value as the {@code metric.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final MetricUpdated asMetricUpdated() {
        if (this instanceof MetricUpdated) {
            return (MetricUpdated) this;
        }
        throw new IllegalStateException("not the metric.updated variant: " + type());
    }

    /**
     * Whether this is the {@code offer.applied} variant.
     *
     * @return whether it is
     */
    public final boolean isOfferApplied() {
        return this instanceof OfferApplied;
    }

    /**
     * This value as the {@code offer.applied} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final OfferApplied asOfferApplied() {
        if (this instanceof OfferApplied) {
            return (OfferApplied) this;
        }
        throw new IllegalStateException("not the offer.applied variant: " + type());
    }

    /**
     * Whether this is the {@code offer.grant_ended} variant.
     *
     * @return whether it is
     */
    public final boolean isOfferGrantEnded() {
        return this instanceof OfferGrantEnded;
    }

    /**
     * This value as the {@code offer.grant_ended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final OfferGrantEnded asOfferGrantEnded() {
        if (this instanceof OfferGrantEnded) {
            return (OfferGrantEnded) this;
        }
        throw new IllegalStateException("not the offer.grant_ended variant: " + type());
    }

    /**
     * Whether this is the {@code payment.failed} variant.
     *
     * @return whether it is
     */
    public final boolean isPaymentFailed() {
        return this instanceof PaymentFailed;
    }

    /**
     * This value as the {@code payment.failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PaymentFailed asPaymentFailed() {
        if (this instanceof PaymentFailed) {
            return (PaymentFailed) this;
        }
        throw new IllegalStateException("not the payment.failed variant: " + type());
    }

    /**
     * Whether this is the {@code payment.reinstated} variant.
     *
     * @return whether it is
     */
    public final boolean isPaymentReinstated() {
        return this instanceof PaymentReinstated;
    }

    /**
     * This value as the {@code payment.reinstated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PaymentReinstated asPaymentReinstated() {
        if (this instanceof PaymentReinstated) {
            return (PaymentReinstated) this;
        }
        throw new IllegalStateException("not the payment.reinstated variant: " + type());
    }

    /**
     * Whether this is the {@code payment.reversed} variant.
     *
     * @return whether it is
     */
    public final boolean isPaymentReversed() {
        return this instanceof PaymentReversed;
    }

    /**
     * This value as the {@code payment.reversed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PaymentReversed asPaymentReversed() {
        if (this instanceof PaymentReversed) {
            return (PaymentReversed) this;
        }
        throw new IllegalStateException("not the payment.reversed variant: " + type());
    }

    /**
     * Whether this is the {@code payment.succeeded} variant.
     *
     * @return whether it is
     */
    public final boolean isPaymentSucceeded() {
        return this instanceof PaymentSucceeded;
    }

    /**
     * This value as the {@code payment.succeeded} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PaymentSucceeded asPaymentSucceeded() {
        if (this instanceof PaymentSucceeded) {
            return (PaymentSucceeded) this;
        }
        throw new IllegalStateException("not the payment.succeeded variant: " + type());
    }

    /**
     * Whether this is the {@code plan.archived} variant.
     *
     * @return whether it is
     */
    public final boolean isPlanArchived() {
        return this instanceof PlanArchived;
    }

    /**
     * This value as the {@code plan.archived} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PlanArchived asPlanArchived() {
        if (this instanceof PlanArchived) {
            return (PlanArchived) this;
        }
        throw new IllegalStateException("not the plan.archived variant: " + type());
    }

    /**
     * Whether this is the {@code plan.created} variant.
     *
     * @return whether it is
     */
    public final boolean isPlanCreated() {
        return this instanceof PlanCreated;
    }

    /**
     * This value as the {@code plan.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PlanCreated asPlanCreated() {
        if (this instanceof PlanCreated) {
            return (PlanCreated) this;
        }
        throw new IllegalStateException("not the plan.created variant: " + type());
    }

    /**
     * Whether this is the {@code plan.published} variant.
     *
     * @return whether it is
     */
    public final boolean isPlanPublished() {
        return this instanceof PlanPublished;
    }

    /**
     * This value as the {@code plan.published} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final PlanPublished asPlanPublished() {
        if (this instanceof PlanPublished) {
            return (PlanPublished) this;
        }
        throw new IllegalStateException("not the plan.published variant: " + type());
    }

    /**
     * Whether this is the {@code product.archived} variant.
     *
     * @return whether it is
     */
    public final boolean isProductArchived() {
        return this instanceof ProductArchived;
    }

    /**
     * This value as the {@code product.archived} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ProductArchived asProductArchived() {
        if (this instanceof ProductArchived) {
            return (ProductArchived) this;
        }
        throw new IllegalStateException("not the product.archived variant: " + type());
    }

    /**
     * Whether this is the {@code product.created} variant.
     *
     * @return whether it is
     */
    public final boolean isProductCreated() {
        return this instanceof ProductCreated;
    }

    /**
     * This value as the {@code product.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ProductCreated asProductCreated() {
        if (this instanceof ProductCreated) {
            return (ProductCreated) this;
        }
        throw new IllegalStateException("not the product.created variant: " + type());
    }

    /**
     * Whether this is the {@code product.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isProductUpdated() {
        return this instanceof ProductUpdated;
    }

    /**
     * This value as the {@code product.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final ProductUpdated asProductUpdated() {
        if (this instanceof ProductUpdated) {
            return (ProductUpdated) this;
        }
        throw new IllegalStateException("not the product.updated variant: " + type());
    }

    /**
     * Whether this is the {@code quote.accepted} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteAccepted() {
        return this instanceof QuoteAccepted;
    }

    /**
     * This value as the {@code quote.accepted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteAccepted asQuoteAccepted() {
        if (this instanceof QuoteAccepted) {
            return (QuoteAccepted) this;
        }
        throw new IllegalStateException("not the quote.accepted variant: " + type());
    }

    /**
     * Whether this is the {@code quote.cancelled} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteCancelled() {
        return this instanceof QuoteCancelled;
    }

    /**
     * This value as the {@code quote.cancelled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteCancelled asQuoteCancelled() {
        if (this instanceof QuoteCancelled) {
            return (QuoteCancelled) this;
        }
        throw new IllegalStateException("not the quote.cancelled variant: " + type());
    }

    /**
     * Whether this is the {@code quote.conversion_failed} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteConversionFailed() {
        return this instanceof QuoteConversionFailed;
    }

    /**
     * This value as the {@code quote.conversion_failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteConversionFailed asQuoteConversionFailed() {
        if (this instanceof QuoteConversionFailed) {
            return (QuoteConversionFailed) this;
        }
        throw new IllegalStateException("not the quote.conversion_failed variant: " + type());
    }

    /**
     * Whether this is the {@code quote.converted} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteConverted() {
        return this instanceof QuoteConverted;
    }

    /**
     * This value as the {@code quote.converted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteConverted asQuoteConverted() {
        if (this instanceof QuoteConverted) {
            return (QuoteConverted) this;
        }
        throw new IllegalStateException("not the quote.converted variant: " + type());
    }

    /**
     * Whether this is the {@code quote.declined} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteDeclined() {
        return this instanceof QuoteDeclined;
    }

    /**
     * This value as the {@code quote.declined} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteDeclined asQuoteDeclined() {
        if (this instanceof QuoteDeclined) {
            return (QuoteDeclined) this;
        }
        throw new IllegalStateException("not the quote.declined variant: " + type());
    }

    /**
     * Whether this is the {@code quote.expired} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteExpired() {
        return this instanceof QuoteExpired;
    }

    /**
     * This value as the {@code quote.expired} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteExpired asQuoteExpired() {
        if (this instanceof QuoteExpired) {
            return (QuoteExpired) this;
        }
        throw new IllegalStateException("not the quote.expired variant: " + type());
    }

    /**
     * Whether this is the {@code quote.sent} variant.
     *
     * @return whether it is
     */
    public final boolean isQuoteSent() {
        return this instanceof QuoteSent;
    }

    /**
     * This value as the {@code quote.sent} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final QuoteSent asQuoteSent() {
        if (this instanceof QuoteSent) {
            return (QuoteSent) this;
        }
        throw new IllegalStateException("not the quote.sent variant: " + type());
    }

    /**
     * Whether this is the {@code refund.failed} variant.
     *
     * @return whether it is
     */
    public final boolean isRefundFailed() {
        return this instanceof RefundFailed;
    }

    /**
     * This value as the {@code refund.failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RefundFailed asRefundFailed() {
        if (this instanceof RefundFailed) {
            return (RefundFailed) this;
        }
        throw new IllegalStateException("not the refund.failed variant: " + type());
    }

    /**
     * Whether this is the {@code refund.issued} variant.
     *
     * @return whether it is
     */
    public final boolean isRefundIssued() {
        return this instanceof RefundIssued;
    }

    /**
     * This value as the {@code refund.issued} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RefundIssued asRefundIssued() {
        if (this instanceof RefundIssued) {
            return (RefundIssued) this;
        }
        throw new IllegalStateException("not the refund.issued variant: " + type());
    }

    /**
     * Whether this is the {@code refund.settled} variant.
     *
     * @return whether it is
     */
    public final boolean isRefundSettled() {
        return this instanceof RefundSettled;
    }

    /**
     * This value as the {@code refund.settled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RefundSettled asRefundSettled() {
        if (this instanceof RefundSettled) {
            return (RefundSettled) this;
        }
        throw new IllegalStateException("not the refund.settled variant: " + type());
    }

    /**
     * Whether this is the {@code retention.contact_requested} variant.
     *
     * @return whether it is
     */
    public final boolean isRetentionContactRequested() {
        return this instanceof RetentionContactRequested;
    }

    /**
     * This value as the {@code retention.contact_requested} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RetentionContactRequested asRetentionContactRequested() {
        if (this instanceof RetentionContactRequested) {
            return (RetentionContactRequested) this;
        }
        throw new IllegalStateException("not the retention.contact_requested variant: " + type());
    }

    /**
     * Whether this is the {@code retention.session_completed} variant.
     *
     * @return whether it is
     */
    public final boolean isRetentionSessionCompleted() {
        return this instanceof RetentionSessionCompleted;
    }

    /**
     * This value as the {@code retention.session_completed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final RetentionSessionCompleted asRetentionSessionCompleted() {
        if (this instanceof RetentionSessionCompleted) {
            return (RetentionSessionCompleted) this;
        }
        throw new IllegalStateException("not the retention.session_completed variant: " + type());
    }

    /**
     * Whether this is the {@code spend_limit.cleared} variant.
     *
     * @return whether it is
     */
    public final boolean isSpendLimitCleared() {
        return this instanceof SpendLimitCleared;
    }

    /**
     * This value as the {@code spend_limit.cleared} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SpendLimitCleared asSpendLimitCleared() {
        if (this instanceof SpendLimitCleared) {
            return (SpendLimitCleared) this;
        }
        throw new IllegalStateException("not the spend_limit.cleared variant: " + type());
    }

    /**
     * Whether this is the {@code spend_limit.reached} variant.
     *
     * @return whether it is
     */
    public final boolean isSpendLimitReached() {
        return this instanceof SpendLimitReached;
    }

    /**
     * This value as the {@code spend_limit.reached} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SpendLimitReached asSpendLimitReached() {
        if (this instanceof SpendLimitReached) {
            return (SpendLimitReached) this;
        }
        throw new IllegalStateException("not the spend_limit.reached variant: " + type());
    }

    /**
     * Whether this is the {@code spend_limit.threshold_reached} variant.
     *
     * @return whether it is
     */
    public final boolean isSpendLimitThresholdReached() {
        return this instanceof SpendLimitThresholdReached;
    }

    /**
     * This value as the {@code spend_limit.threshold_reached} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SpendLimitThresholdReached asSpendLimitThresholdReached() {
        if (this instanceof SpendLimitThresholdReached) {
            return (SpendLimitThresholdReached) this;
        }
        throw new IllegalStateException("not the spend_limit.threshold_reached variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.cancelled} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionCancelled() {
        return this instanceof SubscriptionCancelled;
    }

    /**
     * This value as the {@code subscription.cancelled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionCancelled asSubscriptionCancelled() {
        if (this instanceof SubscriptionCancelled) {
            return (SubscriptionCancelled) this;
        }
        throw new IllegalStateException("not the subscription.cancelled variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.created} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionCreated() {
        return this instanceof SubscriptionCreated;
    }

    /**
     * This value as the {@code subscription.created} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionCreated asSubscriptionCreated() {
        if (this instanceof SubscriptionCreated) {
            return (SubscriptionCreated) this;
        }
        throw new IllegalStateException("not the subscription.created variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.ended} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionEnded() {
        return this instanceof SubscriptionEnded;
    }

    /**
     * This value as the {@code subscription.ended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionEnded asSubscriptionEnded() {
        if (this instanceof SubscriptionEnded) {
            return (SubscriptionEnded) this;
        }
        throw new IllegalStateException("not the subscription.ended variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.price_change.applied} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionPriceChangeApplied() {
        return this instanceof SubscriptionPriceChangeApplied;
    }

    /**
     * This value as the {@code subscription.price_change.applied} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionPriceChangeApplied asSubscriptionPriceChangeApplied() {
        if (this instanceof SubscriptionPriceChangeApplied) {
            return (SubscriptionPriceChangeApplied) this;
        }
        throw new IllegalStateException(
                "not the subscription.price_change.applied variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.price_change.scheduled} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionPriceChangeScheduled() {
        return this instanceof SubscriptionPriceChangeScheduled;
    }

    /**
     * This value as the {@code subscription.price_change.scheduled} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionPriceChangeScheduled asSubscriptionPriceChangeScheduled() {
        if (this instanceof SubscriptionPriceChangeScheduled) {
            return (SubscriptionPriceChangeScheduled) this;
        }
        throw new IllegalStateException(
                "not the subscription.price_change.scheduled variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.price_change.withdrawn} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionPriceChangeWithdrawn() {
        return this instanceof SubscriptionPriceChangeWithdrawn;
    }

    /**
     * This value as the {@code subscription.price_change.withdrawn} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionPriceChangeWithdrawn asSubscriptionPriceChangeWithdrawn() {
        if (this instanceof SubscriptionPriceChangeWithdrawn) {
            return (SubscriptionPriceChangeWithdrawn) this;
        }
        throw new IllegalStateException(
                "not the subscription.price_change.withdrawn variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.renewal_upcoming} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionRenewalUpcoming() {
        return this instanceof SubscriptionRenewalUpcoming;
    }

    /**
     * This value as the {@code subscription.renewal_upcoming} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionRenewalUpcoming asSubscriptionRenewalUpcoming() {
        if (this instanceof SubscriptionRenewalUpcoming) {
            return (SubscriptionRenewalUpcoming) this;
        }
        throw new IllegalStateException("not the subscription.renewal_upcoming variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.trial_ended} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionTrialEnded() {
        return this instanceof SubscriptionTrialEnded;
    }

    /**
     * This value as the {@code subscription.trial_ended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionTrialEnded asSubscriptionTrialEnded() {
        if (this instanceof SubscriptionTrialEnded) {
            return (SubscriptionTrialEnded) this;
        }
        throw new IllegalStateException("not the subscription.trial_ended variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.trial_ending_soon} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionTrialEndingSoon() {
        return this instanceof SubscriptionTrialEndingSoon;
    }

    /**
     * This value as the {@code subscription.trial_ending_soon} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionTrialEndingSoon asSubscriptionTrialEndingSoon() {
        if (this instanceof SubscriptionTrialEndingSoon) {
            return (SubscriptionTrialEndingSoon) this;
        }
        throw new IllegalStateException(
                "not the subscription.trial_ending_soon variant: " + type());
    }

    /**
     * Whether this is the {@code subscription.updated} variant.
     *
     * @return whether it is
     */
    public final boolean isSubscriptionUpdated() {
        return this instanceof SubscriptionUpdated;
    }

    /**
     * This value as the {@code subscription.updated} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final SubscriptionUpdated asSubscriptionUpdated() {
        if (this instanceof SubscriptionUpdated) {
            return (SubscriptionUpdated) this;
        }
        throw new IllegalStateException("not the subscription.updated variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.auto_top_up_cap_reached} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletAutoTopUpCapReached() {
        return this instanceof WalletAutoTopUpCapReached;
    }

    /**
     * This value as the {@code wallet.auto_top_up_cap_reached} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletAutoTopUpCapReached asWalletAutoTopUpCapReached() {
        if (this instanceof WalletAutoTopUpCapReached) {
            return (WalletAutoTopUpCapReached) this;
        }
        throw new IllegalStateException(
                "not the wallet.auto_top_up_cap_reached variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.auto_top_up_consent_changed} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletAutoTopUpConsentChanged() {
        return this instanceof WalletAutoTopUpConsentChanged;
    }

    /**
     * This value as the {@code wallet.auto_top_up_consent_changed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletAutoTopUpConsentChanged asWalletAutoTopUpConsentChanged() {
        if (this instanceof WalletAutoTopUpConsentChanged) {
            return (WalletAutoTopUpConsentChanged) this;
        }
        throw new IllegalStateException(
                "not the wallet.auto_top_up_consent_changed variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.auto_top_up_failed} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletAutoTopUpFailed() {
        return this instanceof WalletAutoTopUpFailed;
    }

    /**
     * This value as the {@code wallet.auto_top_up_failed} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletAutoTopUpFailed asWalletAutoTopUpFailed() {
        if (this instanceof WalletAutoTopUpFailed) {
            return (WalletAutoTopUpFailed) this;
        }
        throw new IllegalStateException("not the wallet.auto_top_up_failed variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.auto_top_up_suspended} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletAutoTopUpSuspended() {
        return this instanceof WalletAutoTopUpSuspended;
    }

    /**
     * This value as the {@code wallet.auto_top_up_suspended} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletAutoTopUpSuspended asWalletAutoTopUpSuspended() {
        if (this instanceof WalletAutoTopUpSuspended) {
            return (WalletAutoTopUpSuspended) this;
        }
        throw new IllegalStateException("not the wallet.auto_top_up_suspended variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.balance_low} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletBalanceLow() {
        return this instanceof WalletBalanceLow;
    }

    /**
     * This value as the {@code wallet.balance_low} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletBalanceLow asWalletBalanceLow() {
        if (this instanceof WalletBalanceLow) {
            return (WalletBalanceLow) this;
        }
        throw new IllegalStateException("not the wallet.balance_low variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.credit_recovered} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletCreditRecovered() {
        return this instanceof WalletCreditRecovered;
    }

    /**
     * This value as the {@code wallet.credit_recovered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletCreditRecovered asWalletCreditRecovered() {
        if (this instanceof WalletCreditRecovered) {
            return (WalletCreditRecovered) this;
        }
        throw new IllegalStateException("not the wallet.credit_recovered variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.credit_unrecovered} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletCreditUnrecovered() {
        return this instanceof WalletCreditUnrecovered;
    }

    /**
     * This value as the {@code wallet.credit_unrecovered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletCreditUnrecovered asWalletCreditUnrecovered() {
        if (this instanceof WalletCreditUnrecovered) {
            return (WalletCreditUnrecovered) this;
        }
        throw new IllegalStateException("not the wallet.credit_unrecovered variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.debited} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletDebited() {
        return this instanceof WalletDebited;
    }

    /**
     * This value as the {@code wallet.debited} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletDebited asWalletDebited() {
        if (this instanceof WalletDebited) {
            return (WalletDebited) this;
        }
        throw new IllegalStateException("not the wallet.debited variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.depleted} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletDepleted() {
        return this instanceof WalletDepleted;
    }

    /**
     * This value as the {@code wallet.depleted} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletDepleted asWalletDepleted() {
        if (this instanceof WalletDepleted) {
            return (WalletDepleted) this;
        }
        throw new IllegalStateException("not the wallet.depleted variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.funded} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletFunded() {
        return this instanceof WalletFunded;
    }

    /**
     * This value as the {@code wallet.funded} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletFunded asWalletFunded() {
        if (this instanceof WalletFunded) {
            return (WalletFunded) this;
        }
        throw new IllegalStateException("not the wallet.funded variant: " + type());
    }

    /**
     * Whether this is the {@code wallet.recovered} variant.
     *
     * @return whether it is
     */
    public final boolean isWalletRecovered() {
        return this instanceof WalletRecovered;
    }

    /**
     * This value as the {@code wallet.recovered} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final WalletRecovered asWalletRecovered() {
        if (this instanceof WalletRecovered) {
            return (WalletRecovered) this;
        }
        throw new IllegalStateException("not the wallet.recovered variant: " + type());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + type());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code addon.archived} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddonArchived(AddonArchivedEvent value);

        /**
         * Visits the {@code addon.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddonCreated(AddonCreatedEvent value);

        /**
         * Visits the {@code addon.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAddonUpdated(AddonUpdatedEvent value);

        /**
         * Visits the {@code alert.triggered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitAlertTriggered(AlertTriggeredEvent value);

        /**
         * Visits the {@code checkout_session.payment_kept_as_credit} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCheckoutSessionPaymentKeptAsCredit(CheckoutSessionPaymentKeptAsCreditEvent value);

        /**
         * Visits the {@code coupon.archived} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCouponArchived(CouponArchivedEvent value);

        /**
         * Visits the {@code coupon.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCouponCreated(CouponCreatedEvent value);

        /**
         * Visits the {@code coupon.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCouponUpdated(CouponUpdatedEvent value);

        /**
         * Visits the {@code credit_grant.expired} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreditGrantExpired(CreditGrantExpiredEvent value);

        /**
         * Visits the {@code credit_grant.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreditGrantUpdated(CreditGrantUpdatedEvent value);

        /**
         * Visits the {@code credit_note.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreditNoteCreated(CreditNoteCreatedEvent value);

        /**
         * Visits the {@code credit_note.finalized} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreditNoteFinalized(CreditNoteFinalizedEvent value);

        /**
         * Visits the {@code credit_note.voided} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCreditNoteVoided(CreditNoteVoidedEvent value);

        /**
         * Visits the {@code customer.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomerCreated(CustomerCreatedEvent value);

        /**
         * Visits the {@code customer.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomerUpdated(CustomerUpdatedEvent value);

        /**
         * Visits the {@code customer_signal.escalated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomerSignalEscalated(CustomerSignalEscalatedEvent value);

        /**
         * Visits the {@code customer_signal.raised} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomerSignalRaised(CustomerSignalRaisedEvent value);

        /**
         * Visits the {@code customer_signal.resolved} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCustomerSignalResolved(CustomerSignalResolvedEvent value);

        /**
         * Visits the {@code entitlement.limit_reached} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntitlementLimitReached(EntitlementLimitReachedEvent value);

        /**
         * Visits the {@code entitlement.override_ended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntitlementOverrideEnded(EntitlementOverrideEndedEvent value);

        /**
         * Visits the {@code entitlement.override_ending_soon} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntitlementOverrideEndingSoon(EntitlementOverrideEndingSoonEvent value);

        /**
         * Visits the {@code entitlement.usage_threshold_reached} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitEntitlementUsageThresholdReached(EntitlementUsageThresholdReachedEvent value);

        /**
         * Visits the {@code feature_request.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFeatureRequestCreated(FeatureRequestCreatedEvent value);

        /**
         * Visits the {@code feature_request.resolved} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitFeatureRequestResolved(FeatureRequestResolvedEvent value);

        /**
         * Visits the {@code invoice.accounting_pdf_generated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceAccountingPdfGenerated(InvoiceAccountingPdfGeneratedEvent value);

        /**
         * Visits the {@code invoice.closed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceClosed(InvoiceClosedEvent value);

        /**
         * Visits the {@code invoice.consolidated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceConsolidated(InvoiceConsolidatedEvent value);

        /**
         * Visits the {@code invoice.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceCreated(InvoiceCreatedEvent value);

        /**
         * Visits the {@code invoice.deleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceDeleted(InvoiceDeletedEvent value);

        /**
         * Visits the {@code invoice.finalize_failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceFinalizeFailed(InvoiceFinalizeFailedEvent value);

        /**
         * Visits the {@code invoice.finalized} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceFinalized(InvoiceFinalizedEvent value);

        /**
         * Visits the {@code invoice.marked_uncollectible} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceMarkedUncollectible(InvoiceMarkedUncollectibleEvent value);

        /**
         * Visits the {@code invoice.paid} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoicePaid(InvoicePaidEvent value);

        /**
         * Visits the {@code invoice.voided} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitInvoiceVoided(InvoiceVoidedEvent value);

        /**
         * Visits the {@code metric.archived} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMetricArchived(MetricArchivedEvent value);

        /**
         * Visits the {@code metric.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMetricCreated(MetricCreatedEvent value);

        /**
         * Visits the {@code metric.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitMetricUpdated(MetricUpdatedEvent value);

        /**
         * Visits the {@code offer.applied} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOfferApplied(OfferAppliedEvent value);

        /**
         * Visits the {@code offer.grant_ended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitOfferGrantEnded(OfferGrantEndedEvent value);

        /**
         * Visits the {@code payment.failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPaymentFailed(PaymentFailedEvent value);

        /**
         * Visits the {@code payment.reinstated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPaymentReinstated(PaymentReinstatedEvent value);

        /**
         * Visits the {@code payment.reversed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPaymentReversed(PaymentReversedEvent value);

        /**
         * Visits the {@code payment.succeeded} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPaymentSucceeded(PaymentSucceededEvent value);

        /**
         * Visits the {@code plan.archived} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlanArchived(PlanArchivedEvent value);

        /**
         * Visits the {@code plan.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlanCreated(PlanCreatedEvent value);

        /**
         * Visits the {@code plan.published} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPlanPublished(PlanPublishedEvent value);

        /**
         * Visits the {@code product.archived} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitProductArchived(ProductArchivedEvent value);

        /**
         * Visits the {@code product.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitProductCreated(ProductCreatedEvent value);

        /**
         * Visits the {@code product.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitProductUpdated(ProductUpdatedEvent value);

        /**
         * Visits the {@code quote.accepted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteAccepted(QuoteAcceptedEvent value);

        /**
         * Visits the {@code quote.cancelled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteCancelled(QuoteCancelledEvent value);

        /**
         * Visits the {@code quote.conversion_failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteConversionFailed(QuoteConversionFailedEvent value);

        /**
         * Visits the {@code quote.converted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteConverted(QuoteConvertedEvent value);

        /**
         * Visits the {@code quote.declined} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteDeclined(QuoteDeclinedEvent value);

        /**
         * Visits the {@code quote.expired} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteExpired(QuoteExpiredEvent value);

        /**
         * Visits the {@code quote.sent} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitQuoteSent(QuoteSentEvent value);

        /**
         * Visits the {@code refund.failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRefundFailed(RefundFailedEvent value);

        /**
         * Visits the {@code refund.issued} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRefundIssued(RefundIssuedEvent value);

        /**
         * Visits the {@code refund.settled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRefundSettled(RefundSettledEvent value);

        /**
         * Visits the {@code retention.contact_requested} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRetentionContactRequested(RetentionContactRequestedEvent value);

        /**
         * Visits the {@code retention.session_completed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitRetentionSessionCompleted(RetentionSessionCompletedEvent value);

        /**
         * Visits the {@code spend_limit.cleared} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSpendLimitCleared(SpendLimitClearedEvent value);

        /**
         * Visits the {@code spend_limit.reached} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSpendLimitReached(SpendLimitReachedEvent value);

        /**
         * Visits the {@code spend_limit.threshold_reached} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSpendLimitThresholdReached(SpendLimitThresholdReachedEvent value);

        /**
         * Visits the {@code subscription.cancelled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionCancelled(SubscriptionCancelledEvent value);

        /**
         * Visits the {@code subscription.created} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionCreated(SubscriptionCreatedEvent value);

        /**
         * Visits the {@code subscription.ended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionEnded(SubscriptionEndedEvent value);

        /**
         * Visits the {@code subscription.price_change.applied} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionPriceChangeApplied(SubscriptionPriceChangeAppliedEvent value);

        /**
         * Visits the {@code subscription.price_change.scheduled} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionPriceChangeScheduled(SubscriptionPriceChangeScheduledEvent value);

        /**
         * Visits the {@code subscription.price_change.withdrawn} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionPriceChangeWithdrawn(SubscriptionPriceChangeWithdrawnEvent value);

        /**
         * Visits the {@code subscription.renewal_upcoming} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionRenewalUpcoming(SubscriptionRenewalUpcomingEvent value);

        /**
         * Visits the {@code subscription.trial_ended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionTrialEnded(SubscriptionTrialEndedEvent value);

        /**
         * Visits the {@code subscription.trial_ending_soon} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionTrialEndingSoon(SubscriptionTrialEndingSoonEvent value);

        /**
         * Visits the {@code subscription.updated} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitSubscriptionUpdated(SubscriptionUpdatedEvent value);

        /**
         * Visits the {@code wallet.auto_top_up_cap_reached} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletAutoTopUpCapReached(WalletAutoTopUpCapReachedEvent value);

        /**
         * Visits the {@code wallet.auto_top_up_consent_changed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletAutoTopUpConsentChanged(WalletAutoTopUpConsentChangedEvent value);

        /**
         * Visits the {@code wallet.auto_top_up_failed} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletAutoTopUpFailed(WalletAutoTopUpFailedEvent value);

        /**
         * Visits the {@code wallet.auto_top_up_suspended} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletAutoTopUpSuspended(WalletAutoTopUpSuspendedEvent value);

        /**
         * Visits the {@code wallet.balance_low} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletBalanceLow(WalletBalanceLowEvent value);

        /**
         * Visits the {@code wallet.credit_recovered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletCreditRecovered(WalletCreditRecoveredEvent value);

        /**
         * Visits the {@code wallet.credit_unrecovered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletCreditUnrecovered(WalletCreditUnrecoveredEvent value);

        /**
         * Visits the {@code wallet.debited} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletDebited(WalletDebitedEvent value);

        /**
         * Visits the {@code wallet.depleted} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletDepleted(WalletDepletedEvent value);

        /**
         * Visits the {@code wallet.funded} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletFunded(WalletFundedEvent value);

        /**
         * Visits the {@code wallet.recovered} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitWalletRecovered(WalletRecoveredEvent value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws com.meteroid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new com.meteroid.exceptions.InvalidDataException(
                    "unknown WebhookEvent variant: " + value.type());
        }
    }

    /**
     * Parse {@code json} as {@code WebhookEvent}.
     *
     * @param json the JSON text
     * @return the value
     * @throws com.meteroid.exceptions.InvalidDataException if it is not valid JSON of this shape
     */
    public static WebhookEvent fromJson(String json) {
        return Utils.parse(json, WebhookEvent.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code addon.archived} variant. */
    @JsonTypeName("addon.archived")
    public static final class AddonArchived extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AddonArchivedEvent data;

        private AddonArchived() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddonArchived(AddonArchivedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddonArchived of(AddonArchivedEvent data) {
            return new AddonArchived(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "addon.archived";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AddonArchivedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AddonArchived that = (AddonArchived) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddonArchived{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddonArchived(data);
        }
    }

    /** The {@code addon.created} variant. */
    @JsonTypeName("addon.created")
    public static final class AddonCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AddonCreatedEvent data;

        private AddonCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddonCreated(AddonCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddonCreated of(AddonCreatedEvent data) {
            return new AddonCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "addon.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AddonCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AddonCreated that = (AddonCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddonCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddonCreated(data);
        }
    }

    /** The {@code addon.updated} variant. */
    @JsonTypeName("addon.updated")
    public static final class AddonUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AddonUpdatedEvent data;

        private AddonUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AddonUpdated(AddonUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AddonUpdated of(AddonUpdatedEvent data) {
            return new AddonUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "addon.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AddonUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AddonUpdated that = (AddonUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AddonUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAddonUpdated(data);
        }
    }

    /** The {@code alert.triggered} variant. */
    @JsonTypeName("alert.triggered")
    public static final class AlertTriggered extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private AlertTriggeredEvent data;

        private AlertTriggered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public AlertTriggered(AlertTriggeredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static AlertTriggered of(AlertTriggeredEvent data) {
            return new AlertTriggered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "alert.triggered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public AlertTriggeredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            AlertTriggered that = (AlertTriggered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "AlertTriggered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitAlertTriggered(data);
        }
    }

    /** The {@code checkout_session.payment_kept_as_credit} variant. */
    @JsonTypeName("checkout_session.payment_kept_as_credit")
    public static final class CheckoutSessionPaymentKeptAsCredit extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CheckoutSessionPaymentKeptAsCreditEvent data;

        private CheckoutSessionPaymentKeptAsCredit() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CheckoutSessionPaymentKeptAsCredit(CheckoutSessionPaymentKeptAsCreditEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CheckoutSessionPaymentKeptAsCredit of(
                CheckoutSessionPaymentKeptAsCreditEvent data) {
            return new CheckoutSessionPaymentKeptAsCredit(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "checkout_session.payment_kept_as_credit";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CheckoutSessionPaymentKeptAsCreditEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CheckoutSessionPaymentKeptAsCredit that = (CheckoutSessionPaymentKeptAsCredit) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CheckoutSessionPaymentKeptAsCredit{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCheckoutSessionPaymentKeptAsCredit(data);
        }
    }

    /** The {@code coupon.archived} variant. */
    @JsonTypeName("coupon.archived")
    public static final class CouponArchived extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CouponArchivedEvent data;

        private CouponArchived() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CouponArchived(CouponArchivedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CouponArchived of(CouponArchivedEvent data) {
            return new CouponArchived(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "coupon.archived";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CouponArchivedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CouponArchived that = (CouponArchived) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CouponArchived{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCouponArchived(data);
        }
    }

    /** The {@code coupon.created} variant. */
    @JsonTypeName("coupon.created")
    public static final class CouponCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CouponCreatedEvent data;

        private CouponCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CouponCreated(CouponCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CouponCreated of(CouponCreatedEvent data) {
            return new CouponCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "coupon.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CouponCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CouponCreated that = (CouponCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CouponCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCouponCreated(data);
        }
    }

    /** The {@code coupon.updated} variant. */
    @JsonTypeName("coupon.updated")
    public static final class CouponUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CouponUpdatedEvent data;

        private CouponUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CouponUpdated(CouponUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CouponUpdated of(CouponUpdatedEvent data) {
            return new CouponUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "coupon.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CouponUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CouponUpdated that = (CouponUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CouponUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCouponUpdated(data);
        }
    }

    /** The {@code credit_grant.expired} variant. */
    @JsonTypeName("credit_grant.expired")
    public static final class CreditGrantExpired extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreditGrantExpiredEvent data;

        private CreditGrantExpired() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CreditGrantExpired(CreditGrantExpiredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CreditGrantExpired of(CreditGrantExpiredEvent data) {
            return new CreditGrantExpired(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit_grant.expired";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreditGrantExpiredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CreditGrantExpired that = (CreditGrantExpired) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CreditGrantExpired{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreditGrantExpired(data);
        }
    }

    /** The {@code credit_grant.updated} variant. */
    @JsonTypeName("credit_grant.updated")
    public static final class CreditGrantUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreditGrantUpdatedEvent data;

        private CreditGrantUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CreditGrantUpdated(CreditGrantUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CreditGrantUpdated of(CreditGrantUpdatedEvent data) {
            return new CreditGrantUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit_grant.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreditGrantUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CreditGrantUpdated that = (CreditGrantUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CreditGrantUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreditGrantUpdated(data);
        }
    }

    /** The {@code credit_note.created} variant. */
    @JsonTypeName("credit_note.created")
    public static final class CreditNoteCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreditNoteCreatedEvent data;

        private CreditNoteCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CreditNoteCreated(CreditNoteCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CreditNoteCreated of(CreditNoteCreatedEvent data) {
            return new CreditNoteCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit_note.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreditNoteCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CreditNoteCreated that = (CreditNoteCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CreditNoteCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreditNoteCreated(data);
        }
    }

    /** The {@code credit_note.finalized} variant. */
    @JsonTypeName("credit_note.finalized")
    public static final class CreditNoteFinalized extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreditNoteFinalizedEvent data;

        private CreditNoteFinalized() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CreditNoteFinalized(CreditNoteFinalizedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CreditNoteFinalized of(CreditNoteFinalizedEvent data) {
            return new CreditNoteFinalized(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit_note.finalized";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreditNoteFinalizedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CreditNoteFinalized that = (CreditNoteFinalized) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CreditNoteFinalized{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreditNoteFinalized(data);
        }
    }

    /** The {@code credit_note.voided} variant. */
    @JsonTypeName("credit_note.voided")
    public static final class CreditNoteVoided extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CreditNoteVoidedEvent data;

        private CreditNoteVoided() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CreditNoteVoided(CreditNoteVoidedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CreditNoteVoided of(CreditNoteVoidedEvent data) {
            return new CreditNoteVoided(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "credit_note.voided";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CreditNoteVoidedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CreditNoteVoided that = (CreditNoteVoided) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CreditNoteVoided{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCreditNoteVoided(data);
        }
    }

    /** The {@code customer.created} variant. */
    @JsonTypeName("customer.created")
    public static final class CustomerCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerCreatedEvent data;

        private CustomerCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CustomerCreated(CustomerCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CustomerCreated of(CustomerCreatedEvent data) {
            return new CustomerCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CustomerCreated that = (CustomerCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CustomerCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomerCreated(data);
        }
    }

    /** The {@code customer.updated} variant. */
    @JsonTypeName("customer.updated")
    public static final class CustomerUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerUpdatedEvent data;

        private CustomerUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CustomerUpdated(CustomerUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CustomerUpdated of(CustomerUpdatedEvent data) {
            return new CustomerUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CustomerUpdated that = (CustomerUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CustomerUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomerUpdated(data);
        }
    }

    /** The {@code customer_signal.escalated} variant. */
    @JsonTypeName("customer_signal.escalated")
    public static final class CustomerSignalEscalated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerSignalEscalatedEvent data;

        private CustomerSignalEscalated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CustomerSignalEscalated(CustomerSignalEscalatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CustomerSignalEscalated of(CustomerSignalEscalatedEvent data) {
            return new CustomerSignalEscalated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer_signal.escalated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerSignalEscalatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CustomerSignalEscalated that = (CustomerSignalEscalated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CustomerSignalEscalated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomerSignalEscalated(data);
        }
    }

    /** The {@code customer_signal.raised} variant. */
    @JsonTypeName("customer_signal.raised")
    public static final class CustomerSignalRaised extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerSignalRaisedEvent data;

        private CustomerSignalRaised() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CustomerSignalRaised(CustomerSignalRaisedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CustomerSignalRaised of(CustomerSignalRaisedEvent data) {
            return new CustomerSignalRaised(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer_signal.raised";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerSignalRaisedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CustomerSignalRaised that = (CustomerSignalRaised) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CustomerSignalRaised{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomerSignalRaised(data);
        }
    }

    /** The {@code customer_signal.resolved} variant. */
    @JsonTypeName("customer_signal.resolved")
    public static final class CustomerSignalResolved extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private CustomerSignalResolvedEvent data;

        private CustomerSignalResolved() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CustomerSignalResolved(CustomerSignalResolvedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CustomerSignalResolved of(CustomerSignalResolvedEvent data) {
            return new CustomerSignalResolved(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "customer_signal.resolved";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CustomerSignalResolvedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            CustomerSignalResolved that = (CustomerSignalResolved) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CustomerSignalResolved{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCustomerSignalResolved(data);
        }
    }

    /** The {@code entitlement.limit_reached} variant. */
    @JsonTypeName("entitlement.limit_reached")
    public static final class EntitlementLimitReached extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private EntitlementLimitReachedEvent data;

        private EntitlementLimitReached() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EntitlementLimitReached(EntitlementLimitReachedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EntitlementLimitReached of(EntitlementLimitReachedEvent data) {
            return new EntitlementLimitReached(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entitlement.limit_reached";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EntitlementLimitReachedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EntitlementLimitReached that = (EntitlementLimitReached) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EntitlementLimitReached{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntitlementLimitReached(data);
        }
    }

    /** The {@code entitlement.override_ended} variant. */
    @JsonTypeName("entitlement.override_ended")
    public static final class EntitlementOverrideEnded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private EntitlementOverrideEndedEvent data;

        private EntitlementOverrideEnded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EntitlementOverrideEnded(EntitlementOverrideEndedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EntitlementOverrideEnded of(EntitlementOverrideEndedEvent data) {
            return new EntitlementOverrideEnded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entitlement.override_ended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EntitlementOverrideEndedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EntitlementOverrideEnded that = (EntitlementOverrideEnded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EntitlementOverrideEnded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntitlementOverrideEnded(data);
        }
    }

    /** The {@code entitlement.override_ending_soon} variant. */
    @JsonTypeName("entitlement.override_ending_soon")
    public static final class EntitlementOverrideEndingSoon extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private EntitlementOverrideEndingSoonEvent data;

        private EntitlementOverrideEndingSoon() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EntitlementOverrideEndingSoon(EntitlementOverrideEndingSoonEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EntitlementOverrideEndingSoon of(EntitlementOverrideEndingSoonEvent data) {
            return new EntitlementOverrideEndingSoon(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entitlement.override_ending_soon";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EntitlementOverrideEndingSoonEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EntitlementOverrideEndingSoon that = (EntitlementOverrideEndingSoon) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EntitlementOverrideEndingSoon{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntitlementOverrideEndingSoon(data);
        }
    }

    /** The {@code entitlement.usage_threshold_reached} variant. */
    @JsonTypeName("entitlement.usage_threshold_reached")
    public static final class EntitlementUsageThresholdReached extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private EntitlementUsageThresholdReachedEvent data;

        private EntitlementUsageThresholdReached() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public EntitlementUsageThresholdReached(EntitlementUsageThresholdReachedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static EntitlementUsageThresholdReached of(
                EntitlementUsageThresholdReachedEvent data) {
            return new EntitlementUsageThresholdReached(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "entitlement.usage_threshold_reached";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EntitlementUsageThresholdReachedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            EntitlementUsageThresholdReached that = (EntitlementUsageThresholdReached) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "EntitlementUsageThresholdReached{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitEntitlementUsageThresholdReached(data);
        }
    }

    /** The {@code feature_request.created} variant. */
    @JsonTypeName("feature_request.created")
    public static final class FeatureRequestCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FeatureRequestCreatedEvent data;

        private FeatureRequestCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FeatureRequestCreated(FeatureRequestCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FeatureRequestCreated of(FeatureRequestCreatedEvent data) {
            return new FeatureRequestCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "feature_request.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FeatureRequestCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FeatureRequestCreated that = (FeatureRequestCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FeatureRequestCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFeatureRequestCreated(data);
        }
    }

    /** The {@code feature_request.resolved} variant. */
    @JsonTypeName("feature_request.resolved")
    public static final class FeatureRequestResolved extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private FeatureRequestResolvedEvent data;

        private FeatureRequestResolved() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public FeatureRequestResolved(FeatureRequestResolvedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static FeatureRequestResolved of(FeatureRequestResolvedEvent data) {
            return new FeatureRequestResolved(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "feature_request.resolved";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public FeatureRequestResolvedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            FeatureRequestResolved that = (FeatureRequestResolved) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "FeatureRequestResolved{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitFeatureRequestResolved(data);
        }
    }

    /** The {@code invoice.accounting_pdf_generated} variant. */
    @JsonTypeName("invoice.accounting_pdf_generated")
    public static final class InvoiceAccountingPdfGenerated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceAccountingPdfGeneratedEvent data;

        private InvoiceAccountingPdfGenerated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceAccountingPdfGenerated(InvoiceAccountingPdfGeneratedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceAccountingPdfGenerated of(InvoiceAccountingPdfGeneratedEvent data) {
            return new InvoiceAccountingPdfGenerated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.accounting_pdf_generated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceAccountingPdfGeneratedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceAccountingPdfGenerated that = (InvoiceAccountingPdfGenerated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceAccountingPdfGenerated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceAccountingPdfGenerated(data);
        }
    }

    /** The {@code invoice.closed} variant. */
    @JsonTypeName("invoice.closed")
    public static final class InvoiceClosed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceClosedEvent data;

        private InvoiceClosed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceClosed(InvoiceClosedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceClosed of(InvoiceClosedEvent data) {
            return new InvoiceClosed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.closed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceClosedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceClosed that = (InvoiceClosed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceClosed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceClosed(data);
        }
    }

    /** The {@code invoice.consolidated} variant. */
    @JsonTypeName("invoice.consolidated")
    public static final class InvoiceConsolidated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceConsolidatedEvent data;

        private InvoiceConsolidated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceConsolidated(InvoiceConsolidatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceConsolidated of(InvoiceConsolidatedEvent data) {
            return new InvoiceConsolidated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.consolidated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceConsolidatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceConsolidated that = (InvoiceConsolidated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceConsolidated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceConsolidated(data);
        }
    }

    /** The {@code invoice.created} variant. */
    @JsonTypeName("invoice.created")
    public static final class InvoiceCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceCreatedEvent data;

        private InvoiceCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceCreated(InvoiceCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceCreated of(InvoiceCreatedEvent data) {
            return new InvoiceCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceCreated that = (InvoiceCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceCreated(data);
        }
    }

    /** The {@code invoice.deleted} variant. */
    @JsonTypeName("invoice.deleted")
    public static final class InvoiceDeleted extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceDeletedEvent data;

        private InvoiceDeleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceDeleted(InvoiceDeletedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceDeleted of(InvoiceDeletedEvent data) {
            return new InvoiceDeleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.deleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceDeletedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceDeleted that = (InvoiceDeleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceDeleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceDeleted(data);
        }
    }

    /** The {@code invoice.finalize_failed} variant. */
    @JsonTypeName("invoice.finalize_failed")
    public static final class InvoiceFinalizeFailed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceFinalizeFailedEvent data;

        private InvoiceFinalizeFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceFinalizeFailed(InvoiceFinalizeFailedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceFinalizeFailed of(InvoiceFinalizeFailedEvent data) {
            return new InvoiceFinalizeFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.finalize_failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceFinalizeFailedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceFinalizeFailed that = (InvoiceFinalizeFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceFinalizeFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceFinalizeFailed(data);
        }
    }

    /** The {@code invoice.finalized} variant. */
    @JsonTypeName("invoice.finalized")
    public static final class InvoiceFinalized extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceFinalizedEvent data;

        private InvoiceFinalized() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceFinalized(InvoiceFinalizedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceFinalized of(InvoiceFinalizedEvent data) {
            return new InvoiceFinalized(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.finalized";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceFinalizedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceFinalized that = (InvoiceFinalized) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceFinalized{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceFinalized(data);
        }
    }

    /** The {@code invoice.marked_uncollectible} variant. */
    @JsonTypeName("invoice.marked_uncollectible")
    public static final class InvoiceMarkedUncollectible extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceMarkedUncollectibleEvent data;

        private InvoiceMarkedUncollectible() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceMarkedUncollectible(InvoiceMarkedUncollectibleEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceMarkedUncollectible of(InvoiceMarkedUncollectibleEvent data) {
            return new InvoiceMarkedUncollectible(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.marked_uncollectible";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceMarkedUncollectibleEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceMarkedUncollectible that = (InvoiceMarkedUncollectible) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceMarkedUncollectible{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceMarkedUncollectible(data);
        }
    }

    /** The {@code invoice.paid} variant. */
    @JsonTypeName("invoice.paid")
    public static final class InvoicePaid extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoicePaidEvent data;

        private InvoicePaid() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoicePaid(InvoicePaidEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoicePaid of(InvoicePaidEvent data) {
            return new InvoicePaid(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.paid";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoicePaidEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoicePaid that = (InvoicePaid) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoicePaid{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoicePaid(data);
        }
    }

    /** The {@code invoice.voided} variant. */
    @JsonTypeName("invoice.voided")
    public static final class InvoiceVoided extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private InvoiceVoidedEvent data;

        private InvoiceVoided() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public InvoiceVoided(InvoiceVoidedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static InvoiceVoided of(InvoiceVoidedEvent data) {
            return new InvoiceVoided(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "invoice.voided";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public InvoiceVoidedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            InvoiceVoided that = (InvoiceVoided) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "InvoiceVoided{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitInvoiceVoided(data);
        }
    }

    /** The {@code metric.archived} variant. */
    @JsonTypeName("metric.archived")
    public static final class MetricArchived extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MetricArchivedEvent data;

        private MetricArchived() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public MetricArchived(MetricArchivedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static MetricArchived of(MetricArchivedEvent data) {
            return new MetricArchived(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "metric.archived";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MetricArchivedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            MetricArchived that = (MetricArchived) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "MetricArchived{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMetricArchived(data);
        }
    }

    /** The {@code metric.created} variant. */
    @JsonTypeName("metric.created")
    public static final class MetricCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MetricCreatedEvent data;

        private MetricCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public MetricCreated(MetricCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static MetricCreated of(MetricCreatedEvent data) {
            return new MetricCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "metric.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MetricCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            MetricCreated that = (MetricCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "MetricCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMetricCreated(data);
        }
    }

    /** The {@code metric.updated} variant. */
    @JsonTypeName("metric.updated")
    public static final class MetricUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private MetricUpdatedEvent data;

        private MetricUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public MetricUpdated(MetricUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static MetricUpdated of(MetricUpdatedEvent data) {
            return new MetricUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "metric.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public MetricUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            MetricUpdated that = (MetricUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "MetricUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitMetricUpdated(data);
        }
    }

    /** The {@code offer.applied} variant. */
    @JsonTypeName("offer.applied")
    public static final class OfferApplied extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferAppliedEvent data;

        private OfferApplied() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public OfferApplied(OfferAppliedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static OfferApplied of(OfferAppliedEvent data) {
            return new OfferApplied(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "offer.applied";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferAppliedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            OfferApplied that = (OfferApplied) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "OfferApplied{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOfferApplied(data);
        }
    }

    /** The {@code offer.grant_ended} variant. */
    @JsonTypeName("offer.grant_ended")
    public static final class OfferGrantEnded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private OfferGrantEndedEvent data;

        private OfferGrantEnded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public OfferGrantEnded(OfferGrantEndedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static OfferGrantEnded of(OfferGrantEndedEvent data) {
            return new OfferGrantEnded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "offer.grant_ended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public OfferGrantEndedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            OfferGrantEnded that = (OfferGrantEnded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "OfferGrantEnded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitOfferGrantEnded(data);
        }
    }

    /** The {@code payment.failed} variant. */
    @JsonTypeName("payment.failed")
    public static final class PaymentFailed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PaymentFailedEvent data;

        private PaymentFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PaymentFailed(PaymentFailedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PaymentFailed of(PaymentFailedEvent data) {
            return new PaymentFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "payment.failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PaymentFailedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PaymentFailed that = (PaymentFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PaymentFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPaymentFailed(data);
        }
    }

    /** The {@code payment.reinstated} variant. */
    @JsonTypeName("payment.reinstated")
    public static final class PaymentReinstated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PaymentReinstatedEvent data;

        private PaymentReinstated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PaymentReinstated(PaymentReinstatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PaymentReinstated of(PaymentReinstatedEvent data) {
            return new PaymentReinstated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "payment.reinstated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PaymentReinstatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PaymentReinstated that = (PaymentReinstated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PaymentReinstated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPaymentReinstated(data);
        }
    }

    /** The {@code payment.reversed} variant. */
    @JsonTypeName("payment.reversed")
    public static final class PaymentReversed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PaymentReversedEvent data;

        private PaymentReversed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PaymentReversed(PaymentReversedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PaymentReversed of(PaymentReversedEvent data) {
            return new PaymentReversed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "payment.reversed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PaymentReversedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PaymentReversed that = (PaymentReversed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PaymentReversed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPaymentReversed(data);
        }
    }

    /** The {@code payment.succeeded} variant. */
    @JsonTypeName("payment.succeeded")
    public static final class PaymentSucceeded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PaymentSucceededEvent data;

        private PaymentSucceeded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PaymentSucceeded(PaymentSucceededEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PaymentSucceeded of(PaymentSucceededEvent data) {
            return new PaymentSucceeded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "payment.succeeded";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PaymentSucceededEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PaymentSucceeded that = (PaymentSucceeded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PaymentSucceeded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPaymentSucceeded(data);
        }
    }

    /** The {@code plan.archived} variant. */
    @JsonTypeName("plan.archived")
    public static final class PlanArchived extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PlanArchivedEvent data;

        private PlanArchived() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PlanArchived(PlanArchivedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PlanArchived of(PlanArchivedEvent data) {
            return new PlanArchived(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plan.archived";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PlanArchivedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PlanArchived that = (PlanArchived) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PlanArchived{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlanArchived(data);
        }
    }

    /** The {@code plan.created} variant. */
    @JsonTypeName("plan.created")
    public static final class PlanCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PlanCreatedEvent data;

        private PlanCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PlanCreated(PlanCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PlanCreated of(PlanCreatedEvent data) {
            return new PlanCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plan.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PlanCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PlanCreated that = (PlanCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PlanCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlanCreated(data);
        }
    }

    /** The {@code plan.published} variant. */
    @JsonTypeName("plan.published")
    public static final class PlanPublished extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private PlanPublishedEvent data;

        private PlanPublished() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public PlanPublished(PlanPublishedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static PlanPublished of(PlanPublishedEvent data) {
            return new PlanPublished(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "plan.published";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public PlanPublishedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            PlanPublished that = (PlanPublished) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "PlanPublished{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPlanPublished(data);
        }
    }

    /** The {@code product.archived} variant. */
    @JsonTypeName("product.archived")
    public static final class ProductArchived extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProductArchivedEvent data;

        private ProductArchived() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ProductArchived(ProductArchivedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ProductArchived of(ProductArchivedEvent data) {
            return new ProductArchived(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "product.archived";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProductArchivedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ProductArchived that = (ProductArchived) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ProductArchived{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitProductArchived(data);
        }
    }

    /** The {@code product.created} variant. */
    @JsonTypeName("product.created")
    public static final class ProductCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProductCreatedEvent data;

        private ProductCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ProductCreated(ProductCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ProductCreated of(ProductCreatedEvent data) {
            return new ProductCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "product.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProductCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ProductCreated that = (ProductCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ProductCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitProductCreated(data);
        }
    }

    /** The {@code product.updated} variant. */
    @JsonTypeName("product.updated")
    public static final class ProductUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private ProductUpdatedEvent data;

        private ProductUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public ProductUpdated(ProductUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static ProductUpdated of(ProductUpdatedEvent data) {
            return new ProductUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "product.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public ProductUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            ProductUpdated that = (ProductUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "ProductUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitProductUpdated(data);
        }
    }

    /** The {@code quote.accepted} variant. */
    @JsonTypeName("quote.accepted")
    public static final class QuoteAccepted extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteAcceptedEvent data;

        private QuoteAccepted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteAccepted(QuoteAcceptedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteAccepted of(QuoteAcceptedEvent data) {
            return new QuoteAccepted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.accepted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteAcceptedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteAccepted that = (QuoteAccepted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteAccepted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteAccepted(data);
        }
    }

    /** The {@code quote.cancelled} variant. */
    @JsonTypeName("quote.cancelled")
    public static final class QuoteCancelled extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteCancelledEvent data;

        private QuoteCancelled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteCancelled(QuoteCancelledEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteCancelled of(QuoteCancelledEvent data) {
            return new QuoteCancelled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.cancelled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteCancelledEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteCancelled that = (QuoteCancelled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteCancelled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteCancelled(data);
        }
    }

    /** The {@code quote.conversion_failed} variant. */
    @JsonTypeName("quote.conversion_failed")
    public static final class QuoteConversionFailed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteConversionFailedEvent data;

        private QuoteConversionFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteConversionFailed(QuoteConversionFailedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteConversionFailed of(QuoteConversionFailedEvent data) {
            return new QuoteConversionFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.conversion_failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteConversionFailedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteConversionFailed that = (QuoteConversionFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteConversionFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteConversionFailed(data);
        }
    }

    /** The {@code quote.converted} variant. */
    @JsonTypeName("quote.converted")
    public static final class QuoteConverted extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteConvertedEvent data;

        private QuoteConverted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteConverted(QuoteConvertedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteConverted of(QuoteConvertedEvent data) {
            return new QuoteConverted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.converted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteConvertedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteConverted that = (QuoteConverted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteConverted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteConverted(data);
        }
    }

    /** The {@code quote.declined} variant. */
    @JsonTypeName("quote.declined")
    public static final class QuoteDeclined extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteDeclinedEvent data;

        private QuoteDeclined() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteDeclined(QuoteDeclinedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteDeclined of(QuoteDeclinedEvent data) {
            return new QuoteDeclined(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.declined";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteDeclinedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteDeclined that = (QuoteDeclined) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteDeclined{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteDeclined(data);
        }
    }

    /** The {@code quote.expired} variant. */
    @JsonTypeName("quote.expired")
    public static final class QuoteExpired extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteExpiredEvent data;

        private QuoteExpired() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteExpired(QuoteExpiredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteExpired of(QuoteExpiredEvent data) {
            return new QuoteExpired(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.expired";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteExpiredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteExpired that = (QuoteExpired) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteExpired{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteExpired(data);
        }
    }

    /** The {@code quote.sent} variant. */
    @JsonTypeName("quote.sent")
    public static final class QuoteSent extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private QuoteSentEvent data;

        private QuoteSent() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public QuoteSent(QuoteSentEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static QuoteSent of(QuoteSentEvent data) {
            return new QuoteSent(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "quote.sent";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public QuoteSentEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            QuoteSent that = (QuoteSent) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "QuoteSent{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitQuoteSent(data);
        }
    }

    /** The {@code refund.failed} variant. */
    @JsonTypeName("refund.failed")
    public static final class RefundFailed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RefundFailedEvent data;

        private RefundFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RefundFailed(RefundFailedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RefundFailed of(RefundFailedEvent data) {
            return new RefundFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "refund.failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RefundFailedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RefundFailed that = (RefundFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RefundFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRefundFailed(data);
        }
    }

    /** The {@code refund.issued} variant. */
    @JsonTypeName("refund.issued")
    public static final class RefundIssued extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RefundIssuedEvent data;

        private RefundIssued() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RefundIssued(RefundIssuedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RefundIssued of(RefundIssuedEvent data) {
            return new RefundIssued(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "refund.issued";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RefundIssuedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RefundIssued that = (RefundIssued) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RefundIssued{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRefundIssued(data);
        }
    }

    /** The {@code refund.settled} variant. */
    @JsonTypeName("refund.settled")
    public static final class RefundSettled extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RefundSettledEvent data;

        private RefundSettled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RefundSettled(RefundSettledEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RefundSettled of(RefundSettledEvent data) {
            return new RefundSettled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "refund.settled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RefundSettledEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RefundSettled that = (RefundSettled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RefundSettled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRefundSettled(data);
        }
    }

    /** The {@code retention.contact_requested} variant. */
    @JsonTypeName("retention.contact_requested")
    public static final class RetentionContactRequested extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RetentionContactRequestedEvent data;

        private RetentionContactRequested() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RetentionContactRequested(RetentionContactRequestedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RetentionContactRequested of(RetentionContactRequestedEvent data) {
            return new RetentionContactRequested(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "retention.contact_requested";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RetentionContactRequestedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RetentionContactRequested that = (RetentionContactRequested) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RetentionContactRequested{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRetentionContactRequested(data);
        }
    }

    /** The {@code retention.session_completed} variant. */
    @JsonTypeName("retention.session_completed")
    public static final class RetentionSessionCompleted extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private RetentionSessionCompletedEvent data;

        private RetentionSessionCompleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public RetentionSessionCompleted(RetentionSessionCompletedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static RetentionSessionCompleted of(RetentionSessionCompletedEvent data) {
            return new RetentionSessionCompleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "retention.session_completed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public RetentionSessionCompletedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            RetentionSessionCompleted that = (RetentionSessionCompleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "RetentionSessionCompleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitRetentionSessionCompleted(data);
        }
    }

    /** The {@code spend_limit.cleared} variant. */
    @JsonTypeName("spend_limit.cleared")
    public static final class SpendLimitCleared extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SpendLimitClearedEvent data;

        private SpendLimitCleared() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SpendLimitCleared(SpendLimitClearedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SpendLimitCleared of(SpendLimitClearedEvent data) {
            return new SpendLimitCleared(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "spend_limit.cleared";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SpendLimitClearedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SpendLimitCleared that = (SpendLimitCleared) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SpendLimitCleared{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSpendLimitCleared(data);
        }
    }

    /** The {@code spend_limit.reached} variant. */
    @JsonTypeName("spend_limit.reached")
    public static final class SpendLimitReached extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SpendLimitReachedEvent data;

        private SpendLimitReached() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SpendLimitReached(SpendLimitReachedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SpendLimitReached of(SpendLimitReachedEvent data) {
            return new SpendLimitReached(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "spend_limit.reached";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SpendLimitReachedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SpendLimitReached that = (SpendLimitReached) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SpendLimitReached{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSpendLimitReached(data);
        }
    }

    /** The {@code spend_limit.threshold_reached} variant. */
    @JsonTypeName("spend_limit.threshold_reached")
    public static final class SpendLimitThresholdReached extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SpendLimitThresholdReachedEvent data;

        private SpendLimitThresholdReached() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SpendLimitThresholdReached(SpendLimitThresholdReachedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SpendLimitThresholdReached of(SpendLimitThresholdReachedEvent data) {
            return new SpendLimitThresholdReached(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "spend_limit.threshold_reached";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SpendLimitThresholdReachedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SpendLimitThresholdReached that = (SpendLimitThresholdReached) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SpendLimitThresholdReached{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSpendLimitThresholdReached(data);
        }
    }

    /** The {@code subscription.cancelled} variant. */
    @JsonTypeName("subscription.cancelled")
    public static final class SubscriptionCancelled extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionCancelledEvent data;

        private SubscriptionCancelled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionCancelled(SubscriptionCancelledEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionCancelled of(SubscriptionCancelledEvent data) {
            return new SubscriptionCancelled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.cancelled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionCancelledEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionCancelled that = (SubscriptionCancelled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionCancelled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionCancelled(data);
        }
    }

    /** The {@code subscription.created} variant. */
    @JsonTypeName("subscription.created")
    public static final class SubscriptionCreated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionCreatedEvent data;

        private SubscriptionCreated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionCreated(SubscriptionCreatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionCreated of(SubscriptionCreatedEvent data) {
            return new SubscriptionCreated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.created";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionCreatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionCreated that = (SubscriptionCreated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionCreated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionCreated(data);
        }
    }

    /** The {@code subscription.ended} variant. */
    @JsonTypeName("subscription.ended")
    public static final class SubscriptionEnded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionEndedEvent data;

        private SubscriptionEnded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionEnded(SubscriptionEndedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionEnded of(SubscriptionEndedEvent data) {
            return new SubscriptionEnded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.ended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionEndedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionEnded that = (SubscriptionEnded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionEnded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionEnded(data);
        }
    }

    /** The {@code subscription.price_change.applied} variant. */
    @JsonTypeName("subscription.price_change.applied")
    public static final class SubscriptionPriceChangeApplied extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionPriceChangeAppliedEvent data;

        private SubscriptionPriceChangeApplied() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionPriceChangeApplied(SubscriptionPriceChangeAppliedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionPriceChangeApplied of(SubscriptionPriceChangeAppliedEvent data) {
            return new SubscriptionPriceChangeApplied(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.price_change.applied";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionPriceChangeAppliedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionPriceChangeApplied that = (SubscriptionPriceChangeApplied) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionPriceChangeApplied{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionPriceChangeApplied(data);
        }
    }

    /** The {@code subscription.price_change.scheduled} variant. */
    @JsonTypeName("subscription.price_change.scheduled")
    public static final class SubscriptionPriceChangeScheduled extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionPriceChangeScheduledEvent data;

        private SubscriptionPriceChangeScheduled() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionPriceChangeScheduled(SubscriptionPriceChangeScheduledEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionPriceChangeScheduled of(
                SubscriptionPriceChangeScheduledEvent data) {
            return new SubscriptionPriceChangeScheduled(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.price_change.scheduled";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionPriceChangeScheduledEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionPriceChangeScheduled that = (SubscriptionPriceChangeScheduled) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionPriceChangeScheduled{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionPriceChangeScheduled(data);
        }
    }

    /** The {@code subscription.price_change.withdrawn} variant. */
    @JsonTypeName("subscription.price_change.withdrawn")
    public static final class SubscriptionPriceChangeWithdrawn extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionPriceChangeWithdrawnEvent data;

        private SubscriptionPriceChangeWithdrawn() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionPriceChangeWithdrawn(SubscriptionPriceChangeWithdrawnEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionPriceChangeWithdrawn of(
                SubscriptionPriceChangeWithdrawnEvent data) {
            return new SubscriptionPriceChangeWithdrawn(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.price_change.withdrawn";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionPriceChangeWithdrawnEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionPriceChangeWithdrawn that = (SubscriptionPriceChangeWithdrawn) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionPriceChangeWithdrawn{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionPriceChangeWithdrawn(data);
        }
    }

    /** The {@code subscription.renewal_upcoming} variant. */
    @JsonTypeName("subscription.renewal_upcoming")
    public static final class SubscriptionRenewalUpcoming extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionRenewalUpcomingEvent data;

        private SubscriptionRenewalUpcoming() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionRenewalUpcoming(SubscriptionRenewalUpcomingEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionRenewalUpcoming of(SubscriptionRenewalUpcomingEvent data) {
            return new SubscriptionRenewalUpcoming(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.renewal_upcoming";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionRenewalUpcomingEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionRenewalUpcoming that = (SubscriptionRenewalUpcoming) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionRenewalUpcoming{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionRenewalUpcoming(data);
        }
    }

    /** The {@code subscription.trial_ended} variant. */
    @JsonTypeName("subscription.trial_ended")
    public static final class SubscriptionTrialEnded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionTrialEndedEvent data;

        private SubscriptionTrialEnded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionTrialEnded(SubscriptionTrialEndedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionTrialEnded of(SubscriptionTrialEndedEvent data) {
            return new SubscriptionTrialEnded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.trial_ended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionTrialEndedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionTrialEnded that = (SubscriptionTrialEnded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionTrialEnded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionTrialEnded(data);
        }
    }

    /** The {@code subscription.trial_ending_soon} variant. */
    @JsonTypeName("subscription.trial_ending_soon")
    public static final class SubscriptionTrialEndingSoon extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionTrialEndingSoonEvent data;

        private SubscriptionTrialEndingSoon() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionTrialEndingSoon(SubscriptionTrialEndingSoonEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionTrialEndingSoon of(SubscriptionTrialEndingSoonEvent data) {
            return new SubscriptionTrialEndingSoon(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.trial_ending_soon";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionTrialEndingSoonEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionTrialEndingSoon that = (SubscriptionTrialEndingSoon) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionTrialEndingSoon{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionTrialEndingSoon(data);
        }
    }

    /** The {@code subscription.updated} variant. */
    @JsonTypeName("subscription.updated")
    public static final class SubscriptionUpdated extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private SubscriptionUpdatedEvent data;

        private SubscriptionUpdated() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public SubscriptionUpdated(SubscriptionUpdatedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static SubscriptionUpdated of(SubscriptionUpdatedEvent data) {
            return new SubscriptionUpdated(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "subscription.updated";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public SubscriptionUpdatedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            SubscriptionUpdated that = (SubscriptionUpdated) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "SubscriptionUpdated{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitSubscriptionUpdated(data);
        }
    }

    /** The {@code wallet.auto_top_up_cap_reached} variant. */
    @JsonTypeName("wallet.auto_top_up_cap_reached")
    public static final class WalletAutoTopUpCapReached extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletAutoTopUpCapReachedEvent data;

        private WalletAutoTopUpCapReached() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletAutoTopUpCapReached(WalletAutoTopUpCapReachedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletAutoTopUpCapReached of(WalletAutoTopUpCapReachedEvent data) {
            return new WalletAutoTopUpCapReached(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.auto_top_up_cap_reached";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletAutoTopUpCapReachedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletAutoTopUpCapReached that = (WalletAutoTopUpCapReached) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletAutoTopUpCapReached{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletAutoTopUpCapReached(data);
        }
    }

    /** The {@code wallet.auto_top_up_consent_changed} variant. */
    @JsonTypeName("wallet.auto_top_up_consent_changed")
    public static final class WalletAutoTopUpConsentChanged extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletAutoTopUpConsentChangedEvent data;

        private WalletAutoTopUpConsentChanged() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletAutoTopUpConsentChanged(WalletAutoTopUpConsentChangedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletAutoTopUpConsentChanged of(WalletAutoTopUpConsentChangedEvent data) {
            return new WalletAutoTopUpConsentChanged(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.auto_top_up_consent_changed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletAutoTopUpConsentChangedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletAutoTopUpConsentChanged that = (WalletAutoTopUpConsentChanged) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletAutoTopUpConsentChanged{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletAutoTopUpConsentChanged(data);
        }
    }

    /** The {@code wallet.auto_top_up_failed} variant. */
    @JsonTypeName("wallet.auto_top_up_failed")
    public static final class WalletAutoTopUpFailed extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletAutoTopUpFailedEvent data;

        private WalletAutoTopUpFailed() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletAutoTopUpFailed(WalletAutoTopUpFailedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletAutoTopUpFailed of(WalletAutoTopUpFailedEvent data) {
            return new WalletAutoTopUpFailed(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.auto_top_up_failed";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletAutoTopUpFailedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletAutoTopUpFailed that = (WalletAutoTopUpFailed) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletAutoTopUpFailed{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletAutoTopUpFailed(data);
        }
    }

    /** The {@code wallet.auto_top_up_suspended} variant. */
    @JsonTypeName("wallet.auto_top_up_suspended")
    public static final class WalletAutoTopUpSuspended extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletAutoTopUpSuspendedEvent data;

        private WalletAutoTopUpSuspended() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletAutoTopUpSuspended(WalletAutoTopUpSuspendedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletAutoTopUpSuspended of(WalletAutoTopUpSuspendedEvent data) {
            return new WalletAutoTopUpSuspended(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.auto_top_up_suspended";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletAutoTopUpSuspendedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletAutoTopUpSuspended that = (WalletAutoTopUpSuspended) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletAutoTopUpSuspended{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletAutoTopUpSuspended(data);
        }
    }

    /** The {@code wallet.balance_low} variant. */
    @JsonTypeName("wallet.balance_low")
    public static final class WalletBalanceLow extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletBalanceLowEvent data;

        private WalletBalanceLow() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletBalanceLow(WalletBalanceLowEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletBalanceLow of(WalletBalanceLowEvent data) {
            return new WalletBalanceLow(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.balance_low";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletBalanceLowEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletBalanceLow that = (WalletBalanceLow) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletBalanceLow{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletBalanceLow(data);
        }
    }

    /** The {@code wallet.credit_recovered} variant. */
    @JsonTypeName("wallet.credit_recovered")
    public static final class WalletCreditRecovered extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletCreditRecoveredEvent data;

        private WalletCreditRecovered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletCreditRecovered(WalletCreditRecoveredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletCreditRecovered of(WalletCreditRecoveredEvent data) {
            return new WalletCreditRecovered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.credit_recovered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletCreditRecoveredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletCreditRecovered that = (WalletCreditRecovered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletCreditRecovered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletCreditRecovered(data);
        }
    }

    /** The {@code wallet.credit_unrecovered} variant. */
    @JsonTypeName("wallet.credit_unrecovered")
    public static final class WalletCreditUnrecovered extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletCreditUnrecoveredEvent data;

        private WalletCreditUnrecovered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletCreditUnrecovered(WalletCreditUnrecoveredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletCreditUnrecovered of(WalletCreditUnrecoveredEvent data) {
            return new WalletCreditUnrecovered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.credit_unrecovered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletCreditUnrecoveredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletCreditUnrecovered that = (WalletCreditUnrecovered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletCreditUnrecovered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletCreditUnrecovered(data);
        }
    }

    /** The {@code wallet.debited} variant. */
    @JsonTypeName("wallet.debited")
    public static final class WalletDebited extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletDebitedEvent data;

        private WalletDebited() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletDebited(WalletDebitedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletDebited of(WalletDebitedEvent data) {
            return new WalletDebited(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.debited";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletDebitedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletDebited that = (WalletDebited) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletDebited{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletDebited(data);
        }
    }

    /** The {@code wallet.depleted} variant. */
    @JsonTypeName("wallet.depleted")
    public static final class WalletDepleted extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletDepletedEvent data;

        private WalletDepleted() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletDepleted(WalletDepletedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletDepleted of(WalletDepletedEvent data) {
            return new WalletDepleted(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.depleted";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletDepletedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletDepleted that = (WalletDepleted) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletDepleted{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletDepleted(data);
        }
    }

    /** The {@code wallet.funded} variant. */
    @JsonTypeName("wallet.funded")
    public static final class WalletFunded extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletFundedEvent data;

        private WalletFunded() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletFunded(WalletFundedEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletFunded of(WalletFundedEvent data) {
            return new WalletFunded(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.funded";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletFundedEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletFunded that = (WalletFunded) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletFunded{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletFunded(data);
        }
    }

    /** The {@code wallet.recovered} variant. */
    @JsonTypeName("wallet.recovered")
    public static final class WalletRecovered extends WebhookEvent {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "type", allowSetters = true)
        private WalletRecoveredEvent data;

        private WalletRecovered() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public WalletRecovered(WalletRecoveredEvent data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static WalletRecovered of(WalletRecoveredEvent data) {
            return new WalletRecovered(data);
        }

        @Override
        @JsonProperty("type")
        public String type() {
            return "wallet.recovered";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public WalletRecoveredEvent data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            WalletRecovered that = (WalletRecovered) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "WalletRecovered{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitWalletRecovered(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends WebhookEvent {
        @JsonProperty("type")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("type")
        public String type() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
