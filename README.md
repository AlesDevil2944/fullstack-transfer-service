Simple Money Transfer Service 💸
A full-stack web application that simulates a basic international money transfer service, inspired by the core functionality of Wise (formerly TransferWise). This project demonstrates a decoupled architecture using a Spring Boot backend for the core logic and a React frontend for the user interface.

📜 Project Description
This application provides a simplified backend and frontend to perform money transfers between pre-defined bank accounts. The core idea is to showcase a robust backend handling transactional operations and a clean, user-friendly frontend to interact with it. The backend exposes a REST API that the React UI consumes to execute transfers.

The initial setup includes two sample accounts (one USD, one EUR) with starting balances, allowing for immediate testing of the transfer functionality.

✨ Core Features
Backend API: Built with Spring Boot to handle business logic.

RESTful Endpoints: A clear and simple /transfer endpoint.

Transactional Logic: Ensures that a transfer is an "all or nothing" operation to maintain data integrity.

In-Memory Database: Uses H2 Database for easy setup and testing, pre-populated with sample data on startup.

Decoupled Frontend: A React single-page application for user interaction.

API Proxying: Configured for smooth communication between the frontend and backend during development.

🛠️ Tech Stack
Backend
Java 17

Spring Boot 3

Spring Web

Spring Data JPA

Maven

H2 Database (In-Memory)

Frontend
React 18

JavaScript (ES6+)

HTML5 & CSS3

npm

🏗️ System Architecture
A simple diagram illustrating the flow of information in the application:

[ User on Browser ] <--> [ React Frontend (on port 3000) ]
        |
        | (API Request via Proxy)
        v
[ Spring Boot Backend (on port 8080) ] <--> [ H2 In-Memory Database ]


🚀 Getting Started
Follow these instructions to get the project up and running on your local machine.

Prerequisites
Make sure you have the following software installed:

Java JDK 17 or later

Apache Maven

Node.js and npm

1. Backend Setup (transferservice)
# 1. Clone the repository
git clone [https://github.com/](https://github.com/)[YOUR_GITHUB_USERNAME]/transferservice.git

# 2. Navigate to the backend project directory
cd transferservice

# 3. Build the project with Maven
# This will also download all the necessary dependencies
mvn clean install

# 4. Run the Spring Boot application
mvn spring-boot:run


The backend server will start on http://localhost:8080. You will see a log in the console indicating that two sample accounts have been created.

2. Frontend Setup (transfer-ui)
# 1. Open a new terminal window

# 2. Navigate to the frontend project directory
cd ../transfer-ui

# 3. Install the required npm packages
npm install

# 4. Start the React development server
npm start


The frontend application will start and automatically open in your browser at http://localhost:3000.

Usage
Open your browser to http://localhost:3000.

Use the pre-populated account IDs for your first transfer:

From Account ID: 1 (USD Account)

To Account ID: 2 (EUR Account)

Enter an amount to transfer (e.g., 100).

Click "Send Money" and observe the success message.

📝 API Endpoint
The backend exposes the following REST endpoint:

Method

URL

Body (JSON)

Description

POST

/transfer

{ "fromAccountId": 1, "toAccountId": 2, "amount": 100 }

Executes a money transfer between the two accounts.

🔮 Future Enhancements
This project is a foundation. Here are some features that could be added next:

User Authentication: Implement user registration and login with Spring Security.

Real Exchange Rates: Integrate with a third-party API to get live currency exchange rates.

Persistent Database: Switch from H2 to a persistent database like PostgreSQL.

Transaction History: Create an endpoint and UI to view past transactions.

Improved UI/UX: Enhance the frontend with a component library like Material-UI.

Unit & Integration Tests: Add JUnit tests to ensure the backend logic is reliable.

🤝 Contributing
Contributions are welcome! If you have suggestions for improvements, please feel free to create an issue or submit a pull request.

📄 License
This project is licensed under the MIT License. See the LICENSE file for details.

Created by Prajwal Hedaoo