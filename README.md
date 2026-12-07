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

# Project Name 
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

---
## User Stories
### User Story 1
As a user, I would like to filter a list of tutors by attributes
(e.g., price, average rating, courses, programs, subject areas, year of study, degree),
so that I can limit my search to tutors that align with my needs.
### User Story 2
As a user, I would like to view a detailed profile of a tutor, 
so that I can easily find all relevant information to me.
### User Story 3
### User Story 4

---
## Use Cases
### Use Case 2: Expand tutor's profile
Primary actor: User searching for tutors

Preconditions:
- User is registered and logged in
- User is viewing the list of tutors

Trigger: User selects a button to expand a tutor's profile in the list

Success outcome: Another window pops up which shows the selected tutor's full profile 
with every detail the tutor wrote (including description and full completed course list) 
in their profile visible to the user

Main success scenario:
1. User selects a tutor's profile in the list
2. System opens the profile in another window, which includes all information the tutor provided

Extensions:

idk
### Use Case 2: Browse list of tutors with filters
Primary actor: User searching for tutors

Preconditions:
- User is registered and logged in
- User has selected 0 or more filters

Trigger: User clicks a button to open the tutors list, or to apply filters

Success outcome: The preference is marked as selected and only tutors that align with it are shown in the list

Main success scenario:
1. User selects a preference from the options provided
2. System shows the user that it has been selected
3. System excludes all tutors that the preference does not apply to from the list that the user is shown

Extensions:

3a. The preference does not apply to any tutors.
- i. System displays text telling the user there are no matches
### Use Case 3
### Use Case 4
(Add additional use cases as needed.)
---
## Minimal Viable Product (MVP)
| Team Member | MVP Use Case |
|-------------|--------------|
| Alexandra | Use Case |
| Alisia | Use Case 1 |
| Yeonji | Use Case |
| Capucine | Use Case |
---
## Entities
### Entity 1
User
### Entity 2
Tutor
### Entity 3
Review

---
## API Usage
**API Name:**
**Documentation:** [Link]
**How it is used in the program:**
---
## Design Diagrams
### UML Class Diagram
[Entities UML Diagram](plantuml/entities.puml)
### Sequence Diagrams
---
## How to Run
[Instructions for running the program.]
---
## Notes
[Any additional project information.]
