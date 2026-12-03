# CareerPilot – Student Placement & Career Management System

A Java-based web application designed to help students manage their placement preparation and career activities in one place.

CareerPilot provides a centralized platform for students to organize their profiles, track placement activities, manage interview schedules, and maintain their resumes and certificates.

## 🚀 Features

- **User Registration & Login:** User account registration and login.
- **Dashboard:** Centralized dashboard for accessing application modules.
- **Placement Tracker:** Manage and track placement-related activities.
- **Interview Calendar:** Organize and view interview schedules.
- **Profile Management:** View and manage student profile information.
- **Resume & Certificates:** Access and manage resume and certificate-related sections.
- **Wishlist:** Maintain a list of saved opportunities or items.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java | Backend development |
| JSP | Dynamic web pages |
| Servlets | Request handling |
| HTML & CSS | Frontend design |
| JavaScript | Client-side functionality |
| MySQL | Database |
| Apache Tomcat 9 | Web application server |
| JDBC | Database connectivity |

## 📂 Project Structure

```text
CareerPilot/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/careerpilot/
│       │       ├── controller/
│       │       ├── dao/
│       │       ├── filter/
│       │       ├── model/
│       │       └── util/
│       │
│       └── webapp/
│           ├── css/
│           ├── js/
│           ├── images/
│           ├── WEB-INF/
│           ├── dashboard.jsp
│           ├── index.jsp
│           ├── login.jsp
│           ├── register.jsp
│           ├── placement-tracker.jsp
│           ├── interview-calendar.jsp
│           ├── profile.jsp
│           ├── profile-view.jsp
│           ├── resume-certificates.jsp
│           └── wishlist.jsp
│
├── .gitignore
├── .project
├── .classpath
└── README.md
```

## ⚙️ Installation & Setup

### Prerequisites

- Java Development Kit (JDK)
- Apache Tomcat 9
- MySQL Server or XAMPP
- Eclipse IDE (recommended)

### Steps to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/rupalik09/CareerPilot.git
   ```

2. Open the project in Eclipse IDE.

3. Configure Apache Tomcat 9 in Eclipse.

4. Start MySQL using XAMPP or your MySQL server.

5. Create and configure the required `careerpilot_db` database.

6. Update the database connection settings in `DBConnection.java` according to your local MySQL configuration.

7. Add the project to the Tomcat server.

8. Start the server and open the application in your browser.

## 🎯 Project Objective

The main objective of CareerPilot is to provide students with a convenient platform to organize placement preparation and career-related activities, making important information easier to manage.

## 👩‍💻 Developer

**Rupali Kadam**

- GitHub: [@rupalik09](https://github.com/rupalik09)
- Project Repository: [CareerPilot](https://github.com/rupalik09/CareerPilot)

---

⭐ If you find this project useful, consider giving it a star!
