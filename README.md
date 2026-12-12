# Pharmacy Management System

A beginner-friendly Java Maven Servlet web application.

## Technology
- Java 17
- Maven
- Jakarta Servlet 6.0
- HTML and CSS
- Apache Tomcat 10.1+

## Features
- Add and delete medicines
- View medicine inventory
- Update stock quantities
- Highlight low-stock medicines (10 or fewer)
- Record sales and automatically reduce stock
- View sales history

## Run
1. Extract the ZIP.
2. Open the folder containing `pom.xml` in Eclipse or IntelliJ as a Maven project.
3. Run `mvn clean package`.
4. Deploy `target/PharmacyManagementSystem.war` to Apache Tomcat 10.1 or later.
5. Open `http://localhost:8080/PharmacyManagementSystem/`.

## Note
This educational demo stores data in Java in-memory lists. Data resets when the server restarts. It has no database, authentication, prescription validation, tax calculation, or production security controls. Do not use it to manage real pharmacy operations.
