# SmartQuiz API Backend

SmartQuiz is an API-only Jakarta Servlet backend. It contains no JSP pages, CSS,
or browser-side JavaScript. A separate frontend application consumes JSON from
the servlet endpoints.

## Requirements

- JDK 21+
- Apache Tomcat 11
- MySQL 8+

## Run locally

1. Import `smartquizdb.sql` into MySQL.
2. Copy `src/main/resources/db.properties.example` to
   `src/main/resources/db.properties` and set the database credentials.
3. Deploy the exploded WAR to Tomcat.
4. Open `http://localhost:8081/SmartQuizJavaEE/` to view the backend server
   status page.

## Frontend origin

Cross-origin session cookies are enabled for one frontend origin. The default is
`http://localhost:3000,http://localhost:5173`. Override it before starting Tomcat when necessary:

```powershell
$env:SMARTQUIZ_FRONTEND_ORIGIN = "http://localhost:3000"
```

Frontend requests that use the login session must include credentials:

```javascript
fetch("http://localhost:8081/SmartQuizJavaEE/DashboardDataController", {
  credentials: "include",
  headers: { Accept: "application/json" }
});
```

## API endpoints

All request bodies currently use `application/x-www-form-urlencoded` parameters,
and every response is JSON.

| Method | Endpoint | Purpose |
|---|---|---|
| `GET` | `/api/auth/me` | Read the signed-in user (requires a session) |
| `GET` | `/api/quizzes` | List quizzes |
| `GET` | `/api/quizzes/{id}` | Read one quiz |
| `GET` | `/api/chat/messages` | List community messages |
| `GET` | `/api/admin/students` | List students (admin session required) |
| `GET` | `/api/admin/teachers` | List teachers (admin session required) |
| `GET` | `/api/admin/attempts` | List quiz attempts (admin session required) |
| `GET` | `/DashboardDataController` | Legacy aggregate response; use the resource endpoints above for new frontend code |
| `POST` | `/LoginController` | Log in and create a session |
| `POST` | `/LogoutController` | Invalidate the current session |
| `POST` | `/ChangePasswordController` | Change the authenticated user's password |
| `POST` | `/AdminStudentController` | Create a student |
| `POST` | `/AdminTeacherController` | Create a teacher |
| `PUT` | `/UserStatusController` | Update a student status |
| `POST` | `/QuizCreateController` | Create a quiz |
| `PUT` | `/QuizUpdateController` | Update a quiz |
| `DELETE` | `/QuizDeleteController` | Delete a quiz |
| `POST` | `/QuizSubmitController` | Submit a quiz attempt |
| `POST` | `/ChatSendController` | Create a chat message |
| `POST` | `/ChatPinController` | Toggle a chat message pin |
| `DELETE` | `/ChatDeleteController` | Delete a chat message |

Example login:

```javascript
const body = new URLSearchParams({
  role: "admin",
  email: "admin@smartquiz.com",
  password: "admin123"
});

const response = await fetch(
  "http://localhost:8081/SmartQuizJavaEE/LoginController",
  {
    method: "POST",
    credentials: "include",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body
  }
);

const result = await response.json();
```
