# 🛒 Swag Labs Automation Testing Project

## 📌 Description

This project is an automated testing framework built to test the functionality of the Swag Labs web application. It uses Selenium WebDriver with TestNG to perform end-to-end testing of key features like login, add to cart, and checkout.

The project follows a structured approach using Page Object Model (POM) for better maintainability and readability.

---

## 🚀 Features

* ✅ Automated Login Testing
* ✅ Add Product to Cart
* ✅ Checkout Process Automation
* ✅ Validation using TestNG Assertions
* ✅ Page Object Model (POM) design pattern
* ✅ Reusable test components

---

## 🛠️ Tech Stack

* **Language:** Java
* **Automation Tool:** Selenium WebDriver
* **Testing Framework:** TestNG
* **Build Tool:** (Add if using Maven/Gradle)
* **IDE:** VS Code / IntelliJ IDEA / Eclipse

---

## 📂 Project Structure

```
project/
│── base/
│   └── BaseTest.java
│
│── pages/
│   ├── LoginPage.java
│   ├── AddToCartPage.java
│   ├── CheckOutPage.java
│
│── tests/
│   ├── LoginTest.java
│   ├── AddtocartTest.java
│   ├── CheckOutTest.java
```

---

## ▶️ How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/Sen-Tamil96/Tamil.git
```

2. Open the project in your IDE

3. Install dependencies (if using Maven):

```bash
mvn clean install
```

4. Run TestNG test files:

* Run `LoginTest.java`
* Run `AddtocartTest.java`
* Run `CheckOutTest.java`

---

## 🧪 Test Scenarios Covered

### 🔐 Login Test

* Valid login with correct credentials
* Verifies page title after login

### 🛒 Add to Cart Test

* Login to application
* Add product to cart
* Navigate to checkout page

### 💳 Checkout Test

* Complete checkout form
* Place order
* Validate order success message

---

## 📸 Output



---

## 🎯 Learning Outcome

* Hands-on experience with Selenium WebDriver
* Understanding of TestNG framework
* Implementation of Page Object Model (POM)
* Writing reusable and maintainable automation code

---

## 👤 Author

**Sen Tamil**
GitHub: https://github.com/Sen-Tamil96

---

## ⭐ Note

This project is created for learning and demonstrating automation testing skills. Feedback and improvements are always welcome!
