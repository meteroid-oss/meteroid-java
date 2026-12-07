// This file is @generated
package com.meteroid.models;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.meteroid.internal.Utils.ToQueryParam;

import java.util.Map;
import java.util.Objects;

/**
 * What went wrong. New codes may be added without a new <code>Meteroid-Version</code>: read a code
 * you do not know by its HTTP status.
 *
 * <p>- <code>invalid_request</code>: 400. The request could not be read: malformed JSON, a wrong
 * type, an unknown parameter value. - <code>validation_failed</code>: 422. The request was read but
 * a field or parameter is refused: see <code>errors</code>. - <code>not_expressible</code>: 422.
 * The model cannot express what was asked (a flat price on seats, arrears seats…); <code>errors
 * </code> names the field. - <code>not_found</code>: 404. The resource, or one the request names,
 * does not exist. - <code>code_taken</code>: 409. The <code>code</code> or <code>external_id</code>
 * is used by another resource of the same kind. - <code>already_exists</code>: 409. The resource
 * already exists. - <code>conflict</code>: 409. The resource's state refuses the change: read
 * <code>detail</code>. - <code>invoice_not_draft</code>: 409. Only a draft takes this; the invoice
 * is issued, paid, void or written off. Correct an issued invoice with a credit note. - <code>
 * invoice_not_finalized</code>: 409. Only an issued invoice takes this: finalize the draft first. -
 * <code>customer_has_live_subscriptions</code>: 409. The customer has an active, trialing or
 * pending subscription: cancel it before archiving the customer. - <code>subscription_ended</code>:
 * 409. The subscription is cancelled, completed or aborted: it takes no more changes. - <code>
 * subscription_change_pending</code>: 409. A change is already scheduled, or a plan change awaits
 * payment: revoke it, or let its checkout complete or expire. - <code>plan_not_published</code>:
 * 409. The plan has no published version, or the version asked is its draft: publish it (<code>
 * POST /api/v2/plans/{id_or_code}/draft/publish</code>). - <code>no_draft</code>: 409. The plan has
 * no draft. - <code>resource_required</code>: 422. The feature applies per resource and the request
 * names none. - <code>stale_set</code>: 409. The count <code>set</code> is older than the
 * operations kept: later adds are unknown. - <code>key_taken</code>: 409. A resource type's key is
 * held by another type. - <code>resource_limit_reached</code>: 409. The customer holds as many
 * stored resources of the type as allowed. - <code>credit_rule_disagreement</code>: 422. Features
 * counted from one credit unit choose alike what usage past zero in the unit does: the request's
 * choice is not another feature's. - <code>credit_overage_unpriced</code>: 422. Usage past zero in
 * a credit unit would be invoiced at no money: it has no overage price and the credit unit no value
 * in its currency. Set either, or deny access at zero. - <code>credit_deny_needs_enterprise</code>:
 * 422. Deny access at zero on a limit counted from credits needs the Enterprise edition. - <code>
 * when_refused</code>: 422. The change cannot take effect at <code>when</code>: an immediate
 * downgrade, a date where only now or the period's end are allowed… - <code>payment_declined</code>
 * : 402. The provider declined the charge; nothing was charged. <code>detail</code> says why, fit
 * to show the customer. The same payment method fails again: ask for another. - <code>
 * idempotency_key_reused</code>: 422. The <code>Idempotency-Key</code> was used with another
 * request: use a new key. - <code>idempotency_request_in_progress</code>: 409. The first request
 * with this <code>Idempotency-Key</code> is still running: retry shortly. - <code>
 * idempotency_response_lost</code>: 409. The first request with this <code>Idempotency-Key</code>
 * was applied but its response was lost. Read the resource for its result. - <code>
 * idempotency_response_not_kept</code>: 409. The first request with this <code>Idempotency-Key
 * </code> was applied, but its response was not kept: it held a secret, or was larger than 512 KB.
 * Read the resource by the problem's <code>id</code> (a secret has a read of its own); it never
 * runs again. - <code>idempotency_key_required</code>: 400. The operation moves money and requires
 * an <code>Idempotency-Key</code>. - <code>unsupported_version</code>: 400. <code>Meteroid-Version
 * </code> is not a date from the first version to the latest. - <code>unauthorized</code>: 401. The
 * API key is missing, unknown or revoked. - <code>token_expired</code>: 401. The client API's
 * customer token is genuine but expired: mint another. - <code>forbidden</code>: 403. The
 * credentials may not do this: a scope, delegated access, an express organization. - <code>
 * feature_not_available</code>: 403. The feature is not in the organization's plan or edition, or
 * is turned off. - <code>rate_limited</code>: 429. Too many requests: retry after <code>Retry-After
 * </code>. - <code>payload_too_large</code>: 413. The request body is too large. - <code>
 * method_not_allowed</code>: 405. The path does not take this method. - <code>
 * unsupported_media_type</code>: 415. The body's <code>Content-Type</code> is not one the operation
 * takes. - <code>unavailable</code>: 503. A service the request needs is unavailable: retry later.
 * - <code>not_implemented</code>: 501. Not implemented in this deployment. - <code>internal_error
 * </code>: 500. Something failed on Meteroid's side: quote the <code>request_id</code> to support.
 * - <code>written_not_read_back</code>: 500. The write was made, but reading its result back
 * failed: read the resource by the problem's <code>id</code> (when the write named one); a retry
 * with the same <code>Idempotency-Key</code> answers this again and never writes twice.
 *
 * <p>Values this version of the SDK does not know are kept, and sent back unchanged: {@link
 * #value()} is an enum to switch on, {@code _UNKNOWN} for them, and {@link #known()} throws on
 * them.
 */
