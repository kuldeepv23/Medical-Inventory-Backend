# 🏥 Medical Inventory Management System

An intelligent and efficient **Spring Boot-based web application** for managing medical stock, medicines, and suppliers — designed for pharmacies, distributors, and hospitals to streamline their daily inventory operations.

---

## 🚀 Overview

The **Medical Inventory Management System** helps you keep track of medicines, monitor stock levels, manage suppliers, and prevent expiry-related losses — all through a user-friendly interface backed by a powerful Java backend.

---

## ✨ Key Features

✅ **Medicine Management** – Add, update, and delete medicines with expiry tracking  
✅ **Stock Control** – Automatically monitor stock levels and prevent shortages  
✅ **Supplier Management** – Maintain supplier details and purchase records  
✅ **Real-time Updates** – Syncs inventory changes instantly  
✅ **Clean RESTful API** – Built with Spring Boot and easy to integrate with frontend frameworks (Angular / React)

---

## 🧰 Tech Stack

| Layer | Technology |
|-------|-------------|
| **Backend** | Java, Spring Boot, Spring Data JPA, Hibernate |
| **Database** | MySQL |
| **Build Tool** | Maven |
| **Version Control** | Git & GitHub |
| **Future Frontend (Optional)** | Angular / React |

---

## ⚙️ How to Run the Project

1. **Clone the repository**
   ```bash
   git clone https://github.com/kuldeepv23/Medical-Inventory-Backend.git
   ```

2. **Open the project** in your favorite IDE (IntelliJ IDEA, VS Code, or Eclipse).

3. **Set up the database**
    - Create a MySQL database (e.g., `medical_inventory`)
    - Update your database credentials in  
      `src/main/resources/application.properties`:
      ```properties
      spring.datasource.username=your_username
      spring.datasource.password=your_password
      ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```
   The app will start at `http://localhost:8080`

---

## 📡 Example API Endpoints

| Method | Endpoint | Description |
|--------|-----------|-------------|
| GET | `/api/medicines` | Fetch all medicines |
| POST | `/api/medicines` | Add new medicine |
| PUT | `/api/medicines/{id}` | Update medicine info |
| DELETE | `/api/medicines/{id}` | Remove a medicine |
| GET | `/api/suppliers` | List all suppliers |

---

## 🌟 Future Enhancements

🚧 **Coming Soon**
- Frontend (Angular or React) integration
- Authentication & Role-based Access Control
- Interactive Dashboard with analytics & charts
- PDF & Excel reports for medicine stock

---

## 👨‍💻 Author

**Kuldeep Vishwakarma**  
💼 Java Developer | Spring Boot | REST APIs | MySQL  
📧 [Email Me](mailto:kuldeepv2311@example.com)  
🌐 [LinkedIn Profile](https://www.linkedin.com/in/kuldeepvishwakarma23/)

---

⭐ *If you like this project, give it a star on GitHub! It motivates me to build more useful applications.* ⭐
