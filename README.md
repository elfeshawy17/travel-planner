# Travel Planner

Travel Planner is a full-stack application designed to manage and discover travel destinations. It features an Admin Dashboard for fetching external destination data, saving it to a local database, and managing existing records.

## Project Structure

This repository is organized as a monorepo containing both the frontend and backend applications:

* `travel-planner-backend/`: A Spring Boot application providing the REST API, database integration, and JWT-based authentication.
* `travel-planner-frontend/`: An Angular application providing the user interface and admin dashboard.

## Prerequisites

Before running the application, ensure you have the following installed:

* Java Development Kit (JDK) 17 or higher
* Node.js (v18 or higher) and npm
* MySQL Server (v8.0 or higher)
* Angular CLI (`npm install -g @angular/cli`)

## Backend Setup

### 1. Database Configuration

1. Open your MySQL terminal or a tool like MySQL Workbench.
2. Create a new database named `travels_db`:

```sql
CREATE DATABASE travels_db;
```

### 2. Environment Variables

To keep sensitive information secure, the backend uses environment variables.

1. Navigate to the `travel-planner-backend/` directory.
2. Create a file named `.env` and add the following configuration, replacing the values with your local database credentials:

```plaintext
DB_URL=jdbc:mysql://localhost:3306/travels_db
DB_USERNAME=your_mysql_username
DB_PASSWORD=your_mysql_password
JWT_SECRET=your_custom_secret_key_at_least_32_characters
```

**Note:** The `application.properties` file is configured to automatically import these values from the `.env` file.

### 3. Run the Backend

1. In your terminal, navigate to the `travel-planner-backend/` directory.
2. Run the Spring Boot application using Maven:

```bash
./mvnw spring-boot:run
```

3. The backend server will start at `http://localhost:8080`.
4. You can access the API documentation (Swagger UI) at `http://localhost:8080/swagger-ui/index.html`.

## Frontend Setup

### 1. Install Dependencies

1. Navigate to the `travel-planner-frontend/` directory.
2. Install the required npm packages:

```bash
npm install
```

### 2. Configure API Endpoint

1. Ensure the `src/app/core/api/api-configuration.ts` (or equivalent generated config) points to the backend URL: `http://localhost:8080`.

### 3. Run the Frontend

1. In the `travel-planner-frontend/` directory, start the Angular development server:

```bash
npm start
```

2. The application will be available at `http://localhost:4200`.
