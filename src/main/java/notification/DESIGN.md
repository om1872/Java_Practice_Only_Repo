# Notification system — our problem (L14 slice)

**This file is the spec for implementation and review.** It reflects **our** mock-interview lock, not the full Coder Army lecture feature list. Use the video for patterns and naming ideas; **do not** treat video-only requirements as mandatory unless they appear here.

**Reference video (context only):** [Build Your Own Notification Engine](https://www.youtube.com/watch?v=t-4r2AsJz_Q)

---

## Problem statement (thin)

Design a **notification service** for an application: when something happens in the system (e.g. order placed, payment failed), **one end user** should be notified on **one or more channels** (email, SMS, push).

Another module (e.g. order service) must **not** know how to format HTML, send SMS, or look up phone numbers. It only reports **what happened** and **who should be told**.

**Slice:** 45–60 minute LLD — in-memory data, **console** stands in for real email/SMS/push APIs. No databases, queues, or real SMTP/FCM required on the happy path.

---

## Locked scope — in

### Roles

| Role | Responsibility |
|------|----------------|
| **Domain / producer** | Calls notification API after a business event (e.g. `OrderService` after order created). |
| **Notification service** | Accepts a request, runs send pipeline, records outcome. |
| **Channel implementations** | Turn logical content into channel-specific payload and “send” (print to console). |
| **User contact store** | Map **recipient user id** → email / phone / push token (in-memory map is fine). |
| **Logger / audit** | Record that a notification was attempted (and success/failure per channel if you fan out). |

### Notification request (common envelope)

Every send uses the **same request shape**, regardless of event:

| Field | Meaning |
|-------|---------|
| **Recipient** | `targetUserId` — who receives the message (customer), **not** the system module that triggered the event. |
| **Event type** | What happened (e.g. `ORDER_PLACED`, `PAYMENT_FAILED`, `OTP`). Enum or fixed constants. |
| **Context** | Key–value **runtime data** for that event (`orderId`, `totalAmount`, `otpCode`, …). |
| **Channels** | Which channels to use for this attempt (e.g. `[EMAIL, SMS]`). |

Producers pass **facts** in the context map. They do **not** pass HTML bodies, SMS text, or raw email addresses for the happy path.

### One event → one recipient → many channels

- **Fixed for this spec:** one business event → **one** `targetUserId` → **fan-out** to each channel in the request (or enabled for that user).
- Multiple people (customer + restaurant owner) → **multiple separate** notification requests (out of scope to batch in one API).

### Content and formatting

- **Event type** decides **which story** is told and which context keys are expected.
- **Each channel** is responsible for **presentation** for that event (length, HTML vs plain text, title/body for push, etc.).
- **Templates** are allowed to live **in code** (strings, `String.format`, small methods) — no template database or file store required.
- **Dynamic** means values come from the **context map**; layout/copy rules live with the **event type** and/or **channel**, not in the order service.

### Delivery addresses

- Request carries **`targetUserId` only** (not `toEmail` / `toPhone` from the producer on MVP).
- Before send, the pipeline resolves **where** to deliver via a **user contact service** (`getEmail(userId)`, `getPhone(userId)`, …).
- Missing contact → log failure for that channel; other channels may still run (**best-effort** per channel).

### Failure and ordering

- Channels are tried according to your engine design; **no distributed retry queue** in this round.
- One channel failing does **not** require rolling back others (best-effort fan-out).

### Happy path (must demonstrate)

1. Seed at least one user with email and phone in the contact store.
2. Producer (e.g. order service) triggers notification: `ORDER_PLACED`, `targetUserId`, context map, channels `[EMAIL, SMS]` (or subset you document).
3. Service resolves contacts, formats per channel, prints send to console.
4. Logger/audit prints that notification was processed.
5. Output shows **different** channel-appropriate bodies (not identical transport of one undifferentiated blob unless channels explicitly transform it).

---

## Locked scope — out

- Real third-party providers (SendGrid, Twilio, FCM), webhooks, rate limits, DLQ
- User preference center UI, opt-in legal flows, marketing campaigns / bulk sends
- Multiple recipients in one request, BCC lists from producers
- Template versioning, i18n, A/B copy
- Persistence beyond in-memory (DB, Elasticsearch for logs)
- Auth, multi-tenant, async workers / Kafka (mention as future only)
- **Mandatory** use of specific patterns (Observer, Factory, Decorator) — use them only if they simplify **this** spec; they are not checklist items for pass/fail here

---

## Explicit decisions (from clarifying Q&A)

| Question | Decision |
|----------|----------|
| Is `userId` the emitter? | **No.** `targetUserId` is the **recipient**. The emitter is whichever service calls `notify`. |
| Map of parameters? | **Yes** — context map on every request for event-specific runtime data. |
| Who builds email vs SMS body? | **Channel** and/or event formatter — **not** the order service. |
| Who knows phone/email? | **User contact service** — not the producer. |
| Templates? | **In-code**, per event and/or per channel; not a separate product requirement. |

---

## Patterns (optional hooks)

Natural fits for this spec (not required names on the diagram):

- **Strategy** — `EMAIL` / `SMS` / `PUSH` as interchangeable senders.
- **Observer** — optional internal fan-out (e.g. logger + channel engine) after one `notify` API.
- **Factory** — optional creation of event-specific formatters (`ORDER_PLACED` vs `OTP`).

Implement the **behavior** in the locked scope first; align with the video when it helps, not the other way around.

---

## Decisions made during implementation

These override the matching lines above.

| Topic | Decision |
|-------|----------|
| Who picks channels | The **service**, by event type (`NotificationType.getSupportedChannel`). Producers pass recipient, type and context only. Per-user or configurable channel policy is a future extension. |
| Contact lookup | **Deferred.** Channels log `recipientId` instead of resolving email / phone / push token. |
| Per-event × per-channel templates | **Deferred.** Channels print the context map under a channel banner. Template requirements would be clarified with the interviewer if asked. |
| Notification object | Immutable after creation; carries its own `NotificationType`. |
| Failure isolation | One failing observer or channel does not stop the others. |

---

## Artifact

- Class diagrams: `uml/uml01.png` (first draft), `uml/uml02.png` (implemented design).
- Implementation package: `notification/`.

---

## Review rule

Code and diagrams are reviewed **against this file**, not against the lecture’s GitHub solution or full video feature set.