public final class ProblemCode implements ToQueryParam {
    /**
     * 400. The request could not be read: malformed JSON, a wrong type, an unknown parameter value.
     */
    public static final ProblemCode INVALID_REQUEST =
            new ProblemCode("invalid_request", Value.INVALID_REQUEST);

    /** 422. The request was read but a field or parameter is refused: see <code>errors</code>. */
    public static final ProblemCode VALIDATION_FAILED =
            new ProblemCode("validation_failed", Value.VALIDATION_FAILED);

    /**
     * 422. The model cannot express what was asked (a flat price on seats, arrears seats…); <code>
     * errors</code> names the field.
     */
    public static final ProblemCode NOT_EXPRESSIBLE =
            new ProblemCode("not_expressible", Value.NOT_EXPRESSIBLE);

    /** 404. The resource, or one the request names, does not exist. */
    public static final ProblemCode NOT_FOUND = new ProblemCode("not_found", Value.NOT_FOUND);

    /**
     * 409. The <code>code</code> or <code>external_id</code> is used by another resource of the
     * same kind.
     */
    public static final ProblemCode CODE_TAKEN = new ProblemCode("code_taken", Value.CODE_TAKEN);

    /** 409. The resource already exists. */
    public static final ProblemCode ALREADY_EXISTS =
            new ProblemCode("already_exists", Value.ALREADY_EXISTS);

    /** 409. The resource's state refuses the change: read <code>detail</code>. */
    public static final ProblemCode CONFLICT = new ProblemCode("conflict", Value.CONFLICT);

    /**
     * 409. Only a draft takes this; the invoice is issued, paid, void or written off. Correct an
     * issued invoice with a credit note.
     */
    public static final ProblemCode INVOICE_NOT_DRAFT =
            new ProblemCode("invoice_not_draft", Value.INVOICE_NOT_DRAFT);

    /** 409. Only an issued invoice takes this: finalize the draft first. */
    public static final ProblemCode INVOICE_NOT_FINALIZED =
            new ProblemCode("invoice_not_finalized", Value.INVOICE_NOT_FINALIZED);

    /**
     * 409. The customer has an active, trialing or pending subscription: cancel it before archiving
     * the customer.
     */
    public static final ProblemCode CUSTOMER_HAS_LIVE_SUBSCRIPTIONS =
            new ProblemCode(
                    "customer_has_live_subscriptions", Value.CUSTOMER_HAS_LIVE_SUBSCRIPTIONS);

