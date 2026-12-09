# Kuber Manager – Personal Money Management System

## Project Overview
Kuber Manager is a web-based Personal Money Management System developed using Java. It helps users manage their income, expenses, budgets, and financial goals in one place.

The main objective is to make personal financial tracking simple and organized.

## Features
- User Registration and Login
- Secure Session Management
- Dashboard with Financial Summary
- Add Income and Expenses
- View Transaction History
- Edit and Delete Transactions
- Budget Management
- Financial Goal Management
- Savings Tracking

## Technologies Used
- **Backend:** Java, JSP, Servlets
- **Database:** MySQL
- **Database Connectivity:** JDBC
- **Frontend:** HTML, CSS, JSP
- **Server:** Apache Tomcat 10
- **Build Tool:** Maven
- **IDE:** IntelliJ IDEA
- **Version Control:** Git and GitHub

## Project Structure

```text
PersonalMoneyManagement/
│
├── kuber-web/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/kuber/
│   │       │       ├── dao/
│   │       │       ├── model/
│   │       │       ├── service/
│   │       │       └── servlet/
│   │       │
│   │       └── webapp/
│   │           ├── login.jsp
│   │           ├── register.jsp
│   │           ├── dashboard.jsp
│   │           ├── budget.jsp
│   │           ├── financial-goals.jsp
│   │           └── transaction-history.jsp
│   │
│   └── pom.xml
│
└── README.md
```

## Requirements
- JDK 17 or compatible version configured for the project
- Apache Tomcat 10.1
- MySQL Server
- IntelliJ IDEA or another Java IDE
- Maven

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/satyamtiwari829246/PersonalMoneyManagement.git
   ```

2. Open the project in IntelliJ IDEA.

3. Open the `kuber-web` folder as the Maven web project.

4. Configure your MySQL database connection in the project's database connection class.

5. Create the required database and tables according to the DAO classes.

6. Build the project:

   ```bash
   mvn clean package
   ```

7. Deploy the generated WAR file to Apache Tomcat 10.1.

8. Start Tomcat and open:

   `http://localhost:8080/kuber-web-1.0-SNAPSHOT/login.jsp`

## Team Members

| Name | Email | Role |
|---|---|---|
| Satyam Kumar | satyam.25scse1180984@galgotiasuniversity.ac.in | Project Developer |
| Ritikesh Kumar Das | ritikesh.25scse1330076@galgotiasuniversity.ac.in | Contributor |

## Repository

[GitHub – PersonalMoneyManagement](https://github.com/satyamtiwari829246/PersonalMoneyManagement)

## Future Improvements
- Monthly financial reports
- Data visualization with charts
- Improved validation and testing
- Additional financial analytics

---
**Project:** Kuber Manager – Personal Money Management System
