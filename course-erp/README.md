# Academic ERP: Use Case 2.2, Course Creation

Spring Boot 3.5 (Java 17 or later), React (Vite), MySQL 8, Google login, JWT, two roles.

## Test status

- Backend: compiled and run on MariaDB with test settings. The API and error cases passed.
- Not tested: MySQL, and a real Google login.
- Settings are in `backend/src/main/resources/application.txt`. If you use that file,
  you do not need the environment variables in section 3. Do not share that file.

## 1. Get a Google Client ID

1. Open https://console.cloud.google.com and create a project.
2. Configure the OAuth consent screen. If the app is in test mode, add your two Gmail accounts as test users.
3. Create an **OAuth client ID** of type **Web application**.
4. Add `http://localhost:5173` to **Authorised JavaScript origins**.
5. Copy the Client ID. A client secret is not necessary for this flow.

## 2. Database

Put your two Gmail addresses in `database/insert_academic_erp.sql`. Then run:

Start `mysql -u root -p`. Then run these commands with your full folder path:

    SOURCE C:/projects/course-erp/database/create_academic_erp.sql;
    SOURCE C:/projects/course-erp/database/alter_academic_erp.sql;
    SOURCE C:/projects/course-erp/database/insert_academic_erp.sql;

Caution: the create script deletes an existing `academic_erp` database.

## 3. Backend (port 8080)

Linux or macOS:

    cd backend
    export DB_PASSWORD='your-mysql-password'
    export GOOGLE_CLIENT_ID='your-client-id'
    export JWT_SECRET='a-long-random-text-of-32-characters-or-more'
    mvn spring-boot:run

Windows PowerShell: use `$env:DB_PASSWORD="..."` for each variable.

## 4. Frontend (port 5173)

Copy `frontend/.env.example` to `frontend/.env`. Put your Client ID in it. Then:

    cd frontend
    npm install
    npm run dev

Open http://localhost:5173

## Login flow

1. React shows the Google button. Google returns an ID token.
2. React sends the token to `POST /api/auth/google`.
3. `GoogleTokenVerifier` checks the token.
4. `AuthService` finds the employee by email and sets the role from the department.
5. `JwtService` creates our JWT (60 minutes).
6. React sends `Authorization: Bearer <token>` with each request.
7. `SecurityConfig` checks the JWT and the role.

## API

| Method | Address | Role |
|---|---|---|
| POST | /api/auth/google | all |
| GET | /api/courses | ADMIN, USER |
| GET | /api/specialisations | ADMIN, USER |
| GET | /api/time-slots | ADMIN, USER |
| POST | /api/courses | ADMIN |

## Demo test cases

| Action | Expected result |
|---|---|
| Admin creates CSE401, 4 credits, 60 seats, Friday 14:00-15:30, R201, RAMANUJAN | Success (201) |
| Create CSE101 again | 409, code already exists |
| Empty form | 400, message at each field |
| Credits = 9 | 400 |
| Two slots of one course have the same day and time | 400 |
| Monday 09:00-10:30, R101, ARYABHATTA | 409, room is booked |
| Log in with the second account | Role USER, no form |
| Log in with an unknown Google account | 403 |
| USER token sends POST /api/courses (use Postman) | 403 |
| Request without a token | 401 |

To get a token for Postman: browser developer tools, Application, Session Storage, `user`.

## Where to change things (viva)

All Java paths are in `backend/src/main/java/com/erp/course/`.

**Add a field to the form** (example: `term`, which is already in the table and the entity):

1. `database/create_academic_erp.sql` (and a CHECK in the alter script if necessary)
2. `entity/Course.java`: field, constructor, getter
3. `dto/CourseRequest.java`: field and validation
4. `dto/CourseResponse.java`: field and `from()`
5. `service/CourseService.java`: `create()`
6. `frontend/src/CourseForm.jsx`: `emptyForm` and input
7. `frontend/src/CourseList.jsx`: table column
8. Database design PDF

| Change | Place |
|---|---|
| Limits for credits or capacity | `CourseRequest.java` and `alter_academic_erp.sql` |
| Class periods | `dto/TimeSlots.java` (list and pattern) |
| Schedule or room rules | `CourseService.validateSchedules()` |
| Who can use an API | `config/SecurityConfig.java` |
| How a role is given | `service/AuthService.java` |
| Token lifetime | `application.txt` |
| Error messages and status codes | `exception/GlobalExceptionHandler.java` |
| New specialisation | insert it in the `specialisation` table |

## Known limits

- `year`, `term` and `faculty` exist in `courses` (reference UML), but the form does not ask for them.
- A role change applies at the next login.
- Your class design can be different from this one. Compare the layers and the login flow with your class notes.
