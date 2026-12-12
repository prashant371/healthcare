# HomeCure Platform - Delivery Plan

## Milestone 0 - Repository and product foundation
- Preserve existing static website.
- Add Android, backend, admin and infrastructure project roots.
- Document service catalogue, roles, workflows and API conventions.
- Agree branch/PR workflow and local development instructions.

## Milestone 1 - Backend foundation
- Spring Boot application, health endpoint, configuration profiles.
- PostgreSQL Docker Compose setup.
- Flyway baseline and common error/response format.
- OpenAPI documentation and backend test setup.
- CI build and test workflow.

## Milestone 2 - Identity and onboarding
- Customer and provider account creation.
- OTP provider abstraction (mock only in local profile).
- Access/refresh token lifecycle and logout/revocation.
- Role-based and object-level authorization.
- Provider documents, capabilities and Admin verification.

## Milestone 3 - Catalogue and customer experience
- Admin-managed service catalogue and pricing.
- Customer profile, beneficiary/patient details and addresses.
- Search/browse services.
- Booking request creation and booking history.

## Milestone 4 - Provider experience and assignment
- Provider availability and service coverage.
- Hard eligibility filters and ranked recommendations.
- Admin manual assignment/reassignment.
- Provider accept/reject and assignment expiry.
- Booking status history and customer notifications.

## Milestone 5 - Service delivery and equipment rental
- Start/completion workflow and service verification.
- Separate equipment inventory/rental lifecycle.
- Delivery, installation, pickup and return management.
- Cancellation, refunds, disputes and support.

## Milestone 6 - Finance
- Online gateway adapter and server-side webhook verification.
- Authorized admin cash collection and receipts.
- Commission and immutable ledger.
- Provider subscription plans and subscription lifecycle.
- Reconciliation and settlement reports.

## Milestone 7 - Communication and operations
- Booking-scoped chat.
- Push notifications and realtime events.
- Masked telephony integration when provider account is approved.
- Admin dashboard, audit trail and operational reports.

## Milestone 8 - Hardening and release
- Automated unit, integration and API contract tests.
- Android UI and device testing.
- Security and authorization review.
- Staging acceptance, backups, monitoring and incident runbooks.
- Production credentials, payment/OTP/telephony onboarding and Play release preparation.

## Completion rule
Do not label the product 100% complete until all agreed acceptance criteria pass in staging and production-specific dependencies are configured and verified. A UI connected to mock data is not a completed feature.
