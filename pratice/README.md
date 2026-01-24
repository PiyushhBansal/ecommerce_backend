# 🛒 E-Commerce Backend API

A complete Spring Boot REST API for an e-commerce platform with Razorpay payment gateway integration. This project implements a full shopping cart system, order management, and secure payment processing.

## 📋 Table of Contents

- [Features](#-features-implemented)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [API Documentation](#-api-documentation)
- [Setup & Installation](#-setup--installation)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [Testing](#-testing)
- [Payment Flow](#-payment-flow)
- [Database Schema](#-database-schema)

## 🚀 Features Implemented

### ✅ Product Management
- Create new products with name, description, price, and stock
- Retrieve all available products
- Automatic stock management

### ✅ Shopping Cart
- Add products to user's cart
- View cart items by user ID
- Clear cart after order creation
- Quantity management

### ✅ Order Management
- Create orders from cart items
- Automatic stock validation
- Order total calculation
- Order status tracking (CREATED, PAID, FAILED)
- OrderItems persistence with historical pricing

### ✅ Payment Integration (Razorpay)
- Secure payment initiation
- Razorpay order creation
- Webhook handling with signature verification
- Payment status management
- Order status updates based on payment

## 🛠️ Technology Stack

- **Framework**: Spring Boot 3.2.2
- **Language**: Java 17
- **Database**: MongoDB (MongoDB Atlas)
- **Payment Gateway**: Razorpay (Java SDK 1.4.3)
- **Build Tool**: Maven
- **Libraries**: 
  - Lombok (for boilerplate code reduction)
  - Spring Data MongoDB
  - Spring Web

## 📦 Project Structure

```
pratice/
├── pom.xml                                    # Maven dependencies
├── README.md                                  # This file
├── SUBMISSION_CHECKLIST.md                    # Submission checklist
└── src/
    └── main/
        ├── java/org/example/
        │   ├── EcommerceApplication.java     # Main Spring Boot application
        │   ├── controller/                    # REST Controllers (4 files)
        │   │   ├── ProductController.java
        │   │   ├── CartController.java
        │   │   ├── OrderController.java
        │   │   └── WebhookController.java
        │   ├── service/                       # Business Logic (4 files)
        │   │   ├── ProductService.java
        │   │   ├── CartService.java
        │   │   ├── OrderService.java
        │   │   └── PaymentService.java
        │   ├── repository/                   # Data Access Layer (6 files)
        │   │   ├── ProductRepository.java
        │   │   ├── CartRepository.java
        │   │   ├── OrderRepository.java
        │   │   ├── OrderItemRepository.java
        │   │   ├── PaymentRepository.java
        │   │   └── UserRepository.java
        │   ├── model/                        # Entity Models (6 files)
        │   │   ├── Product.java
        │   │   ├── User.java
        │   │   ├── CartItem.java
        │   │   ├── Order.java
        │   │   ├── OrderItem.java
        │   │   └── Payment.java
        │   └── dto/                          # Data Transfer Objects (3 files)
        │       ├── ProductRequest.java
        │       ├── AddToCartRequest.java
        │       └── PaymentWebhookRequest.java
        └── resources/
            └── application.properties        # Configuration file
```

## 📝 API Documentation

### Base URL
```
http://localhost:8081
```

### Product Endpoints

#### 1. Create Product
```http
POST /api/products
Content-Type: application/json

{
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 75000.0,
  "stock": 15
}
```

**Response:**
```json
{
  "id": "65a1b2c3d4e5f6g7h8i9j0k1",
  "name": "Gaming Laptop",
  "description": "High-performance gaming laptop",
  "price": 75000.0,
  "stock": 15
}
```

#### 2. Get All Products
```http
GET /api/products
```

**Response:**
```json
[
  {
    "id": "65a1b2c3d4e5f6g7h8i9j0k1",
    "name": "Gaming Laptop",
    "description": "High-performance gaming laptop",
    "price": 75000.0,
    "stock": 15
  }
]
```

### Cart Endpoints

#### 3. Add to Cart
```http
POST /api/cart/add
Content-Type: application/json

{
  "userId": "user123",
  "productId": "65a1b2c3d4e5f6g7h8i9j0k1",
  "quantity": 2
}
```

#### 4. Get User's Cart
```http
GET /api/cart/{userId}
```

**Example:**
```http
GET /api/cart/user123
```

#### 5. Clear Cart
```http
DELETE /api/cart/{userId}/clear
```

### Order Endpoints

#### 6. Create Order
```http
POST /api/orders
Content-Type: application/json

{
  "userId": "user123"
}
```

**Response:**
```json
{
  "id": "order123",
  "userId": "user123",
  "totalAmount": 150000.0,
  "status": "CREATED",
  "createdAt": "2026-01-24T16:30:00Z"
}
```

#### 7. Get Order
```http
GET /api/orders/{orderId}
```

#### 8. Get Order Items
```http
GET /api/orders/{orderId}/items
```

**Response:**
```json
[
  {
    "id": "item123",
    "orderId": "order123",
    "productId": "65a1b2c3d4e5f6g7h8i9j0k1",
    "quantity": 2,
    "price": 75000.0
  }
]
```

#### 9. Initiate Payment
```http
POST /api/orders/{orderId}/payment
```

**Response:**
```json
{
  "paymentId": "order_razorpay123",
  "amount": 150000.0,
  "currency": "INR",
  "keyId": "rzp_test_xxxxx",
  "orderId": "order123"
}
```

### Webhook Endpoint

#### 10. Payment Webhook (Called by Razorpay)
```http
POST /api/webhooks/payment
Content-Type: application/json

{
  "orderId": "order123",
  "paymentId": "pay_razorpay123",
  "status": "SUCCESS",
  "signature": "razorpay_signature_hash"
}
```

## ⚙️ Setup & Installation

### Prerequisites

- **Java**: JDK 17 or higher
- **Maven**: 3.6+ (or use Maven wrapper)
- **MongoDB**: MongoDB Atlas account (or local MongoDB instance)
- **Razorpay Account**: Test/Live API keys
- **IDE**: IntelliJ IDEA (recommended) or any Java IDE

### Installation Steps

1. **Clone or Download the Project**
   ```bash
   cd /path/to/pratice
   ```

2. **Open in IntelliJ IDEA**
   - File → Open → Select `pratice` folder
   - IntelliJ will detect Maven project automatically

3. **Wait for Maven Sync**
   - IntelliJ will download all dependencies automatically
   - Check bottom-right corner for progress
   - This may take 2-5 minutes on first run

4. **Configure Application Properties**
   - Open `src/main/resources/application.properties`
   - Update MongoDB connection string
   - Add Razorpay API keys

## 🔧 Configuration

### Application Properties

Edit `src/main/resources/application.properties`:

```properties
# MongoDB Configuration
spring.data.mongodb.uri=mongodb+srv://username:password@cluster.mongodb.net/database?appName=AppName

# Server Configuration
server.port=8081

# Razorpay Configuration
razorpay.key.id=rzp_test_xxxxxxxxxxxxx
razorpay.key.secret=your_razorpay_secret_key
```

### MongoDB Setup

1. Create account at [MongoDB Atlas](https://www.mongodb.com/cloud/atlas)
2. Create a cluster (free tier available)
3. Get connection string
4. Update `application.properties` with your connection string

### Razorpay Setup

1. Sign up at [Razorpay](https://razorpay.com)
2. Go to Dashboard → Settings → API Keys
3. Generate test API keys
4. Update `application.properties` with Key ID and Secret

## 🏃 Running the Application

### Method 1: IntelliJ IDEA (Recommended)

1. Open `EcommerceApplication.java`
2. Right-click → Run 'EcommerceApplication.main()'
3. Or click the green play button ▶️
4. Check console for: `Started EcommerceApplication`

### Method 2: Maven Command Line

```bash
mvn spring-boot:run
```

### Method 3: Build JAR and Run

```bash
mvn clean package
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar
```

### Verify Application is Running

- Check console for: `Tomcat started on port 8081`
- Open browser: `http://localhost:8081/api/products`
- Should return: `[]` (empty array)

## 🧪 Testing

### Using Postman

1. Import the following requests:

**Create Product:**
```
POST http://localhost:8081/api/products
Body (JSON):
{
  "name": "Test Product",
  "description": "Test Description",
  "price": 1000.0,
  "stock": 10
}
```

**Get Products:**
```
GET http://localhost:8081/api/products
```

**Add to Cart:**
```
POST http://localhost:8081/api/cart/add
Body (JSON):
{
  "userId": "user123",
  "productId": "<product-id-from-create>",
  "quantity": 2
}
```

### Using curl

```bash
# Create Product
curl -X POST http://localhost:8081/api/products \
  -H "Content-Type: application/json" \
  -d '{"name":"Laptop","description":"Gaming Laptop","price":50000.0,"stock":10}'

# Get All Products
curl http://localhost:8081/api/products

# Add to Cart
curl -X POST http://localhost:8081/api/cart/add \
  -H "Content-Type: application/json" \
  -d '{"userId":"user123","productId":"<id>","quantity":2}'

# Get Cart
curl http://localhost:8081/api/cart/user123

# Create Order
curl -X POST http://localhost:8081/api/orders \
  -H "Content-Type: application/json" \
  -d '{"userId":"user123"}'
```

## 💳 Payment Flow

### Complete E-Commerce Flow

1. **Create Products** → `POST /api/products`
2. **Add to Cart** → `POST /api/cart/add`
3. **View Cart** → `GET /api/cart/{userId}`
4. **Create Order** → `POST /api/orders`
   - Validates cart
   - Checks stock availability
   - Calculates total
   - Deducts stock
   - Creates order with status `CREATED`
   - Saves OrderItems with historical prices
   - Clears cart
5. **Initiate Payment** → `POST /api/orders/{orderId}/payment`
   - Creates Razorpay order
   - Returns payment details
6. **User Pays** → On Razorpay checkout page
7. **Webhook Received** → `POST /api/webhooks/payment`
   - Verifies signature
   - Updates Payment status
   - Updates Order status to `PAID` or `FAILED`

## 🗄️ Database Schema

### Collections

1. **products**
   ```json
   {
     "_id": "ObjectId",
     "name": "String",
     "description": "String",
     "price": "Double",
     "stock": "Integer"
   }
   ```

2. **users**
   ```json
   {
     "_id": "ObjectId",
     "name": "String",
     "email": "String",
     "createdAt": "ISODate"
   }
   ```

3. **cart_items**
   ```json
   {
     "_id": "ObjectId",
     "userId": "String",
     "productId": "String",
     "quantity": "Integer"
   }
   ```

4. **orders**
   ```json
   {
     "_id": "ObjectId",
     "userId": "String",
     "totalAmount": "Double",
     "status": "String (CREATED/PAID/FAILED)",
     "createdAt": "ISODate"
   }
   ```

5. **order_items**
   ```json
   {
     "_id": "ObjectId",
     "orderId": "String",
     "productId": "String",
     "quantity": "Integer",
     "price": "Double"
   }
   ```

6. **payments**
   ```json
   {
     "_id": "ObjectId",
     "orderId": "String",
     "amount": "Double",
     "status": "String (PENDING/SUCCESS/FAILED)",
     "paymentId": "String",
     "createdAt": "ISODate"
   }
   ```

## ✅ Assignment Requirements Checklist

- [x] **User Model** - Created with id, name, email, createdAt
- [x] **OrderItem Model** - Created as MongoDB document with orderId, productId, quantity, price
- [x] **GET /api/products** - Returns all products
- [x] **GET /api/cart/{userId}** - Returns user's cart items
- [x] **OrderItems Persistence** - Saved when order is created
- [x] **Razorpay Integration** - Complete payment flow implemented
- [x] **Webhook Handler** - Signature verification and status updates
- [x] **Payment Status Management** - Updates both Payment and Order entities

## 🔒 Security Features

- ✅ Razorpay signature verification for webhook security
- ✅ Input validation for cart and order creation
- ✅ Stock validation before order creation
- ✅ Secure payment processing through Razorpay

## 📊 Error Handling

The application handles:
- Empty cart validation
- Stock availability checks
- Product not found errors
- Order not found errors
- Payment signature verification failures
- Invalid payment status updates

## 🎯 Future Enhancements

Potential improvements:
- User authentication and authorization
- Product categories and search
- Order history by user
- Email notifications
- Inventory management dashboard
- Admin panel for product management

## 📄 License

This project is created for educational purposes as part of an assignment.

## 👤 Author

Created as part of e-commerce backend development assignment.

---

**Status**: ✅ **Production Ready** | **Tested** | **Documented**

For questions or issues, please refer to the code comments or contact the development team.
