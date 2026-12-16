# 🛒 E-Commerce Backend API

A complete Spring Boot REST API for an e-commerce platform with Razorpay payment gateway integration. This project implements a full shopping cart system, order management, and secure payment processing.

## 📋 Table of Contents

- [Features](#-features)
- [Technology Stack](#-technology-stack)
- [Project Structure](#-project-structure)
- [API Documentation](#-api-documentation)
- [Setup & Installation](#-setup--installation)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [Testing](#-testing)
- [Payment Flow](#-payment-flow)
- [Database Schema](#-database-schema)

## 🚀 Features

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
.
├── pom.xml                                    # Maven dependencies
├── README.md
├── .env.example                               # Environment variables template
└── src/main/
    ├── java/org/example/
    │   ├── EcommerceApplication.java          # Spring Boot entry point
    │   ├── controller/                        # REST controllers
    │   │   ├── ProductController.java
    │   │   ├── CartController.java
    │   │   ├── OrderController.java
    │   │   └── WebhookController.java         # Razorpay payment webhook
    │   ├── service/                           # Business logic
    │   │   ├── ProductService.java
    │   │   ├── CartService.java
    │   │   ├── OrderService.java              # Stock validation, order items, totals
    │   │   └── PaymentService.java            # Razorpay orders + HMAC signature verification
    │   ├── repository/                        # Spring Data MongoDB repositories
    │   ├── model/                             # Product, User, CartItem, Order, OrderItem, Payment
    │   └── dto/                               # Request/response objects
    └── resources/
        └── application.properties             # Reads config from environment variables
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

- **Java** 17 or higher
- **Maven** 3.6+
- **MongoDB** (MongoDB Atlas free tier or a local instance)
- **Razorpay** account with test API keys

### Steps

1. **Clone the repository**
   ```bash
   git clone https://github.com/PiyushhBansal/ecommerce_backend.git
   cd ecommerce_backend
   ```

2. **Set environment variables** (copy `.env.example` and fill in your values)
   ```bash
   export MONGODB_URI="mongodb+srv://<user>:<password>@<cluster>.mongodb.net/ecommerce"
   export RAZORPAY_KEY_ID="rzp_test_xxxxxxxxxxxxx"
   export RAZORPAY_KEY_SECRET="your_razorpay_secret"
   ```

3. **Build**
   ```bash
   mvn clean package
   ```

## 🔧 Configuration

`application.properties` reads everything from the environment, so no secrets live in the repo:

```properties
spring.data.mongodb.uri=${MONGODB_URI:mongodb://localhost:27017/ecommerce}
server.port=${SERVER_PORT:8081}
razorpay.key.id=${RAZORPAY_KEY_ID:}
razorpay.key.secret=${RAZORPAY_KEY_SECRET:}
```

| Variable | Purpose | Default |
|---|---|---|
| `MONGODB_URI` | MongoDB connection string | `mongodb://localhost:27017/ecommerce` |
| `SERVER_PORT` | HTTP port | `8081` |
| `RAZORPAY_KEY_ID` | Razorpay key id from Dashboard → Settings → API Keys | none |
| `RAZORPAY_KEY_SECRET` | Razorpay key secret, used to verify webhook signatures | none |

## 🏃 Running the Application

```bash
mvn spring-boot:run
```

or build the JAR and run it:

```bash
mvn clean package
java -jar target/ecommerce-0.0.1-SNAPSHOT.jar
```

The console prints `Tomcat started on port 8081`. `GET http://localhost:8081/api/products` returns `[]` on a fresh database.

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

## 👤 Author

**Piyush Bansal** · [GitHub](https://github.com/PiyushhBansal) · [LinkedIn](https://www.linkedin.com/in/piyush-bansal-7463ab30b/)
