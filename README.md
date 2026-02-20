# JavaFX Simple Banking App

A simple desktop banking application built with JavaFX. This project demonstrates basic banking functionalities such as user registration context, login, and account management using file-based persistence.

## Features

*   **User Registration:** Create new bank accounts with personal details.
*   **Login System:** Secure access to user accounts.
*   **Account Dashboard:** View account balance and details (functionality structured but basic).
*   **File Persistence:** User data is stored in local text files.

## tech Stack

*   **Language:** Java 18
*   **Framework:** JavaFX
*   **Build Tool:** Maven

## Prerequisites

*   Java Development Kit (JDK) 18 or higher.
*   Maven.

## How to Run

1.  **Clone the repository:**
    ```bash
    git clone https://github.com/your-username/JavaFX-Simple-Banking-App.git
    ```
2.  **Navigate to the project directory:**
    ```bash
    cd JavaFX-Simple-Banking-App
    ```
3.  **Build the project:**
    ```bash
    mvn clean install
    ```
4.  **Run the application:**
    ```bash
    mvn javafx:run
    ```

## Project Structure

*   `src/main/java/com/example/projectbanking`: Contains the Java source code.
    *   `HelloApplication.java`: Main entry point.
    *   `HelloController.java`: Handles login logic.
    *   `RegisterController.java`: Handles user registration.
    *   `Account.java`: Model class for account data.
*   `src/main/resources/com/example/projectbanking`: Contains FXML layout files.

## Note
This project was originally created in 2022 as a learning exercise.
