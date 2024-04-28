# Transactions classification Fullstack Application

This project is a simple full-stack web application using Spring Boot for the backend and React for the frontend. It allows users to view their financial transactions filtered by date range, displaying them in an easy-to-read table format.

## Features

- View transactions within a specified date range.
- Transactions are classified into categories such as Household, Transport, Food, Entertainment, and Unknown.
- Simple and intuitive user interface.

## Prerequisites

Before you begin, ensure you have met the following requirements:
- Java 11 or higher
- Maven (for Spring Boot)
- Node.js and npm (for React)

## Installation

Follow these steps to get your development environment set up:

1. **Clone the repository**
   ```bash
   git clone https://github.com/alainmadagasha/transactions-classification.git
   cd transaction-viewer

2. **Backend Setup**
   ```bash
   mvn clean install

3. **Frontend Setup**
   ```bash
   cd ../frontend
   npm install

## Running the application

1. **Start the backend**
Start the backend from the root directory, run the following command to start the Spring Boot server:
   ```bash
   mvn spring-boot:run

2. **Start the frontend**
Start the frontend, open a new terminal window, navigate to the frontend directory, run the following command to start the React app:
   ```bash
   npm start
this will open a new browser window with the application running at `http://localhost:3000`.


## Using the application

- Use the date input fields to select the start and end dates.
- Click the "Fetch Transactions" button to view the transactions within the specified date range.
- The results will be displayed in a table format below the input fields.

## Contributing

Contributions are what make the open-source community such an amazing place to learn, inspire, and create. Any contributions you make are greatly appreciated.
