# 💳 Assignment: Abstraction & Interfaces on the Payment Module

A simple Java console app demonstrating **abstraction, interfaces, and polymorphism** through a refactored payment system.

---

## 🎯 Scenario & Intention
We are refactoring the checkout module to make it **more extensible** — allowing future payment types (wallets, BNPL, vouchers) without rewriting core logic.

This project introduces:
- A top-level interface `Payable`
- An abstract class `Payment`
- A `Discount` interface for applicable payments

---

## ⚙️ Key Concepts
- Abstract classes vs Interfaces
- Partial implementation in abstract classes
- Multiple inheritance via interfaces
- Interface-based polymorphism

---

## 🏗️ Class Design Overview
- **Payable (Interface)** → Defines `validate()` and `getReference()`
- **Payment (Abstract Class)** → Implements `Payable`, adds `amount`, `currency`, `status`, `referenceId`
- **Discount (Interface)** → Defines `applyDiscount()` and `finalAmount()`
- **CashOnDelivery / BankTransfer** → Extend `Payment`
- **CardPayment** → Abstract class extending `Payment`
- **CreditCardPayment / DebitCardPayment** → Extend `CardPayment`, implement `Discount`
---

## 🚀 How to Run
1. Compile all `.java` files:
   ```bash
   javac *.java
