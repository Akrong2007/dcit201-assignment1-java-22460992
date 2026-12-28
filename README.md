# DCIT 201 Assignment 1

**Name:** Ebenezer Akrong  
**Student ID:** 22460992  
**Public repository:** https://github.com/Akrong2007/dcit201-assignment1-java-22460992

Each question is in its own folder and has no package declaration. Compile and run commands from the selected question folder use Java 16 or newer (Question 3 uses pattern matching for `instanceof`).

## Question 1: Encapsulation

Run:

```text
cd q1-encapsulation
javac *.java
java WalletTest
```

Output:

```text
Valid deposit: true
Invalid deposit: false
Negative deposit: false
Wrong PIN withdrawal: false
Successful withdrawal: true
Transfer: true
Transfer to null: false
Withdrawal above balance: false
Withdrawal above daily limit: false
Change PIN: true
Invalid new PIN: false
Old PIN after change: false
New PIN after change: true
Transfer to same wallet: false
Invalid phone caught: Phone number must be 10 digits starting with 0.
Invalid PIN caught: PIN must be exactly 4 digits.
Ama Mensah (024****567): GHS 2400.00
Kojo Asare (020****543): GHS 1000.00
```

**Why no `setBalance()` or `getPin()`?** A balance setter would let outside code bypass deposits, withdrawals, PIN checks, and the daily withdrawal limit. A PIN getter would expose a credential that should remain secret; users should only be able to verify a PIN by using the wallet's controlled operations. If `balance` were public, any code could assign an arbitrary value, including a negative balance, or change it without recording a transaction.

## Question 2: Inheritance

Run:

```text
cd q2-inheritance
javac *.java
java VehicleTest
```

Hierarchy:

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

Output:

```text
Reg: GR-1234-24 | Capacity: 15 | 20 km fare: GHS 35.00
Reg: GR-2345-24 | Capacity: 14 | Route: Legon - Madina | 20 km fare: GHS 19.00
Reg: GR-3456-24 | Capacity: 4 | A/C: Yes | 20 km fare: GHS 48.00
Reg: GR-4567-24 | Capacity: 50 | Company: ABC Transport | 20 km fare: GHS 55.00
Reg: GR-5678-24 | Capacity: 30 | Company: VIP Jeoun | Wi-Fi: Yes | 20 km fare: GHS 105.00
```

Trying to override `getRegistrationNumber()` in `Taxi` produces this compiler error:

```text
error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
  overridden method is final
```

The method is `final` in `Vehicle`, so a subclass cannot replace it. This protects the registration-number accessor from being changed by a subclass.

## Question 3: Polymorphism

Run:

```text
cd q3-polymorphism
javac *.java
java PayrollTest
```

Output:

```text
ID: S001 | Name: Ama Mensah | Role: Salaried | Pay: GHS 5000.00
ID: H002 | Name: Kojo Asare | Role: Hourly | Pay: GHS 3500.00
ID: C003 | Name: Esi Boateng | Role: Commission | Pay: GHS 2500.00
ID: I004 | Name: Yaw Owusu | Role: Intern | Pay: GHS 1200.00
Total payroll: GHS 12200.00
Default bonus: GHS 500.00
15% bonus: GHS 750.00
Ama Mensah is on a fixed amount.
Kojo Asare worked 170.0 hours.
Esi Boateng sold GHS 10000.0.
Yaw Owusu is on a fixed amount.
```

**Compile-time polymorphism** is shown by the overloaded `calculateBonus` methods, selected using their argument lists. **Run-time polymorphism** is shown when `Employee` references in the `Employee[]` array invoke overridden methods such as `calculatePay()` and `getRole()`. Each object supplies its own implementation, so `Employee.toString()` calls `getRole()` and `calculatePay()` and prints the actual object's role and pay.

## Question 4: Abstraction

Run:

```text
cd q4-abstraction
javac *.java
java NotificationTest
```

Output:

```text
SMS to 0241234567: This is a short SMS notificati... | Cost: GHS 0.05
SMS to 0201234567: This SMS is longer than 160 ch... | Cost: GHS 0.10
Email to student@example.com: Email notice. | Cost: GHS 0.00
Push to tok_1234567890: App push notice. | Cost: GHS 0.00
Failed: invalid recipient for SMS: 1234567890
Total valid notification cost: GHS 0.15
SMS scheduled for 2026-12-29 09:00 to 0241234567
SMS scheduled for 2026-12-29 09:00 to 0201234567
Email scheduled for 2026-12-29 09:00 to student@example.com
```

Trying `new Notification("recipient", "message")` in `main` produces this compiler error:

```text
error: Notification is abstract; cannot be instantiated
```

`Notification` is an abstract class because SMS, email, and push notifications share recipient/message state and the `send()` implementation, while each channel must provide its own validation, channel name, and cost. `Schedulable` is an interface because scheduling is an optional capability shared by SMS and email but not push notifications.

## AI tool use

I used the Copilot SDK assistant in VS Code to help draft and check the implementations and tests. I compiled and ran all four test programs and reviewed their output.
