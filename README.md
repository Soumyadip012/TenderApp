# 💌 TenderApp - A Modern Dating App Backend

![Java](https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.0-brightgreen?style=for-the-badge&logo=springboot)
![REST API](https://img.shields.io/badge/REST-API-success?style=for-the-badge&logo=rest)
![GitHub](https://img.shields.io/github/license/Soumyadip012/TenderApp?style=for-the-badge)

A feature-rich, scalable backend for a modern dating application built with Spring Boot. TenderApp provides all the essential functionalities needed for a dating platform, including user profiles, matching algorithms, chat capabilities, and more.

## ✨ Features

- 👥 **User Management** - Complete user registration and profile management
- 💕 **Smart Matching** - Algorithmic matching based on preferences
- 💌 **Like/Superlike System** - Express interest with different interaction levels
- 🔥 **Discover Feed** - Browse potential matches with filtering options
- 💬 **Real-time Messaging** - Chat with your matches
- 📱 **RESTful API** - Clean, well-documented endpoints
- 🔒 **Security** - Secure authentication and authorization
- 📊 **Admin Dashboard** - Manage users and monitor platform activity

## 🚀 Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/Soumyadip012/TenderApp.git
   cd TenderApp
   ```

2. **Configure the database**
   ```bash
   # Create a MySQL database named 'tenderapp'
   mysql -u root -p -e "CREATE DATABASE tenderapp;"
   ```

3. **Update application properties**
   ```properties
   # src/main/resources/application.properties
   spring.datasource.url=jdbc:mysql://localhost:3306/tenderapp
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. **Build and run the application**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

5. **Access the application**
   ```
   API will be available at: http://localhost:8080/api/
   ```

## 📚 API Documentation

### Key Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/users/register` | Register a new user |
| POST | `/api/users/login` | User authentication |
| GET | `/api/users/{id}` | Get user profile |
| PUT | `/api/users/{id}` | Update user profile |
| GET | `/api/discover` | Discover potential matches |
| POST | `/api/likes/{userId}` | Like a user |
| POST | `/api/superlikes/{userId}` | Superlike a user |
| GET | `/api/matches` | Get user's matches |
| POST | `/api/messages` | Send a message |
| GET | `/api/matches/{matchId}/messages` | Get chat history |

### Example Requests

**Register a new user:**
```bash
curl -X POST "http://localhost:8080/api/users/register" \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john@example.com",
    "password": "securepassword123",
    "age": 28,
    "gender": "MALE",
    "bio": "Love hiking and coffee!",
    "interests": ["travel", "music", "technology"]
  }'
```

**Like a user:**
```bash
curl -X POST "http://localhost:8080/api/likes/123" \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## 🏗️ Project Structure

```
src/main/java/com/Soumya/RestApi/
├── Contoller/           # REST controllers
├── Service/            # Business logic layer
├── Repository/         # Data access layer
├── Model/              # Entity classes
├── Config/             # Configuration classes
└── Exception/          # Custom exception handling
```

## 🔧 Configuration

The application can be configured through `application.properties`:

```properties
# Server configuration
server.port=8080

# Database configuration
spring.datasource.url=jdbc:mysql://localhost:3306/tenderapp
spring.datasource.username=db_user
spring.datasource.password=db_password

# JPA configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

# JWT configuration (example)
jwt.secret=your-jwt-secret
jwt.expiration=86400000
```

## 🧪 Testing

Run the test suite with:

```bash
mvn test
```

For integration testing with coverage report:

```bash
mvn clean verify
```

## 📦 Deployment

### Traditional Deployment
1. Build the JAR file: `mvn clean package`
2. Run the JAR: `java -jar target/TenderApp-0.0.1-SNAPSHOT.jar`

### Docker Deployment
```dockerfile
FROM openjdk:17-jdk-alpine
COPY target/TenderApp-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

## 🤝 Contributing

We welcome contributions! Please feel free to submit issues, fork the repository, and create pull requests.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Developer

- **Soumyadip Kundu** - [GitHub](https://github.com/Soumyadip012)

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- Community contributors

---

⭐ Star this repo if you found it helpful!
