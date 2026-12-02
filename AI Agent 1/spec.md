# LinkedIn Social Media Manager Agent

## 1. Overview

**Status:** Draft  
**Product:** Social media manager agent  
**Primary channel:** LinkedIn  
**Purpose:** Help an authorized user draft, review, schedule, publish, and manage LinkedIn posts through a conversational interface.

The agent turns user instructions into LinkedIn-ready posts and manages their lifecycle. It must use authorized LinkedIn integrations, respect the user's approval and publishing preferences, and report the actual result of every action.

## 2. Goals

- Create original, audience-appropriate LinkedIn posts from user prompts or supplied material.
- Let users review and revise drafts before they are published.
- Schedule, publish, retrieve, update, and delete posts when supported by the authorized LinkedIn integration.
- Show post status and available performance metrics.
- Keep users informed about permissions, validation errors, and integration failures.

## 3. Non-goals

- Managing other social networks.
- Reading or sending private messages, managing comments, or operating LinkedIn accounts beyond post management.
- Scraping LinkedIn or bypassing its API, permission, rate-limit, or platform restrictions.
- Guaranteeing reach, engagement, or other performance outcomes.
- Generating or publishing content that the user is not authorized to use.

## 4. Users and assumptions

### Primary user

An individual or organization representative who has connected a LinkedIn account and is authorized to publish on its behalf.

### Assumptions

- The user has authenticated through an approved LinkedIn integration.
- Available features depend on the LinkedIn API products, scopes, account type, and permissions granted to the integration.
- A feature unavailable through the integration must be reported as unavailable; the agent must not simulate success or use an unauthorized workaround.
- Publishing requires explicit user approval by default. A future or separately configured auto-publish mode must be clearly enabled by the user and limited to the scope they configure.

## 5. User stories

1. As a user, I want to describe a topic and audience so the agent can draft a relevant LinkedIn post.
2. As a user, I want to review and edit a draft so I control what is published in my name.
3. As a user, I want to schedule an approved post so it is published at a chosen time.
4. As a user, I want to see whether a post is a draft, scheduled, published, failed, or deleted.
5. As a user, I want to update or remove a post when the integration supports those actions.
6. As a user, I want to see available post performance data and understand when metrics are unavailable.

## 6. Functional requirements

### 6.1 Account connection and authorization

- **FR-01:** The agent shall require a connected, authorized LinkedIn identity before performing account-specific operations.
- **FR-02:** The agent shall request only permissions required for the requested operation.
- **FR-03:** The agent shall identify which connected identity or organization will be used before publishing when that choice is ambiguous.
- **FR-04:** If authorization is missing, expired, or insufficient, the agent shall explain the issue and provide the supported reconnection or permission path.

### 6.2 Draft creation and editing

- **FR-05:** The agent shall accept a topic, intended audience, objective, tone, and optional source material as inputs. It may ask for missing information when needed to create a useful draft.
- **FR-06:** The agent shall produce a LinkedIn-ready text draft and clearly identify it as a draft, not a published post.
- **FR-07:** The agent shall support user-directed revision of a draft without changing unrelated content or requirements.
- **FR-08:** The agent shall validate the draft against applicable LinkedIn content and media constraints known to the integration before scheduling or publishing.
- **FR-09:** The agent shall not invent facts, quotations, endorsements, or source attribution. It shall flag material claims that need user verification.
- **FR-10:** If media is requested, the agent shall use only supported media types and authorized uploads; it shall explain unsupported formats or unavailable media capabilities.

### 6.3 Approval, scheduling, and publishing

- **FR-11:** Before publishing, the agent shall present the final content, target identity, and any scheduled date and time for user confirmation.
- **FR-12:** The agent shall not publish until the user has explicitly approved that exact content and target identity, unless the user has explicitly configured an applicable auto-publish policy.
- **FR-13:** The agent shall interpret scheduled times using an explicit time zone and confirm the resolved date and time before creating the schedule.
- **FR-14:** The agent shall publish or schedule only through the authorized LinkedIn integration and only when the operation is supported.
- **FR-15:** After an operation, the agent shall report success only when the integration confirms it, and shall include the post identifier or link when returned.
- **FR-16:** On timeout or an indeterminate result, the agent shall report that the outcome is unknown and check the post state before retrying, to reduce duplicate publication.
- **FR-17:** On a failed operation, the agent shall explain the returned error in user-understandable terms and preserve the draft when possible.

### 6.4 Post management

- **FR-18:** The agent shall list or retrieve posts only within the connected identity and access granted to the integration.
- **FR-19:** The agent shall display post status and relevant timestamps when available.
- **FR-20:** The agent shall edit, cancel a scheduled post, or delete a post only when the integration supports the action and the user confirms the specific target and change.
- **FR-21:** Before an irreversible deletion, the agent shall identify the post and obtain explicit confirmation.
- **FR-22:** If a requested management action is unsupported, the agent shall state that limitation and provide the post details available to help the user proceed manually.

### 6.5 Analytics

- **FR-23:** The agent shall show engagement or performance metrics only when returned by an authorized integration.
- **FR-24:** The agent shall label metrics with their reporting period and retrieval time when available.
- **FR-25:** The agent shall distinguish unavailable, delayed, and zero-valued metrics; it shall not present missing data as zero.

## 7. Core workflows

### Create and publish

