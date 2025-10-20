# Task 1 - Java Backend (Spring Boot) - In-memory demo
This is a minimal Spring Boot skeleton demonstrating the REST API described in the Kaiburr assessment.
It uses an in-memory map as storage so you can run it locally without MongoDB for demo purposes.
To switch to MongoDB, add proper Spring Data MongoDB repositories and configure `spring.data.mongodb.uri` in `application.properties`.

## Run
- Build with Maven: `mvn clean package`
- Run: `java -jar target/task1-backend-0.0.1-SNAPSHOT.jar`
- API endpoints (examples):
  - GET /api/tasks
  - PUT /api/tasks  (JSON body)
  - DELETE /api/tasks?id=<taskId>
  - GET /api/tasks?name=<name_substring>
  - PUT /api/tasks/execute?id=<taskId>  (simulated execution)