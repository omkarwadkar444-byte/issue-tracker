# Issue Tracker Application

## Overview

This is a full-stack Issue Tracker application built using **Spring Boot** for the backend and **Angular** for the frontend.
The application allows users to create, view, update, and manage issues with file attachments.

---

# Features Implemented

* Create new issues
* View list of issues
* Search issues by title
* Filter by status and priority
* Sort issues by created date
* View issue details
* Upload and download attachments
* REST API documentation with Swagger

---

# Tech Stack

### Backend

* Java 17
* Spring Boot 3
* Spring Data JPA
* MySQL
* Maven
* Swagger (OpenAPI)

### Frontend

* Angular 17
* TypeScript
* Bootstrap 5
* HTML/CSS

---

# Setup Instructions

## Backend Setup

1. Navigate to server folder

```
cd server
```

2. Configure database in `application.properties`

```
spring.datasource.url=jdbc:mysql://localhost:3306/issue_tracker
spring.datasource.username=root
spring.datasource.password=9833
```

3. Run Spring Boot application

```
mvn spring-boot:run
```

Backend runs at:

```
http://localhost:8080
```

Swagger API docs:

```
http://localhost:8080/swagger-ui.html
```

---

## Frontend Setup

Navigate to client folder

```
cd client
```

Install dependencies

```
npm install
```

Run Angular app

```
ng serve
```

Frontend runs at:

```
http://localhost:4200
```

---

# API Endpoints Summary

| Method | Endpoint                       | Description         |
| ------ | ------------------------------ | ------------------- |
| GET    | /api/issues                    | Get all issues      |
| GET    | /api/issues/{id}               | Get issue by ID     |
| POST   | /api/issues                    | Create new issue    |
| PUT    | /api/issues/{id}               | Update issue        |
| DELETE | /api/issues/{id}               | Delete issue        |
| POST   | /api/issues/{id}/attachments   | Upload attachment   |
| GET    | /api/attachments/{id}/download | Download attachment |

---

## Screenshots

### Issue List Page
![Issue List](screenshots/issue-list.png)

### Create Issue Page
![Create Issue](screenshots/create-issue.png)

### Issue Details Page
![Issue Details](screenshots/issue-details.png)

### Swagger API Documentation
![Swagger](screenshots/swagger.png)

---

# Known Limitations

* No authentication implemented
* File size validation not added
* Pagination not implemented for issue list

---

# Author

Omkar Wadkar
