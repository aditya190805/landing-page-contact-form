# Landing Page with Contact Form

## Description

This project is a simple landing page built using HTML, CSS, and JavaScript. It contains a contact form that sends data to a Spring Boot backend using a REST API.

## Technologies Used

- HTML5
- CSS3
- JavaScript
- Java
- Spring Boot
- REST API
- JSON

## Features

- Responsive landing page
- Contact form
- Spring Boot REST API
- Form submission using Fetch API
- Displays submitted data in the backend console

## How to Run

### Backend

1. Open the backend project in VS Code.
2. Run:

```bash
mvnw.cmd spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

### Frontend

Open `index.html` using Live Server.

## API

POST

```
http://localhost:8080/contact
```

Example Request

```json
{
    "name":"John",
    "email":"john@gmail.com",
    "message":"Hello"
}
```

Response

```
Form Submitted Successfully
```
