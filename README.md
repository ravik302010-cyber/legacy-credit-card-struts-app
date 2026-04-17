# Legacy Credit Card Struts Application

A sample **legacy banking web application** built using **Apache Struts 1**, designed as a reference implementation for **credit card servicing workflows**.

This repository is intended for:

- legacy application assessment
- modernization POC
- Struts to Spring Boot migration
- JSP to modern UI migration
- code translation tool evaluation

---

## Features

The application includes the following core modules:

- **Customer Login**
- **Credit Card Summary**
- **Bill Payment**
- **Block Card**
- **Reward Points Summary**
- **Statement / Due Information**

---

## Technology Stack

- **Java 8+**
- **Apache Struts 1.3**
- **JSP**
- **Servlet API**
- **Maven**
- **WAR Deployment**
- **Tomcat / WebSphere compatible**

---

## Project Structure

```text
legacy-credit-card-struts-app/
│
├── README.md
├── pom.xml
│
├── src/main/java/com/bank/card/
│   ├── action/
│   ├── form/
│   └── service/
│
└── src/main/webapp/
    ├── *.jsp
    └── WEB-INF/
        ├── web.xml
        └── struts-config.xml