// this file is @generated
package com.meteroid.api;

import com.meteroid.ApiResponse;
import com.meteroid.RequestOptions;
import com.meteroid.internal.MeteroidHttpClient;
import com.meteroid.internal.Utils;
import com.meteroid.models.CheckCoupon;
import com.meteroid.models.Coupon;
import com.meteroid.models.CouponCheck;
import com.meteroid.models.CouponList;
import com.meteroid.models.CouponStatus;
import com.meteroid.models.CreateCoupon;
import com.meteroid.models.Order;
import com.meteroid.models.UpdateCoupon;

import okhttp3.Headers;
import okhttp3.HttpUrl;

import java.util.List;
import java.util.Objects;

/**
 * The {@code coupons} operations, blocking. {@link #withRawResponse()} has the same methods
 * returning the status and headers along with the body.
 */
public final class Coupons {
    private final MeteroidHttpClient client;
    private final WithRawResponse withRawResponse;

    /**
     * The operations, sending through {@code client}.
     *
     * @param client the HTTP client of the SDK
     */
    public Coupons(MeteroidHttpClient client) {
        this.client = client;
        this.withRawResponse = new WithRawResponse();
    }

    /**
     * The same operations, returning the status and headers along with the body.
     *
     * @return the operations
     */
    public WithRawResponse withRawResponse() {
        return withRawResponse;
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @return the page: the response body, its items and the way to the next pages
     */
    public CouponsListPage list() {
        return list(CouponsListOptions.none(), RequestOptions.none());
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param options the optional parameters
     * @return the page: the response body, its items and the way to the next pages
     */
    public CouponsListPage list(final CouponsListOptions options) {
        return list(options, RequestOptions.none());
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CouponsListPage list(final RequestOptions requestOptions) {
        return list(CouponsListOptions.none(), requestOptions);
    }

    /**
     * List coupons
     *
     * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor: every
     * coupon not archived, or those of <code>status</code>.
     *
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the page: the response body, its items and the way to the next pages
     */
    public CouponsListPage list(
            final CouponsListOptions options, final RequestOptions requestOptions) {
        return pageOfList(exchangeList(options, requestOptions).send(), options, requestOptions);
    }

    MeteroidHttpClient.Exchange<CouponList> exchangeList(
            final CouponsListOptions options, final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        HttpUrl.Builder url = client.newUrlBuilder().addPathSegments("api/v2/coupons");
        List<CouponStatus> value1 = options.status().orElse(null);
        if (value1 != null) {
            Utils.addExplodedQueryParameter(url, "status", value1);
        }
        Boolean value2 = options.includeArchived().orElse(null);
        if (value2 != null) {
            url.addQueryParameter("include_archived", Utils.serializeQueryParam(value2));
        }
        Integer value3 = options.limit().orElse(null);
        if (value3 != null) {
            url.addQueryParameter("limit", Utils.serializeQueryParam(value3));
        }
        String value4 = options.after().orElse(null);
        if (value4 != null) {
            url.addQueryParameter("after", value4);
        }
        Order value5 = options.order().orElse(null);
        if (value5 != null) {
            url.addQueryParameter("order", Utils.serializeQueryParam(value5));
        }
        return client.call("GET", url.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(CouponList.class);
    }

    private CouponsListPage pageOfList(
            CouponList response,
            final CouponsListOptions options,
            final RequestOptions requestOptions) {
        List<Coupon> items = itemsOfList(response);
        String next = nextOfList(response, items, options.after().orElse(null));
        return new CouponsListPage(
                response,
                items,
                next == null
                        ? null
                        : () -> list(options.toBuilder().after(next).build(), requestOptions));
    }

    static List<Coupon> itemsOfList(CouponList response) {
        return Utils.optional(response.data()).orElse(List.of());
    }

    /** The parameter of the page after {@code response}, null after the last one. */
    static String nextOfList(CouponList response, List<Coupon> items, String current) {
        if (items.isEmpty() || !Utils.optional(response.hasMore()).orElse(true)) {
            return null;
        }
        String next = Utils.optional(response.nextCursor()).map(Object::toString).orElse(null);
        return next == null || next.isEmpty() || next.equals(current) ? null : next;
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @return the response body
     */
    public Coupon create(final CreateCoupon createCoupon) {
        return create(createCoupon, CouponsCreateOptions.none(), RequestOptions.none());
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param options the optional parameters
     * @return the response body
     */
    public Coupon create(final CreateCoupon createCoupon, final CouponsCreateOptions options) {
        return create(createCoupon, options, RequestOptions.none());
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon create(final CreateCoupon createCoupon, final RequestOptions requestOptions) {
        return create(createCoupon, CouponsCreateOptions.none(), requestOptions);
    }

    /**
     * Create a coupon
     *
     * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional credit) or
     * a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring case, is
     * refused (<code>409 code_taken</code>). Promotional credit takes no duration and is never
     * <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>reusable
     * </code> when it gives credit.
     *
     * @param createCoupon the request body
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon create(
            final CreateCoupon createCoupon,
            final CouponsCreateOptions options,
            final RequestOptions requestOptions) {
        return exchangeCreate(createCoupon, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeCreate(
            final CreateCoupon createCoupon,
            final CouponsCreateOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(options, "options");
        Objects.requireNonNull(createCoupon, "body");
        HttpUrl url = client.newUrlBuilder().addPathSegments("api/v2/coupons").build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .json(createCoupon)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Get a coupon
     *
     * <p>By id, or by code: the live coupon of that code, else the newest archived one.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Coupon retrieve(final String idOrCode) {
        return retrieve(idOrCode, RequestOptions.none());
    }

    /**
     * Get a coupon
     *
     * <p>By id, or by code: the live coupon of that code, else the newest archived one.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon retrieve(final String idOrCode, final RequestOptions requestOptions) {
        return exchangeRetrieve(idOrCode, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeRetrieve(
            final String idOrCode, final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("GET", url)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Update a coupon
     *
     * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never change,
     * nor does what a coupon gives: a discount of its own (changed, it reaches later redemptions
     * only, and is refused while an open quote offers the coupon) or a catalog offer (another
     * reaches later redemptions only).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCoupon the request body
     * @return the response body
     */
    public Coupon update(final String idOrCode, final UpdateCoupon updateCoupon) {
        return update(idOrCode, updateCoupon, RequestOptions.none());
    }

    /**
     * Update a coupon
     *
     * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never change,
     * nor does what a coupon gives: a discount of its own (changed, it reaches later redemptions
     * only, and is refused while an open quote offers the coupon) or a catalog offer (another
     * reaches later redemptions only).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param updateCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon update(
            final String idOrCode,
            final UpdateCoupon updateCoupon,
            final RequestOptions requestOptions) {
        return exchangeUpdate(idOrCode, updateCoupon, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeUpdate(
            final String idOrCode,
            final UpdateCoupon updateCoupon,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(updateCoupon, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .build();
        return client.call("PATCH", url)
                .json(updateCoupon)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Coupon archive(final String idOrCode) {
        return archive(idOrCode, CouponsArchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Coupon archive(final String idOrCode, final CouponsArchiveOptions options) {
        return archive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon archive(final String idOrCode, final RequestOptions requestOptions) {
        return archive(idOrCode, CouponsArchiveOptions.none(), requestOptions);
    }

    /**
     * Archive a coupon
     *
     * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions keep
     * what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon archive(
            final String idOrCode,
            final CouponsArchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeArchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeArchive(
            final String idOrCode,
            final CouponsArchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("archive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Check a code
     *
     * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
     * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
     * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
     * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
     * </code>, <code>not_found</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param checkCoupon the request body
     * @return the response body
     */
    public CouponCheck check(final String idOrCode, final CheckCoupon checkCoupon) {
        return check(idOrCode, checkCoupon, RequestOptions.none());
    }

    /**
     * Check a code
     *
     * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
     * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
     * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
     * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
     * </code>, <code>not_found</code>).
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param checkCoupon the request body
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public CouponCheck check(
            final String idOrCode,
            final CheckCoupon checkCoupon,
            final RequestOptions requestOptions) {
        return exchangeCheck(idOrCode, checkCoupon, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<CouponCheck> exchangeCheck(
            final String idOrCode,
            final CheckCoupon checkCoupon,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(checkCoupon, "body");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("check")
                        .build();
        return client.call("POST", url)
                .json(checkCoupon)
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(CouponCheck.class);
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Coupon disable(final String idOrCode) {
        return disable(idOrCode, CouponsDisableOptions.none(), RequestOptions.none());
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Coupon disable(final String idOrCode, final CouponsDisableOptions options) {
        return disable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon disable(final String idOrCode, final RequestOptions requestOptions) {
        return disable(idOrCode, CouponsDisableOptions.none(), requestOptions);
    }

    /**
     * Disable a coupon
     *
     * <p>Not redeemable until enabled again; its redemptions keep what they were given.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon disable(
            final String idOrCode,
            final CouponsDisableOptions options,
            final RequestOptions requestOptions) {
        return exchangeDisable(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeDisable(
            final String idOrCode,
            final CouponsDisableOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("disable")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Coupon enable(final String idOrCode) {
        return enable(idOrCode, CouponsEnableOptions.none(), RequestOptions.none());
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Coupon enable(final String idOrCode, final CouponsEnableOptions options) {
        return enable(idOrCode, options, RequestOptions.none());
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon enable(final String idOrCode, final RequestOptions requestOptions) {
        return enable(idOrCode, CouponsEnableOptions.none(), requestOptions);
    }

    /**
     * Enable a coupon
     *
     * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled coupon
     * changes nothing.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon enable(
            final String idOrCode,
            final CouponsEnableOptions options,
            final RequestOptions requestOptions) {
        return exchangeEnable(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeEnable(
            final String idOrCode,
            final CouponsEnableOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("enable")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @return the response body
     */
    public Coupon unarchive(final String idOrCode) {
        return unarchive(idOrCode, CouponsUnarchiveOptions.none(), RequestOptions.none());
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @return the response body
     */
    public Coupon unarchive(final String idOrCode, final CouponsUnarchiveOptions options) {
        return unarchive(idOrCode, options, RequestOptions.none());
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon unarchive(final String idOrCode, final RequestOptions requestOptions) {
        return unarchive(idOrCode, CouponsUnarchiveOptions.none(), requestOptions);
    }

    /**
     * Unarchive a coupon
     *
     * <p>Refused while a live coupon holds its code.
     *
     * @param idOrCode the {@code id_or_code} path parameter
     * @param options the optional parameters
     * @param requestOptions headers, timeout and retries of this call
     * @return the response body
     */
    public Coupon unarchive(
            final String idOrCode,
            final CouponsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        return exchangeUnarchive(idOrCode, options, requestOptions).send();
    }

    MeteroidHttpClient.Exchange<Coupon> exchangeUnarchive(
            final String idOrCode,
            final CouponsUnarchiveOptions options,
            final RequestOptions requestOptions) {
        Objects.requireNonNull(idOrCode, "id_or_code");
        Objects.requireNonNull(options, "options");
        HttpUrl url =
                client.newUrlBuilder()
                        .addPathSegments("api/v2/coupons")
                        .addPathSegment(Utils.pathSegment("id_or_code", idOrCode))
                        .addPathSegments("unarchive")
                        .build();
        Headers.Builder headers = new Headers.Builder();
        String header1 = options.idempotencyKey().orElse(null);
        if (header1 != null) {
            headers.set("Idempotency-Key", Utils.serializeQueryParam(header1));
        }
        return client.call("POST", url)
                .headers(headers.build())
                .errors(
                        com.meteroid.models.Problem.class,
                        "400",
                        "401",
                        "403",
                        "404",
                        "409",
                        "422",
                        "429",
                        "500",
                        "503")
                .options(requestOptions)
                .returning(Coupon.class);
    }

    /** The operations, returning the status and headers along with the body. */
    public final class WithRawResponse {
        private WithRawResponse() {}

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @return the status, headers and page
         */
        public ApiResponse<CouponsListPage> list() {
            return list(CouponsListOptions.none(), RequestOptions.none());
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param options the optional parameters
         * @return the status, headers and page
         */
        public ApiResponse<CouponsListPage> list(final CouponsListOptions options) {
            return list(options, RequestOptions.none());
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CouponsListPage> list(final RequestOptions requestOptions) {
            return list(CouponsListOptions.none(), requestOptions);
        }

        /**
         * List coupons
         *
         * <p>The tenant's coupons newest first unless <code>order=asc</code>, paged by cursor:
         * every coupon not archived, or those of <code>status</code>.
         *
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and page
         */
        public ApiResponse<CouponsListPage> list(
                final CouponsListOptions options, final RequestOptions requestOptions) {
            ApiResponse<CouponList> response = exchangeList(options, requestOptions).sendRaw();
            return new ApiResponse<>(
                    response.statusCode(),
                    response.headers(),
                    pageOfList(response.body(), options, requestOptions));
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> create(final CreateCoupon createCoupon) {
            return create(createCoupon, CouponsCreateOptions.none(), RequestOptions.none());
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> create(
                final CreateCoupon createCoupon, final CouponsCreateOptions options) {
            return create(createCoupon, options, RequestOptions.none());
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> create(
                final CreateCoupon createCoupon, final RequestOptions requestOptions) {
            return create(createCoupon, CouponsCreateOptions.none(), requestOptions);
        }

        /**
         * Create a coupon
         *
         * <p>Creates an enabled coupon giving either a <code>discount</code> (or promotional
         * credit) or a catalog <code>offer</code>, never both. A code a live coupon holds, ignoring
         * case, is refused (<code>409 code_taken</code>). Promotional credit takes no duration and
         * is never <code>reusable</code>; an offer takes no duration or add-ons, and is not <code>
         * reusable</code> when it gives credit.
         *
         * @param createCoupon the request body
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> create(
                final CreateCoupon createCoupon,
                final CouponsCreateOptions options,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeCreate(createCoupon, options, requestOptions).sendRaw();
        }

        /**
         * Get a coupon
         *
         * <p>By id, or by code: the live coupon of that code, else the newest archived one.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> retrieve(final String idOrCode) {
            return retrieve(idOrCode, RequestOptions.none());
        }

        /**
         * Get a coupon
         *
         * <p>By id, or by code: the live coupon of that code, else the newest archived one.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> retrieve(
                final String idOrCode, final RequestOptions requestOptions) {
            return Coupons.this.exchangeRetrieve(idOrCode, requestOptions).sendRaw();
        }

        /**
         * Update a coupon
         *
         * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never
         * change, nor does what a coupon gives: a discount of its own (changed, it reaches later
         * redemptions only, and is refused while an open quote offers the coupon) or a catalog
         * offer (another reaches later redemptions only).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCoupon the request body
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> update(final String idOrCode, final UpdateCoupon updateCoupon) {
            return update(idOrCode, updateCoupon, RequestOptions.none());
        }

        /**
         * Update a coupon
         *
         * <p>A JSON merge patch. The code, the redemption limit and <code>reusable</code> never
         * change, nor does what a coupon gives: a discount of its own (changed, it reaches later
         * redemptions only, and is refused while an open quote offers the coupon) or a catalog
         * offer (another reaches later redemptions only).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param updateCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> update(
                final String idOrCode,
                final UpdateCoupon updateCoupon,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeUpdate(idOrCode, updateCoupon, requestOptions).sendRaw();
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> archive(final String idOrCode) {
            return archive(idOrCode, CouponsArchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> archive(
                final String idOrCode, final CouponsArchiveOptions options) {
            return archive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> archive(
                final String idOrCode, final RequestOptions requestOptions) {
            return archive(idOrCode, CouponsArchiveOptions.none(), requestOptions);
        }

        /**
         * Archive a coupon
         *
         * <p>It can no longer be redeemed, and its code is free for a new coupon; its redemptions
         * keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> archive(
                final String idOrCode,
                final CouponsArchiveOptions options,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeArchive(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Check a code
         *
         * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
         * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
         * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
         * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
         * </code>, <code>not_found</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param checkCoupon the request body
         * @return the status, headers and body
         */
        public ApiResponse<CouponCheck> check(
                final String idOrCode, final CheckCoupon checkCoupon) {
            return check(idOrCode, checkCoupon, RequestOptions.none());
        }

        /**
         * Check a code
         *
         * <p>Whether the code would be redeemed now, and what it would give; nothing is written or
         * held. Checked on a running <code>subscription</code>, a new subscription of a <code>plan
         * </code>, or the code alone, with the <code>customer</code>'s eligibility if sent. Always
         * <code>200</code> for a well-formed request, even for an unknown code (<code>valid: false
         * </code>, <code>not_found</code>).
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param checkCoupon the request body
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<CouponCheck> check(
                final String idOrCode,
                final CheckCoupon checkCoupon,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeCheck(idOrCode, checkCoupon, requestOptions).sendRaw();
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> disable(final String idOrCode) {
            return disable(idOrCode, CouponsDisableOptions.none(), RequestOptions.none());
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> disable(
                final String idOrCode, final CouponsDisableOptions options) {
            return disable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> disable(
                final String idOrCode, final RequestOptions requestOptions) {
            return disable(idOrCode, CouponsDisableOptions.none(), requestOptions);
        }

        /**
         * Disable a coupon
         *
         * <p>Not redeemable until enabled again; its redemptions keep what they were given.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> disable(
                final String idOrCode,
                final CouponsDisableOptions options,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeDisable(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> enable(final String idOrCode) {
            return enable(idOrCode, CouponsEnableOptions.none(), RequestOptions.none());
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> enable(
                final String idOrCode, final CouponsEnableOptions options) {
            return enable(idOrCode, options, RequestOptions.none());
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> enable(
                final String idOrCode, final RequestOptions requestOptions) {
            return enable(idOrCode, CouponsEnableOptions.none(), requestOptions);
        }

        /**
         * Enable a coupon
         *
         * <p>Redeemable again, unless it is expired, used up or archived. Enabling an enabled
         * coupon changes nothing.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> enable(
                final String idOrCode,
                final CouponsEnableOptions options,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeEnable(idOrCode, options, requestOptions).sendRaw();
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> unarchive(final String idOrCode) {
            return unarchive(idOrCode, CouponsUnarchiveOptions.none(), RequestOptions.none());
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> unarchive(
                final String idOrCode, final CouponsUnarchiveOptions options) {
            return unarchive(idOrCode, options, RequestOptions.none());
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> unarchive(
                final String idOrCode, final RequestOptions requestOptions) {
            return unarchive(idOrCode, CouponsUnarchiveOptions.none(), requestOptions);
        }

        /**
         * Unarchive a coupon
         *
         * <p>Refused while a live coupon holds its code.
         *
         * @param idOrCode the {@code id_or_code} path parameter
         * @param options the optional parameters
         * @param requestOptions headers, timeout and retries of this call
         * @return the status, headers and body
         */
        public ApiResponse<Coupon> unarchive(
                final String idOrCode,
                final CouponsUnarchiveOptions options,
                final RequestOptions requestOptions) {
            return Coupons.this.exchangeUnarchive(idOrCode, options, requestOptions).sendRaw();
        }
    }
}