    /** 409. The subscription is cancelled, completed or aborted: it takes no more changes. */
    public static final ProblemCode SUBSCRIPTION_ENDED =
            new ProblemCode("subscription_ended", Value.SUBSCRIPTION_ENDED);

    /**
     * 409. A change is already scheduled, or a plan change awaits payment: revoke it, or let its
     * checkout complete or expire.
     */
    public static final ProblemCode SUBSCRIPTION_CHANGE_PENDING =
            new ProblemCode("subscription_change_pending", Value.SUBSCRIPTION_CHANGE_PENDING);

    /**
     * 409. The plan has no published version, or the version asked is its draft: publish it (<code>
     * POST /api/v2/plans/{id_or_code}/draft/publish</code>).
     */
    public static final ProblemCode PLAN_NOT_PUBLISHED =
            new ProblemCode("plan_not_published", Value.PLAN_NOT_PUBLISHED);

    /** 409. The plan has no draft. */
    public static final ProblemCode NO_DRAFT = new ProblemCode("no_draft", Value.NO_DRAFT);

    /** 422. The feature applies per resource and the request names none. */
    public static final ProblemCode RESOURCE_REQUIRED =
            new ProblemCode("resource_required", Value.RESOURCE_REQUIRED);

    /**
     * 409. The count <code>set</code> is older than the operations kept: later adds are unknown.
     */
    public static final ProblemCode STALE_SET = new ProblemCode("stale_set", Value.STALE_SET);

    /** 409. A resource type's key is held by another type. */
    public static final ProblemCode KEY_TAKEN = new ProblemCode("key_taken", Value.KEY_TAKEN);

    /** 409. The customer holds as many stored resources of the type as allowed. */
    public static final ProblemCode RESOURCE_LIMIT_REACHED =
            new ProblemCode("resource_limit_reached", Value.RESOURCE_LIMIT_REACHED);

    /**
     * 422. Features counted from one credit unit choose alike what usage past zero in the unit
     * does: the request's choice is not another feature's.
     */
    public static final ProblemCode CREDIT_RULE_DISAGREEMENT =
            new ProblemCode("credit_rule_disagreement", Value.CREDIT_RULE_DISAGREEMENT);

    /**
     * 422. Usage past zero in a credit unit would be invoiced at no money: it has no overage price
     * and the credit unit no value in its currency. Set either, or deny access at zero.
     */
    public static final ProblemCode CREDIT_OVERAGE_UNPRICED =
            new ProblemCode("credit_overage_unpriced", Value.CREDIT_OVERAGE_UNPRICED);

    /** 422. Deny access at zero on a limit counted from credits needs the Enterprise edition. */
    public static final ProblemCode CREDIT_DENY_NEEDS_ENTERPRISE =
            new ProblemCode("credit_deny_needs_enterprise", Value.CREDIT_DENY_NEEDS_ENTERPRISE);

    /**
     * 422. The change cannot take effect at <code>when</code>: an immediate downgrade, a date where
     * only now or the period's end are allowed…
     */
    public static final ProblemCode WHEN_REFUSED =
            new ProblemCode("when_refused", Value.WHEN_REFUSED);

    /**
     * 402. The provider declined the charge; nothing was charged. <code>detail</code> says why, fit
     * to show the customer. The same payment method fails again: ask for another.
     */
    public static final ProblemCode PAYMENT_DECLINED =
            new ProblemCode("payment_declined", Value.PAYMENT_DECLINED);

    /** 422. The <code>Idempotency-Key</code> was used with another request: use a new key. */
    public static final ProblemCode IDEMPOTENCY_KEY_REUSED =
            new ProblemCode("idempotency_key_reused", Value.IDEMPOTENCY_KEY_REUSED);

    /**
     * 409. The first request with this <code>Idempotency-Key</code> is still running: retry
     * shortly.
     */
    public static final ProblemCode IDEMPOTENCY_REQUEST_IN_PROGRESS =
            new ProblemCode(
                    "idempotency_request_in_progress", Value.IDEMPOTENCY_REQUEST_IN_PROGRESS);

