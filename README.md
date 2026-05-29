# IT Quiz
Internet Technology Project: IT quiz

The IT Quiz is an educational web application developed as part of the Internet Technology module. It offers users the opportunity to test their knowledge on various IT topics through quizzes.

Contributors: 
- Lasse Gombert
- Mihriban Ermis
- Ranaya Sittampalam
- Benjamin Kaiser

[![License](https://img.shields.io/:license-apache-blue.svg)](http://www.apache.org/licenses/LICENSE-2.0.html)

#### Contents:
- [Analysis](#analysis)
  - [Scenario](#scenario)
  - [List of requirements](#list-of-requirements)
  - [User Stories](#user-stories)
  - [Use Case](#use-case)
- [Design](#design)
  - [Prototype Design](#prototype-design)
  - [Domain Design](#domain-design)
  - [Business Logic](#business-logic)
- [Implementation](#implementation)
  - [Backend Technology](#backend-technology)
  - [Frontend Technology](#frontend-technology)
- [Project Management](#project-management)
  - [Roles](#roles)
  - [Milestones](#milestones)

## Analysis

### Scenario

The IT Quiz is a web app for students to test their IT knowledge. Users can sign up, log in, and choose from different quizzes. These quizzes cover topics like cybersecurity, Technical, Cryptography and IT-Security Management.
Students can see their progress and track their results. The app is available in English and German, making it accessible to a wider audience. Admins can manage quiz questions, monitor user performance, and ensure that the content remains relevant and up-to-date.

### List of requirements

| ID  | Requirements                                                                                                | Type     |
|-----|-------------------------------------------------------------------------------------------------------------|----------|
| R1  | The user must be able to register.                                                                          | Minimal  |
| R2  | The admin must be able to create, delete, update quizzes on the platform.                                   | Minimal  |
| R3  | Users must be able to login/logout.                                                                         | Minimal  |
| R4  | The user must be able to update their account.                                                              | Minimal  |
| R5  | The user must be able to see their learning progress.                                                       | Minimal  |
| R6  | The user must be able to start a quiz.                                                                      | Minimal  |
| R7  | The user must be able to see the performance of completed Quizzes.                                          | Minimal  |
| R8  | The user must be able to flag difficult questions.                                                          | Minimal  |
| R10 | The system should be multlingual (en, de).                                                                  | Optional |
| R11 | The user should be able to choose between different difficulty settings.                                    | Optional |
| R12 | The user should be able to choose between different topics (like cryptography, or IT Security management).  | Optional |
| R13 | The user should be able to choose between diffrent ITQuiz.question styles (multiple-choice, single-choice). | Optional |
| R14 | The system should display a high-score.                                                                     | Optional |
| R15 | The app should be responsive and viewable on mobile devices.                                                | Optional |
| R16 | The admin must be able to change the question database.                                                     | Minimal  |

### User Stories

#### User
- As a new user, I want to register an account so that I can gain access to personalized features. (R1)
- As a user, I want to log in and log out so that I can securely access my account and protect my data. (R3)
- As a user, I want to update my account information so that my profile remains current. (R4)
- As a user, I want to view my learning progress so that I can track my performance and identify areas for improvement. (R5)
- As a user, I want to start a quiz so that I can test my knowledge on various subjects. (R6)
- As a user, I want to see the performance of my completed quizzes so that I can review my results and learn from my mistakes. (R7)
- As a user, I want to flag difficult questions during quizzes so that I can mark them for further review and study later. (R8)
- As a user, I want the system to be available in English and German so that I can use the application in my preferred language. (R10)
- As a user, I want to choose between different difficulty settings before starting a quiz so that I can tailor the challenge to my expertise. (R11)
- As a user, I want to select quiz topics, such as cryptography or IT security management, so that I can focus on subjects that interest me. (R12)
- As a user, I want to choose between different question styles (e.g., multiple-choice or single-choice) so that I can prepare for different exam formats. (R13)
- As a user, I want to view a high-score board so that I can compare my performance with others. (R14)
- As a user, I want the application to be responsive and viewable on mobile devices so that I can access it conveniently from anywhere. (R15)

#### Admin
- As an admin, I want to create new user accounts so that I can efficiently onboard new users. (R2)
- As an admin, I want to update user account details so that the information remains accurate and up-to-date. (R2)
- As an admin, I want to delete user accounts so that I can remove inactive or unauthorized users from the system. (R2)
- As an admin, I want to access and update the question database. (R16)

### Use Case

![UseCaseD drawio](https://github.com/user-attachments/assets/76545af0-7a29-4d43-bfc7-6177567f9c40)


- UC-1 [Register]: User can register for an account by providing necessary details such as name, email, and password to gain access to the platform.
- UC-2 [Login / Logout]: User can log in to the platform by entering their credentials and log out once they are done using the system.
- UC-3 [Manage User Account]: User can update their personal information such as email or password. Admin can manage user accounts, including updating and deleting them.
- UC-4 [Choose Quiz Setting]: The user can customize quiz preferences such as topic and difficulty level.
- UC-5 [Start a Quiz]: User can start a quiz by selecting it from the available list and begin answering the questions.
- UC-6 [View Learning Progress]: User can view their learning progress, including completed lessons, quizzes and overall performance metrics.
- UC-7 [Flag Difficult Questions]: User can flag difficult questions while taking a quiz.
- UC-8 [Create, Update, and Delete Quizzes]: Admin can create, update, or delete quiz questions and answers.

### Activity Diagram - Use Case Register
<img width="344" alt="image" src="https://github.com/user-attachments/assets/bd6e9331-472c-426d-9197-2b9694984cb5" />


## Design

We used a simple and clear design with Budibase. We changed the font sizes, colors, and buttons to match our quiz theme. The app is easy to use, with clear pages for quizzes, simple navigation, and a layout that works well on both computers and phones.

### Wireframe

We created the following wireframes using draw.io. Each wireframe illustrates the layout, navigation, and core functionality of the respective page.

![Register Wireframe](images/Wireframes%20New/registerwireframe.png)  
Register Page – Create a new user account and opt in for notifications

![Login Wireframe](images/Wireframes%20New/loginwireframe.drawio.png)  
Login Page – User authentication via username and password

![Quiz Selection Wireframe](images/Wireframes%20New/quizselectionwireframe.png)  
Quiz Selection – Choose category and difficulty before starting the quiz

![Quiz Questions Wireframe](images/Wireframes%20New/quizquestionswireframe.png)  
Quiz Question – Displays one question at a time with selectable answer options

![User Dashboard Wireframe](images/Wireframes%20New/userdashboardwireframe.png)  
User Dashboard Page - Overview of scores and performance by category

![Survey Wireframe](images/Wireframes%20New/surveywireframe.png)  
Survey Page - Collect user feedback through a short questionnaire

### Prototype
The interactive prototype of the IT-Security Quiz application was designed using Visily. It visualizes the user interface, navigation flow, and core features of the application across multiple views. These can be accessed under the following link:  

https://app.visily.ai/projects/ddaaf4e1-7dd2-4b2d-8101-5885c17b947f/boards/1919847

### Domain Design

The `???` package contains the following domain objects / entities including getters and setters:

![Logical model](images/ITquiz_logical.png)
Figure 1: Logical model of IT quiz data schema

![Relational model](images/ITquiz_relational.png)
Figure 2: Relational model of IT quiz data schema

The first diagram shows a logical model, focusing on the conceptual relationships. The second diagram is the relational model, showing how those concepts map to tables, columns, and foreign keys. The diagrams were created with Oracle Datamodeler.
#### Logical Model (High-Level/Conceptual)
1.	User
      - Attributes: user id, rights (admin or user), name, email, phone, dob
      - Represents the person using the system. Each user can create multiple responses to quiz questions.
2.	Question
      - Attributes: question id, question, difficulty, question type
      - Represents a quiz question. Each question has a difficulty level, a question type (e.g., multiple-choice), and belongs to one category.
3.	Answer
      - Attributes: answer id, answer, isCorrect
      -	Represents a potential answer to a quiz question. The isCorrect flag indicates whether the answer is right or wrong. Each answer is associated with exactly one question.Wrong answers represent a choice and exist only for multiple-choice questions.
4.	Category
      -	Attributes: category id, category name
      -	Organizes questions into distinct topics or themes (e.g., “Cryptography,” “IT Security Management”). A question can belong to multiple categories.
5.	UserResponse
      -	Attributes: user answer text, date
      -	Captures a user’s response to a given question, including the date of the response. It links User to Question and can also store free-text input (or references to an answer). Free-text input is only allowed for open-ended questions, while references to an answer applies to multiple-choice type questions. 

##### Relationships (Logical)
        1. User - UserResponse: A user can have many responses; each response is linked to exactly one user.
        2. Question - Answer: A question can have many answers; each answer belongs to one question.
        3. Question - UserResponse: A question can have many user responses; each user response is tied to a single question.
        4. Category - Question: A category can have many questions; a question belongs to one or many categories.

#### Relational Model (Physical Implementation)
When translated into the relational schema, each entity becomes a table with primary and foreign keys:
1.	User Table
      - Columns: user_id (PK), name, email, phone, dob
      - Purpose: Stores user details. user_id is the primary key.
2.	Question Table
      - Columns: question_id (PK), question, difficulty, question_type, category_id (FK)
      - Purpose: Stores quiz questions. The category_id references the Category table.
3.	Answer Table
      - Columns: answer_id (PK), answer, isCorrect, question_id (FK)
      - Purpose: Stores possible answers for each question. The question_id is a foreign key referencing the Question table.
4.	Category Table
      - Columns: category_id (PK), category_name
      - Purpose: Defines categories or topics for questions. The question table uses category_id to associate a question with one or many categories.
5.	Question_Category_Table
      - Columns: Category_category_id (PF), Question_question_id
      - Purpose: Links questions to (multiple) categories.
6.	UserResponse Table
      - Columns: user_answer_id (PK), user_answer_text, date, user_id (FK), question_id (FK), answer_id (FK)
      - Purpose: Tracks which user answered which question, the user’s specific response, and the date.
      - Foreign Keys: 
        - user_id → references User(user_id) 
        - question_id → references Question(question_id) 
        - answer_id → references Answer(answer_id) (if the system stores the chosen answer rather than just free text)

##### Relationships (Relational)

        1. UserResponse links to User, Question, and Answer through foreign keys, reflecting the many-to-one relationships shown in the logical model.
        2. Question_Category_FK links to question and category.
        3. Answer has a foreign key to Question, so multiple answers can be linked to one question.

#### Summary
This structure allows us to track users, their quiz questions, possible answers, and user responses—while also organizing questions by category.

### Business Logic 

Based on the UC-4, the user can choose the type, difficulty and category of the questions.

In the `QuestionService`, the `getFilteredQuestions()` method, which is called in `questions/get`, checks if any params are set. The logic behind this method is the following: `questionRepository.findAll()` – the standard method of the JPA Repository extension – is called in any case. This returns a list of questions. If a param is set, then the list of questions that we got from `findAll()` is filtered by a stream using the params. Since every filter method for category, questionType and difficulty expects and returns a `List<Question>`, they can be executed iteratively and independently from one another. 

Please note that this method is implemented in the Budibase REST API but not connected to the front-end design. Since the user can only answer true/false questions, we pre-filter questionType.

**Path**: [`/questions/get`] 

**Param**: String category, String difficulty, String questionType 

**Method:** `GET`

Based on the UC-6, users can view their progress and achievements. In the app section /highScore, the number of correctly answered questions is displayed.

In the `LogController`, the method `getCount()` in the `LogService` is called. This method calls a special repository method. In the repository, we have a query that counts the log entries per user. For every correct answer, a log entry is created (this happens in the UserService in the `check()` method). The query returns a list with count, userId and userName. To return this to the front-end, we made a simple DTO `UserQuestionCount`.

**Path**: [`/logs/count`] 

**Param**: none 

**Method:** `GET`

Based on UC-5, users can start a quiz and answer questions. 

Since Budibase does not return booleans (false does not get returned, Budibase sends an empty string), we are sending a `0` if the user says `false` and a `1` if the user says `true`. In the `QuestionService`, we first check if the question exists. If not, we throw a custom error. Then we get the information if the question (or rather the statement behind it) is true or false from the `AnswerService`. We compare the information from the `AnswerService` with the user input and return the strings `correct` or `incorrect` to the front-end. Again, Budibase has problems parsing booleans. If the question is answered correctly, we create a log Entry with the `logService`. Questions can be answered repeatedly.

**Path**: [`/questions/check`] 

**Param**: booleanInteger (Integer), id (Integer) 

**Method:** `GET`

All endpoints are working and can be found in Swagger documentation.

## Implementation

### Backend Technology

This Web application is relying on [Spring Boot](https://projects.spring.io/spring-boot) and the following dependencies:

- [Spring Boot](https://projects.spring.io/spring-boot)
- [Spring Data](https://projects.spring.io/spring-data)
- [Spring Security](https://spring.io/projects/spring-security)
- [JSON Webtoken](https://jwt.io/)
- [Java Persistence API (JPA)](http://www.oracle.com/technetwork/java/javaee/tech/persistence-jsp-140049.html)
- [H2 Database Engine](https://www.h2database.com)

To bootstrap the application, the [Spring Initializr](https://start.spring.io/) has been used.

Then, the following further dependencies have been added to the project `pom.xml`:

- DB:
```XML
<dependency>
      <groupId>com.h2database</groupId>
      <artifactId>h2</artifactId>
      <scope>runtime</scope>
</dependency>
```

- SWAGGER:
```XML
<dependency>
      <groupId>org.springdoc</groupId>
      <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
      <version>2.8.5</version>
</dependency>
```

- JSON Webtoken:
```XML
<dependency>
      <groupId>io.jsonwebtoken</groupId>
      <artifactId>jjwt-api</artifactId>
      <version>0.11.5</version>
</dependency>
```

The initial Quiz data is loaded via `data.sql`. The h2 database is reloading after every start.

### Frontend Technology

This Web application was developed using Budibase and it is available for preview at https://moviewatchlist.budibase.app/app/itsecurityquiz#/register. 

- /register:
  - users/register: register a new user
- /login:
  - users/login: login for existing user
- /questions:
  - questions/add: create a new question
  - questions/delete: delete a question
  - questions/update: update a question
  - questions/get: get all questions or a filtered list
  - questions/check: check if a true/false questions is answered correctly
- /highscore:
  - log/count: get the number of correctly answered questions per user

## Execution

**The codespace URL of this Repo is subject to change.** Therefore, the IT Quiz webapp is not going to show any data in the view, when the URL is not updated or the codespace is offline. Follow these steps to start the webservice and reconnect the webapp to the new webservice url. 

1. Clone IT Quiz RP in a new repository.
2. Start your codespace (see video guide at: [link](https://www.youtube.com/watch?v=_W9B7qc9lVc&ab_channel=GitHub))
3. Run the IT Quiz RP main available at ITQuizApplication.java on your own codespace.
4. Set your app with a public port, see the guide at [link](https://docs.github.com/en/codespaces/developing-in-a-codespace/forwarding-ports-in-your-codespace).
5. Create an own Budibase app, you can export/import the existing IT Quiz app. Guide available at [link](https://docs.budibase.com/docs/export-and-import-apps).
6. Update the IT Quiz URL in the datasource and publish your app.

## Project Team
- Lasse Gombert: Frontend
- Mihriban Ermis: Frontend and data preparation
- Ranaya Sittampalam: Requirements (incl. wireframes) and documentation
- Benjamin Kaiser: Backend

### Milestones
1. **Analysis**: Scenario ideation, use case analysis and user story writing.
2. **Prototype Design**: Creation of wireframe and prototype.
3. **Domain Design**: Definition of domain model.
4. **Business Logic and API Design**: Definition of business logic and API.
5. **Data and API Implementation**: Implementation of data access and business logic layers, and API.
6. **Security and Frontend Implementation**: Integration of security framework and frontend realisation.
7. (optional) **Deployment**: Deployment of Web application on cloud infrastructure.

#### License
- [Apache License, Version 2.0](blob/master/LICENSE)
