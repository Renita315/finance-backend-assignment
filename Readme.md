# Finance Data Processing Backend

## Overview
This project is a backend system developed for managing financial records and user roles in a finance dashboard.

It supports role-based access, financial data management, and summary analytics.

## Tech Stack
- Java
- Spring Boot
- Spring Data JPA
- H2 Database

## Features
- User management with roles (Viewer, Analyst, Admin)
- Create, view, and delete financial records
- Dashboard summary (total income, expense, balance)
- Basic validation and error handling

## API Endpoints

### Users
- POST /api/users

### Records
- POST /api/records
- GET /api/records
- DELETE /api/records/{id}

### Dashboard
- GET /api/dashboard

## How to Run
1. Clone the repository
2. Open in Eclipse
3. Run the main class (FinanceApp.java)
4. Access APIs using Postman

## Assumptions
- Authentication is not implemented (can be added later)
- Role-based access is simplified
- H2 database is used for easy setup

## Author
Renita Jesvina Lobo