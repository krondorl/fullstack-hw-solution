# Fullstack Homework Solution

## How to Run

- in `backend` folder
  - docker, `docker compose up`
  - Spring Boot from maven `./mvnw spring-boot:run` (macOs, Linux) or `.\mvnw.cmd spring-boot:run` (Windows Powershell)
- in `frontend/dashboard` folder
  - install `npm i`
  - run `npm run dev`

## Frontend

Open browser at `http://localhost:3000/`

## Backend

You can test the server at `http://localhost:8080/`.

For example `GET http://localhost:8080/sensors`

## Architecture

### FE

- routing and framework: Next.js
- fetch, cache, sync: Tanstack Query

### BE

- already given stack
- Optional types

## Test Environment

### macOs

- Node.js 26.13.1
- Apache Maven 3.10.3
- Java 25.0.5.1, vendor: Eclipse Adoptium
- containers: Rancher Desktop
- Terminal
- Postman Desktop

## Screenshots

![Intro Screen](docs/fe1.png)

![Sensors](docs/fe2.png)

![Sensor Readings](docs/fe3.png)

![Alerts](docs/fe4.png)