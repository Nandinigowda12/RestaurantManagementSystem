# 🍽️ Restaurant Management System

A Java-based web application that simplifies restaurant food ordering through dynamic food menus, user authentication, shopping cart management, and order processing.

## 🚀 Project Overview

The Restaurant Management System is developed using Java technologies to provide an online food ordering experience.

Customers can register, log in, explore food categories, browse available food items, add products to their cart, and place orders.

The application follows a layered architecture using Java Servlets, JSP, JDBC, and MySQL to separate presentation, business logic, and database operations.

## 🛠️ Technology Stack

| Category | Technologies |
|---|---|
| Backend | Java 17, Servlets |
| Frontend | JSP, HTML5, CSS3, JavaScript |
| Database | MySQL |
| Connectivity | JDBC |
| Security | BCrypt Password Hashing |
| Server | Apache Tomcat 10 |
| Build Tool | Maven |
| Version Control | Git, GitHub |
| IDE | Eclipse |

## ✨ Core Features

**1. User Authentication**
- User registration and login
- Secure password hashing using BCrypt
- Session-based authentication

**2. Food Menu Management**
- Display food items dynamically
- Browse food categories
- Retrieve food details from MySQL
- Display food images and prices

**3. Shopping Cart**
- Add food items to cart
- Increase and decrease quantities
- Remove items
- Automatically calculate total price

**4. Order Processing**
- Collect customer information
- Capture mobile number and delivery address
- Display order summary
- Process customer orders

## 🏗️ Application Architecture

The project follows a layered MVC-based architecture.

| Layer | Responsibility |
|---|---|
| Model | Represents application data |
| DAO | Executes database operations using JDBC |
| Controller | Handles HTTP requests using Servlets |
| View | Displays dynamic content using JSP |
| Database | Stores users, food items, categories, and orders |

### Application Flow

```text
Customer
   |
   v
JSP Pages
   |
   v
Servlet Controller
   |
   v
DAO Layer
   |
   v
JDBC
   |
   v
MySQL Database
```

## 🗄️ Database Design

**Database:** `restaurant_management`

The application uses five main tables:

| Table | Purpose |
|---|---|
| users | Stores user information |
| categories | Stores food categories |
| food_items | Stores food details and prices |
| orders | Stores customer order information |
| order_items | Stores individual order items and quantities |

### Sample Food Categories

- Starters
- Main Course
- Biryani
- Desserts
- Drinks

## 📂 Project Structure

```text
RestaurantManagementSystem/
│
├── src/main/java/com/restaurant/
│   ├── controller/
│   │   ├── FoodServlet.java
│   │   ├── LoginServlet.java
│   │   ├── RegisterServlet.java
│   │   └── PlaceOrderServlet.java
│   │
│   ├── dao/
│   │   └── FoodDAO.java
│   │
│   ├── model/
│   │   └── Food.java
│   │
│   └── util/
│       └── DBConnection.java
│
├── src/main/webapp/
│   ├── index.jsp
│   ├── menu.jsp
│   ├── login.jsp
│   ├── register.jsp
│   └── checkout.jsp
│
├── pom.xml
└── README.md
```

## ⚙️ Installation and Execution

### Prerequisites

- JDK 17
- Eclipse IDE
- Apache Tomcat 10
- MySQL Server
- MySQL Workbench
- Maven

### Setup Instructions

**1. Clone the repository**

```bash
git clone YOUR_REPOSITORY_URL
```

**2. Create the database**

```sql
CREATE DATABASE restaurant_management;
```

**3. Configure database connectivity**

Update your MySQL username, password, and database URL in `DBConnection.java`.

**4. Import the project**

Import the project into Eclipse as an Existing Maven Project.

**5. Update Maven dependencies**

Right-click the project → Maven → Update Project.

**6. Run the application**

Run the project on Apache Tomcat 10.

**7. Open in browser**

```text
http://localhost:8080/RestaurantManagementSystem/
```

## 🔄 Version Control – Git and GitHub

Git is used to track source code changes and maintain project versions.

GitHub is used to host the project repository and maintain its development history.

### Git Workflow

```bash
git init
git add .
git commit -m "Initial project commit"
git push origin main
```

Other useful commands:

```bash
git status
git pull origin main
git branch
git log
```

## 🎓 Key Technical Learnings

- Implemented Java Servlet-based request handling.
- Applied MVC and layered architecture principles.
- Integrated MySQL using JDBC.
- Developed database access using DAO classes.
- Implemented user authentication and password hashing.
- Managed shopping cart operations.
- Worked with Maven dependencies and Tomcat deployment.
- Practised Git-based source code management.

## 👩‍💻 Author

**Nandini Koneru**

MCA Graduate | Java Backend Developer

**Technical Skills:** Java | JDBC | Servlets | JSP | MySQL | HTML5 | CSS3 | Git | GitHub

**GitHub:** https://github.com/your-username

---

⭐ Thank you for exploring my Restaurant Management System project!