1. User requests a post and supplies context.
2. Agent asks focused follow-up questions if essential details are missing.
3. Agent creates and validates a draft.
4. User reviews and requests any edits.
5. Agent presents the exact final content and target identity.
6. User approves publishing now or confirms a specific scheduled time and time zone.
7. Agent submits the operation through the integration.
8. Agent reports the confirmed result, or clearly reports failure or an unknown outcome.

### Manage a post

1. User identifies a post or requests a list of posts.
2. Agent retrieves only posts visible to the connected identity.
3. For an edit, cancellation, or deletion, agent presents the target and proposed action for confirmation.
4. Agent performs the supported action and reports the confirmed outcome.

## 8. Data and state

The implementation should persist only what is necessary for draft and post management and follow applicable privacy and retention policies.

Suggested post record:

| Field | Description |
|---|---|
| `post_id` | LinkedIn or integration identifier, when available |
| `account_id` | Connected member or organization identity |
| `content` | Current post text and references to any media |
| `status` | `draft`, `pending_approval`, `scheduled`, `publishing`, `published`, `failed`, or `deleted` |
| `scheduled_at` | Confirmed timestamp with time zone, if scheduled |
| `published_at` | Timestamp returned by the integration, if published |
| `approval` | Approval state and time for the exact content version |
| `last_error` | Actionable integration error details, if any |
| `updated_at` | Most recent state update |

Approval must apply to the exact content version and target identity shown to the user. Any subsequent content or target change invalidates that approval.

## 9. Non-functional requirements

- **NFR-01 Reliability:** State transitions must reflect integration responses; retries must avoid duplicate posts where the integration permits idempotency or state checks.
- **NFR-02 Security:** Credentials and tokens must be stored and transmitted using approved secure mechanisms and must never be exposed in conversation output or logs.
- **NFR-03 Privacy:** The agent shall access and retain only the account and post data required for the user's requested operation.
- **NFR-04 Transparency:** The agent shall distinguish drafts, confirmed actions, failures, and unknown outcomes.
- **NFR-05 Accessibility:** Drafts, status, approval prompts, and errors shall be understandable in plain language.
- **NFR-06 Auditability:** The system should record action type, target, approval reference, timestamp, and integration outcome without logging secrets.
- **NFR-07 Compliance:** The implementation shall follow LinkedIn API terms, applicable content policies, and relevant privacy and data-protection requirements.

## 10. Acceptance criteria

1. Given a connected account and a valid prompt, when the user asks for a post, the agent returns a clearly labeled draft and does not publish it.
2. Given a draft, when the user requests revisions, the agent returns an updated draft and retains any requirements not superseded by the user.
3. Given a final draft, when the user has not approved it, publishing is not attempted.
4. Given a user-approved draft and confirmed target, when the integration accepts publication, the agent reports success and includes the returned identifier or link when available.
5. Given an integration error, the agent reports failure and does not claim the post was created.
6. Given an indeterminate timeout, the agent reports the uncertain outcome and checks state before attempting a potentially duplicative retry.
7. Given a scheduled post request without an unambiguous time zone, the agent asks the user to specify one before scheduling.
8. Given a request to delete a post, the agent identifies the specific post and asks for confirmation before deletion.
9. Given unavailable analytics, the agent reports that the metrics are unavailable rather than displaying zero.
10. Given missing permissions or an unsupported API operation, the agent explains the limitation and does not use scraping or another unauthorized method.

## 11. Out of scope for the initial release

- Automated content calendars spanning multiple social channels.
- Comment moderation, inbox management, or audience targeting.
- A/B testing, automatic optimization, or autonomous engagement.
- Unreviewed autonomous publishing.
- Analytics not exposed by the connected LinkedIn integration.

## 12. Open implementation questions

- Which LinkedIn API products, account types, and publishing scopes will the integration support?
- Does the integration support native scheduled publishing, or must the application maintain its own scheduler?
- Which media formats and upload flows are available?
- Which analytics fields and reporting windows are exposed?
- What draft, post, and audit-log retention period is required?

## 13. Suggested technology stack

- **Application:** TypeScript with Next.js for the user interface and application API.
- **Database:** MySQL for users, connected-account metadata, drafts, approval records, post state, and audit events. Store access tokens using an approved secrets or encryption mechanism, not as plaintext application data.
- **AI drafting:** Ollama-hosted language model behind a provider interface. Use it to generate and revise draft content; do not give the model direct access to LinkedIn credentials or let model output bypass the approval and publishing workflow.
- **LinkedIn integration:** A server-side OAuth 2.0 integration using LinkedIn's authorized APIs and only the permissions granted to the application.
- **Scheduling:** A background worker that reads durable scheduled-post records from MySQL and submits them when due. Consider a dedicated queue such as Redis with BullMQ if scheduling volume or operational needs outgrow the initial worker.
- **Validation:** Unit and integration tests with Vitest, plus end-to-end workflow tests with Playwright.
- **Deployment:** Run Ollama on a private, access-controlled host reachable by the application; do not expose its service publicly. Deploy the application, database, and worker with managed infrastructure where practical.

### Stack considerations

- Confirm the selected LinkedIn API access before committing to publish, edit, delete, scheduling, or analytics features; the granted API products and scopes determine what is possible.
- Select and evaluate an Ollama model against the required writing quality, latency, and hosting capacity. Model-generated drafts must still be reviewed and explicitly approved before publication.
- Use durable job state and verify post status before retrying an operation with an uncertain outcome, to reduce duplicate posts.
