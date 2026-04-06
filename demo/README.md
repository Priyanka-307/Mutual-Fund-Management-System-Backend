#  Mutual Fund Management System Backend

A robust Spring Boot backend for a multi-role investment platform.

##  Key Features
* **Role-Based Access Control (RBAC):** Distinct permissions for **Investors**, **Distributors**, and **Market Analysts**.
* **Live Market Sync:** Automatic 30-minute synchronization with real-time NAVs via the **MFapi.in** REST API.
* **Portfolio Engine:** Real-time calculation of Net Worth, Total Returns, and Profit/Loss.
* **Distributor Earnings:** Automated 1% AUM (Assets Under Management) commission logic.
* **Safety First:** Global Exception Handling and Data Validation for all investment transactions.

## Tech Stack
* **Java 17+** & **Spring Boot 3.x**
* **Spring Security** (Basic Auth & Method-level Security)
* **Spring Data JPA** (H2 In-Memory Database)
* **Lombok** (Clean, boilerplate-free code)

## Access Levels
| Role            | Permissions                                         |
|:----------------|:----------------------------------------------------|
| **Investor**    | Buy funds, View Portfolio, View Transaction History |
| **Distributor** | View Client List, Track Commissions (1% AUM)        |
| **Analyst**     | Manual NAV Updates, View All Market Funds           |

---

## Architecture & Request Flow
This project follows a **Layered Architecture** to ensure Separation of Concerns (SoC).

### The Lifecycle of a Request:
1. **Security Gate (Spring Security):** Every request first hits the `SecurityConfig`. The `CustomUserDetailsService` validates the credentials against the H2 Database.
2. **Controller Layer:** Once authenticated, the request reaches a **Controller** (e.g., `InvestmentController`).
3. **Data Transfer (DTOs):** The Controller receives data in the form of a **DTO** to prevent exposing internal Entity structures.
4. **Service Layer (The Brain):** The Controller calls the **Service**. Here, the business logic (like the 1% commission or NAV calculation) is executed.
5. **Mapping:** The Service uses **Mappers** to convert internal **Entities** into **Response DTOs**.
6. **Persistence (Repository):** The Service interacts with the **Repository** to fetch or save data in the H2 Database.
7. **Global Exception Handling:** If anything goes wrong at any layer, the `GlobalExceptionHandler` intercepts the error and returns a clean, professional JSON response instead of a system crash.

---

## Development & Testing Guide

### Why direct H2 Database access?
For the purpose of this technical evaluation, the **H2 Console** is enabled at `/h2-console`. This allows reviewers to:
1. Verify that the **Live NAV Sync** is actually updating the `FUNDS` table in real-time.
2. Inspect the `INVESTMENT_RECORDS` generated after a "Buy" operation without needing a separate DB client.

### Testing Scenarios (Postman)

#### **Scenario 1: Live Market Sync**
* **Action:** Start the app and wait 10 seconds.
* **Verification:** Check the console logs for "Updated NAV" or query the `FUNDS` table. The NAV for SBI/HDFC will match real-world data.

#### **Scenario 2: Role-Based Access (RBAC)**
* **Action:** Try to update a Fund NAV as an `INVESTOR`.
* **Result:** `403 Forbidden`. The system correctly identifies that only an `ANALYST` has price-modification privileges.

#### **Scenario 3: Data Validation**
* **Action:** Attempt to buy a fund with an amount of `50`.
* **Result:** `400 Bad Request`. The `GlobalExceptionHandler` will return a message: *"Minimum investment amount is 100 Rs"*.

## Future Roadmap
* **Digital Wallet:** Integrated payment gateway for instant fund transfers.
* **SIP Scheduler:** Automated monthly investments using Spring Batch.
* **Advanced Analytics:** XIRR and CAGR return calculations for investors.