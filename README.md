# Order Processing System

Bai thuc hanh refactor he thong xu ly don hang bang Java theo cac nguyen ly SOLID.

## Noi dung da thuc hien

- SRP: Tach logic giam gia, luu tru va gui thong bao ra cac class rieng.
- OCP va Strategy Pattern: Dung `DiscountStrategy` voi cac chien luoc `NoDiscount`, `PercentageDiscount`, `FixedDiscount`.
- DIP: `OrderProcessor` phu thuoc vao interface `DiscountStrategy`, `OrderRepository`, `NotificationService` thay vi class cu the.
- DI via Constructor: Cac phu thuoc duoc truyen vao `OrderProcessor` qua constructor.
- `Main.java`: Chay thu nhieu kich ban don hang voi Email va SMS.

## Cau truc chinh

```text
src/main/java/com/example/orderprocessing
├── Main.java
├── OrderProcessor.java
├── discount
│   ├── DiscountStrategy.java
│   ├── FixedDiscount.java
│   ├── NoDiscount.java
│   └── PercentageDiscount.java
├── notification
│   ├── EmailNotificationService.java
│   ├── NotificationService.java
│   └── SMSNotificationService.java
└── repository
    ├── MySQLOrderRepository.java
    └── OrderRepository.java
```

## Cach chay

```bash
javac -d out $(find src/main/java -name "*.java")
java -cp out com.example.orderprocessing.Main
```

