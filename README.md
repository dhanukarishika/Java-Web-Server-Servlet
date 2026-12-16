# Java Web Server and Servlet Assignments

## Overview

This repository contains BridgeLabz learning assignments
covering web servers, HTTP communication, Apache Tomcat,
Java Servlets, user registration and login validation.

## Technologies Used

- Java 17
- Maven
- Apache Tomcat 9
- Java Servlet API
- JSP and HTML
- Nginx
- JSON Server
- JUnit
- Git and GitHub

## Implemented Use Cases

| Assignment | Description |
|---|---|
| Simple Web Server | Java HTTP Server with request handlers |
| User Registration Module | Reusable name and password validation |
| Servlet UC1 | FirstServlet and Tomcat deployment |
| Servlet UC2 | Login form and predefined user authentication |
| Servlet UC3 | Name validation |
| Servlet UC4 | Password validation |
| Nginx | Static content serving and reverse proxy |

## Branch Structure

| Branch | Purpose |
|---|---|
| main | Project documentation |
| develop | Integrated implementations |
| feature/simple-web-server | Java HTTP Server |
| feature/UC1-UserRegistrationModule | User registration module |
| feature/Servlet-UC1-FirstServlet | First Servlet |
| feature/Servlet-UC2-LoginServlet | Login Servlet |
| feature/Servlet-UC3-NameValidation | Name validation |
| feature/Servlet-UC4-PasswordValidation | Password validation |

## Project Structure

The develop branch contains:

    Java-Web-Server-Servlet/
    ├── simple-web-server/
    ├── user-registration/
    ├── login-servlet/
    ├── nginx-demo/
    ├── pom.xml
    └── .gitignore

## Getting Started

Clone the repository:

    git clone https://github.com/dhanukarishika/Java-Web-Server-Servlet.git
    cd Java-Web-Server-Servlet
    git switch develop

Build the project:

    mvn clean package

Run unit tests:

    mvn clean test

## Simple Java Web Server

The Java HTTP Server runs on port 9000.

| Endpoint | Method | Purpose |
|---|---|---|
| / | GET | Welcome response |
| /echoHeader | GET | Request headers |
| /echoGet | GET | Query parameters |
| /echoPost | POST | Request body |

## Servlet Application

Deploy the generated login-servlet.war file from
login-servlet/target/ to the Tomcat webapps directory.

Start Apache Tomcat and access:

- http://localhost:8080/login-servlet/
- http://localhost:8080/login-servlet/FirstServlet
- http://localhost:8080/login-servlet/login.html

### Demo Login Credentials

- Username: Narayan
- Password: BridgeLabz1@

These credentials are for educational purposes only.

### Validation Rules

Name:

- Must start with an uppercase letter.
- Must contain at least three letters.

Password:

- Minimum eight characters.
- At least one uppercase letter.
- At least one numeric digit.
- Exactly one special character.

## Nginx and Reverse Proxy

Start JSON Server:

    npx --yes json-server@0.17.4 nginx-demo/db.json --port 3000

Validate and start Nginx:

    nginx -p "$PWD/nginx-demo/" -c nginx.conf -t
    nginx -p "$PWD/nginx-demo/" -c nginx.conf

Endpoints:

- Static website: http://localhost:8081/
- JSON Server: http://localhost:3000/employees
- Reverse proxy: http://localhost:8081/api/employees

Stop Nginx:

    nginx -p "$PWD/nginx-demo/" -c nginx.conf -s stop

## Learning Outcomes

- Understanding HTTP request and response handling.
- Working with Java HTTP Server.
- Configuring Nginx and reverse proxy.
- Deploying servlet applications using Apache Tomcat.
- Handling HTML forms and JSP responses.
- Implementing reusable validation logic.
- Writing unit tests using JUnit.
- Following feature-based Git branching and development.

## Author

**Rishika Dhanuka**

BridgeLabz Training Assignments

GitHub: [dhanukarishika](https://github.com/dhanukarishika)
