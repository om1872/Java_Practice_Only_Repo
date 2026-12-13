# Tomato — design session

**Source:** [Lecture 11 — Zomato / food delivery](https://www.youtube.com/watch?v=2SAUqTn3TrU&list=PLQEaRBV9gAFvzp6XhcNFpk1WdOcyVo9qT&index=11)

## Problem (thin)

Design a food ordering app — think Zomato/Swiggy, not the full product.

A user finds restaurants, builds a cart, places an order, pays, and gets confirmation. **45–60 min LLD slice:** in-memory, console I/O is enough.

---

## Your clarifying questions (as asked)

1. **Restaurants local / location?**  
   → User **searches by city** (string). Each restaurant has a **location/city** field. No GPS, distance, or maps this round.

2. **Cart: one restaurant or many?**  
   → **One restaurant per cart.** Cannot mix items from two restaurants. Selecting a new restaurant should either replace the current cart context or clear items (pick one in code; simplest: set restaurant on cart and only allow adds from that menu).

3. **Limit on items at checkout?**  
   → Cart must be **non-empty** (at least one item). No max item count, no minimum order value, no delivery fee math this round.

4. **Payment methods? Zero total / skip payment?**  
   → **UPI and credit card** are in scope (pluggable). Checkout requires payment on the happy path — **no skip payment**, no zero-rupee cart for the main flow. Empty cart → checkout fails / returns nothing.

5. **Confirmation form?**  
   → **Console confirmation** only: print order summary (order id, items, total, time, payment done). Real email/SMS is **out of scope**; you may keep a small `NotificationService` (static method OK) so L14 can evolve it to Observer.

6. **Who maintains menus?**  
   → **Static seed data** at app startup (hard-coded or `initializeRestaurants()`). No restaurant owner portal, no CRUD for menus this round.

---

## Locked scope (implement against this)

### In scope (MVP)

- Single user session; data **in memory**
- `searchRestaurants(location)` → list of restaurants in that city
- User **selects one restaurant**, adds items by **menu item code**
- **Checkout:** create an **order** from cart
- **Order type:** **Delivery** (use user address) or **Pickup** (use restaurant location as pickup point)
- **Timing:** order **now** (current timestamp) or **scheduled** (user-supplied time string)
- **Payment:** run payment after order exists; on success → **notify** → **clear cart**
- **Track orders** in a central in-memory list (interviewers often call this an order manager)

### Explicitly out of scope

- Rider assignment, live tracking, ETA
- Refunds, coupons, wallet, split payment
- Ratings, search by cuisine, filters, pagination
- Database, auth, multiple concurrent users
- Restaurant/admin APIs to add menu items
- Rich UI — console only

### Happy path (must work end-to-end)

1. Search restaurants by city  
2. Select one restaurant  
3. Add 1+ items to cart  
4. Checkout (delivery + pay now + UPI is enough for the first code path)  
5. Payment succeeds  
6. Confirmation printed to console  
7. Cart cleared  

### Extension hooks (design for, do not fully build)

- More payment methods → new strategy class, no change to order flow
- Scheduled checkout → different order factory, same checkout API
- Email/SMS → replace/expand notification later (Observer in L14)

### Patterns (course intent — use where natural)

| Concern | Pattern |
|---------|---------|
| UPI vs card | Strategy |
| Now vs scheduled order assembly | Factory |
| Global restaurant catalog + order list | Singleton managers (acceptable for MVP; note testability tradeoff in retrospect) |

---

## Class diagram (your draft)

![Tomato class diagram](uml/uml.png)

## Review vs locked MVP (2025-11-14)

**Strengths**

- Clear domain split: users, restaurants, cart, order, payment.
- `OrderType` (delivery / pickup) and payment via `PaymentGateway` + UPI / Card — matches Strategy intent.
- Service layer (`CartService`, `OrderService`, `PaymentService`) shows SRP if you can explain who the **client** calls (facade vs services).

**Trim or defer (not in 45–60 min lock)**

| Your diagram | MVP lock |
|--------------|----------|
| `List<Address>`, multiple addresses, `isDefault` | One delivery address on `User` (string or single `Address`) |
| `Cart` with its own `id`, `CartService.createCart(cartId)` | **One cart per user** embedded on `User` (no cart repository) |
| `OrderStatus` full lifecycle (ACCEPTED … COMPLETED) | Not in happy path — optional enum with `PLACED` only |
| `Payment` entity + `PaymentService` saved methods, `tokenize()` | Pay at checkout with **`PaymentStrategy`** passed in; no saved instruments |
| `ItemType` enum | Nice later; menu item **code + name + price** is enough |
| Duplicate schedule fields on **Cart and Order** | Pick one owner: cart holds **items + restaurant**; **order** holds schedule + type after checkout |

**Fix before coding**

1. **Order line items:** `Order.itemId` does not match `Cart.items: List<CartItem>`. Order needs **`List<MenuItem>`** (or `OrderLine`) copied from cart at checkout.
2. **Happy path gaps:** Add **search restaurants by city** (`RestaurantManager` or catalog on facade) and **confirmation** (`NotificationService` / print).
3. **Now vs scheduled:** Show **Factory** — e.g. `OrderFactory` with `NowOrderFactory` / `ScheduledOrderFactory`, not only `isScheduled` flags.
4. **Delivery vs pickup:** Either subclasses (`DeliveryOrder` / `PickupOrder`) or one `Order` + `OrderType` + address rules in your note box — align implementation with one approach.
5. **Client entry:** For console demo, a thin **`TomatoApp`** facade is easier than exposing three services to `main`.

### Suggested MVP slice (implement this first)

```text
TomatoApp
  → RestaurantManager (search by city)
  → User + Cart + Restaurant + MenuItem
  → OrderFactory → Order (or Delivery / Pickup)
  → PaymentStrategy (UPI, Card)
  → OrderManager
  → NotificationService
```

Walk: search → select restaurant → add to cart → checkout → pay → notify → clear cart.

## Next step (candidate)

1. Update diagram (or accept MVP slice above) and fix order line items.  
2. List **facade methods** only on `TomatoApp` or one orchestrator.  
3. Implement Java under `src/main/java/tomato/` against **locked scope**, not the full diagram.

## Compare after video / reference

- [ ] Factory: now vs scheduled split correct?  
- [ ] Payment on `Order` vs separate service?  
- [ ] Delivery vs pickup — separate types or one order + enum?
