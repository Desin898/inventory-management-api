# Smart Equipment Maintenance & Work Order Management System (CMMS)

An enterprise-grade Computerized Maintenance Management System (CMMS) backend REST API built with **Java 21**, **Spring Boot 3**, **Hibernate ORM**, **Spring Data JPA**, and **H2 In-Memory Database**, accompanied by an **Object-Oriented PHP** microservice for multi-currency API integrations.

---

## 🚀 Key Features

* **Industrial Domain Architecture:** Models manufacturing plants, equipment assets, technicians, work orders, and spare parts inventory.
* **ORM Entity Relationships:** Configured Hibernate mappings (`@ManyToOne`, `@OneToMany`) across `Plant`, `Machine`, `WorkOrder`, and `SparePart` entities.
* **Transactional Business Logic:** `WorkOrderService` encapsulates state changes, automatically updating machine operational status when maintenance work orders are created.
* **Automated Data Seeding:** Embedded `data.sql` populates sample operational machinery and spare parts datasets on application startup.
* **PHP OOP API Client:** Standalone Object-Oriented PHP service consuming external currency APIs via cURL for multi-currency spare parts cost calculations.

---

## 🛠️ Technology Stack

| Component | Technology |
|---|---|
| **Backend Engine** | Java 21, Spring Boot 3 |
| **Data Access / ORM** | Spring Data JPA, Hibernate ORM |
| **Database** | H2 In-Memory Database (with H2 Console enabled) |
| **Integration Service** | PHP 8 (OOP Concepts, cURL REST Client) |
| **Build & Tooling** | Maven, IntelliJ IDEA, Postman, Git |

---

## 📌 REST API Endpoints

### Java Spring Boot APIs
* `GET /api/machines` — Retrieve all registered plant machinery.
* `GET /api/machines/{id}` — Fetch details for a specific machine asset.
* `POST /api/machines` — Register a new industrial machine.
* `GET /api/workorders` — List all active work orders.
* `POST /api/workorders` — Create a work order and trigger automatic machine status updates.

### PHP Microservice API
* `php-api/ExchangeRateService.php` — Consumes live external exchange rates to convert USD pricing to LKR.

---

## ⚙️ How to Run Locally

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Desin898/smart-cmms-backend-api.git](https://github.com/Desin898/smart-cmms-backend-api.git)
   cd smart-cmms-backend-api
