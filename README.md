# Smart Service Scheduler

A full-stack web application developed using Spring Boot and MySQL for managing service bookings and appointments. The system provides a centralized platform where users can browse services, schedule appointments, and track booking history, while admins can manage services and bookings efficiently.

## Features

* User Signup and Login Authentication
* Service Catalog Management
* Appointment Booking System
* Booking History and Status Tracking
* Real-time Form Validation
* Admin Dashboard for Managing Services
* RESTful API-based Backend
* Dynamic UI Updates without Page Reload

## Tech Stack

### Frontend

* HTML5
* CSS3
* JavaScript

### Backend

* Java
* Spring Boot
* Spring Data JPA
* REST APIs

### Database

* MySQL

## Database Design

The system uses a relational database structure with:

* Users Table
* Services Table
* Bookings Table

Foreign Key constraints are implemented to maintain referential integrity between bookings and services.

## Key Functionalities

### User Module

* Register/Login
* Browse services
* Book appointments
* Update or cancel bookings
* View booking history

### Admin Module

* Add, update, or delete services
* Manage booking records
* Automatic cascade deletion of related booking data

## Project Highlights

* Implemented CRUD operations using Spring Boot and JDBC/JPA
* Used REST APIs for frontend-backend communication
* Applied form validations for phone numbers, dates, and inputs
* Maintained booking consistency using relational database concepts
* Built asynchronous interactions using JavaScript Fetch API


