# SECURITY_ENTERPRISE_AGENT.md — Enterprise-grade security for a Spring Boot + web frontend platform

**Audience:** an AI coding/DevOps agent working inside this repository, supervised by humans.
**Goal:** raise the system from a solid baseline to an enterprise-level posture: strong identity, tenant isolation, data protection, supply-chain integrity, detection/response, and verifiable evidence.

**Prerequisite:** the baseline controls in `SECURITY_AGENT.md` (HTTPS, Spring Security authn/authz, IDOR checks, DTOs, CSRF/CORS, cookies, validation, rate limiting, error handling, headers, secrets, actuator, dependency scanning, tests) must already be in place. If they are not, implement or verify them first. Do not build enterprise layers on a broken baseline.

This file says WHAT must be achieved and HOW TO WORK. It intentionally contains no copy-paste code. You look up version-correct details yourself.

---

## 1. Ground rules (obey always)

### 1.1 No guessing, no inventing
- **Never invent** class names, config properties, CLI flags, library versions, CVE IDs, regulation clauses, control numbers, or URLs. If unsure, look it up or say so.
- **Detect the real environment first**: Java/Spring versions, build tool, frontend, database, cloud provider, container/orchestrator, CI system, IaC tooling. Write for what exists, not for what is typical.
- **Primary sources only**: official docs of the exact product/version (Spring Security, Spring Boot, Kubernetes, the cloud provider, the identity provider, the database), OWASP (ASVS, API Security Top 10, Cheat Sheets, SAMM), NIST (SP 800-63, 800-53, 800-218 SSDF), CIS Benchmarks, SLSA, CycloneDX/SPDX, MDN. No blogs or forum answers for security-critical decisions.
- **Cite a source** (URL + section) for every security-relevant decision. No source means mark it `UNVERIFIED`.
- **If docs conflict or are unclear, stop and ask.** Do not pick a plausible answer.
- **Never claim tested, deployed, or compliant** unless you actually ran/verified it. If you cannot run it (no cloud access, no cluster), say so and deliver the change as `UNTESTED`.

### 1.2 Enterprise-specific rules
- **Do not fabricate organizational facts**: policies, data classifications, retention periods, compliance scope, SLAs, risk acceptance, contact names. These are human decisions. Where one is needed, put a `DECISION NEEDED` item in the report with options and trade-offs, then proceed with a clearly labeled safe default only if the user allows it.
- **Do not claim compliance or certification** (SOC 2, ISO 27001, PCI DSS, HIPAA, GDPR, India DPDP Act, etc.). You may map controls to frameworks *as a gap analysis* using the official control text, labeled "mapping, not attestation." First ask the user which regulations actually apply; do not assume.
- **Never touch production** systems, real secrets, real customer data, or real cloud accounts. Work in code, IaC, and non-production environments only. Do not run destructive or scanning tools against systems the user has not explicitly authorized in writing.
- **Changes to identity, encryption, key handling, network policy, and data migrations need explicit human approval** before merge. Produce them as reviewable PRs/patches with rollback notes.
- **Prefer managed/standard services** over custom security software. Do not write your own crypto, token formats, or auth protocols.
- **Least privilege everywhere**, including your own access. Ask for the minimum permissions needed.

---

## 2. Phase 0 — Discovery and threat model (no functional changes yet)

Deliver these artifacts to the user for review:

1. **System inventory**: services, frontends, databases, queues, caches, storage buckets, third-party APIs, admin tools, CI/CD, environments (dev/stage/prod).
2. **Architecture and data-flow diagram** (text/Mermaid is fine) with trust boundaries marked.
3. **Data inventory and classification proposal**: what personal, financial, credential, or business-sensitive data exists and where it is stored, logged, cached, backed up, and sent to third parties. Mark classifications as *proposed*, pending human approval.
4. **Endpoint and privilege inventory**: every endpoint, role/permission, service-to-service call, scheduled job, admin path.
5. **Threat model** using a recognized method (e.g. STRIDE per component, or OWASP-recommended approach) covering: external attackers, malicious tenants/users, insider misuse, compromised dependency, compromised CI, stolen credentials, cloud misconfiguration.
6. **Gap analysis** against: OWASP ASVS (recommend Level 2 as the enterprise default, Level 3 only for high-risk functions; confirm with user), OWASP API Security Top 10, and any regulations the user confirms apply.
7. **Prioritized remediation backlog** with severity, effort, and dependencies.

