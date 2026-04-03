# Daily Menu Voting System

A full-stack web application for employees to vote on daily restaurant menus.

## Features

- 👤 **User Registration & Login** - Employees register and vote on dishes
- 🏢 **Admin Panel** - Admins manage dishes and voting times
- 🗳️ **Real-time Voting** - Vote for breakfast, lunch, and dinner
- 📊 **Vote Counting** - See live vote counts
- 🔐 **JWT Authentication** - Secure token-based auth

## Tech Stack

**Backend:**
- Java 17
- Spring Boot 3.2.0
- MySQL 8.0
- Spring Security + JWT

**Frontend:**
- React 18.2.0
- React Router v6
- Axios
- Tailwind CSS

## Quick Start

### Prerequisites
- Java 17+
- Maven 3.8+
- MySQL 8.0+
- Node.js 16+

### Setup

1. **Clone/Download the project**
   ```bash
   cd C:\TY_6th_Sem\CP
   ```

2. **Database Setup**
   ```bash
   mysql -u root -p < menu-voting-backend/src/main/resources/init-database.sql
   ```

3. **Backend**
   ```bash
   cd menu-voting-backend
   "C:\Users\91849\.maven\maven-3.9.14\bin\mvn.cmd" spring-boot:run
   ```
   Backend runs on: `http://localhost:8080/api`

4. **Frontend** (in new terminal)
   ```bash
   cd menu-voting-frontend
   npm install
   npm start
   ```
   Frontend runs on: `http://localhost:3000`

## Usage

1. Open `http://localhost:3000`
2. **Register** as a new user
3. **Login** to start voting
4. Admins can access `/admin` to manage dishes
