📚 Bookstore Management System

📌 Project Overview

The Bookstore Management System is a web-based application developed using Java Spring Boot. It allows users to browse books, search for books, manage a shopping cart, maintain a wishlist, place orders, and submit reviews.

The system also provides an Admin module for managing books, orders, and inventory.

🚀 Features

👤 User Features

- User registration and login
- Secure password encryption
- Browse books
- Search books by title and author
- View detailed book information
- Add books to cart
- Update cart quantities
- Remove books from cart
- Add books to wishlist
- Remove books from wishlist
- Checkout
- Place orders
- View order history
- Submit book reviews and ratings

👨‍💼 Admin Features

- Admin authentication
- Add books
- Edit books
- Delete books
- Manage authors and categories
- View all orders
- Update order status
- View inventory
- Monitor stock availability

🛠️ Technologies Used

- Java
- Spring Boot
- Spring MVC
- Spring Data JPA
- Spring Security
- Hibernate
- Thymeleaf
- MySQL
- Maven
- HTML
- CSS

🗄️ Database

The application uses MySQL.

Main database tables:

- users
- books
- authors
- categories
- cart_items
- wishlist_items
- orders
- order_items
- reviews

🔐 Security

Spring Security is used for authentication and authorization.

The application supports:

- USER role
- ADMIN role
- Password encryption using BCrypt
- Role-based access to Admin pages

📦 Project Structure

src/main/java/com/example/bookstore
├── config
├── controller
├── model
├── repository
└── service

src/main/resources
├── templates
├── static
└── application.properties

▶️ How to Run

1. Create the database

Create a MySQL database:

CREATE DATABASE bookstore_db;

2. Configure MySQL

Update "application.properties" with your MySQL username and password.

Example:

spring.datasource.url=jdbc:mysql://localhost:3306/bookstore_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

server.port=8081

3. Run the application

Open the project in IntelliJ IDEA and run the Spring Boot application.

Then open:

http://localhost:8081

👤 User Flow

Register
↓
Login
↓
Browse Books
↓
Book Details
↓
Add to Cart
↓
Checkout
↓
Place Order
↓
Order Confirmation
↓
Order History

👨‍💼 Admin Flow

Admin Login
↓
Admin Books
↓
Add / Edit / Delete Books
↓
Inventory Management
↓
Admin Orders
↓
Update Order Status

📋 Future Enhancements

- Online payment integration
- Email notifications
- Advanced book filtering
- Pagination improvements
- User profile management
- Order cancellation
- Product recommendations
- Deployment to a cloud platform

🎓 Conclusion

The Bookstore Management System demonstrates the development of a complete web application using Spring Boot, Spring Security, JPA, Thymeleaf, and MySQL.

The project provides separate user and administrator functionality and covers the complete bookstore workflow from browsing books to placing and managing orders.