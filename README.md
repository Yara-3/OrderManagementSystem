# OrderManagementSystem
A console-based Java Object-Oriented Programming (OOP) application built for the **ShopEase** store to manage products, customer orders, simulated payments, and order lifecycle transitions.

## Java Version
- **JDK 17** (Compatible with Java 11 and above).

## Project Structure
- `OrderStatus.java`: Enum defining order statuses (`PENDING`, `PAID`, `SHIPPED`, `DELIVERED`, `CANCELLED`) and allowed state transitions.
- `Product.java`: Abstract base class for store products with shared validation.
- `RegularProduct.java`, `BulkProduct.java`, `FragileProduct.java`: Product subclasses implementing specific pricing rules.
- `OrderItem.java`: Represents a product line item and its quantity inside an order.
- `PaymentMethod.java`: Interface defining payment calculation and processing contracts.
- `CashOnDelivery.java`, `CardPayment.java`, `WalletPayment.java`: Payment method implementations with specific fee and validation rules.
- `Order.java`: Core domain class enforcing business rules, totals, payment processing, status transitions, and cancellations.
- `Store.java`: Manages the fixed product catalog and in-memory customer orders.
- `Main.java`: Console menu entry point handling user input and exception reporting.
## How to Compile and Run
1. Open the terminal/command prompt and navigate to the folder containing all `.java` source files.
2. Compile all Java files:
   ```bash
   javac *.java
   ```
   *(Note: If you organized your files inside a package such as `com.mycompany.shopease`, run `javac com/mycompany/shopease/*.java` from the `src` root directory).*
3. Run the application:
   ```bash
   java Main
   ```
   *(Or `java com.mycompany.shopease.Main` if using a package).*

## Status & Known Limitations
- All mandatory requirements, validations, payment methods, status rules, and console menu options are fully implemented and working as expected.
- Data is stored in memory only and resets when the program exits (per project scope).
