# Java Auction Site

This is a simple, full-stack auction site built with Java and Spring Boot for the backend, and vanilla HTML, CSS, and JavaScript for the frontend.

## Features

-   View a list of all auction items.
-   View detailed information for a single auction item.
-   Place bids on items.
-   Real-time countdown timers for each auction.
-   Mock data is pre-loaded on application startup.

## How to Run Locally

### Prerequisites

-   Java 17 or later
-   Maven 3.6 or later

### Build the Project

First, build the project using Maven. This will compile the code and copy the frontend files to the correct directory for the backend to serve.

```bash
mvn clean install
```

### Run the Application

Once the project is built, you can run the Spring Boot application using the following command:

```bash
mvn -pl backend spring-boot:run
```

The application will start on port `8080`.

### Accessing the Application

-   **Auction Site**: Open your web browser and navigate to `http://localhost:8080`.
-   **H2 Database Console**: To view the in-memory database, navigate to `http://localhost:8080/h2-console`.
    -   **JDBC URL**: `jdbc:h2:mem:testdb`
    -   **Username**: `sa`
    -   **Password**: (leave blank)
