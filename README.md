# 🍅 Tomato — Food Delivery App (Low Level Design)

A Java implementation of a Zomato-like food delivery app, built from scratch to learn **Low Level Design (LLD)** and **Object-Oriented Design Patterns**.

> Built line by line as my first LLD project — no copy-paste, every class written and understood individually.

---

## Design Patterns Implemented

| Pattern | Classes |
|---|---|
| **Strategy** | `IPaymentStrategy`, `UpiPaymentStrategy`, `CreditCardPaymentStrategy`, `NetBankingPaymentStrategy` |
| **Factory** | `IOrderFactory`, `NowOrderFactory`, `ScheduledOrderFactory` |
| **Singleton** | `RestaurantManager`, `OrderManager`, `NotificationService` |

---

## Project Structure

```
MyTomato/
├── models/
│   ├── MenuItem.java
│   ├── Restaurant.java
│   ├── User.java
│   ├── Cart.java
│   ├── Order.java           # contains OrderStatus enum
│   ├── DeliveryOrder.java
│   └── PickupOrder.java
├── strategies/
│   ├── IPaymentStrategy.java
│   ├── UpiPaymentStrategy.java
│   ├── CreditCardPaymentStrategy.java
│   └── NetBankingPaymentStrategy.java
├── factories/
│   ├── IOrderFactory.java
│   ├── NowOrderFactory.java
│   └── ScheduledOrderFactory.java
├── managers/
│   ├── RestaurantManager.java
│   └── OrderManager.java
├── services/
│   └── NotificationService.java
├── TomatoApp.java
└── Main.java
```

---

## Class Overview

### Models
- **`MenuItem`** — name, code, price
- **`Restaurant`** — holds a list of `MenuItem` objects
- **`User`** — userId, name, address
- **`Cart`** — tied to one restaurant, holds selected items, calculates total
- **`Order`** — core entity holding user, restaurant, items, payment strategy and `OrderStatus`
- **`DeliveryOrder`** — extends `Order`, adds delivery address
- **`PickupOrder`** — extends `Order`, adds pickup address

### Order Status (Enum)
```java
public enum OrderStatus {
    PLACED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
}
```

### Strategy Pattern — Payment
`IPaymentStrategy` defines a `pay(int amount)` contract. Any new payment method only needs to implement this interface — zero changes to existing code.

```java
IPaymentStrategy payment = new UpiPaymentStrategy();
payment.pay(180); // swap to CreditCard or NetBanking anytime
```

### Factory Pattern — Order Creation
`IOrderFactory` defines a `createOrder(...)` contract. The caller never uses `new Order()` directly — the factory decides what type of order to build.

```java
IOrderFactory factory = new NowOrderFactory();
Order order = factory.createOrder(user, restaurant, items, payment);
```

### Singleton Pattern — Managers
`RestaurantManager`, `OrderManager`, and `NotificationService` each have a private constructor and a static `getInstance()` method. Only one instance ever exists.

```java
RestaurantManager.getInstance().addRestaurant(restaurant);
OrderManager.getInstance().addOrder(order);
```

---

## How to Run

**Prerequisites:** Java installed (`java --version` to check)

```bash
# Clone the repo
git clone https://github.com/YOUR_USERNAME/MyTomato.git
cd MyTomato

# Compile all files
javac *.java

# Run
java Main
```

**Expected output:**
```
Restaurant added: Burger Palace
Restaurant added: Pizza Hub
---
Searching restaurants in Bengaluru...
Found 2 restaurants in Bengaluru:
  Burger Palace
  Pizza Hub
---
Creating instant order...
Paid 180 using UPI.
Order #1 placed by Rahul from Burger Palace
Order type: DELIVERY to HSR Layout, Bengaluru
Status: PLACED
---
Order #1 status updated to: PREPARING
Order #1 status updated to: OUT_FOR_DELIVERY
Order #1 status updated to: DELIVERED
---
Order history for Rahul:
  Order #1 | Burger Palace | DELIVERY to HSR Layout, Bengaluru | DELIVERED
```

---

## Key Concepts Learned

- **Interfaces** make code flexible — adding a new payment method requires no changes to existing classes
- **Enums** are safer than strings for fixed states — typos become compile errors
- **Singletons** solve the shared state problem — one manager, one source of truth
- **Factories** centralise object creation — complex logic stays in one place
- **Polymorphism** — `Order order = new DeliveryOrder(...)` calls `DeliveryOrder.getType()` not `Order.getType()`

---

## What's Next

- [ ] Observer Pattern — auto-notify on order status change
- [ ] Rating system — average rating per restaurant
- [ ] `getOrderById()` in `OrderManager`
- [ ] `removeMenuItem()` in `Restaurant`

---

## References

- [Low Level Design Course by Aditya Tandon](https://github.com/adityatandon15/Low-Level-Design-Course)
- [Refactoring Guru — Design Patterns](https://refactoring.guru/design-patterns)
