# 🍔 Mini-Zomato – Food Ordering Application

A full-stack food ordering web application inspired by Zomato, built using **Java Spring Boot, React, and MySQL**. The application allows users to explore restaurants, browse menus, manage carts, and place food orders. It also provides an admin dashboard for managing restaurants, food items, and customer orders.

## 🚀 Features

### 👤 User Features
- User registration and login.
- JWT-based authentication.
- Browse available restaurants.
- View restaurant menus and food items.
- Add and remove items from the cart.
- Place food orders through checkout.
- View personal order history.

### 🔐 Admin Features
- Role-based access control (USER and ADMIN).
- Admin dashboard.
- Add, view, and delete restaurants.
- Add, view, update, and delete food items.
- View all customer orders.
- Update order statuses.

## 🛠️ Technologies Used

### Backend
- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- Spring Security
- JWT Authentication
- Maven
- REST APIs

### Frontend
- React.js
- JavaScript
- HTML5
- CSS3
- Axios
- React Router
- Vite

### Database
- MySQL

### Tools
- IntelliJ IDEA
- Visual Studio Code
- Postman
- Git & GitHub

## 📂 Project Structure

```text
Mini-Zomato/
│
├── foodapp/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── foodapp-frontend/
│   ├── src/
│   ├── public/
│   ├── package.json
│   └── ...
│
└── README.md
```

## ⚙️ Installation and Setup

### Prerequisites
- Java JDK
- Node.js and npm
- MySQL
- Maven

### 1. Clone the Repository

```bash
git clone https://github.com/Gokulg-037/Mini-Zomato-Food-Ordering-App.git
cd Mini-Zomato-Food-Ordering-App
```

### 2. Configure MySQL

Create a database:

```sql
CREATE DATABASE foodapp;
```

Configure your database connection and JWT secret using environment variables in the backend.

### 3. Run the Backend

Navigate to the backend folder:

```bash
cd foodapp
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

Backend runs at:

`http://localhost:8080`

### 4. Run the Frontend

Open another terminal:

```bash
cd foodapp-frontend
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm run dev
```

Frontend runs at:

`http://localhost:5173`

## 🔑 Authentication

The application uses JWT-based authentication to secure API endpoints. Role-based authorization separates normal user access from administrative operations.

## 📌 Future Enhancements

- Online payment integration.
- Restaurant search and filtering.
- Food ratings and reviews.
- Order tracking.
- Deployment to cloud platforms.

## 👨‍💻 Author

**Gokul Ganesh**

- GitHub: https://github.com/Gokulg-037

---

⭐ If you find this project interesting, consider giving the repository a star!