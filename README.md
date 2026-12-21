## Banking-Application_Repository-Based-Database-Management

This is a digram describing structures of this project.

  

![Project Architecture](project-architecture.png)

###   

### Project Overview

From project Banking Transaction Request Response UI - a Maven project providing an user interface to send request & receive response between frontend & backend, this project implements changes using Entity, Repository, Transaction to manage the way application sends statement to database, it is shorter in LOC.

The application follows a layered architecture:

-   Frontend: Sends HTTP requests and displays responses.
-   Backend: Controllers, Services, Repository, Entity
-   Database: MySQL, Flyway

### Steps to run this

#### 1. Prerequisites

Install:

-   JDK compatible with the project.
-   MySQL Server.
-   IntelliJ IDEA.
-   the EnvFile plugin in IntelliJ IDEA.

#### 2. Create Database

Create the `digital_bank` database and its tables by using the SQL scripts provided.

#### 3. Configure Environment Variables

Copy the example environment file:

```bash
cp database.env.example database.env
```

Open `database.env` & Replace the sample values with personal MySQL configuration.

```properties
DB_URL=jdbc:mysql://127.0.0.1:3306/digital_bank
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

#### 4. Configure IntelliJ IDEA

1.  Open Run → Edit Configurations.
2.  Select the Spring Boot configuration.
3.  Enable EnvFile.
4.  Add the `database.env` file.
5.  Apply the configuration.

#### 5. Run the Application

Start the Spring Boot application from IntelliJ IDEA. Open the frontend by navigating to src/main/resources/static and opening [(index.html)]((https://github.com/kieudieungan5/Banking-Transaction-Request-Response-UI/blob/b2d5e11/src/main/resources/static/index.html)) in your browser.