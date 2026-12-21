# InvoiceGuard – AI-Powered Invoice Management System

InvoiceGuard is a Java-based invoice management application built using Spring Boot and Oracle Database. It allows users to upload PDF invoices, extract invoice details, validate invoice amounts, detect duplicate invoices, and monitor invoice status through a dashboard.

## Features

- Upload PDF invoices.
- Extract invoice details from PDF files.
- Automatically identify vendor name, invoice number, invoice date, due date, subtotal, GST, and total amount.
- Validate invoice calculations.
- Detect duplicate invoices.
- Categorize invoices as Safe, Risk, or Review.
- Store invoice records in Oracle Database.
- View invoice summaries through a dashboard.

## Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Oracle Database
- Maven
- Apache PDFBox
- HTML
- CSS
- JavaScript
- Postman

## Project Structure

```text
InvoiceGuard/
├── src/
│   ├── main/
│   │   ├── java/com/sarath/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       ├── application.properties
│   │       └── static/
│   │           └── index.html
│   └── test/
└── pom.xml
```

## Database Configuration

InvoiceGuard uses Oracle Database.

Before running the application, configure these environment variables:

- `DB_USERNAME` – Oracle database username
- `DB_PASSWORD` – Oracle database password

The database connection settings are configured in `application.properties`.

Never commit actual database passwords or credentials to GitHub.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/8186921/InvoiceGuard.git
```

2. Open the project in Eclipse or another Java IDE.

3. Configure the Oracle database and environment variables.

4. Run the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows:

```cmd
mvnw.cmd spring-boot:run
```

5. Open the application:

```text
http://localhost:8080
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/invoices` | Save invoice details |
| GET | `/api/invoices` | Retrieve all invoices |
| POST | `/api/invoices/upload` | Upload and process PDF invoice |
| GET | `/api/invoices/dashboard` | View invoice dashboard summary |

For PDF upload, use multipart form data with the key `file`.

## Invoice Validation

InvoiceGuard checks invoice amounts using:

```text
Subtotal + GST = Total Amount
```

Based on validation results, invoices are categorized as:

- **Safe:** Invoice details and amounts pass validation.
- **Risk:** Invoice amount validation fails.
- **Review:** Invoice requires further verification.

Duplicate invoice numbers are also detected to prevent duplicate records.

## Future Improvements

- Add invoice search and filtering.
- Add invoice details and deletion functionality.
- Improve PDF extraction for different invoice formats.
- Add user authentication and authorization.
- Deploy the application to a cloud platform.

## Author

**Sarath Reddy**

GitHub: https://github.com/8186921

---
## Application Screenshot

![InvoiceGuard Dashboard](invoiceguard-dashboard.png)
*This project was developed as a Java Full Stack development project to demonstrate Spring Boot, REST APIs, Oracle Database integration, PDF processing, and invoice validation.*
