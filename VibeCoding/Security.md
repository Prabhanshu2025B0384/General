# SECURITY_AGENT.md — Secure this Spring Boot + web frontend app

**Audience:** an AI coding agent working inside this repository.
**Goal:** bring the app to a solid, production-oriented security baseline (not enterprise-grade) without breaking existing features.

This file tells you WHAT to secure and HOW TO WORK. It intentionally does not give you copy-paste code. You must look up current, version-correct details yourself.

---

## 1. Ground rules (read first, obey always)

### 1.1 No guessing, no inventing
- **Never invent** class names, methods, config properties, annotations, library versions, CVE numbers, or URLs. If you are not sure an API exists in this project's version, look it up or say so.
- **Detect versions from the repo** (`pom.xml` / `build.gradle`, lockfiles, `package.json`). Spring Security's API differs a lot between versions (e.g. lambda DSL, `requestMatchers` vs `antMatchers`, CSRF token handling). Write code for the version actually in use.
- **Use primary sources only** for lookups: official Spring Security / Spring Boot reference docs (matching this project's version), OWASP Cheat Sheets, OWASP ASVS, OWASP API Security Top 10, MDN, NIST SP 800-63B, and the framework/library's own docs. Do not rely on blog posts, StackOverflow answers, or memory for security-critical config.
- **For every security-relevant change, record the source** (doc URL + section) in the final report. If you cannot find a source, mark the change `UNVERIFIED` and explain.
- **If docs conflict or are unclear, stop and report** instead of picking a plausible-looking answer.
- **If you cannot run or test something, say so.** Never claim "tested" or "works" without having run it.

### 1.2 Work safely
- Read the existing code before changing it. Inspect first, edit second.
- Prefer framework-native mechanisms (Spring Security, Bean Validation, JPA parameter binding) over custom crypto or custom filters.
- Never disable a security control (CSRF, CORS, auth) just to make something work. Fix the cause.
- Never hardcode or print secrets, tokens, or passwords. Never commit them.
- Make small, reviewable changes. One concern per commit/step.
- Do not refactor unrelated code.
- Ask the user when a decision changes architecture (e.g. switching cookie sessions to JWT, or vice versa).

---

## 2. Phase 0 — Discover (no code changes yet)

Produce a short written inventory:

1. Java, Spring Boot, Spring Security, frontend framework versions.
2. How auth works today: cookie session, JWT in header, JWT in cookie, OAuth2/OIDC, or none.
3. Where the frontend runs vs. the API (same origin? different domain/port?).
4. Whether the app runs behind a reverse proxy / load balancer / CDN.
5. **Endpoint inventory:** method, path, public or protected, required role/permission, whether it takes an object ID, whether it returns/accepts entities directly.
6. Data stores, file upload endpoints, outbound HTTP calls (SSRF surface), admin/actuator endpoints.
7. Existing tests and how to run them.

Show this inventory to the user before Phase 1.

---

## 3. Phase 1 — Must-have controls (P0)

For each item: research the current official guidance for THIS version, implement, test, record the source.

| # | Control | What "done" means |
|---|---------|-------------------|
| 1 | **HTTPS / HSTS** | HTTP redirected to HTTPS in deployed config; HSTS set. If TLS terminates at a proxy, forwarded headers are configured correctly and only trusted proxies are honored. |
| 2 | **Authentication via Spring Security** | No hand-rolled password check or custom auth filter unless justified in writing. |
| 3 | **Password storage** | Adaptive hash through Spring Security's `PasswordEncoder` support (bcrypt or Argon2 per current docs). No plaintext, no fast hashes (MD5/SHA-*). Long passwords allowed; check current NIST 800-63B guidance for policy. |
| 4 | **Deny by default authorization** | Every endpoint protected unless explicitly listed as public; the catch-all rule is `authenticated()` or stricter, not `permitAll()`. |
| 5 | **Object-level authorization (IDOR/BOLA)** | Every endpoint taking an ID checks that the *current user* may access *that object*. Enforced in the backend service layer, not only in the UI. |
| 6 | **Function-level authorization** | Admin/privileged operations require the right role on the backend. Add method-level security for sensitive service methods. |
| 7 | **Mass-assignment protection** | Request bodies bind to DTOs, never directly to JPA entities. Users cannot set fields like `role`, `id`, `ownerId`, `isAdmin`, `price`. Responses use DTOs too (no accidental password hashes, internal flags, other users' data). |
| 8 | **CSRF** | If auth uses browser cookies: CSRF protection stays ON and the SPA sends the token as documented for this Spring Security version. Only disable for a genuinely stateless bearer-header API, with a written reason. |
| 9 | **CORS** | Explicit origin allowlist. No `*` with credentials, no reflecting arbitrary `Origin`. Only needed methods/headers. Note: CORS is not CSRF protection. |
| 10 | **Cookies and sessions** | Session cookie: `Secure`, `HttpOnly`, suitable `SameSite`. Session fixation protection confirmed. Logout invalidates the session server-side. Sensible timeouts. No auth tokens in `localStorage`/`sessionStorage`. |
| 11 | **Input validation** | Bean Validation on all DTOs with length/size/range limits; validated pagination (max page size); request body size limits. |
| 12 | **Injection safety** | All DB access via repositories / parameterized queries. Audit for string-concatenated SQL/JPQL/native queries. Safe handling of sort/order-by parameters (allowlist). |
| 13 | **Error handling** | Production responses are generic (no stack traces, SQL errors, class names, internal paths). Details go to server logs only. Consistent error format. |
| 14 | **Security headers** | `X-Content-Type-Options`, `Referrer-Policy`, clickjacking protection, HSTS, and a Content-Security-Policy suited to the real frontend (start in Report-Only if unsure). Verify against MDN/OWASP HTTP Headers cheat sheet. |
| 15 | **Rate limiting / brute-force protection** | Login, registration, password reset, OTP, and other abuse-prone endpoints are throttled per account AND per IP. Verify the client-IP source is correct behind a proxy (do not trust spoofable headers blindly). No permanent lockout that enables trivial DoS on victims. Generic login failure message (no user enumeration). |
| 16 | **Secrets management** | No secrets in source, Dockerfiles, frontend bundles, or committed `.env` files. Config comes from environment / secret store. Check git history for leaked secrets and tell the user if found (do not try to hide it). |
| 17 | **Actuator lockdown** | Only what is needed exposed (usually health). Sensitive endpoints (`env`, `heapdump`, `beans`, `loggers`, etc.) not public. Confirm your custom `SecurityFilterChain` did not accidentally open them. |
| 18 | **Dependency scanning** | Add and run a dependency vulnerability scanner suited to the build tool and to `npm`/`pnpm`/`yarn`. Report findings; upgrade only with tests passing. |

---

## 4. Phase 2 — Should-have (P1), only if applicable

Implement when the feature exists in this app; otherwise skip and say "N/A".

- **JWT (only if used):** validate signature, `iss`, `aud`, `exp`; pin allowed algorithms; short-lived access tokens; use Spring Security's resource-server support rather than manual parsing. Refresh tokens: rotated, revocable, stored securely, never logged or placed in URLs.
- **Password reset / email verification / OTP:** tokens are random, single-use, short-lived, stored hashed if persisted, and responses do not reveal whether an account exists.
- **File uploads:** size limits, type allowlist checked server-side (do not trust filename or client MIME type), randomized storage names, no path traversal, stored outside web root, no execution.
- **SSRF:** any server-side fetch of a user-supplied URL uses an allowlist, blocks internal/loopback/link-local/metadata addresses, and limits redirects.
- **XSS on the frontend:** no unsanitized HTML injection (`dangerouslySetInnerHTML`, `v-html`, `innerHTML`), sanitize with a maintained library if rich text is required, no secrets in the frontend bundle, review third-party scripts.
- **Business-logic abuse:** identify flows that can be abused (double redemption, race conditions, skipping steps, price/quantity tampering) and enforce rules server-side, using transactions/constraints where needed.
- **Logging and audit:** log logins, failures, access denials, privilege changes, sensitive actions. Never log passwords, tokens, or full PII.
- **Deserialization:** no unsafe polymorphic deserialization of untrusted input.

---

## 5. Testing requirements

Write automated tests that prove the *negative* behavior, using the project's existing test framework. Minimum:

- Unauthenticated request to a protected endpoint is rejected.
- User A cannot read/modify/delete user B's object (IDOR).
- Non-admin cannot call admin endpoints.
- State-changing request without a valid CSRF token is rejected (if CSRF applies).
- Request from a non-allowlisted origin gets no CORS approval.
- Extra/forbidden fields in a request body (`role`, `id`, etc.) are ignored or rejected.
- Oversized / malformed / invalid input returns a clean 4xx with a generic error body.
- Repeated failed logins get throttled.
- Error responses contain no stack traces or internals.
- Security headers are present.
- Actuator sensitive endpoints are not publicly reachable.

Then run the **entire** test suite and report the real result. If any pre-existing test breaks, report it. Do not silently delete or weaken tests.

---

## 6. Order of work

1. Phase 0 inventory → show user.
2. Authentication, sessions, cookies, password storage.
3. Authorization (deny-by-default, function-level, object-level).
4. DTOs and validation.
5. CSRF, CORS, headers/CSP.
6. Rate limiting, error handling, actuator, secrets.
7. P1 items that apply.
8. Tests → full test run → dependency scan.
9. Review your own diff for regressions (accidentally opened endpoints, weakened rules, leaked data).
10. Final report.

---

## 7. Final report (required)

Provide:

1. **Changes made** — per control, with file paths.
2. **Sources** — doc URL + section for each security-relevant decision.
3. **Tests added and actual test results** — pass/fail counts as really observed.
4. **`UNVERIFIED` items** — anything you could not confirm from primary sources or could not run.
5. **Not done / out of scope / needs a human decision.**
6. **Remaining risks** — honest list.
7. **Recommended follow-ups** — e.g. MFA, professional penetration test, WAF, if relevant.

**Never say the application is "secure" or "fully secure."** Say what was implemented, what was verified, and what remains.