    /**
     * 409. The first request with this <code>Idempotency-Key</code> was applied but its response
     * was lost. Read the resource for its result.
     */
    public static final ProblemCode IDEMPOTENCY_RESPONSE_LOST =
            new ProblemCode("idempotency_response_lost", Value.IDEMPOTENCY_RESPONSE_LOST);

    /**
     * 409. The first request with this <code>Idempotency-Key</code> was applied, but its response
     * was not kept: it held a secret, or was larger than 512 KB. Read the resource by the problem's
     * <code>id</code> (a secret has a read of its own); it never runs again.
     */
    public static final ProblemCode IDEMPOTENCY_RESPONSE_NOT_KEPT =
            new ProblemCode("idempotency_response_not_kept", Value.IDEMPOTENCY_RESPONSE_NOT_KEPT);

    /** 400. The operation moves money and requires an <code>Idempotency-Key</code>. */
    public static final ProblemCode IDEMPOTENCY_KEY_REQUIRED =
            new ProblemCode("idempotency_key_required", Value.IDEMPOTENCY_KEY_REQUIRED);

    /** 400. <code>Meteroid-Version</code> is not a date from the first version to the latest. */
    public static final ProblemCode UNSUPPORTED_VERSION =
            new ProblemCode("unsupported_version", Value.UNSUPPORTED_VERSION);

    /** 401. The API key is missing, unknown or revoked. */
    public static final ProblemCode UNAUTHORIZED =
            new ProblemCode("unauthorized", Value.UNAUTHORIZED);

    /** 401. The client API's customer token is genuine but expired: mint another. */
    public static final ProblemCode TOKEN_EXPIRED =
            new ProblemCode("token_expired", Value.TOKEN_EXPIRED);

    /** 403. The credentials may not do this: a scope, delegated access, an express organization. */
    public static final ProblemCode FORBIDDEN = new ProblemCode("forbidden", Value.FORBIDDEN);

    /** 403. The feature is not in the organization's plan or edition, or is turned off. */
    public static final ProblemCode FEATURE_NOT_AVAILABLE =
            new ProblemCode("feature_not_available", Value.FEATURE_NOT_AVAILABLE);

    /** 429. Too many requests: retry after <code>Retry-After</code>. */
    public static final ProblemCode RATE_LIMITED =
            new ProblemCode("rate_limited", Value.RATE_LIMITED);

    /** 413. The request body is too large. */
    public static final ProblemCode PAYLOAD_TOO_LARGE =
            new ProblemCode("payload_too_large", Value.PAYLOAD_TOO_LARGE);

    /** 405. The path does not take this method. */
    public static final ProblemCode METHOD_NOT_ALLOWED =
            new ProblemCode("method_not_allowed", Value.METHOD_NOT_ALLOWED);

    /** 415. The body's <code>Content-Type</code> is not one the operation takes. */
    public static final ProblemCode UNSUPPORTED_MEDIA_TYPE =
            new ProblemCode("unsupported_media_type", Value.UNSUPPORTED_MEDIA_TYPE);

    /** 503. A service the request needs is unavailable: retry later. */
    public static final ProblemCode UNAVAILABLE = new ProblemCode("unavailable", Value.UNAVAILABLE);

    /** 501. Not implemented in this deployment. */
    public static final ProblemCode NOT_IMPLEMENTED =
            new ProblemCode("not_implemented", Value.NOT_IMPLEMENTED);

    /** 500. Something failed on Meteroid's side: quote the <code>request_id</code> to support. */
    public static final ProblemCode INTERNAL_ERROR =
            new ProblemCode("internal_error", Value.INTERNAL_ERROR);

    /**
     * 500. The write was made, but reading its result back failed: read the resource by the
     * problem's <code>id</code> (when the write named one); a retry with the same <code>
     * Idempotency-Key</code> answers this again and never writes twice.
     */
    public static final ProblemCode WRITTEN_NOT_READ_BACK =
            new ProblemCode("written_not_read_back", Value.WRITTEN_NOT_READ_BACK);

