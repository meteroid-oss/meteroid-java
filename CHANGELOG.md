# Changelog

## [2.8.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.7.0...v2.8.0) (2026-12-22)


### Bug Fixes

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#60](https://github.com/meteroid-oss/meteroid-java/issues/60)) ([3450de9](https://github.com/meteroid-oss/meteroid-java/commit/3450de92aff6fe72df2848302d62707024f27718))

## [2.7.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.6.0...v2.7.0) (2026-12-20)


### Features

* **api:** add `GET /api/v2/customers/{id_or_external_id}/payment-method-options`, `POST /api/v2/customers/{id_or_external_id}/payment-method-setups` ([94a1d8f](https://github.com/meteroid-oss/meteroid-java/commit/94a1d8fb6506b048f0c7fedee69e6a3bf6068788))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#58](https://github.com/meteroid-oss/meteroid-java/issues/58)) ([94a1d8f](https://github.com/meteroid-oss/meteroid-java/commit/94a1d8fb6506b048f0c7fedee69e6a3bf6068788))

## [2.6.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.5.0...v2.6.0) (2026-12-17)


### Features

* **api:** update `POST /api/v2/customers/{id_or_external_id}/portal-token` ([e9a2d1c](https://github.com/meteroid-oss/meteroid-java/commit/e9a2d1c4694fe77d6e12251f98a78679aafa2dd5))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#56](https://github.com/meteroid-oss/meteroid-java/issues/56)) ([e9a2d1c](https://github.com/meteroid-oss/meteroid-java/commit/e9a2d1c4694fe77d6e12251f98a78679aafa2dd5))

## [2.5.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.4.0...v2.5.0) (2026-12-17)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#54](https://github.com/meteroid-oss/meteroid-java/issues/54))
* **api:** `GET /api/v2/webhooks/events`: added `#/components/schemas/InvoiceMarkedUncollectibleEvent` to the `data/items/` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v2/webhooks/events/{id}`: added `#/components/schemas/InvoiceMarkedUncollectibleEvent` to the response body `oneOf` list for the response status `200`

### Features

* **api:** `GET /api/v2/webhooks/events/{id}`: added `#/components/schemas/InvoiceMarkedUncollectibleEvent` to the response body `oneOf` list for the response status `200` ([f74aefc](https://github.com/meteroid-oss/meteroid-java/commit/f74aefc6a56c6a9842ec6d700501b449ae0849e6))
* **api:** `GET /api/v2/webhooks/events`: added `#/components/schemas/InvoiceMarkedUncollectibleEvent` to the `data/items/` response property `oneOf` list for the response status `200` ([f74aefc](https://github.com/meteroid-oss/meteroid-java/commit/f74aefc6a56c6a9842ec6d700501b449ae0849e6))
* **api:** update `GET /api/v2/webhooks/endpoints`, `GET /api/v2/webhooks/endpoints/{id}`, `GET /api/v2/webhooks/events`, `GET /api/v2/webhooks/events/{id}`, `PATCH /api/v2/webhooks/endpoints/{id}` and 3 more ([f74aefc](https://github.com/meteroid-oss/meteroid-java/commit/f74aefc6a56c6a9842ec6d700501b449ae0849e6))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#54](https://github.com/meteroid-oss/meteroid-java/issues/54)) ([f74aefc](https://github.com/meteroid-oss/meteroid-java/commit/f74aefc6a56c6a9842ec6d700501b449ae0849e6))

## [2.4.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.3.0...v2.4.0) (2026-12-17)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#52](https://github.com/meteroid-oss/meteroid-java/issues/52))
* **api:** `DELETE /api/v2/subscriptions/{id_or_external_id}/schedule/{id}`: api path removed without deprecation
* **api:** `GET /api/v2/subscriptions/{id_or_external_id}/phases`: api path removed without deprecation
* **api:** `GET /api/v2/subscriptions/{id_or_external_id}/schedule`: api path removed without deprecation
* **api:** `POST /api/v2/licenses/{id}/offline`: api path removed without deprecation
* **api:** `POST /api/v2/subscriptions/{id_or_external_id}/phases`: api path removed without deprecation
* **api:** `POST /api/v2/subscriptions/{id_or_external_id}/phases/preview`: api path removed without deprecation

### Features

* **api:** `DELETE /api/v2/subscriptions/{id_or_external_id}/schedule/{id}`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** `GET /api/v2/subscriptions/{id_or_external_id}/phases`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** `GET /api/v2/subscriptions/{id_or_external_id}/schedule`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** `POST /api/v2/licenses/{id}/offline`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** `POST /api/v2/subscriptions/{id_or_external_id}/phases/preview`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** `POST /api/v2/subscriptions/{id_or_external_id}/phases`: api path removed without deprecation ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** add `DELETE /api/v2/subscriptions/{id_or_external_id}/scheduled-changes/{id}`, `GET /api/v2/subscriptions/{id_or_external_id}/scheduled-changes`, `GET /api/v2/subscriptions/{id_or_external_id}/timeline`, `POST /api/v2/licenses/{id}/sign-offline`, `POST /api/v2/subscriptions/{id_or_external_id}/timeline` and 1 more ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#52](https://github.com/meteroid-oss/meteroid-java/issues/52)) ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))
* **api:** update the API definitions ([41f2748](https://github.com/meteroid-oss/meteroid-java/commit/41f2748384714b15d201d2709bfb07067a5ad2cc))

## [2.3.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.2.0...v2.3.0) (2026-12-13)


### Bug Fixes

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#50](https://github.com/meteroid-oss/meteroid-java/issues/50)) ([d996983](https://github.com/meteroid-oss/meteroid-java/commit/d9969836f346c1aaf010e9863b615027891de61d))

## [2.2.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.1.0...v2.2.0) (2026-12-11)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#48](https://github.com/meteroid-oss/meteroid-java/issues/48))
* **api:** `GET /api/v2/metrics`: removed the required property `data/items/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/metrics/{id_or_code}`: removed the required property `counts_money` from the response with the `200` status
* **api:** `GET /api/v2/pricing-pages/{family}`: removed the required property `cards/items/price/levels/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/webhooks/events`: added `#/components/schemas/InvoiceFinalizeFailedEvent` to the `data/items/` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricArchivedEvent]/data/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricCreatedEvent]/data/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricUpdatedEvent]/data/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/webhooks/events/{id}`: added `#/components/schemas/InvoiceFinalizeFailedEvent` to the response body `oneOf` list for the response status `200`
* **api:** `GET /api/v2/webhooks/events/{id}`: removed the required property `oneOf[#/components/schemas/MetricArchivedEvent]/data/counts_money` from the response with the `200` status
* **api:** `GET /api/v2/webhooks/events/{id}`: removed the required property `oneOf[#/components/schemas/MetricCreatedEvent]/data/counts_money` from the response with the `200` status
* **api:** 8 more breaking changes

### Features

* **api:** `GET /api/v2/metrics/{id_or_code}`: removed the required property `counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/metrics`: removed the required property `data/items/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/pricing-pages/{family}`: removed the required property `cards/items/price/levels/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events/{id}`: added `#/components/schemas/InvoiceFinalizeFailedEvent` to the response body `oneOf` list for the response status `200` ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events/{id}`: removed the required property `oneOf[#/components/schemas/MetricArchivedEvent]/data/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events/{id}`: removed the required property `oneOf[#/components/schemas/MetricCreatedEvent]/data/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events`: added `#/components/schemas/InvoiceFinalizeFailedEvent` to the `data/items/` response property `oneOf` list for the response status `200` ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricArchivedEvent]/data/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricCreatedEvent]/data/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** `GET /api/v2/webhooks/events`: removed the required property `data/items/oneOf[#/components/schemas/MetricUpdatedEvent]/data/counts_money` from the response with the `200` status ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** 8 more breaking changes ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** update `GET /api/v2/credit-notes`, `GET /api/v2/credit-notes/{id}`, `GET /api/v2/invoices`, `GET /api/v2/invoices/{id}`, `GET /api/v2/metrics` and 55 more ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#48](https://github.com/meteroid-oss/meteroid-java/issues/48)) ([14e8965](https://github.com/meteroid-oss/meteroid-java/commit/14e8965639497a9b4461d36aab1559429e51a9b0))

## [2.1.0](https://github.com/meteroid-oss/meteroid-java/compare/v2.0.0...v2.1.0) (2026-12-11)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#46](https://github.com/meteroid-oss/meteroid-java/issues/46))
* **api:** `POST webhook:metric.archived`: added the new required request property `data/counts_money`
* **api:** `POST webhook:metric.created`: added the new required request property `data/counts_money`
* **api:** `POST webhook:metric.updated`: added the new required request property `data/counts_money`

### Features

* **api:** `POST webhook:metric.archived`: added the new required request property `data/counts_money` ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))
* **api:** `POST webhook:metric.created`: added the new required request property `data/counts_money` ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))
* **api:** `POST webhook:metric.updated`: added the new required request property `data/counts_money` ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))
* **api:** add `DELETE /api/v2/customers/{id_or_external_id}/payment-methods/{id}` ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))
* **api:** update `DELETE /api/v2/plans/{id_or_code}/draft/term`, `DELETE /api/v2/subscriptions/{id_or_external_id}/schedule/{id}`, `GET /api/v2/coupons`, `GET /api/v2/coupons/{id_or_code}`, `GET /api/v2/metrics` and 112 more ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#46](https://github.com/meteroid-oss/meteroid-java/issues/46)) ([c7543b7](https://github.com/meteroid-oss/meteroid-java/commit/c7543b7704de99d5bf03e2b552a0c3a9c0aec4a5))

## [2.0.0](https://github.com/meteroid-oss/meteroid-java/compare/v1.1.0...v2.0.0) (2026-12-09)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#43](https://github.com/meteroid-oss/meteroid-java/issues/43))
* **api:** `POST webhook:invoice.accounting_pdf_generated`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.closed`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.consolidated`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.created`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.finalized`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.paid`: added the new required request property `data/auto_collection`
* **api:** `POST webhook:invoice.voided`: added the new required request property `data/auto_collection`

### Features

* **api:** `POST webhook:invoice.accounting_pdf_generated`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.closed`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.consolidated`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.created`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.finalized`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.paid`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** `POST webhook:invoice.voided`: added the new required request property `data/auto_collection` ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** add `GET /api/v2/dunning-policy`, `GET /api/v2/tenant`, `PATCH /api/v2/dunning-policy`, `PATCH /api/v2/tenant`, `POST /api/v2/credit-notes/{id}/finalize` and 1 more ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** update `GET /api/v2/credit-notes`, `GET /api/v2/credit-notes/{id}`, `GET /api/v2/invoices`, `GET /api/v2/invoices/{id}`, `GET /api/v2/pricing-pages/{family}` and 58 more ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#43](https://github.com/meteroid-oss/meteroid-java/issues/43)) ([12fb637](https://github.com/meteroid-oss/meteroid-java/commit/12fb637f9bcbe0fcf8955a57e543465a3be6519e))

## [1.1.0](https://github.com/meteroid-oss/meteroid-java/compare/v1.0.0...v1.1.0) (2026-12-08)


### Features

* **api:** add `DELETE /api/v2/plans/{id_or_code}/entitlements/{id}`, `GET /api/v2/plans/{id_or_code}/entitlements`, `GET /api/v2/plans/{id_or_code}/entitlements/{id}`, `PATCH /api/v2/plans/{id_or_code}/entitlements/{id}`, `POST /api/v2/events/litellm` and 2 more ([9e84739](https://github.com/meteroid-oss/meteroid-java/commit/9e84739aa349baf3d6fb0e3f18b88bdde390f75d))
* **api:** update `GET /api/v2/coupons`, `GET /api/v2/coupons/{id_or_code}`, `GET /api/v2/pricing-pages/{family}`, `GET /api/v2/test_clock`, `GET /api/v2/webhooks/events` and 12 more ([9e84739](https://github.com/meteroid-oss/meteroid-java/commit/9e84739aa349baf3d6fb0e3f18b88bdde390f75d))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#41](https://github.com/meteroid-oss/meteroid-java/issues/41)) ([9e84739](https://github.com/meteroid-oss/meteroid-java/commit/9e84739aa349baf3d6fb0e3f18b88bdde390f75d))

## [1.0.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.32.0...v1.0.0) (2026-12-07)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#37](https://github.com/meteroid-oss/meteroid-java/issues/37))
* **api:** `DELETE /api/v1/connected-accounts/{id}`: api path removed without deprecation
* **api:** `DELETE /api/v1/credit-units/{id}/prices/{currency}`: api path removed without deprecation
* **api:** `DELETE /api/v1/custom-property-definitions/{id}`: api path removed without deprecation
* **api:** `DELETE /api/v1/customers/{id_or_alias}`: api path removed without deprecation
* **api:** `DELETE /api/v1/entitlements/{entitlement_id}`: api path removed without deprecation
* **api:** `DELETE /api/v1/oauth-apps/{id}`: api path removed without deprecation
* **api:** `DELETE /api/v1/plans/versions/{plan_version_id}/minimum`: api path removed without deprecation
* **api:** `DELETE /api/v1/webhooks/endpoints/{endpoint_id}`: api path removed without deprecation
* **api:** `GET /api/v1/addons`: api path removed without deprecation
* **api:** `GET /api/v1/addons/{addon_id}`: api path removed without deprecation
* **api:** 90 more breaking changes

### Features

* **api:** `DELETE /api/v1/connected-accounts/{id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/credit-units/{id}/prices/{currency}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/custom-property-definitions/{id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/customers/{id_or_alias}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/entitlements/{entitlement_id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/oauth-apps/{id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/plans/versions/{plan_version_id}/minimum`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `DELETE /api/v1/webhooks/endpoints/{endpoint_id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `GET /api/v1/addons/{addon_id}`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** `GET /api/v1/addons`: api path removed without deprecation ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** 90 more breaking changes ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** update SDKs to Meteroid API v2 2026-12-04 ([#37](https://github.com/meteroid-oss/meteroid-java/issues/37)) ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))
* **api:** update the API definitions ([589ead1](https://github.com/meteroid-oss/meteroid-java/commit/589ead196b4f0f25962ce51387432077522461a8))

## [0.32.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.8...v0.32.0) (2026-12-03)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to meteroid 0.1.0 ([#34](https://github.com/meteroid-oss/meteroid-java/issues/34))
* **api:** `GET /api/v1/addons`: added `#/components/schemas/ResetPeriod, subschema #2` to the `data/items/entitlements/items/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/addons/{addon_id}`: added `#/components/schemas/ResetPeriod, subschema #2` to the `entitlements/items/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/customers/{id_or_alias}/budgets`: api path removed without deprecation
* **api:** `GET /api/v1/customers/{id_or_alias}/entitlements`: added `#/components/schemas/AppCountedEffectiveEntitlementValue, #/components/schemas/CreditBalanceEffectiveEntitlementValue, #/components/schemas/NotEntitledEffectiveEntitlementValue` to the `data/items/value` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/entitlements/{entitlement_id}`: added `#/components/schemas/ResetPeriod, subschema #2` to the `value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/features`: the response property `data/items/feature_type` became optional for the status `200`
* **api:** `GET /api/v1/features`: added `#/components/schemas/FeatureType, subschema #2` to the `data/items/feature_type` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/features`: added `#/components/schemas/ResetPeriod, subschema #2` to the `data/items/entitlement/oneOf[#/components/schemas/Entitlement]/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/features/{id_or_code}`: the response property `feature_type` became optional for the status `200`
* **api:** `GET /api/v1/features/{id_or_code}`: added `#/components/schemas/FeatureType, subschema #2` to the `feature_type` response property `oneOf` list for the response status `200`
* **api:** 54 more breaking changes

### Features

* **api:** `GET /api/v1/addons/{addon_id}`: added `#/components/schemas/ResetPeriod, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `entitlements/items/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/addons`: added `#/components/schemas/ResetPeriod, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `data/items/entitlements/items/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/customers/{id_or_alias}/budgets`: api path removed without deprecation ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/customers/{id_or_alias}/entitlements`: added `#/components/schemas/AppCountedEffectiveEntitlementValue, #/components/schemas/CreditBalanceEffectiveEntitlementValue, #/components/schemas/NotEntitledEffectiveEntitlementValue` to the `data/items/value` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/entitlements/{entitlement_id}`: added `#/components/schemas/ResetPeriod, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/features/{id_or_code}`: added `#/components/schemas/FeatureType, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `feature_type` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/features/{id_or_code}`: the response property `feature_type` became optional for the status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/features`: added `#/components/schemas/FeatureType, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `data/items/feature_type` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/features`: added `#/components/schemas/ResetPeriod, subschema [#2](https://github.com/meteroid-oss/meteroid-java/issues/2)` to the `data/items/entitlement/oneOf[#/components/schemas/Entitlement]/value/oneOf[#/components/schemas/MeteredEntitlementValue]/reset_period` response property `oneOf` list for the response status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** `GET /api/v1/features`: the response property `data/items/feature_type` became optional for the status `200` ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** 54 more breaking changes ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** update `DELETE /api/v1/connected-accounts/{id}` and 6967 more ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))
* **api:** update SDKs to meteroid 0.1.0 ([#34](https://github.com/meteroid-oss/meteroid-java/issues/34)) ([8f6872f](https://github.com/meteroid-oss/meteroid-java/commit/8f6872fcb842332cccb1fb69db0fa375071e99c5))

## [0.31.8](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.7...v0.31.8) (2026-11-25)


### Features

* **api:** update `GET /api/v1/licenses`, `GET /api/v1/licenses/{license_id}`, `POST /api/v1/licenses`, `POST /api/v1/licenses/{license_id}/revoke` ([606ebc2](https://github.com/meteroid-oss/meteroid-java/commit/606ebc21286c752e32caadd2ad5352a9ed8fcdce))
* **api:** update SDKs to meteroid 0.1.0 ([#31](https://github.com/meteroid-oss/meteroid-java/issues/31)) ([606ebc2](https://github.com/meteroid-oss/meteroid-java/commit/606ebc21286c752e32caadd2ad5352a9ed8fcdce))

## [0.31.7](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.6...v0.31.7) (2026-11-23)


### Features

* **api:** add `POST /api/v1/events/{event_id}/amend`, `POST /api/v1/events/{event_id}/void` ([62de460](https://github.com/meteroid-oss/meteroid-java/commit/62de46094f20bbc4c7402c6269f353a20c345372))
* **api:** update `GET /api/v1/invoices`, `GET /api/v1/invoices/{invoice_id}`, `PATCH /api/v1/invoices/{invoice_id}/custom-properties`, `POST /api/v1/invoices/{invoice_id}/refresh` ([62de460](https://github.com/meteroid-oss/meteroid-java/commit/62de46094f20bbc4c7402c6269f353a20c345372))
* **api:** update SDKs to meteroid 0.1.0 ([#29](https://github.com/meteroid-oss/meteroid-java/issues/29)) ([62de460](https://github.com/meteroid-oss/meteroid-java/commit/62de46094f20bbc4c7402c6269f353a20c345372))

## [0.31.6](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.5...v0.31.6) (2026-11-22)


### Features

* **api:** update `GET /api/v1/subscriptions/{subscription_id}`, `PATCH /api/v1/subscriptions/{subscription_id}`, `POST /api/v1/subscriptions`, `POST /api/v1/subscriptions/{subscription_id}/cancel` ([a4730cd](https://github.com/meteroid-oss/meteroid-java/commit/a4730cdd8b4ee3d567f78d661aeb58118e6eaa51))
* **api:** update SDKs to meteroid 0.1.0 ([#27](https://github.com/meteroid-oss/meteroid-java/issues/27)) ([a4730cd](https://github.com/meteroid-oss/meteroid-java/commit/a4730cdd8b4ee3d567f78d661aeb58118e6eaa51))

## [0.31.5](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.4...v0.31.5) (2026-11-22)


### Features

* **api:** add `POST /api/v1/invoices/{invoice_id}/mark-paid`, `POST /api/v1/invoices/{invoice_id}/mark-uncollectible`, `POST /api/v1/invoices/{invoice_id}/payments`, `POST /api/v1/invoices/{invoice_id}/payments/{transaction_id}/reverse` ([bed6873](https://github.com/meteroid-oss/meteroid-java/commit/bed6873b4d471a30a7ec2e31e9a1cd8f441f70c6))
* **api:** update `GET /api/v1/credit-notes`, `GET /api/v1/credit-notes/{credit_note_id}`, `GET /api/v1/invoices`, `GET /api/v1/invoices/{invoice_id}`, `GET /api/v1/metrics/{metric_id}` and 11 more ([bed6873](https://github.com/meteroid-oss/meteroid-java/commit/bed6873b4d471a30a7ec2e31e9a1cd8f441f70c6))
* **api:** update SDKs to meteroid 0.1.0 ([#25](https://github.com/meteroid-oss/meteroid-java/issues/25)) ([bed6873](https://github.com/meteroid-oss/meteroid-java/commit/bed6873b4d471a30a7ec2e31e9a1cd8f441f70c6))

## [0.31.4](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.3...v0.31.4) (2026-11-13)


### Features

* **api:** update `GET /api/v1/licenses`, `GET /api/v1/licenses/{license_id}`, `POST /api/v1/licenses`, `POST /api/v1/licenses/{license_id}/revoke` ([d4922d2](https://github.com/meteroid-oss/meteroid-java/commit/d4922d23ee7f6252e7c0ae8fc4254085325cd9dd))
* **api:** update SDKs to meteroid 0.1.0 ([#23](https://github.com/meteroid-oss/meteroid-java/issues/23)) ([d4922d2](https://github.com/meteroid-oss/meteroid-java/commit/d4922d23ee7f6252e7c0ae8fc4254085325cd9dd))

## [0.31.3](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.2...v0.31.3) (2026-11-06)


### Features

* **api:** update `GET /api/v1/usage/customer/{customer_id}/costs`, `GET /api/v1/usage/customer/{customer_id}/events`, `GET /api/v1/usage/subscription/{subscription_id}/costs`, `GET /api/v1/usage/subscription/{subscription_id}/events`, `POST webhook:payment.failed` and 5 more ([e843295](https://github.com/meteroid-oss/meteroid-java/commit/e843295f612d7d3568280d9cb5760016cc83f6d0))
* **api:** update SDKs to meteroid 0.1.0 ([#21](https://github.com/meteroid-oss/meteroid-java/issues/21)) ([e843295](https://github.com/meteroid-oss/meteroid-java/commit/e843295f612d7d3568280d9cb5760016cc83f6d0))

## [0.31.2](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.1...v0.31.2) (2026-11-05)


### Features

* **api:** update `PATCH /api/v1/customers/{id_or_alias}/budgets/{budget_id}`, `PATCH /api/v1/customers/{id_or_alias}/wallets/{currency}`, `POST /api/v1/customers/{id_or_alias}/budgets`, `PUT /api/v1/plans/versions/{plan_version_id}/minimum`, `PUT /api/v1/plans/{plan_id}` ([edd3ce5](https://github.com/meteroid-oss/meteroid-java/commit/edd3ce58604dc47a1f630c20533544bc639e8db6))
* **api:** update SDKs to meteroid 0.1.0 ([#19](https://github.com/meteroid-oss/meteroid-java/issues/19)) ([edd3ce5](https://github.com/meteroid-oss/meteroid-java/commit/edd3ce58604dc47a1f630c20533544bc639e8db6))

## [0.31.1](https://github.com/meteroid-oss/meteroid-java/compare/v0.31.0...v0.31.1) (2026-10-30)


### Features

* **api:** add `GET /api/v1/licenses`, `GET /api/v1/licenses/{license_id}`, `GET /api/v1/licenses/{license_id}/activation-code`, `GET /api/v1/licensing/signing-keys`, `POST /api/v1/licenses` and 2 more ([a15284b](https://github.com/meteroid-oss/meteroid-java/commit/a15284b1705fb97ed0fd58b4be3696d87baf3025))
* **api:** update `GET /api/v1/plans`, `GET /api/v1/plans/{plan_id}`, `PATCH /api/v1/plans/{plan_id}`, `POST /api/v1/custom-property-definitions`, `POST /api/v1/plans` and 3 more ([a15284b](https://github.com/meteroid-oss/meteroid-java/commit/a15284b1705fb97ed0fd58b4be3696d87baf3025))
* **api:** update SDKs to meteroid 0.1.0 ([#17](https://github.com/meteroid-oss/meteroid-java/issues/17)) ([a15284b](https://github.com/meteroid-oss/meteroid-java/commit/a15284b1705fb97ed0fd58b4be3696d87baf3025))

## [0.31.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.30.1...v0.31.0) (2026-10-28)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to meteroid 0.1.0 ([#15](https://github.com/meteroid-oss/meteroid-java/issues/15))
* **api:** `GET /api/v1/coupons`: added `#/components/schemas/CreditDiscount` to the `data/items/discount` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/coupons/{coupon_id}`: added `#/components/schemas/CreditDiscount` to the `discount` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/plans`: added `#/components/schemas/CreditPlanFee` to the `data/items/price_components/items/fee/oneOf[#/components/schemas/Fee]/` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/plans/{plan_id}`: added `#/components/schemas/CreditPlanFee` to the `price_components/items/fee/oneOf[#/components/schemas/Fee]/` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/products`: added `#/components/schemas/CreditFeeStructure` to the `data/items/fee_structure` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/products/{product_id}`: added `#/components/schemas/CreditFeeStructure` to the `fee_structure` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditDiscount` to the `applied_coupons/items/coupon/discount` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditFee` to the `add_ons/items/fee` response property `oneOf` list for the response status `200`
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditFee` to the `components/items/fee` response property `oneOf` list for the response status `200`
* **api:** `PATCH /api/v1/coupons/{coupon_id}`: added the new required request property `discount/oneOf[#/components/schemas/CouponDiscount]/oneOf[#/components/schemas/FixedDiscount]/type`
* **api:** 90 more breaking changes

### Features

* **api:** `GET /api/v1/coupons/{coupon_id}`: added `#/components/schemas/CreditDiscount` to the `discount` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/coupons`: added `#/components/schemas/CreditDiscount` to the `data/items/discount` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/plans/{plan_id}`: added `#/components/schemas/CreditPlanFee` to the `price_components/items/fee/oneOf[#/components/schemas/Fee]/` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/plans`: added `#/components/schemas/CreditPlanFee` to the `data/items/price_components/items/fee/oneOf[#/components/schemas/Fee]/` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/products/{product_id}`: added `#/components/schemas/CreditFeeStructure` to the `fee_structure` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/products`: added `#/components/schemas/CreditFeeStructure` to the `data/items/fee_structure` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditDiscount` to the `applied_coupons/items/coupon/discount` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditFee` to the `add_ons/items/fee` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `GET /api/v1/subscriptions/{subscription_id}`: added `#/components/schemas/CreditFee` to the `components/items/fee` response property `oneOf` list for the response status `200` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** `PATCH /api/v1/coupons/{coupon_id}`: added the new required request property `discount/oneOf[#/components/schemas/CouponDiscount]/oneOf[#/components/schemas/FixedDiscount]/type` ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** 90 more breaking changes ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** update SDKs to meteroid 0.1.0 ([#15](https://github.com/meteroid-oss/meteroid-java/issues/15)) ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))
* **api:** update the API definitions ([85c2348](https://github.com/meteroid-oss/meteroid-java/commit/85c23480c8ea2b9cacc74d0ab91ad5046035945a))

## [0.30.1](https://github.com/meteroid-oss/meteroid-java/compare/v0.30.0...v0.30.1) (2026-10-16)


### Bug Fixes

* **api:** update SDKs to meteroid 0.1.0 ([#13](https://github.com/meteroid-oss/meteroid-java/issues/13)) ([0f3969a](https://github.com/meteroid-oss/meteroid-java/commit/0f3969a45602afde06e17069265bcc47a2a98284))

## [0.30.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.29.0...v0.30.0) (2026-10-09)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to meteroid 0.1.0 ([#11](https://github.com/meteroid-oss/meteroid-java/issues/11))
* **api:** `POST /api/v1/events/ingest`: the `events/items/timestamp` request property `type/format` changed from `string` to `string, null/date-time`

### Features

* **api:** `POST /api/v1/events/ingest`: the `events/items/timestamp` request property `type/format` changed from `string` to `string, null/date-time` ([9dc3820](https://github.com/meteroid-oss/meteroid-java/commit/9dc38204efd508ca39e31ae63f32fc6364841b1c))
* **api:** add `DELETE /api/v1/webhooks/endpoints/{endpoint_id}` ([9dc3820](https://github.com/meteroid-oss/meteroid-java/commit/9dc38204efd508ca39e31ae63f32fc6364841b1c))
* **api:** update `GET /api/v1/plans` and 1029 more ([9dc3820](https://github.com/meteroid-oss/meteroid-java/commit/9dc38204efd508ca39e31ae63f32fc6364841b1c))
* **api:** update SDKs to meteroid 0.1.0 ([#11](https://github.com/meteroid-oss/meteroid-java/issues/11)) ([9dc3820](https://github.com/meteroid-oss/meteroid-java/commit/9dc38204efd508ca39e31ae63f32fc6364841b1c))

## [0.29.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.28.0...v0.29.0) (2026-10-08)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to meteroid 0.1.0 ([#9](https://github.com/meteroid-oss/meteroid-java/issues/9))

### Features

* **api:** update SDKs to meteroid 0.1.0 ([#9](https://github.com/meteroid-oss/meteroid-java/issues/9)) ([0fdc3a3](https://github.com/meteroid-oss/meteroid-java/commit/0fdc3a348183a87ca1e8431cc72ede67fd8c42f4))

## [0.28.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.27.1...v0.28.0) (2026-10-07)


### ⚠ BREAKING CHANGES

* **api:** update SDKs to meteroid 0.1.0 ([#7](https://github.com/meteroid-oss/meteroid-java/issues/7))

### Features

* **api:** update SDKs to meteroid 0.1.0 ([#7](https://github.com/meteroid-oss/meteroid-java/issues/7)) ([822b081](https://github.com/meteroid-oss/meteroid-java/commit/822b081fc714b1b725fe67b3db6aecfcf8cf53d1))

## [0.27.1](https://github.com/meteroid-oss/meteroid-java/compare/v0.27.0...v0.27.1) (2026-10-06)


### Bug Fixes

* **api:** update SDKs to meteroid 0.1.0 ([#3](https://github.com/meteroid-oss/meteroid-java/issues/3)) ([c5162f9](https://github.com/meteroid-oss/meteroid-java/commit/c5162f9855cc5e98e8181756f16814001abb1957))

## [0.27.0](https://github.com/meteroid-oss/meteroid-java/compare/v0.1.0...v0.27.0) (2026-10-06)


### Features

* **api:** update SDKs to meteroid 0.1.0 ([#1](https://github.com/meteroid-oss/meteroid-java/issues/1)) ([b71917e](https://github.com/meteroid-oss/meteroid-java/commit/b71917e260474330cccc755ef6167ecc0bd01b67))
