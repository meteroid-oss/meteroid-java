// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * An event type, as a payload's <code>type</code> names it: the resource and what happened to it (
 * <code>invoice.paid</code>).
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class EventType implements ToQueryParam {
    /** The value {@code "metric.created"}. */
    public static final EventType METRIC_CREATED =
            new EventType("metric.created", Value.METRIC_CREATED);

    /** The value {@code "customer.created"}. */
    public static final EventType CUSTOMER_CREATED =
            new EventType("customer.created", Value.CUSTOMER_CREATED);

    /** The value {@code "customer.updated"}. */
    public static final EventType CUSTOMER_UPDATED =
            new EventType("customer.updated", Value.CUSTOMER_UPDATED);

    /** The value {@code "subscription.created"}. */
    public static final EventType SUBSCRIPTION_CREATED =
            new EventType("subscription.created", Value.SUBSCRIPTION_CREATED);

    /** The value {@code "subscription.updated"}. */
    public static final EventType SUBSCRIPTION_UPDATED =
            new EventType("subscription.updated", Value.SUBSCRIPTION_UPDATED);

    /** The value {@code "subscription.cancelled"}. */
    public static final EventType SUBSCRIPTION_CANCELLED =
            new EventType("subscription.cancelled", Value.SUBSCRIPTION_CANCELLED);

    /** The value {@code "subscription.ended"}. */
    public static final EventType SUBSCRIPTION_ENDED =
            new EventType("subscription.ended", Value.SUBSCRIPTION_ENDED);

    /** The value {@code "invoice.created"}. */
    public static final EventType INVOICE_CREATED =
            new EventType("invoice.created", Value.INVOICE_CREATED);

    /** The value {@code "invoice.finalized"}. */
    public static final EventType INVOICE_FINALIZED =
            new EventType("invoice.finalized", Value.INVOICE_FINALIZED);

    /** The value {@code "invoice.paid"}. */
    public static final EventType INVOICE_PAID = new EventType("invoice.paid", Value.INVOICE_PAID);

    /** The value {@code "invoice.voided"}. */
    public static final EventType INVOICE_VOIDED =
            new EventType("invoice.voided", Value.INVOICE_VOIDED);

    /** The value {@code "invoice.closed"}. */
    public static final EventType INVOICE_CLOSED =
            new EventType("invoice.closed", Value.INVOICE_CLOSED);

    /** The value {@code "invoice.marked_uncollectible"}. */
    public static final EventType INVOICE_MARKED_UNCOLLECTIBLE =
            new EventType("invoice.marked_uncollectible", Value.INVOICE_MARKED_UNCOLLECTIBLE);

    /** The value {@code "invoice.consolidated"}. */
    public static final EventType INVOICE_CONSOLIDATED =
            new EventType("invoice.consolidated", Value.INVOICE_CONSOLIDATED);

    /** The value {@code "invoice.deleted"}. */
    public static final EventType INVOICE_DELETED =
            new EventType("invoice.deleted", Value.INVOICE_DELETED);

    /** The value {@code "invoice.accounting_pdf_generated"}. */
    public static final EventType INVOICE_ACCOUNTING_PDF_GENERATED =
            new EventType(
                    "invoice.accounting_pdf_generated", Value.INVOICE_ACCOUNTING_PDF_GENERATED);

    /** The value {@code "quote.accepted"}. */
    public static final EventType QUOTE_ACCEPTED =
            new EventType("quote.accepted", Value.QUOTE_ACCEPTED);

    /** The value {@code "quote.converted"}. */
    public static final EventType QUOTE_CONVERTED =
            new EventType("quote.converted", Value.QUOTE_CONVERTED);

    /** The value {@code "quote.sent"}. */
    public static final EventType QUOTE_SENT = new EventType("quote.sent", Value.QUOTE_SENT);

    /** The value {@code "quote.declined"}. */
    public static final EventType QUOTE_DECLINED =
            new EventType("quote.declined", Value.QUOTE_DECLINED);

    /** The value {@code "quote.cancelled"}. */
    public static final EventType QUOTE_CANCELLED =
            new EventType("quote.cancelled", Value.QUOTE_CANCELLED);

    /** The value {@code "quote.expired"}. */
    public static final EventType QUOTE_EXPIRED =
            new EventType("quote.expired", Value.QUOTE_EXPIRED);

    /** The value {@code "quote.conversion_failed"}. */
    public static final EventType QUOTE_CONVERSION_FAILED =
            new EventType("quote.conversion_failed", Value.QUOTE_CONVERSION_FAILED);

    /** The value {@code "credit_note.created"}. */
    public static final EventType CREDIT_NOTE_CREATED =
            new EventType("credit_note.created", Value.CREDIT_NOTE_CREATED);

    /** The value {@code "credit_note.finalized"}. */
    public static final EventType CREDIT_NOTE_FINALIZED =
            new EventType("credit_note.finalized", Value.CREDIT_NOTE_FINALIZED);

    /** The value {@code "credit_note.voided"}. */
    public static final EventType CREDIT_NOTE_VOIDED =
            new EventType("credit_note.voided", Value.CREDIT_NOTE_VOIDED);

    /** The value {@code "plan.created"}. */
    public static final EventType PLAN_CREATED = new EventType("plan.created", Value.PLAN_CREATED);

    /** The value {@code "plan.published"}. */
    public static final EventType PLAN_PUBLISHED =
            new EventType("plan.published", Value.PLAN_PUBLISHED);

    /** The value {@code "plan.archived"}. */
    public static final EventType PLAN_ARCHIVED =
            new EventType("plan.archived", Value.PLAN_ARCHIVED);

    /** The value {@code "product.created"}. */
    public static final EventType PRODUCT_CREATED =
            new EventType("product.created", Value.PRODUCT_CREATED);

    /** The value {@code "product.updated"}. */
    public static final EventType PRODUCT_UPDATED =
            new EventType("product.updated", Value.PRODUCT_UPDATED);

    /** The value {@code "product.archived"}. */
    public static final EventType PRODUCT_ARCHIVED =
            new EventType("product.archived", Value.PRODUCT_ARCHIVED);

    /** The value {@code "metric.updated"}. */
    public static final EventType METRIC_UPDATED =
            new EventType("metric.updated", Value.METRIC_UPDATED);

    /** The value {@code "metric.archived"}. */
    public static final EventType METRIC_ARCHIVED =
            new EventType("metric.archived", Value.METRIC_ARCHIVED);

    /** The value {@code "coupon.created"}. */
    public static final EventType COUPON_CREATED =
            new EventType("coupon.created", Value.COUPON_CREATED);

    /** The value {@code "coupon.updated"}. */
    public static final EventType COUPON_UPDATED =
            new EventType("coupon.updated", Value.COUPON_UPDATED);

    /** The value {@code "coupon.archived"}. */
    public static final EventType COUPON_ARCHIVED =
            new EventType("coupon.archived", Value.COUPON_ARCHIVED);

    /** The value {@code "addon.created"}. */
    public static final EventType ADDON_CREATED =
            new EventType("addon.created", Value.ADDON_CREATED);

    /** The value {@code "addon.updated"}. */
    public static final EventType ADDON_UPDATED =
            new EventType("addon.updated", Value.ADDON_UPDATED);

    /** The value {@code "addon.archived"}. */
    public static final EventType ADDON_ARCHIVED =
            new EventType("addon.archived", Value.ADDON_ARCHIVED);

    /** The value {@code "refund.issued"}. */
    public static final EventType REFUND_ISSUED =
            new EventType("refund.issued", Value.REFUND_ISSUED);

    /** The value {@code "refund.settled"}. */
    public static final EventType REFUND_SETTLED =
            new EventType("refund.settled", Value.REFUND_SETTLED);

    /** The value {@code "refund.failed"}. */
    public static final EventType REFUND_FAILED =
            new EventType("refund.failed", Value.REFUND_FAILED);

    /** The value {@code "payment.reversed"}. */
    public static final EventType PAYMENT_REVERSED =
            new EventType("payment.reversed", Value.PAYMENT_REVERSED);

    /** The value {@code "payment.reinstated"}. */
    public static final EventType PAYMENT_REINSTATED =
            new EventType("payment.reinstated", Value.PAYMENT_REINSTATED);

    /** The value {@code "payment.failed"}. */
    public static final EventType PAYMENT_FAILED =
            new EventType("payment.failed", Value.PAYMENT_FAILED);

    /** The value {@code "payment.succeeded"}. */
    public static final EventType PAYMENT_SUCCEEDED =
            new EventType("payment.succeeded", Value.PAYMENT_SUCCEEDED);

    /** The value {@code "wallet.funded"}. */
    public static final EventType WALLET_FUNDED =
            new EventType("wallet.funded", Value.WALLET_FUNDED);

    /** The value {@code "wallet.debited"}. */
    public static final EventType WALLET_DEBITED =
            new EventType("wallet.debited", Value.WALLET_DEBITED);

    /** The value {@code "wallet.balance_low"}. */
    public static final EventType WALLET_BALANCE_LOW =
            new EventType("wallet.balance_low", Value.WALLET_BALANCE_LOW);

    /** The value {@code "wallet.credit_unrecovered"}. */
    public static final EventType WALLET_CREDIT_UNRECOVERED =
            new EventType("wallet.credit_unrecovered", Value.WALLET_CREDIT_UNRECOVERED);

    /** The value {@code "wallet.credit_recovered"}. */
    public static final EventType WALLET_CREDIT_RECOVERED =
            new EventType("wallet.credit_recovered", Value.WALLET_CREDIT_RECOVERED);

    /** The value {@code "wallet.auto_top_up_failed"}. */
    public static final EventType WALLET_AUTO_TOP_UP_FAILED =
            new EventType("wallet.auto_top_up_failed", Value.WALLET_AUTO_TOP_UP_FAILED);

    /** The value {@code "wallet.auto_top_up_suspended"}. */
    public static final EventType WALLET_AUTO_TOP_UP_SUSPENDED =
            new EventType("wallet.auto_top_up_suspended", Value.WALLET_AUTO_TOP_UP_SUSPENDED);

    /** The value {@code "wallet.auto_top_up_consent_changed"}. */
    public static final EventType WALLET_AUTO_TOP_UP_CONSENT_CHANGED =
            new EventType(
                    "wallet.auto_top_up_consent_changed", Value.WALLET_AUTO_TOP_UP_CONSENT_CHANGED);

    /** The value {@code "wallet.depleted"}. */
    public static final EventType WALLET_DEPLETED =
            new EventType("wallet.depleted", Value.WALLET_DEPLETED);

    /** The value {@code "wallet.recovered"}. */
    public static final EventType WALLET_RECOVERED =
            new EventType("wallet.recovered", Value.WALLET_RECOVERED);

    /** The value {@code "wallet.auto_top_up_cap_reached"}. */
    public static final EventType WALLET_AUTO_TOP_UP_CAP_REACHED =
            new EventType("wallet.auto_top_up_cap_reached", Value.WALLET_AUTO_TOP_UP_CAP_REACHED);

    /** The value {@code "credit_grant.expired"}. */
    public static final EventType CREDIT_GRANT_EXPIRED =
            new EventType("credit_grant.expired", Value.CREDIT_GRANT_EXPIRED);

    /** The value {@code "credit_grant.updated"}. */
    public static final EventType CREDIT_GRANT_UPDATED =
            new EventType("credit_grant.updated", Value.CREDIT_GRANT_UPDATED);

    /** The value {@code "entitlement.usage_threshold_reached"}. */
    public static final EventType ENTITLEMENT_USAGE_THRESHOLD_REACHED =
            new EventType(
                    "entitlement.usage_threshold_reached",
                    Value.ENTITLEMENT_USAGE_THRESHOLD_REACHED);

    /** The value {@code "entitlement.limit_reached"}. */
    public static final EventType ENTITLEMENT_LIMIT_REACHED =
            new EventType("entitlement.limit_reached", Value.ENTITLEMENT_LIMIT_REACHED);

    /** The value {@code "spend_limit.threshold_reached"}. */
    public static final EventType SPEND_LIMIT_THRESHOLD_REACHED =
            new EventType("spend_limit.threshold_reached", Value.SPEND_LIMIT_THRESHOLD_REACHED);

    /** The value {@code "spend_limit.reached"}. */
    public static final EventType SPEND_LIMIT_REACHED =
            new EventType("spend_limit.reached", Value.SPEND_LIMIT_REACHED);

    /** The value {@code "spend_limit.cleared"}. */
    public static final EventType SPEND_LIMIT_CLEARED =
            new EventType("spend_limit.cleared", Value.SPEND_LIMIT_CLEARED);

    /** The value {@code "checkout_session.payment_kept_as_credit"}. */
    public static final EventType CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT =
            new EventType(
                    "checkout_session.payment_kept_as_credit",
                    Value.CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT);

    /** The value {@code "retention.session_completed"}. */
    public static final EventType RETENTION_SESSION_COMPLETED =
            new EventType("retention.session_completed", Value.RETENTION_SESSION_COMPLETED);

    /** The value {@code "retention.contact_requested"}. */
    public static final EventType RETENTION_CONTACT_REQUESTED =
            new EventType("retention.contact_requested", Value.RETENTION_CONTACT_REQUESTED);

    /** The value {@code "feature_request.created"}. */
    public static final EventType FEATURE_REQUEST_CREATED =
            new EventType("feature_request.created", Value.FEATURE_REQUEST_CREATED);

    /** The value {@code "feature_request.resolved"}. */
    public static final EventType FEATURE_REQUEST_RESOLVED =
            new EventType("feature_request.resolved", Value.FEATURE_REQUEST_RESOLVED);

    /** The value {@code "alert.triggered"}. */
    public static final EventType ALERT_TRIGGERED =
            new EventType("alert.triggered", Value.ALERT_TRIGGERED);

    /** The value {@code "subscription.renewal_upcoming"}. */
    public static final EventType SUBSCRIPTION_RENEWAL_UPCOMING =
            new EventType("subscription.renewal_upcoming", Value.SUBSCRIPTION_RENEWAL_UPCOMING);

    /** The value {@code "invoice.finalize_failed"}. */
    public static final EventType INVOICE_FINALIZE_FAILED =
            new EventType("invoice.finalize_failed", Value.INVOICE_FINALIZE_FAILED);

    /** The value {@code "entitlement.override_ending_soon"}. */
    public static final EventType ENTITLEMENT_OVERRIDE_ENDING_SOON =
            new EventType(
                    "entitlement.override_ending_soon", Value.ENTITLEMENT_OVERRIDE_ENDING_SOON);

    /** The value {@code "entitlement.override_ended"}. */
    public static final EventType ENTITLEMENT_OVERRIDE_ENDED =
            new EventType("entitlement.override_ended", Value.ENTITLEMENT_OVERRIDE_ENDED);

    /** The value {@code "subscription.trial_ending_soon"}. */
    public static final EventType SUBSCRIPTION_TRIAL_ENDING_SOON =
            new EventType("subscription.trial_ending_soon", Value.SUBSCRIPTION_TRIAL_ENDING_SOON);

    /** The value {@code "customer_signal.raised"}. */
    public static final EventType CUSTOMER_SIGNAL_RAISED =
            new EventType("customer_signal.raised", Value.CUSTOMER_SIGNAL_RAISED);

    /** The value {@code "customer_signal.escalated"}. */
    public static final EventType CUSTOMER_SIGNAL_ESCALATED =
            new EventType("customer_signal.escalated", Value.CUSTOMER_SIGNAL_ESCALATED);

    /** The value {@code "customer_signal.resolved"}. */
    public static final EventType CUSTOMER_SIGNAL_RESOLVED =
            new EventType("customer_signal.resolved", Value.CUSTOMER_SIGNAL_RESOLVED);

    /** The value {@code "subscription.trial_ended"}. */
    public static final EventType SUBSCRIPTION_TRIAL_ENDED =
            new EventType("subscription.trial_ended", Value.SUBSCRIPTION_TRIAL_ENDED);

    /** The value {@code "offer.applied"}. */
    public static final EventType OFFER_APPLIED =
            new EventType("offer.applied", Value.OFFER_APPLIED);

    /** The value {@code "offer.grant_ended"}. */
    public static final EventType OFFER_GRANT_ENDED =
            new EventType("offer.grant_ended", Value.OFFER_GRANT_ENDED);

    /** The value {@code "subscription.price_change.scheduled"}. */
    public static final EventType SUBSCRIPTION_PRICE_CHANGE_SCHEDULED =
            new EventType(
                    "subscription.price_change.scheduled",
                    Value.SUBSCRIPTION_PRICE_CHANGE_SCHEDULED);

    /** The value {@code "subscription.price_change.applied"}. */
    public static final EventType SUBSCRIPTION_PRICE_CHANGE_APPLIED =
            new EventType(
                    "subscription.price_change.applied", Value.SUBSCRIPTION_PRICE_CHANGE_APPLIED);

    /** The value {@code "subscription.price_change.withdrawn"}. */
    public static final EventType SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN =
            new EventType(
                    "subscription.price_change.withdrawn",
                    Value.SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN);

    private static final Map<String, EventType> constants =
            Map.ofEntries(
                    Map.entry("metric.created", METRIC_CREATED),
                    Map.entry("customer.created", CUSTOMER_CREATED),
                    Map.entry("customer.updated", CUSTOMER_UPDATED),
                    Map.entry("subscription.created", SUBSCRIPTION_CREATED),
                    Map.entry("subscription.updated", SUBSCRIPTION_UPDATED),
                    Map.entry("subscription.cancelled", SUBSCRIPTION_CANCELLED),
                    Map.entry("subscription.ended", SUBSCRIPTION_ENDED),
                    Map.entry("invoice.created", INVOICE_CREATED),
                    Map.entry("invoice.finalized", INVOICE_FINALIZED),
                    Map.entry("invoice.paid", INVOICE_PAID),
                    Map.entry("invoice.voided", INVOICE_VOIDED),
                    Map.entry("invoice.closed", INVOICE_CLOSED),
                    Map.entry("invoice.marked_uncollectible", INVOICE_MARKED_UNCOLLECTIBLE),
                    Map.entry("invoice.consolidated", INVOICE_CONSOLIDATED),
                    Map.entry("invoice.deleted", INVOICE_DELETED),
                    Map.entry("invoice.accounting_pdf_generated", INVOICE_ACCOUNTING_PDF_GENERATED),
                    Map.entry("quote.accepted", QUOTE_ACCEPTED),
                    Map.entry("quote.converted", QUOTE_CONVERTED),
                    Map.entry("quote.sent", QUOTE_SENT),
                    Map.entry("quote.declined", QUOTE_DECLINED),
                    Map.entry("quote.cancelled", QUOTE_CANCELLED),
                    Map.entry("quote.expired", QUOTE_EXPIRED),
                    Map.entry("quote.conversion_failed", QUOTE_CONVERSION_FAILED),
                    Map.entry("credit_note.created", CREDIT_NOTE_CREATED),
                    Map.entry("credit_note.finalized", CREDIT_NOTE_FINALIZED),
                    Map.entry("credit_note.voided", CREDIT_NOTE_VOIDED),
                    Map.entry("plan.created", PLAN_CREATED),
                    Map.entry("plan.published", PLAN_PUBLISHED),
                    Map.entry("plan.archived", PLAN_ARCHIVED),
                    Map.entry("product.created", PRODUCT_CREATED),
                    Map.entry("product.updated", PRODUCT_UPDATED),
                    Map.entry("product.archived", PRODUCT_ARCHIVED),
                    Map.entry("metric.updated", METRIC_UPDATED),
                    Map.entry("metric.archived", METRIC_ARCHIVED),
                    Map.entry("coupon.created", COUPON_CREATED),
                    Map.entry("coupon.updated", COUPON_UPDATED),
                    Map.entry("coupon.archived", COUPON_ARCHIVED),
                    Map.entry("addon.created", ADDON_CREATED),
                    Map.entry("addon.updated", ADDON_UPDATED),
                    Map.entry("addon.archived", ADDON_ARCHIVED),
                    Map.entry("refund.issued", REFUND_ISSUED),
                    Map.entry("refund.settled", REFUND_SETTLED),
                    Map.entry("refund.failed", REFUND_FAILED),
                    Map.entry("payment.reversed", PAYMENT_REVERSED),
                    Map.entry("payment.reinstated", PAYMENT_REINSTATED),
                    Map.entry("payment.failed", PAYMENT_FAILED),
                    Map.entry("payment.succeeded", PAYMENT_SUCCEEDED),
                    Map.entry("wallet.funded", WALLET_FUNDED),
                    Map.entry("wallet.debited", WALLET_DEBITED),
                    Map.entry("wallet.balance_low", WALLET_BALANCE_LOW),
                    Map.entry("wallet.credit_unrecovered", WALLET_CREDIT_UNRECOVERED),
                    Map.entry("wallet.credit_recovered", WALLET_CREDIT_RECOVERED),
                    Map.entry("wallet.auto_top_up_failed", WALLET_AUTO_TOP_UP_FAILED),
                    Map.entry("wallet.auto_top_up_suspended", WALLET_AUTO_TOP_UP_SUSPENDED),
                    Map.entry(
                            "wallet.auto_top_up_consent_changed",
                            WALLET_AUTO_TOP_UP_CONSENT_CHANGED),
                    Map.entry("wallet.depleted", WALLET_DEPLETED),
                    Map.entry("wallet.recovered", WALLET_RECOVERED),
                    Map.entry("wallet.auto_top_up_cap_reached", WALLET_AUTO_TOP_UP_CAP_REACHED),
                    Map.entry("credit_grant.expired", CREDIT_GRANT_EXPIRED),
                    Map.entry("credit_grant.updated", CREDIT_GRANT_UPDATED),
                    Map.entry(
                            "entitlement.usage_threshold_reached",
                            ENTITLEMENT_USAGE_THRESHOLD_REACHED),
                    Map.entry("entitlement.limit_reached", ENTITLEMENT_LIMIT_REACHED),
                    Map.entry("spend_limit.threshold_reached", SPEND_LIMIT_THRESHOLD_REACHED),
                    Map.entry("spend_limit.reached", SPEND_LIMIT_REACHED),
                    Map.entry("spend_limit.cleared", SPEND_LIMIT_CLEARED),
                    Map.entry(
                            "checkout_session.payment_kept_as_credit",
                            CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT),
                    Map.entry("retention.session_completed", RETENTION_SESSION_COMPLETED),
                    Map.entry("retention.contact_requested", RETENTION_CONTACT_REQUESTED),
                    Map.entry("feature_request.created", FEATURE_REQUEST_CREATED),
                    Map.entry("feature_request.resolved", FEATURE_REQUEST_RESOLVED),
                    Map.entry("alert.triggered", ALERT_TRIGGERED),
                    Map.entry("subscription.renewal_upcoming", SUBSCRIPTION_RENEWAL_UPCOMING),
                    Map.entry("invoice.finalize_failed", INVOICE_FINALIZE_FAILED),
                    Map.entry("entitlement.override_ending_soon", ENTITLEMENT_OVERRIDE_ENDING_SOON),
                    Map.entry("entitlement.override_ended", ENTITLEMENT_OVERRIDE_ENDED),
                    Map.entry("subscription.trial_ending_soon", SUBSCRIPTION_TRIAL_ENDING_SOON),
                    Map.entry("customer_signal.raised", CUSTOMER_SIGNAL_RAISED),
                    Map.entry("customer_signal.escalated", CUSTOMER_SIGNAL_ESCALATED),
                    Map.entry("customer_signal.resolved", CUSTOMER_SIGNAL_RESOLVED),
                    Map.entry("subscription.trial_ended", SUBSCRIPTION_TRIAL_ENDED),
                    Map.entry("offer.applied", OFFER_APPLIED),
                    Map.entry("offer.grant_ended", OFFER_GRANT_ENDED),
                    Map.entry(
                            "subscription.price_change.scheduled",
                            SUBSCRIPTION_PRICE_CHANGE_SCHEDULED),
                    Map.entry(
                            "subscription.price_change.applied", SUBSCRIPTION_PRICE_CHANGE_APPLIED),
                    Map.entry(
                            "subscription.price_change.withdrawn",
                            SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN));

    private final String value;
    private final Value variant;

    private EventType(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown EventType holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static EventType of(String value) {
        EventType constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new EventType(value, Value._UNKNOWN);
    }

    /**
     * The value as sent.
     *
     * @return the value
     */
    @JsonValue
    public String asString() {
        return value;
    }

    /**
     * Whether this version of the SDK knows the value.
     *
     * @return whether it is known
     */
    public boolean isKnown() {
        return variant != Value._UNKNOWN;
    }

    /**
     * The value as an enum to switch on, unknown values included.
     *
     * @return the enum, {@code _UNKNOWN} when unknown
     */
    public Value value() {
        return variant;
    }

    /**
     * The value as an enum of the known values only.
     *
     * @return the enum
     * @throws com.meteroid.exceptions.InvalidDataException when this version of the SDK does not
     *     know the value
     */
    public Known known() {
        if (!isKnown()) {
            throw new com.meteroid.exceptions.InvalidDataException("unknown EventType: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof EventType && Objects.equals(value, ((EventType) o).value);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(value);
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    /** The values this version of the SDK knows. */
    public enum Known {
        /** The {@code METRIC_CREATED} constant. */
        METRIC_CREATED,
        /** The {@code CUSTOMER_CREATED} constant. */
        CUSTOMER_CREATED,
        /** The {@code CUSTOMER_UPDATED} constant. */
        CUSTOMER_UPDATED,
        /** The {@code SUBSCRIPTION_CREATED} constant. */
        SUBSCRIPTION_CREATED,
        /** The {@code SUBSCRIPTION_UPDATED} constant. */
        SUBSCRIPTION_UPDATED,
        /** The {@code SUBSCRIPTION_CANCELLED} constant. */
        SUBSCRIPTION_CANCELLED,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED,
        /** The {@code INVOICE_CREATED} constant. */
        INVOICE_CREATED,
        /** The {@code INVOICE_FINALIZED} constant. */
        INVOICE_FINALIZED,
        /** The {@code INVOICE_PAID} constant. */
        INVOICE_PAID,
        /** The {@code INVOICE_VOIDED} constant. */
        INVOICE_VOIDED,
        /** The {@code INVOICE_CLOSED} constant. */
        INVOICE_CLOSED,
        /** The {@code INVOICE_MARKED_UNCOLLECTIBLE} constant. */
        INVOICE_MARKED_UNCOLLECTIBLE,
        /** The {@code INVOICE_CONSOLIDATED} constant. */
        INVOICE_CONSOLIDATED,
        /** The {@code INVOICE_DELETED} constant. */
        INVOICE_DELETED,
        /** The {@code INVOICE_ACCOUNTING_PDF_GENERATED} constant. */
        INVOICE_ACCOUNTING_PDF_GENERATED,
        /** The {@code QUOTE_ACCEPTED} constant. */
        QUOTE_ACCEPTED,
        /** The {@code QUOTE_CONVERTED} constant. */
        QUOTE_CONVERTED,
        /** The {@code QUOTE_SENT} constant. */
        QUOTE_SENT,
        /** The {@code QUOTE_DECLINED} constant. */
        QUOTE_DECLINED,
        /** The {@code QUOTE_CANCELLED} constant. */
        QUOTE_CANCELLED,
        /** The {@code QUOTE_EXPIRED} constant. */
        QUOTE_EXPIRED,
        /** The {@code QUOTE_CONVERSION_FAILED} constant. */
        QUOTE_CONVERSION_FAILED,
        /** The {@code CREDIT_NOTE_CREATED} constant. */
        CREDIT_NOTE_CREATED,
        /** The {@code CREDIT_NOTE_FINALIZED} constant. */
        CREDIT_NOTE_FINALIZED,
        /** The {@code CREDIT_NOTE_VOIDED} constant. */
        CREDIT_NOTE_VOIDED,
        /** The {@code PLAN_CREATED} constant. */
        PLAN_CREATED,
        /** The {@code PLAN_PUBLISHED} constant. */
        PLAN_PUBLISHED,
        /** The {@code PLAN_ARCHIVED} constant. */
        PLAN_ARCHIVED,
        /** The {@code PRODUCT_CREATED} constant. */
        PRODUCT_CREATED,
        /** The {@code PRODUCT_UPDATED} constant. */
        PRODUCT_UPDATED,
        /** The {@code PRODUCT_ARCHIVED} constant. */
        PRODUCT_ARCHIVED,
        /** The {@code METRIC_UPDATED} constant. */
        METRIC_UPDATED,
        /** The {@code METRIC_ARCHIVED} constant. */
        METRIC_ARCHIVED,
        /** The {@code COUPON_CREATED} constant. */
        COUPON_CREATED,
        /** The {@code COUPON_UPDATED} constant. */
        COUPON_UPDATED,
        /** The {@code COUPON_ARCHIVED} constant. */
        COUPON_ARCHIVED,
        /** The {@code ADDON_CREATED} constant. */
        ADDON_CREATED,
        /** The {@code ADDON_UPDATED} constant. */
        ADDON_UPDATED,
        /** The {@code ADDON_ARCHIVED} constant. */
        ADDON_ARCHIVED,
        /** The {@code REFUND_ISSUED} constant. */
        REFUND_ISSUED,
        /** The {@code REFUND_SETTLED} constant. */
        REFUND_SETTLED,
        /** The {@code REFUND_FAILED} constant. */
        REFUND_FAILED,
        /** The {@code PAYMENT_REVERSED} constant. */
        PAYMENT_REVERSED,
        /** The {@code PAYMENT_REINSTATED} constant. */
        PAYMENT_REINSTATED,
        /** The {@code PAYMENT_FAILED} constant. */
        PAYMENT_FAILED,
        /** The {@code PAYMENT_SUCCEEDED} constant. */
        PAYMENT_SUCCEEDED,
        /** The {@code WALLET_FUNDED} constant. */
        WALLET_FUNDED,
        /** The {@code WALLET_DEBITED} constant. */
        WALLET_DEBITED,
        /** The {@code WALLET_BALANCE_LOW} constant. */
        WALLET_BALANCE_LOW,
        /** The {@code WALLET_CREDIT_UNRECOVERED} constant. */
        WALLET_CREDIT_UNRECOVERED,
        /** The {@code WALLET_CREDIT_RECOVERED} constant. */
        WALLET_CREDIT_RECOVERED,
        /** The {@code WALLET_AUTO_TOP_UP_FAILED} constant. */
        WALLET_AUTO_TOP_UP_FAILED,
        /** The {@code WALLET_AUTO_TOP_UP_SUSPENDED} constant. */
        WALLET_AUTO_TOP_UP_SUSPENDED,
        /** The {@code WALLET_AUTO_TOP_UP_CONSENT_CHANGED} constant. */
        WALLET_AUTO_TOP_UP_CONSENT_CHANGED,
        /** The {@code WALLET_DEPLETED} constant. */
        WALLET_DEPLETED,
        /** The {@code WALLET_RECOVERED} constant. */
        WALLET_RECOVERED,
        /** The {@code WALLET_AUTO_TOP_UP_CAP_REACHED} constant. */
        WALLET_AUTO_TOP_UP_CAP_REACHED,
        /** The {@code CREDIT_GRANT_EXPIRED} constant. */
        CREDIT_GRANT_EXPIRED,
        /** The {@code CREDIT_GRANT_UPDATED} constant. */
        CREDIT_GRANT_UPDATED,
        /** The {@code ENTITLEMENT_USAGE_THRESHOLD_REACHED} constant. */
        ENTITLEMENT_USAGE_THRESHOLD_REACHED,
        /** The {@code ENTITLEMENT_LIMIT_REACHED} constant. */
        ENTITLEMENT_LIMIT_REACHED,
        /** The {@code SPEND_LIMIT_THRESHOLD_REACHED} constant. */
        SPEND_LIMIT_THRESHOLD_REACHED,
        /** The {@code SPEND_LIMIT_REACHED} constant. */
        SPEND_LIMIT_REACHED,
        /** The {@code SPEND_LIMIT_CLEARED} constant. */
        SPEND_LIMIT_CLEARED,
        /** The {@code CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT} constant. */
        CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT,
        /** The {@code RETENTION_SESSION_COMPLETED} constant. */
        RETENTION_SESSION_COMPLETED,
        /** The {@code RETENTION_CONTACT_REQUESTED} constant. */
        RETENTION_CONTACT_REQUESTED,
        /** The {@code FEATURE_REQUEST_CREATED} constant. */
        FEATURE_REQUEST_CREATED,
        /** The {@code FEATURE_REQUEST_RESOLVED} constant. */
        FEATURE_REQUEST_RESOLVED,
        /** The {@code ALERT_TRIGGERED} constant. */
        ALERT_TRIGGERED,
        /** The {@code SUBSCRIPTION_RENEWAL_UPCOMING} constant. */
        SUBSCRIPTION_RENEWAL_UPCOMING,
        /** The {@code INVOICE_FINALIZE_FAILED} constant. */
        INVOICE_FINALIZE_FAILED,
        /** The {@code ENTITLEMENT_OVERRIDE_ENDING_SOON} constant. */
        ENTITLEMENT_OVERRIDE_ENDING_SOON,
        /** The {@code ENTITLEMENT_OVERRIDE_ENDED} constant. */
        ENTITLEMENT_OVERRIDE_ENDED,
        /** The {@code SUBSCRIPTION_TRIAL_ENDING_SOON} constant. */
        SUBSCRIPTION_TRIAL_ENDING_SOON,
        /** The {@code CUSTOMER_SIGNAL_RAISED} constant. */
        CUSTOMER_SIGNAL_RAISED,
        /** The {@code CUSTOMER_SIGNAL_ESCALATED} constant. */
        CUSTOMER_SIGNAL_ESCALATED,
        /** The {@code CUSTOMER_SIGNAL_RESOLVED} constant. */
        CUSTOMER_SIGNAL_RESOLVED,
        /** The {@code SUBSCRIPTION_TRIAL_ENDED} constant. */
        SUBSCRIPTION_TRIAL_ENDED,
        /** The {@code OFFER_APPLIED} constant. */
        OFFER_APPLIED,
        /** The {@code OFFER_GRANT_ENDED} constant. */
        OFFER_GRANT_ENDED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_SCHEDULED} constant. */
        SUBSCRIPTION_PRICE_CHANGE_SCHEDULED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_APPLIED} constant. */
        SUBSCRIPTION_PRICE_CHANGE_APPLIED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN} constant. */
        SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /** The {@code METRIC_CREATED} constant. */
        METRIC_CREATED,
        /** The {@code CUSTOMER_CREATED} constant. */
        CUSTOMER_CREATED,
        /** The {@code CUSTOMER_UPDATED} constant. */
        CUSTOMER_UPDATED,
        /** The {@code SUBSCRIPTION_CREATED} constant. */
        SUBSCRIPTION_CREATED,
        /** The {@code SUBSCRIPTION_UPDATED} constant. */
        SUBSCRIPTION_UPDATED,
        /** The {@code SUBSCRIPTION_CANCELLED} constant. */
        SUBSCRIPTION_CANCELLED,
        /** The {@code SUBSCRIPTION_ENDED} constant. */
        SUBSCRIPTION_ENDED,
        /** The {@code INVOICE_CREATED} constant. */
        INVOICE_CREATED,
        /** The {@code INVOICE_FINALIZED} constant. */
        INVOICE_FINALIZED,
        /** The {@code INVOICE_PAID} constant. */
        INVOICE_PAID,
        /** The {@code INVOICE_VOIDED} constant. */
        INVOICE_VOIDED,
        /** The {@code INVOICE_CLOSED} constant. */
        INVOICE_CLOSED,
        /** The {@code INVOICE_MARKED_UNCOLLECTIBLE} constant. */
        INVOICE_MARKED_UNCOLLECTIBLE,
        /** The {@code INVOICE_CONSOLIDATED} constant. */
        INVOICE_CONSOLIDATED,
        /** The {@code INVOICE_DELETED} constant. */
        INVOICE_DELETED,
        /** The {@code INVOICE_ACCOUNTING_PDF_GENERATED} constant. */
        INVOICE_ACCOUNTING_PDF_GENERATED,
        /** The {@code QUOTE_ACCEPTED} constant. */
        QUOTE_ACCEPTED,
        /** The {@code QUOTE_CONVERTED} constant. */
        QUOTE_CONVERTED,
        /** The {@code QUOTE_SENT} constant. */
        QUOTE_SENT,
        /** The {@code QUOTE_DECLINED} constant. */
        QUOTE_DECLINED,
        /** The {@code QUOTE_CANCELLED} constant. */
        QUOTE_CANCELLED,
        /** The {@code QUOTE_EXPIRED} constant. */
        QUOTE_EXPIRED,
        /** The {@code QUOTE_CONVERSION_FAILED} constant. */
        QUOTE_CONVERSION_FAILED,
        /** The {@code CREDIT_NOTE_CREATED} constant. */
        CREDIT_NOTE_CREATED,
        /** The {@code CREDIT_NOTE_FINALIZED} constant. */
        CREDIT_NOTE_FINALIZED,
        /** The {@code CREDIT_NOTE_VOIDED} constant. */
        CREDIT_NOTE_VOIDED,
        /** The {@code PLAN_CREATED} constant. */
        PLAN_CREATED,
        /** The {@code PLAN_PUBLISHED} constant. */
        PLAN_PUBLISHED,
        /** The {@code PLAN_ARCHIVED} constant. */
        PLAN_ARCHIVED,
        /** The {@code PRODUCT_CREATED} constant. */
        PRODUCT_CREATED,
        /** The {@code PRODUCT_UPDATED} constant. */
        PRODUCT_UPDATED,
        /** The {@code PRODUCT_ARCHIVED} constant. */
        PRODUCT_ARCHIVED,
        /** The {@code METRIC_UPDATED} constant. */
        METRIC_UPDATED,
        /** The {@code METRIC_ARCHIVED} constant. */
        METRIC_ARCHIVED,
        /** The {@code COUPON_CREATED} constant. */
        COUPON_CREATED,
        /** The {@code COUPON_UPDATED} constant. */
        COUPON_UPDATED,
        /** The {@code COUPON_ARCHIVED} constant. */
        COUPON_ARCHIVED,
        /** The {@code ADDON_CREATED} constant. */
        ADDON_CREATED,
        /** The {@code ADDON_UPDATED} constant. */
        ADDON_UPDATED,
        /** The {@code ADDON_ARCHIVED} constant. */
        ADDON_ARCHIVED,
        /** The {@code REFUND_ISSUED} constant. */
        REFUND_ISSUED,
        /** The {@code REFUND_SETTLED} constant. */
        REFUND_SETTLED,
        /** The {@code REFUND_FAILED} constant. */
        REFUND_FAILED,
        /** The {@code PAYMENT_REVERSED} constant. */
        PAYMENT_REVERSED,
        /** The {@code PAYMENT_REINSTATED} constant. */
        PAYMENT_REINSTATED,
        /** The {@code PAYMENT_FAILED} constant. */
        PAYMENT_FAILED,
        /** The {@code PAYMENT_SUCCEEDED} constant. */
        PAYMENT_SUCCEEDED,
        /** The {@code WALLET_FUNDED} constant. */
        WALLET_FUNDED,
        /** The {@code WALLET_DEBITED} constant. */
        WALLET_DEBITED,
        /** The {@code WALLET_BALANCE_LOW} constant. */
        WALLET_BALANCE_LOW,
        /** The {@code WALLET_CREDIT_UNRECOVERED} constant. */
        WALLET_CREDIT_UNRECOVERED,
        /** The {@code WALLET_CREDIT_RECOVERED} constant. */
        WALLET_CREDIT_RECOVERED,
        /** The {@code WALLET_AUTO_TOP_UP_FAILED} constant. */
        WALLET_AUTO_TOP_UP_FAILED,
        /** The {@code WALLET_AUTO_TOP_UP_SUSPENDED} constant. */
        WALLET_AUTO_TOP_UP_SUSPENDED,
        /** The {@code WALLET_AUTO_TOP_UP_CONSENT_CHANGED} constant. */
        WALLET_AUTO_TOP_UP_CONSENT_CHANGED,
        /** The {@code WALLET_DEPLETED} constant. */
        WALLET_DEPLETED,
        /** The {@code WALLET_RECOVERED} constant. */
        WALLET_RECOVERED,
        /** The {@code WALLET_AUTO_TOP_UP_CAP_REACHED} constant. */
        WALLET_AUTO_TOP_UP_CAP_REACHED,
        /** The {@code CREDIT_GRANT_EXPIRED} constant. */
        CREDIT_GRANT_EXPIRED,
        /** The {@code CREDIT_GRANT_UPDATED} constant. */
        CREDIT_GRANT_UPDATED,
        /** The {@code ENTITLEMENT_USAGE_THRESHOLD_REACHED} constant. */
        ENTITLEMENT_USAGE_THRESHOLD_REACHED,
        /** The {@code ENTITLEMENT_LIMIT_REACHED} constant. */
        ENTITLEMENT_LIMIT_REACHED,
        /** The {@code SPEND_LIMIT_THRESHOLD_REACHED} constant. */
        SPEND_LIMIT_THRESHOLD_REACHED,
        /** The {@code SPEND_LIMIT_REACHED} constant. */
        SPEND_LIMIT_REACHED,
        /** The {@code SPEND_LIMIT_CLEARED} constant. */
        SPEND_LIMIT_CLEARED,
        /** The {@code CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT} constant. */
        CHECKOUT_SESSION_PAYMENT_KEPT_AS_CREDIT,
        /** The {@code RETENTION_SESSION_COMPLETED} constant. */
        RETENTION_SESSION_COMPLETED,
        /** The {@code RETENTION_CONTACT_REQUESTED} constant. */
        RETENTION_CONTACT_REQUESTED,
        /** The {@code FEATURE_REQUEST_CREATED} constant. */
        FEATURE_REQUEST_CREATED,
        /** The {@code FEATURE_REQUEST_RESOLVED} constant. */
        FEATURE_REQUEST_RESOLVED,
        /** The {@code ALERT_TRIGGERED} constant. */
        ALERT_TRIGGERED,
        /** The {@code SUBSCRIPTION_RENEWAL_UPCOMING} constant. */
        SUBSCRIPTION_RENEWAL_UPCOMING,
        /** The {@code INVOICE_FINALIZE_FAILED} constant. */
        INVOICE_FINALIZE_FAILED,
        /** The {@code ENTITLEMENT_OVERRIDE_ENDING_SOON} constant. */
        ENTITLEMENT_OVERRIDE_ENDING_SOON,
        /** The {@code ENTITLEMENT_OVERRIDE_ENDED} constant. */
        ENTITLEMENT_OVERRIDE_ENDED,
        /** The {@code SUBSCRIPTION_TRIAL_ENDING_SOON} constant. */
        SUBSCRIPTION_TRIAL_ENDING_SOON,
        /** The {@code CUSTOMER_SIGNAL_RAISED} constant. */
        CUSTOMER_SIGNAL_RAISED,
        /** The {@code CUSTOMER_SIGNAL_ESCALATED} constant. */
        CUSTOMER_SIGNAL_ESCALATED,
        /** The {@code CUSTOMER_SIGNAL_RESOLVED} constant. */
        CUSTOMER_SIGNAL_RESOLVED,
        /** The {@code SUBSCRIPTION_TRIAL_ENDED} constant. */
        SUBSCRIPTION_TRIAL_ENDED,
        /** The {@code OFFER_APPLIED} constant. */
        OFFER_APPLIED,
        /** The {@code OFFER_GRANT_ENDED} constant. */
        OFFER_GRANT_ENDED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_SCHEDULED} constant. */
        SUBSCRIPTION_PRICE_CHANGE_SCHEDULED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_APPLIED} constant. */
        SUBSCRIPTION_PRICE_CHANGE_APPLIED,
        /** The {@code SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN} constant. */
        SUBSCRIPTION_PRICE_CHANGE_WITHDRAWN,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