    private static final Map<String, ProblemCode> constants =
            Map.ofEntries(
                    Map.entry("invalid_request", INVALID_REQUEST),
                    Map.entry("validation_failed", VALIDATION_FAILED),
                    Map.entry("not_expressible", NOT_EXPRESSIBLE),
                    Map.entry("not_found", NOT_FOUND),
                    Map.entry("code_taken", CODE_TAKEN),
                    Map.entry("already_exists", ALREADY_EXISTS),
                    Map.entry("conflict", CONFLICT),
                    Map.entry("invoice_not_draft", INVOICE_NOT_DRAFT),
                    Map.entry("invoice_not_finalized", INVOICE_NOT_FINALIZED),
                    Map.entry("customer_has_live_subscriptions", CUSTOMER_HAS_LIVE_SUBSCRIPTIONS),
                    Map.entry("subscription_ended", SUBSCRIPTION_ENDED),
                    Map.entry("subscription_change_pending", SUBSCRIPTION_CHANGE_PENDING),
                    Map.entry("plan_not_published", PLAN_NOT_PUBLISHED),
                    Map.entry("no_draft", NO_DRAFT),
                    Map.entry("resource_required", RESOURCE_REQUIRED),
                    Map.entry("stale_set", STALE_SET),
                    Map.entry("key_taken", KEY_TAKEN),
                    Map.entry("resource_limit_reached", RESOURCE_LIMIT_REACHED),
                    Map.entry("credit_rule_disagreement", CREDIT_RULE_DISAGREEMENT),
                    Map.entry("credit_overage_unpriced", CREDIT_OVERAGE_UNPRICED),
                    Map.entry("credit_deny_needs_enterprise", CREDIT_DENY_NEEDS_ENTERPRISE),
                    Map.entry("when_refused", WHEN_REFUSED),
                    Map.entry("payment_declined", PAYMENT_DECLINED),
                    Map.entry("idempotency_key_reused", IDEMPOTENCY_KEY_REUSED),
                    Map.entry("idempotency_request_in_progress", IDEMPOTENCY_REQUEST_IN_PROGRESS),
                    Map.entry("idempotency_response_lost", IDEMPOTENCY_RESPONSE_LOST),
                    Map.entry("idempotency_response_not_kept", IDEMPOTENCY_RESPONSE_NOT_KEPT),
                    Map.entry("idempotency_key_required", IDEMPOTENCY_KEY_REQUIRED),
                    Map.entry("unsupported_version", UNSUPPORTED_VERSION),
                    Map.entry("unauthorized", UNAUTHORIZED),
                    Map.entry("token_expired", TOKEN_EXPIRED),
                    Map.entry("forbidden", FORBIDDEN),
                    Map.entry("feature_not_available", FEATURE_NOT_AVAILABLE),
                    Map.entry("rate_limited", RATE_LIMITED),
                    Map.entry("payload_too_large", PAYLOAD_TOO_LARGE),
                    Map.entry("method_not_allowed", METHOD_NOT_ALLOWED),
                    Map.entry("unsupported_media_type", UNSUPPORTED_MEDIA_TYPE),
                    Map.entry("unavailable", UNAVAILABLE),
                    Map.entry("not_implemented", NOT_IMPLEMENTED),
                    Map.entry("internal_error", INTERNAL_ERROR),
                    Map.entry("written_not_read_back", WRITTEN_NOT_READ_BACK));

    private final String value;
    private final Value variant;

    private ProblemCode(String value, Value variant) {
        this.value = value;
        this.variant = variant;
    }

