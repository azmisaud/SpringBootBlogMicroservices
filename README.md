# Spring Boot Microservices Blog Platform

This project is a demonstration of a microservices architecture built with Spring Boot. It implements a simple blog platform by decoupling functionalities into two independent services: a **User Service** and a **Post Service**. This approach showcases a modern, scalable, and maintainable way to build backend systems.

## Architecture Overview

The application is composed of two core microservices that communicate with each other over REST APIs. Each service has its own dedicated database, ensuring loose coupling and independent scalability.

* **User Service**: The single source of truth for all user-related data. It handles user creation, retrieval, and management.
* **Post Service**: Manages all blog post-related data. Before creating a post, it communicates with the User Service to validate the existence of the author.

```
+-----------------+      +-----------------+
|   API Gateway   |----->|   User Service  |
| (Future Scope)  |      | (Port 8081)     |
+-----------------+      +-----------------+
        |                |
        |                +-----------------+
        |                |   MySQL DB      |
        |                | (user_service_db)|
        |                +-----------------+
        |
        |
        |                +-----------------+      +-----------------+
        +--------------->|   Post Service  |----->|   User Service  |
                         | (Port 8082)     |      | (for validation)|
                         +-----------------+      +-----------------+
                                 |
                                 +-----------------+
                                 |   MySQL DB      |
                                 | (post_service_db)|
                                 +-----------------+
```

## Features

### User Service
* **CRUD Operations**: Full API for creating, reading, updating, and deleting users.
* **Data Isolation**: Manages its own `user_service_db` database.
* **Validation Endpoint**: Provides an endpoint for other services to verify user existence.

### Post Service
* **CRUD Operations**: Full API for creating, reading, updating, and deleting blog posts.
* **Inter-Service Communication**: Communicates with the User Service via a REST call to validate authors before creating a post.
* **Data Isolation**: Manages its own `post_service_db` database.

## Technologies Used

* **Framework**: Spring Boot 3
* **Language**: Java 17
* **Data Persistence**: Spring Data JPA & Hibernate
* **Database**: MySQL
* **Inter-Service Communication**: `RestTemplate`
* **Build Tool**: Maven

## Getting Started

### 1. Prerequisites
* Java 17 or later installed.
* Maven installed.
* MySQL Server running.

### 2. Clone the Repository
```bash
git clone https://github.com/azmisaud/SpringBootBlogMicroservices.git
cd SpringBootBlogMicroservices
```

### 3. Database Configuration
Both services require a password to connect to MySQL. It is highly recommended to use environment variables.

Open a terminal and set the password:
* **macOS/Linux:**
    ```bash
    export DB_PASSWORD="your_mysql_password"
    ```
* **Windows (CMD):**
    ```bash
    set DB_PASSWORD=your_mysql_password
    ```
The application properties in each service are configured to read this variable. The databases (`user_service_db` and `post_service_db`) will be created automatically.

### 4. Running the Services
You need to run both applications simultaneously in separate terminal windows.

* **Terminal 1: Start the User Service**
    ```bash
    cd userservice
    ./mvnw spring-boot:run
    ```
    The User Service will start on `http://localhost:8081`.

* **Terminal 2: Start the Post Service**
    ```bash
    cd postservice
    ./mvnw spring-boot:run
    ```
    The Post Service will start on `http://localhost:8082`.

## API Endpoints

### User Service (`http://localhost:8081`)
* `POST /api/users`: Create a new user.
* `GET /api/users/{id}`: Get a user by their ID.
* `GET /api/users`: Get a list of all users.

### Post Service (`http://localhost:8082`)
* `POST /api/posts`: Create a new post.
* `GET /api/posts/{id}`: Get a post by its ID.
* `GET /api/posts`: Get a list of all posts.

### How to Create a Post
To create a post, you must provide the `authorId` of an existing user that has already been created in the User Service.

* **Method**: `POST`
* **URL**: `http://localhost:8082/api/posts`
* **Body (JSON)**:
    ```json
    {
        "title": "My First Microservice Post",
        "content": "This is a post created via the Post Service.",
        "authorId": 1
    }
    ```
The Post Service will make a background API call to `http://localhost:8081/api/users/1` to verify the author exists before saving the post.
