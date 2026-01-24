# Product API Demo

This is a Spring Boot application that provides a RESTful API for managing products. It persists data using MongoDB.

## Technologies Used

*   **Java**: 17
*   **Framework**: Spring Boot 3.2.2
*   **Database**: MongoDB
*   **Build Tool**: Maven

## Prerequisites

Before running the application, ensure you have the following installed:

*   [Java Development Kit (JDK) 17](https://adoptium.net/)
*   [MongoDB](https://www.mongodb.com/try/download/community) (running on default port `27017`)

## Getting Started

### 1. Database Setup

Ensure your local MongoDB instance is running. The application will attempt to connect to `mongodb://localhost:27017/productdb` by default.

### 2. Build and Run

```bash
mvn spring-boot:run
```

The application will be accessible at `http://localhost:8080`.

## API Endpoints

Base URL: `http://localhost:8080/api/products`

### 1. Create a Product

*   **Method**: `POST`
*   **URL**: `/api/products`
*   **Content-Type**: `application/json`
*   **Body**:
    ```json
    {
      "name": "Smartphone",
      "category": "Electronics",
      "price": 699.99
    }
    ```
*   **cURL Command**:
    ```bash
    curl -X POST -H "Content-Type: application/json" -d '{"name":"Smartphone","category":"Electronics","price":699.99}' http://localhost:8080/api/products
    ```

### 2. Get All Products

*   **Method**: `GET`
*   **URL**: `/api/products`
*   **Response**: Returns a JSON array of all stored products.
*   **cURL Command**:
    ```bash
    curl http://localhost:8080/api/products
    ```

### 3. Update a Product

*   **Method**: `PUT`
*   **URL**: `/api/products/{id}`
*   **Content-Type**: `application/json`
*   **Body**:
    ```json
    {
      "name": "Smartphone Pro",
      "category": "Electronics",
      "price": 799.99
    }
    ```
*   **cURL Command**:
    ```bash
    curl -X PUT -H "Content-Type: application/json" -d '{"name":"Smartphone Pro","category":"Electronics","price":799.99}' http://localhost:8080/api/products/<id>
    ```

### 4. Delete a Product

*   **Method**: `DELETE`
*   **URL**: `/api/products/{id}`
*   **Response**: Returns `204 No Content` on success.
*   **cURL Command**:
    ```bash
    curl -X DELETE http://localhost:8080/api/products/<id>
    ```