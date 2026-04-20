# Student Quiz App

Student Quiz App is a Java Spring Boot project that accepts student quiz input, calculates total marks, percentage, result, and grade, and exposes the functionality through both a browser form and REST APIs. The project is ready to import into STS or Eclipse and is organized for easy upload to GitHub.

## Tech Stack

- Java 17
- Spring Boot
- Maven
- STS or Eclipse
- Postman
- Thymeleaf

## Features

- Accepts student name and subject name as user input
- Accepts question-wise quiz details with maximum marks and obtained marks
- Calculates total marks and obtained marks automatically
- Calculates percentage and assigns marks-wise grade
- Returns pass or fail result
- Provides a simple browser UI for manual input
- Provides REST APIs for Postman testing
- Returns clean JSON validation messages for invalid input

## Grade Rules

| Percentage | Grade |
|------------|-------|
| 90 and above | A+ |
| 80 to 89.99 | A |
| 70 to 79.99 | B |
| 60 to 69.99 | C |
| 50 to 59.99 | D |
| Below 50 | F |

## Project Structure

```text
student-quiz-app
|-- .gitignore
|-- pom.xml
|-- README.md
|-- postman
|   |-- Student-Quiz-App.postman_collection.json
|-- src
|   |-- main
|   |   |-- java/com/example/quiz
|   |   |   |-- controller
|   |   |   |-- exception
|   |   |   |-- model
|   |   |   |-- service
|   |   |-- resources
|   |       |-- application.properties
|   |       |-- templates/index.html
|   |-- test
|       |-- java/com/example/quiz/service
```

## Import Into STS or Eclipse

1. Open STS or Eclipse.
2. Go to `File -> Import`.
3. Choose `Existing Maven Projects`.
4. Select this project folder.
5. Click `Finish`.
6. Wait for Maven dependencies to download.
7. Run `QuizApplication.java` as `Spring Boot App`.

## Run From Command Line

```bash
mvn spring-boot:run
```

After the application starts, open:

- Browser UI: `http://localhost:8080`
- Health API: `GET http://localhost:8080/api/quizzes/health`
- Evaluate API: `POST http://localhost:8080/api/quizzes/evaluate`

## API Endpoints

### 1. Health Check

**Request**

```http
GET /api/quizzes/health
```

**Response**

```text
Quiz API is running
```

### 2. Evaluate Student Quiz

**Request**

```http
POST /api/quizzes/evaluate
Content-Type: application/json
```

**Sample JSON**

```json
{
  "studentName": "Priya",
  "subjectName": "Core Java",
  "answers": [
    {
      "questionNumber": 1,
      "questionText": "Define Java",
      "maxMarks": 10,
      "obtainedMarks": 9
    },
    {
      "questionNumber": 2,
      "questionText": "Explain inheritance",
      "maxMarks": 10,
      "obtainedMarks": 8
    }
  ]
}
```

**Sample Response**

```json
{
  "studentName": "Priya",
  "subjectName": "Core Java",
  "totalQuestions": 2,
  "totalMarks": 20.0,
  "obtainedMarks": 17.0,
  "percentage": 85.0,
  "grade": "A",
  "result": "Pass",
  "questionResults": [
    {
      "questionNumber": 1,
      "questionText": "Define Java",
      "maxMarks": 10.0,
      "obtainedMarks": 9.0,
      "status": "Evaluated"
    },
    {
      "questionNumber": 2,
      "questionText": "Explain inheritance",
      "maxMarks": 10.0,
      "obtainedMarks": 8.0,
      "status": "Evaluated"
    }
  ]
}
```

## Postman Testing

1. Open Postman.
2. Import the file `postman/Student-Quiz-App.postman_collection.json`.
3. Start the application.
4. Run the `Health Check` request.
5. Run the `Evaluate Quiz` request.

## Validation Rules

- Student name is required
- Subject name is required
- At least one question is required
- Maximum marks must be greater than `0`
- Obtained marks cannot be negative
- Obtained marks cannot be greater than maximum marks

## Upload To GitHub

1. Create a new repository in GitHub.
2. Keep the repository empty when creating it.
3. Open terminal inside this project folder.
4. Run these commands:

```bash
git init
git add .
git commit -m "Initial commit - student quiz app"
git branch -M main
git remote add origin https://github.com/your-username/your-repository-name.git
git push -u origin main
```

## Important Files

- `pom.xml` for Maven build
- `src/main/java/com/example/quiz/controller/QuizController.java` for REST API
- `src/main/java/com/example/quiz/service/QuizService.java` for grade calculation logic
- `src/main/resources/templates/index.html` for browser UI
- `postman/Student-Quiz-App.postman_collection.json` for Postman requests

## Notes

- The project is structured to be GitHub-friendly with a `.gitignore` file.
- The app can be tested from both browser and Postman.
- This workspace did not have Java or Maven installed, so runtime verification could not be executed here.
