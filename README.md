# Team Project

Please keep this up-to-date with information about your project throughout the term.

The readme should include information such as:
- a summary of what your application is all about
- a list of the user stories, along with who is responsible for each one
- information about the API(s) that your project uses 
- screenshots or animations demonstrating current functionality

By keeping this README up-to-date,
your team will find it easier to prepare for the final presentation
at the end of the term.

# Find My Tutor
## Team Information
### Team Members
- Alexandra Lubczenko
- Alisia Lee
- Yeonji Lee
- Capucine Crouzet

---
## Project Description
### Domain
Education 
### Description
A Java desktop application that helps University of Toronto students find the right tutor.

Students and tutors create an account and a profile, then log in and out securely; their data is saved and preserved between sessions. Tutors describe what they teach, and students can browse tutors and view their profiles for more information. Students can also rate a tutor from 1 to 5 with a comment and each tutor's profile shows their average rating and the reviews they received.

The app is built with Java Swing and follows Clean Architecture and SOLID principles.

---
## User Stories
### User Story 1
As a user, I want to be able to register myself with a username and a password, so I can connect with students to either teach or get taught.
### User Story 2
As a user, I want to be able to login and logout using a pre-made username and password, so I can save my progress in the program.
### User Story 3
As a tutor, I want to be able to pick a position of tutor in the program and create and edit my tutor profile, so I can display my academic backgrounds and qualifications, provide my contact information, and appeal to the potential tutees.
### User Story 4
As a student, I want to be able to leave a review about tutors, so I can recommend or discourage other students to choose the tutor.

---
## Use Cases
### Use Case 1
_Register as a user_ <br/>
A user writes their username, password, and the same password again to confirm. Then program makes a user account with provided information if same username does not exist.
### Use Case 2
_Login_ <br/>
Assuming user has already registered, user writes his or her username and password. Then the program checks whether the provided information exists with an account information that already exists and allows user to log in if it exists.
### Use Case 3
_Logout_ <br/>
A logged-in user can also log out, which takes them to the login page. 
### Use Case 4
_Create a Tutor Profile_ <br/>
A tutor can create his or her tutor profile by filling in the necessary information such as his or her program, contact, and description. 
### Use Case 5
_Edit Tutor Profile_ <br/>
A tutor can also modify their pre-made tutor profile any time
### Use Case 6
_Leave a review_ <br/>
A student rates a tutor from 1 to 5 and adds a comment. Only one review per student per tutor; the tutor's average rating is updated.
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Alexandra | Tutor profile |
| Alisia | Use Case |
| Yeonji | Login/Logout |
| Capucine | Leave review |
---
## Entities
_See corresponding UML diagram at the bottom._
### Entity 1
`User`<br/>
A person using the app (student), identified by a username, with a profile and a list of saved tutors.<br/>

Note:
`UserFactory` creates `User` objects, so that the rest of the code does not depend on how users are built.
### Entity 2
`Tutor`<br/>
Extends `User`. Stores the reviews it received and its average rating, updated after each new or edited review.
### Entity 3
`Review`<br/>
A student's review of a tutor: rating (1 to 5), comment, creation date, and whether it has been edited. 

---
## API Usage
**API Name:**
Java File Input/Output API
**Documentation:** [https://docs.oracle.com/en/java/javase/21/docs/api/java.base/java/io/package-summary.html?utm_source=chatgpt.com]
**How it is used in the program:**
We used this API in FileUserDataAccessObject class to have persistent storage of user information. 
Inside the constructor of the class, we first created a file object that represents csv file of user information. 
Then, we used FileReader and BufferedReader to read the csv file and load the existing information to get access to user information when the user tries to log in.
Once the information provided by the user matches with one of user information in the file, user can log in. 
We also used FileWriter and BufferedWriter to write the information provided by the user during signup process to csv file, 
allowing login process in the future. 
## Design Diagrams
### UML Class Diagram
Entities

![Entities class diagram](docs/entities-0.png)
### Sequence Diagrams
Leave review use case
![Leave review use case](docs/leave_review_sequence1-0.png)
---
## How to Run
[Instructions for running the program.]
---
## Notes
[Any additional project information.]
