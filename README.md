# 📱 Smart Trade

**A Java EE 7 e-commerce web application for buying and selling mobile phones.** Smart Trade covers the full shopping flow, from browsing and searching products through cart and checkout, with user accounts and Hibernate-backed persistence on MySQL.

## ✨ Features

- **Product catalogue:** listings with category, model, colour, storage and condition attributes, plus single-product pages
- **Search:** a dedicated search page for finding phones
- **User accounts:** sign-up, sign-in, sign-out and account verification
- **Shopping cart:** add items and review the cart before checkout
- **Checkout & orders:** delivery addresses by city, order placement and order statuses
- **My account:** an account page for signed-in users

## 🛠️ Tech stack

| Layer | Technology |
|---|---|
| Backend | Java EE 7 Servlets, Hibernate 4.3 (ORM) |
| Database | MySQL |
| Frontend | HTML, CSS, JavaScript |
| Server | GlassFish |
| Build / IDE | Apache Ant, NetBeans |

## 🏗️ Architecture

```
src/java/
├── controller/   # Servlets: SignIn, SignUp, Verification, ProductListing, AddToCart, CheckOut...
├── entity/       # Hibernate entities: User, Product, Model, Cart, Orders, OrderItem, Address...
├── dto/          # Data transfer objects
├── model/        # Supporting model classes
└── hibernate.cfg.xml
web/              # Pages: index, search, single-product, cart, checkout, my-account, sign-in, sign-up
```

## 🚀 Getting started

1. Install a **JDK**, **NetBeans** with Java EE support, **GlassFish** (Java EE 7) and **MySQL**.
2. Create a MySQL database named `smart_trade`.
3. Set your own database username and password in `src/java/hibernate.cfg.xml`.
4. Open the project in NetBeans, add the Hibernate and MySQL Connector/J libraries, then run it on GlassFish.

## 📄 License

Released under the [MIT License](LICENSE).
