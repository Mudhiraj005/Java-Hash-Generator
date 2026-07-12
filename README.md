```markdown
# 🔐 Java Hash Generator

A menu-driven Java console application that generates and compares cryptographic hashes using Java's built-in `MessageDigest` API.

This project was built to understand the fundamentals of cryptographic hashing, Java object-oriented programming, and secure data verification.

---

## 📌 Features

- 🔑 Generate hashes from user input
- 🔍 Compare two hashes for equality
- 📚 Display all hashing algorithms supported by the installed JDK
- 🛡️ Supports multiple hashing algorithms
- 🖥️ Interactive menu-driven console interface
- 📦 Clean Object-Oriented Programming (OOP) design

---

## 🔐 Supported Hashing Algorithms

- MD2
- MD5
- SHA-1
- SHA-224
- SHA-256
- SHA-384
- SHA-512
- SHA-512/224
- SHA-512/256
- SHA3-224
- SHA3-256
- SHA3-384
- SHA3-512

> **Note:** The list of available algorithms may vary depending on the installed Java Development Kit (JDK).

---

# 🏗️ Project Structure

```

Java-Hash-Generator
│
├── README.md
├── .gitignore
│
└── src
└── HashGenerator
├── Main.java
├── Menu.java
└── HashGenerator.java

````

---

# 📖 Class Overview

### Main.java

- Entry point of the application
- Creates the `Menu` object
- Starts the application

---

### Menu.java

Handles all user interactions.

Responsibilities:

- Display the main menu
- Read user input
- Select hashing algorithm
- Generate hashes
- Compare hashes
- Display supported algorithms

---

### HashGenerator.java

Contains the application's cryptographic logic.

Responsibilities:

- Generate hashes using `MessageDigest`
- Convert hash bytes into hexadecimal format
- Compare two hashes

---

# ⚙️ Technologies Used

- Java
- Object-Oriented Programming (OOP)
- Java MessageDigest API
- Java Security Package
- Git
- GitHub

---

# 🚀 How to Run

### Clone the repository

```bash
git clone https://github.com/Mudhiraj005/Java-Hash-Generator.git
````

### Navigate to the project

```bash
cd Java-Hash-Generator
```

### Compile

```bash
javac src/HashGenerator/*.java
```

### Run

```bash
java -cp src HashGenerator.Main
```

---

# 💻 Sample Output

```
=========================
      HASH GENERATOR
=========================

1. Generate Hash
2. Compare Hashes
3. Show Available Algorithms
4. Exit

Enter Choice:
```

---

## Example

Input

```
Message:
hello

Algorithm:
SHA-256
```

Output

```
Algorithm : SHA-256

Generated Hash
-------------------------------
2cf24dba5fb0a30e26e83b2ac5b9e29e...
```

---

# 📚 Concepts Learned

This project helped reinforce:

* Java Packages
* Classes and Objects
* Encapsulation
* Methods and Return Types
* Method Parameters
* Loops
* Switch Statements
* Exception Handling
* Scanner Class
* StringBuilder
* Byte Arrays (`byte[]`)
* Hexadecimal Conversion
* Java Security API
* MessageDigest
* Git and GitHub

---

# 🔮 Future Enhancements

* 📁 File Hash Generator
* 🔍 File Integrity Verification
* 💾 Save Hash History
* 📄 Export Reports
* 🎨 Improved Console UI
* 🖥️ Swing / JavaFX GUI
* 🔑 Password Hashing (bcrypt / Argon2)
* 🌐 REST API Integration

---

# 🤝 Contributing

Suggestions and improvements are always welcome.

If you have ideas to improve this project, feel free to fork the repository and submit a pull request.

---

# 👨‍💻 Author

**Vanam Chenchu Puneeth**

* GitHub: https://github.com/Mudhiraj005

---

## ⭐ Support

If you found this project helpful or interesting, consider giving it a ⭐ on GitHub!

```
```
