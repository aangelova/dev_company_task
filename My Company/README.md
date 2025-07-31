## **Personal Information:**

**Name:** Aleksandra Angelova

**Group:** ACS201

**Email:** aleksandra.angelova@student.kdg.be


## **Project Information:**


### Domain


The application models the ecosystem of video game development and distribution, focusing on the entities involved in creating, releasing, and supporting video games. The entities include **Games**, **Developers**, and **Platforms**, and each has a specific role within the domain:

#### Entities

1. **Games**:
    - Represents video games as products available to consumers.
    - **Attributes**:
        - Name: The title of the game.
        - Release Date: The official date when the game was launched.
        - Price: The retail price of the game.
        - Genre: The category of the game (e.g., Action, RPG, Sports) defined by a fixed set of values in the `GameGenre` enumeration.
        - Image: An optional image associated with the game.
    - **Relationships**:
        - A game can be developed by one or more developers.
        - A game can be supported on multiple platforms, enabling cross-platform availability.

2. **Developers**:
    - Represents the people responsible for designing and building games.
    - **Attributes**:
        - Name: The name of the developer.
        - Founded Year: The year the developer was established.
        - Country: The country where the developer is based.
        - Image: An optional image for branding or identification.
    - **Relationships**:
        - Developers can work on multiple games, and a game can have contributions from multiple developers, forming a **many-to-many relationship** with `Game`.
        - This relationship captures the industry’s frequent collaborations between developers for large-scale projects.

3. **Platforms**:
    - Represents the hardware or software environments where games can be played (e.g., PlayStation, Xbox, PC).
    - **Attributes**:
        - Name: The name of the platform (e.g., PlayStation 5).
        - Manufacturer: The company that produces the platform (e.g., Sony).
        - Release Year: The year the platform was introduced to the market.
    - **Relationships**:
        - Platforms support multiple games, and games can be designed to run on various platforms, forming another **many-to-many relationship** with `Game`.

4. **Game Genre**:
    - An enumeration defining the type of gameplay experience offered by a game.
    - Includes categories like Action, Adventure, RPG, Simulation, and Sports.
    - Helps classify games for user-friendly categorization and filtering.

#### Relationships Between Entities

1. **Game ↔ Developer**:
    - A game can have multiple developers, and a developer can work on multiple games.
    - This **many-to-many relationship** is realized through a join table named `game_developer`.

2. **Game ↔ Platform**:
    - A game can run on multiple platforms, and a platform can host multiple games.
    - This **many-to-many relationship** is realized through a join table named `platform_game`.

    


### Profiles

#### a. "dev"


Database: In-memory H2

URL: jdbc:h2:mem:db
Username: aleksandra
Password: 12345

This profile uses JdbcTemplate for database interactions.
Initializes schema and data using schema.sql and data.sql.
The schema management is manual.


#### b. "prod"


Database: PostgreSQL

URL: jdbc:postgresql://localhost:5432/postgres
Username: postgres
Password: Aleksandra_1234

This profile uses JPA for database interactions.
Validates schema using Hibernate (hibernate.ddl-auto=validate).
Does not use schema.sql for initialization.



#### c. "springdata"

Database: PostgreSQL

URL: jdbc:postgresql://localhost:5432/postgres
Username: postgres
Password: Aleksandra_1234

This profile uses Spring Data JPA to talk to the database.
Does not use schema.sql for initialization.


### Switching Between Profiles

_**You can switch profiles by modifying the application.properties file and uncommenting the desired profile setting:_**
#spring.profiles.active=dev
#spring.profiles.active=prod
#spring.profiles.active=springdata




## Before running prod and springdata profiles:

Create a new database using postgresql

* name: postgres
* port: 5432

Create a new user using postgresql with all privileges
(or modify the application-prod.properties and application-springdata.properties files with your own user and password)

* user: postgres
* password: Aleksandra_1234

* URL: jdbc:postgresql://localhost:5432/postgres


### How to Run the Project

Ensure you have the correct database installed and running:

H2 for dev.
PostgreSQL for prod and Spring Data.

Modify the application.properties file to choose the profile you want to.
Make sure data.sql and/or schema.sql are connected to the right database. (schema.sql should always stay connected to H2, because it is not used for PostgreSQL)


## Start URL for the Web Application:

http://localhost:8080/



### Assignments Checklist

- [x] **Week 1**
- [x] **Week 2**
- [x] **Week 3**
- [x] **Week 4**
- [x] **Week 5**
- [x] **Week 6**
- [x] **Week 7**
- [x] **Week 8**
- [x] **Week 9**
- [x] **Week 10**
- [x] **Week 11**
- [x] **Week 12**


#### Feel free to contact me if you encounter issues or need further clarification.