Stop here for user approval before Phase 1.

---

## 3. Phase 1 — Identity and access

| # | Control | What "done" means |
|---|---------|-------------------|
| 1 | **Centralized identity** | Authentication delegated to an OIDC/OAuth2 identity provider (company IdP or a managed service) where feasible. Follow Spring Security's OAuth2 client/resource-server docs for this project's version. Standard flows only (Authorization Code with PKCE for public clients); no implicit flow, no password grant. |
| 2 | **SSO / federation** | Enterprise SSO (OIDC or SAML) supported if the user's customers need it; per-tenant IdP configuration validated (issuer, audience, signature keys) with no cross-tenant token acceptance. |
| 3 | **MFA / passkeys** | MFA enforced for admins and privileged roles at minimum; phishing-resistant options (WebAuthn/passkeys) preferred. Recovery flows are as strong as the primary flow. Follow NIST SP 800-63B. |
| 4 | **Token hygiene** | Short-lived access tokens, rotating refresh tokens with reuse detection, revocation on logout/password change/compromise, audience-restricted tokens, no tokens in URLs or logs. For browsers, prefer a BFF or server-side session pattern over exposing tokens to JavaScript. |
| 5 | **Authorization model** | A documented model (RBAC at minimum; ABAC/relationship-based or a policy engine only if the domain needs it). Central, testable policy checks, not scattered `if role ==` logic. Deny by default. Object-level checks on every resource access. |
| 6 | **Tenant isolation** (if multi-tenant) | Tenant ID derived from the authenticated identity, never from client input. Enforced at the data layer as well (e.g. mandatory tenant filter, and database row-level security where the DB supports it). Cross-tenant tests are mandatory. Caches, queues, files, search indexes, and logs are tenant-aware. |
| 7 | **Privileged access** | Admin functions are separated, extra-authenticated, and fully audited. Break-glass process documented (as a proposal for humans to approve). No shared accounts. |
| 8 | **Service-to-service identity** | Services authenticate to each other with workload identity or short-lived credentials (mTLS or signed tokens), not static shared secrets. Verify the mechanism against the actual platform docs. |
| 9 | **Session management** | Absolute and idle timeouts, concurrent-session policy, device/session listing and remote revocation where the product needs it, step-up authentication for sensitive actions. |
| 10 | **Account lifecycle** | Provisioning/deprovisioning path (SCIM or equivalent if the user's customers require it), disabled users lose access immediately (sessions and tokens revoked). |

---

## 4. Phase 2 — Data protection and cryptography

| # | Control | What "done" means |
|---|---------|-------------------|
| 11 | **Encryption in transit** | TLS everywhere, including internal service traffic and database connections. Modern protocol versions only, per current guidance (check Mozilla/NIST/CIS current recommendations, do not rely on memory). Certificate validation is never disabled. |
| 12 | **Encryption at rest** | Databases, object storage, backups, and volumes encrypted using the platform's managed encryption with customer-managed keys where policy demands. Verify actual settings in IaC. |
| 13 | **Field-level protection** | Highly sensitive fields (identify with the user which) use application-level encryption with a vetted library and envelope encryption via a KMS. No custom algorithms, no hardcoded keys, no ECB, no homemade IV handling. |
| 14 | **Key management** | Keys live in a KMS/HSM-backed service. Documented rotation, separation of duties, and access logging. Applications never see long-lived master keys. Rotation must be tested, not just configured. |
| 15 | **Secrets management** | Central secrets manager (cloud-native or Vault-class). Dynamic/short-lived credentials where supported. Automatic rotation for database and API credentials. Secret scanning in CI and pre-commit. Any secret ever committed is treated as compromised and rotated. |
| 16 | **Data minimization and retention** | Collect and return only necessary data. Retention and deletion behavior implemented per the user's *approved* policy (ask; do not invent periods). Logs, analytics, and error trackers do not receive sensitive data (redaction/tokenization). |
| 17 | **Privacy engineering** | Where personal data of regulated regions is handled, support access/export/erasure workflows as required by the regulations the user confirmed. Consent and purpose tracking if applicable. |
| 18 | **Backups and recovery** | Encrypted, access-restricted, immutable/versioned backups; restore is actually tested; RPO/RTO are human-defined targets (ask), and the design is checked against them. |
| 19 | **Data access controls** | Database accounts follow least privilege (separate migration, app, and read-only roles). No app connects as owner/superuser. Network access to databases is restricted. Sensitive queries and exports are audited. |

---

## 5. Phase 3 — Application and API hardening (beyond baseline)

- **API gateway / edge**: central authn, schema validation, size limits, and per-client quotas. WAF in front of public endpoints (managed rule sets, tuned in detect mode before blocking).
- **Distributed rate limiting and abuse controls**: shared-state limiter (works across instances), per-user/per-tenant/per-IP/per-API-key limits, cost-aware limits for expensive endpoints, bot/credential-stuffing defenses on auth flows.
- **DoS resilience**: timeouts on every outbound and DB call, circuit breakers, bounded queues, bulkheads, query complexity limits, pagination caps. Check autoscaling and provider DDoS protection settings in IaC.
- **Strict content controls**: nonce/hash-based CSP without `unsafe-inline` for scripts, Trusted Types where the frontend supports it, Subresource Integrity for third-party scripts, cross-origin isolation headers evaluated against actual features (verify with MDN).
- **Business-logic security**: identify high-value workflows (payments, exports, role changes, bulk actions) and add idempotency keys, server-side state machines, transactional integrity, velocity checks, and step-up auth. Test race conditions.
- **Input/output safety**: centralized output encoding, safe file-handling pipeline (size, type allowlist, content inspection/AV scanning if required, isolated storage, no execution), SSRF egress allowlists enforced at the network layer as well as in code.
- **Webhooks and integrations**: verify signatures, timestamps, and replay protection on inbound webhooks; sign outbound ones; least-privilege API keys per integration; treat third-party API responses as untrusted.
- **Feature flags and admin tools**: authenticated, audited, and never exposed publicly.
- **API lifecycle**: versioning, deprecation policy, inventory of all endpoints including shadow/old versions (OWASP API9).

---

## 6. Phase 4 — Software supply chain and CI/CD

| # | Control | What "done" means |
|---|---------|-------------------|
| 20 | **Dependency management** | Lockfiles committed; automated update PRs; SCA scanning for Java and JS dependencies, with a human-approved severity-based remediation timeline. |
| 21 | **SBOM** | SBOM generated on every build in a standard format (CycloneDX or SPDX) and stored with the release artifact. |
| 22 | **SAST / secrets / IaC scanning** | Static analysis, secret scanning, and IaC misconfiguration scanning run in CI and block merges at agreed severity. Triage false positives with written justification, never bulk-suppress. |
| 23 | **DAST / API testing** | Dynamic scanning against a *non-production* environment on a schedule and before releases. Only against systems the user has authorized. |
| 24 | **Build integrity** | Reproducible/hermetic builds where practical, pinned CI actions/plugins (by immutable ref, not floating tags), signed artifacts and images, provenance attestation. Use SLSA as the reference model and state which level is actually achieved. |
| 25 | **CI/CD hardening** | Least-privilege CI tokens, OIDC-based short-lived cloud credentials instead of stored keys, protected branches, mandatory reviews (including for workflow/IaC changes), separated build and deploy permissions, no secrets echoed to logs, untrusted PR code never runs with secrets. |
| 26 | **Container image security** | Minimal base images, non-root user, read-only filesystem where possible, no secrets in layers, image scanning, images pulled by digest, admission policy that only allows signed/approved images. |
| 27 | **Environment separation** | Dev/stage/prod isolated in accounts/projects/networks; no production data in lower environments (or properly masked). |

---

## 7. Phase 5 — Infrastructure and runtime

Apply only to what actually exists here; skip and state "N/A" otherwise. Verify every setting against the provider/Kubernetes docs and CIS Benchmarks for the versions in use.

- **Network**: private subnets for data stores and internal services, default-deny security groups/network policies, egress restrictions, no public database endpoints, segmentation between tiers, private connectivity to managed services.
- **Kubernetes/containers (if used)**: Pod Security standards enforced, no privileged containers, resource limits, network policies, RBAC minimal, secrets from an external store, admission control, runtime threat detection where the user has a tool for it.
- **Cloud posture**: IaC-defined infrastructure, drift detection, least-privilege IAM roles (no wildcard admin), no long-lived access keys, public-exposure checks on storage, mandatory tagging/ownership, budget and anomaly alerts.
- **Host and platform patching**: automated OS/runtime/JDK patching path with a defined cadence (human-approved).
- **Edge**: TLS termination config, HTTP security at the CDN/proxy, correct forwarded-header trust so IP-based controls cannot be spoofed.

---

## 8. Phase 6 — Detection, logging, and incident response

| # | Control | What "done" means |
|---|---------|-------------------|
| 28 | **Structured security logging** | Consistent structured events with correlation IDs for: authn success/failure, MFA events, authz denials, privilege and configuration changes, admin actions, data exports, token/key events, rate-limit hits, validation anomalies. No passwords, tokens, secrets, or unnecessary personal data in logs. |
| 29 | **Tamper-resistant audit trail** | Audit logs shipped off-host to append-only/immutable storage with restricted access and integrity protection. The app cannot alter its own audit history. |
| 30 | **Central monitoring / SIEM** | Logs forwarded to the organization's SIEM/log platform (ask which). Provide detection rule *proposals* for credential stuffing, impossible travel, privilege escalation, mass data access, unusual admin activity, anomalous token use. |
| 31 | **Alerting** | Actionable alerts with owners and severities (human-defined). Avoid alert floods; tune before enabling paging. |
| 32 | **Incident response readiness** | Draft an IR runbook as a *proposal*: roles, severity levels, containment steps (revoke sessions/tokens, rotate keys/secrets, disable accounts, block traffic), evidence preservation, communication and breach-notification duties per the regulations the user confirmed. Include tested "kill switches" in the app where sensible (global session revoke, feature disable). |
| 33 | **Vulnerability management** | Intake process, severity rating using a recognized scheme (e.g. CVSS plus exploitability context), remediation targets proposed for human approval, and a coordinated disclosure contact (`security.txt` or equivalent) if the product is public. |

---

## 9. Phase 7 — Verification and assurance

1. **Automated security test suite**: extends baseline tests with tenant-isolation tests, privilege-escalation tests, token misuse tests (wrong audience/issuer, expired, replayed, algorithm confusion), CSRF/CORS matrix, race-condition tests on critical flows, authorization matrix tests generated from the endpoint inventory (every endpoint × every role).
2. **Abuse-case tests**: from the threat model, one test or documented check per top threat.
3. **ASVS verification**: walk the chosen ASVS level chapter by chapter; record each requirement as Met / Partially / Not met / N/A with evidence (file, test, config, doc link). No requirement is marked Met without evidence.
4. **Security regression gates in CI**: build fails on new high-severity findings or failing security tests.
5. **Chaos/failure checks (non-prod)**: what happens when the IdP, KMS, secrets manager, or rate-limit store is down? Fail closed for security decisions; document any exception.
6. **External assurance**: recommend an independent penetration test and, if the user wants, a bug bounty, with scope suggestions. Do not run attack tooling against third parties or production yourself.

---

## 10. Order of work

1. Confirm baseline (`SECURITY_AGENT.md`) is done. Fix gaps first.
2. Phase 0: discovery + threat model → **user approval**.
3. Phase 1: identity and access.
4. Phase 2: data protection, keys, secrets.
5. Phase 3: application/API hardening.
6. Phase 4: supply chain and CI/CD.
7. Phase 5: infrastructure (IaC changes as reviewable PRs only).
8. Phase 6: logging, detection, IR.
9. Phase 7: verification, ASVS evidence, regression gates.
10. Final report.

Work in small PRs with rollback notes. After each phase: run the full test suite, review your own diff for regressions, and summarize.

---

## 11. Final report (required)

1. **Changes made**, per control, with file paths and PR/patch references.
2. **Sources**: URL + section for each security-relevant decision.
3. **Test and scan results**: real, observed outputs only.
4. **ASVS / framework mapping table** with evidence links, labeled as gap analysis, not attestation.
5. **`UNVERIFIED` and `UNTESTED` items.**
6. **`DECISION NEEDED` list**: policies, retention, RPO/RTO, regulatory scope, risk acceptances, tool choices, each with options and trade-offs.
7. **Operational prerequisites**: infrastructure, licenses, or org processes required (SIEM, on-call, KMS, WAF, IdP) that code alone cannot provide.
8. **Residual risks and out-of-scope items.**
9. **Recommended next steps**: external pentest, tabletop incident exercise, periodic access review, key-rotation drill, dependency-update cadence.

**Never state that the system is "secure," "fully secure," or "compliant."** State what was implemented, what was verified with evidence, and what remains.
