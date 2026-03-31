# ITE5435 - Week 11 Assignment

## Overview
Spring Boot microservices assignment implementing an **Online Shopping** domain model
with Eureka service discovery, JPA, Thymeleaf, and MySQL.

## Project Structure
- `Assign4_EurekaServer` – Eureka discovery server
- `Assign4_EurekaService1` – Microservice registered with Eureka (WebUser & Customer flows)

## Domain Model
### Entities
- **WebUser** – login_id, password, state (UserState)
- **Customer** – id, address, phone, email
- **Account** – id, billing_address, is_closed, open/closed dates
- **ShoppingCart** – created date, holds LineItems
- **Order** – number, ordered/shipped dates, ship_to, status (OrderStatus), total
- **LineItem** – quantity, price; links ShoppingCart and Order to Products
- **Product** – id, name, supplier
- **Payment** – id, paid date, total, details

### Enumerations
- **UserState**: new, active, blocked, banned
- **OrderStatus**: new, hold, shipped, delivered, closed, banned

## Tech Stack
- Java / Spring Boot
- JPA / Hibernate
- Thymeleaf
- MySQL
- Netflix Eureka (Service Discovery)

## Setup
1. Start `Assign4_EurekaServer` first
2. Start `Assign4_EurekaService1`
3. Visit `http://localhost:8761` to view the Eureka dashboard

## Assignment Notes
- Each student completes one service
- 5% due for 1st attempt (in-class demo)

## Authors
- Ariunjargale Erdenebaatar
- Scarlett Jet