    /**
     * The constant for {@code value}, or an unknown ProblemCode holding it.
     *
     * @param value the value
     * @return the constant
     */
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public static ProblemCode of(String value) {
        ProblemCode constant = constants.get(Objects.requireNonNull(value, "value"));
        return constant != null ? constant : new ProblemCode(value, Value._UNKNOWN);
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
            throw new com.meteroid.exceptions.InvalidDataException("unknown ProblemCode: " + value);
        }
        return Known.valueOf(variant.name());
    }

    @Override
    public String toQueryParam() {
        return String.valueOf(value);
    }

    @Override
    public boolean equals(Object o) {
        return o instanceof ProblemCode && Objects.equals(value, ((ProblemCode) o).value);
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
        /**
         * 400. The request could not be read: malformed JSON, a wrong type, an unknown parameter
         * value.
         */
        INVALID_REQUEST,
        /**
         * 422. The request was read but a field or parameter is refused: see <code>errors</code>.
         */
        VALIDATION_FAILED,
        /**
         * 422. The model cannot express what was asked (a flat price on seats, arrears seats…);
         * <code>errors</code> names the field.
         */
        NOT_EXPRESSIBLE,
        /** 404. The resource, or one the request names, does not exist. */
        NOT_FOUND,
        /**
         * 409. The <code>code</code> or <code>external_id</code> is used by another resource of the
         * same kind.
         */
        CODE_TAKEN,
        /** 409. The resource already exists. */
        ALREADY_EXISTS,
        /** 409. The resource's state refuses the change: read <code>detail</code>. */
        CONFLICT,
        /**
         * 409. Only a draft takes this; the invoice is issued, paid, void or written off. Correct
         * an issued invoice with a credit note.
         */
        INVOICE_NOT_DRAFT,
        /** 409. Only an issued invoice takes this: finalize the draft first. */
        INVOICE_NOT_FINALIZED,
        /**
         * 409. The customer has an active, trialing or pending subscription: cancel it before
         * archiving the customer.
         */
        CUSTOMER_HAS_LIVE_SUBSCRIPTIONS,
        /** 409. The subscription is cancelled, completed or aborted: it takes no more changes. */
        SUBSCRIPTION_ENDED,
        /**
         * 409. A change is already scheduled, or a plan change awaits payment: revoke it, or let
         * its checkout complete or expire.
         */
        SUBSCRIPTION_CHANGE_PENDING,
        /**
         * 409. The plan has no published version, or the version asked is its draft: publish it (
         * <code>POST /api/v2/plans/{id_or_code}/draft/publish</code>).
         */
        PLAN_NOT_PUBLISHED,
        /** 409. The plan has no draft. */
        NO_DRAFT,
        /** 422. The feature applies per resource and the request names none. */
        RESOURCE_REQUIRED,
        /**
         * 409. The count <code>set</code> is older than the operations kept: later adds are
         * unknown.
         */
        STALE_SET,
        /** 409. A resource type's key is held by another type. */
        KEY_TAKEN,
        /** 409. The customer holds as many stored resources of the type as allowed. */
        RESOURCE_LIMIT_REACHED,
        /**
         * 422. Features counted from one credit unit choose alike what usage past zero in the unit
         * does: the request's choice is not another feature's.
         */
        CREDIT_RULE_DISAGREEMENT,
        /**
         * 422. Usage past zero in a credit unit would be invoiced at no money: it has no overage
         * price and the credit unit no value in its currency. Set either, or deny access at zero.
         */
        CREDIT_OVERAGE_UNPRICED,
        /**
         * 422. Deny access at zero on a limit counted from credits needs the Enterprise edition.
         */
        CREDIT_DENY_NEEDS_ENTERPRISE,
        /**
         * 422. The change cannot take effect at <code>when</code>: an immediate downgrade, a date
         * where only now or the period's end are allowed…
         */
        WHEN_REFUSED,
        /**
         * 402. The provider declined the charge; nothing was charged. <code>detail</code> says why,
         * fit to show the customer. The same payment method fails again: ask for another.
         */
        PAYMENT_DECLINED,
        /** 422. The <code>Idempotency-Key</code> was used with another request: use a new key. */
        IDEMPOTENCY_KEY_REUSED,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> is still running: retry
         * shortly.
         */
        IDEMPOTENCY_REQUEST_IN_PROGRESS,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> was applied but its
         * response was lost. Read the resource for its result.
         */
        IDEMPOTENCY_RESPONSE_LOST,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> was applied, but its
         * response was not kept: it held a secret, or was larger than 512 KB. Read the resource by
         * the problem's <code>id</code> (a secret has a read of its own); it never runs again.
         */
        IDEMPOTENCY_RESPONSE_NOT_KEPT,
        /** 400. The operation moves money and requires an <code>Idempotency-Key</code>. */
        IDEMPOTENCY_KEY_REQUIRED,
        /**
         * 400. <code>Meteroid-Version</code> is not a date from the first version to the latest.
         */
        UNSUPPORTED_VERSION,
        /** 401. The API key is missing, unknown or revoked. */
        UNAUTHORIZED,
        /** 401. The client API's customer token is genuine but expired: mint another. */
        TOKEN_EXPIRED,
        /**
         * 403. The credentials may not do this: a scope, delegated access, an express organization.
         */
        FORBIDDEN,
        /** 403. The feature is not in the organization's plan or edition, or is turned off. */
        FEATURE_NOT_AVAILABLE,
        /** 429. Too many requests: retry after <code>Retry-After</code>. */
        RATE_LIMITED,
        /** 413. The request body is too large. */
        PAYLOAD_TOO_LARGE,
        /** 405. The path does not take this method. */
        METHOD_NOT_ALLOWED,
        /** 415. The body's <code>Content-Type</code> is not one the operation takes. */
        UNSUPPORTED_MEDIA_TYPE,
        /** 503. A service the request needs is unavailable: retry later. */
        UNAVAILABLE,
        /** 501. Not implemented in this deployment. */
        NOT_IMPLEMENTED,
        /**
         * 500. Something failed on Meteroid's side: quote the <code>request_id</code> to support.
         */
        INTERNAL_ERROR,
        /**
         * 500. The write was made, but reading its result back failed: read the resource by the
         * problem's <code>id</code> (when the write named one); a retry with the same <code>
         * Idempotency-Key</code> answers this again and never writes twice.
         */
        WRITTEN_NOT_READ_BACK
    }

    /** The values this version of the SDK knows, and {@code _UNKNOWN} for the others. */
    public enum Value {
        /**
         * 400. The request could not be read: malformed JSON, a wrong type, an unknown parameter
         * value.
         */
        INVALID_REQUEST,
        /**
         * 422. The request was read but a field or parameter is refused: see <code>errors</code>.
         */
        VALIDATION_FAILED,
        /**
         * 422. The model cannot express what was asked (a flat price on seats, arrears seats…);
         * <code>errors</code> names the field.
         */
        NOT_EXPRESSIBLE,
        /** 404. The resource, or one the request names, does not exist. */
        NOT_FOUND,
        /**
         * 409. The <code>code</code> or <code>external_id</code> is used by another resource of the
         * same kind.
         */
        CODE_TAKEN,
        /** 409. The resource already exists. */
        ALREADY_EXISTS,
        /** 409. The resource's state refuses the change: read <code>detail</code>. */
        CONFLICT,
        /**
         * 409. Only a draft takes this; the invoice is issued, paid, void or written off. Correct
         * an issued invoice with a credit note.
         */
        INVOICE_NOT_DRAFT,
        /** 409. Only an issued invoice takes this: finalize the draft first. */
        INVOICE_NOT_FINALIZED,
        /**
         * 409. The customer has an active, trialing or pending subscription: cancel it before
         * archiving the customer.
         */
        CUSTOMER_HAS_LIVE_SUBSCRIPTIONS,
        /** 409. The subscription is cancelled, completed or aborted: it takes no more changes. */
        SUBSCRIPTION_ENDED,
        /**
         * 409. A change is already scheduled, or a plan change awaits payment: revoke it, or let
         * its checkout complete or expire.
         */
        SUBSCRIPTION_CHANGE_PENDING,
        /**
         * 409. The plan has no published version, or the version asked is its draft: publish it (
         * <code>POST /api/v2/plans/{id_or_code}/draft/publish</code>).
         */
        PLAN_NOT_PUBLISHED,
        /** 409. The plan has no draft. */
        NO_DRAFT,
        /** 422. The feature applies per resource and the request names none. */
        RESOURCE_REQUIRED,
        /**
         * 409. The count <code>set</code> is older than the operations kept: later adds are
         * unknown.
         */
        STALE_SET,
        /** 409. A resource type's key is held by another type. */
        KEY_TAKEN,
        /** 409. The customer holds as many stored resources of the type as allowed. */
        RESOURCE_LIMIT_REACHED,
        /**
         * 422. Features counted from one credit unit choose alike what usage past zero in the unit
         * does: the request's choice is not another feature's.
         */
        CREDIT_RULE_DISAGREEMENT,
        /**
         * 422. Usage past zero in a credit unit would be invoiced at no money: it has no overage
         * price and the credit unit no value in its currency. Set either, or deny access at zero.
         */
        CREDIT_OVERAGE_UNPRICED,
        /**
         * 422. Deny access at zero on a limit counted from credits needs the Enterprise edition.
         */
        CREDIT_DENY_NEEDS_ENTERPRISE,
        /**
         * 422. The change cannot take effect at <code>when</code>: an immediate downgrade, a date
         * where only now or the period's end are allowed…
         */
        WHEN_REFUSED,
        /**
         * 402. The provider declined the charge; nothing was charged. <code>detail</code> says why,
         * fit to show the customer. The same payment method fails again: ask for another.
         */
        PAYMENT_DECLINED,
        /** 422. The <code>Idempotency-Key</code> was used with another request: use a new key. */
        IDEMPOTENCY_KEY_REUSED,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> is still running: retry
         * shortly.
         */
        IDEMPOTENCY_REQUEST_IN_PROGRESS,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> was applied but its
         * response was lost. Read the resource for its result.
         */
        IDEMPOTENCY_RESPONSE_LOST,
        /**
         * 409. The first request with this <code>Idempotency-Key</code> was applied, but its
         * response was not kept: it held a secret, or was larger than 512 KB. Read the resource by
         * the problem's <code>id</code> (a secret has a read of its own); it never runs again.
         */
        IDEMPOTENCY_RESPONSE_NOT_KEPT,
        /** 400. The operation moves money and requires an <code>Idempotency-Key</code>. */
        IDEMPOTENCY_KEY_REQUIRED,
        /**
         * 400. <code>Meteroid-Version</code> is not a date from the first version to the latest.
         */
        UNSUPPORTED_VERSION,
        /** 401. The API key is missing, unknown or revoked. */
        UNAUTHORIZED,
        /** 401. The client API's customer token is genuine but expired: mint another. */
        TOKEN_EXPIRED,
        /**
         * 403. The credentials may not do this: a scope, delegated access, an express organization.
         */
        FORBIDDEN,
        /** 403. The feature is not in the organization's plan or edition, or is turned off. */
        FEATURE_NOT_AVAILABLE,
        /** 429. Too many requests: retry after <code>Retry-After</code>. */
        RATE_LIMITED,
        /** 413. The request body is too large. */
        PAYLOAD_TOO_LARGE,
        /** 405. The path does not take this method. */
        METHOD_NOT_ALLOWED,
        /** 415. The body's <code>Content-Type</code> is not one the operation takes. */
        UNSUPPORTED_MEDIA_TYPE,
        /** 503. A service the request needs is unavailable: retry later. */
        UNAVAILABLE,
        /** 501. Not implemented in this deployment. */
        NOT_IMPLEMENTED,
        /**
         * 500. Something failed on Meteroid's side: quote the <code>request_id</code> to support.
         */
        INTERNAL_ERROR,
        /**
         * 500. The write was made, but reading its result back failed: read the resource by the
         * problem's <code>id</code> (when the write named one); a retry with the same <code>
         * Idempotency-Key</code> answers this again and never writes twice.
         */
        WRITTEN_NOT_READ_BACK,
        /** A value this version of the SDK does not know. */
        _UNKNOWN
    }
}
