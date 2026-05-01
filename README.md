# Smart Campus RESTful API  
**Module:** 5COSC022W – Client-Server Architectures  
**Coursework:** Smart Campus Sensor & Room Management API  
**Technology:** Java JAX-RS  
**Server:** Apache TomEE (Apache Tomcat-based)  

---

# 📌 Project Overview

The Smart Campus RESTful API is designed to manage rooms, sensors, and sensor readings within a university campus environment.

This API allows administrators to:

- Create and manage rooms
- Register sensors assigned to rooms
- Store and retrieve historical sensor readings
- Filter sensors by type
- Handle errors using proper HTTP status codes
- Log API requests and responses

The API follows RESTful architecture principles and uses JAX-RS for resource implementation.

---

# 📌 Base URL

```
http://localhost:8080/SmartCampusAPI/api/v1
```

---

# 📌 Technologies Used

- Java (JDK 24)
- JAX-RS (REST API)
- Apache TomEE-Apache Tomcat-based (Server)
- Maven (Build Tool)
- NetBeans IDE
- Postman (API Testing)
- GitHub (Version Control)
- In-memory data storage using HashMap and ArrayList

---

# 📌 Data Models

## Room

```
id : int
name : String
capacity : int
sensorIds : List<String>
```

---

## Sensor

```
id : int
type : String
status : String
currentValue : double
roomId : int
```

Status values:

- ACTIVE
- INACTIVE

---

## SensorReading

```
id : int
value : double
timestamp : long
```

---

# 📌 How to Build the Project

Open terminal inside project folder:

```
mvn clean install
```

Expected:

```
BUILD SUCCESS
```

---

# 📌 How to Run the Server

1. Open project in NetBeans
2. Right-click project
3. Click:

```
Run
```

Server will start:

```
Apache TomEE
```

Application path:

```
http://localhost:8080/SmartCampusAPI
```

---

# 📌 API Endpoints

## Discovery

GET:

```
/api/v1
```

Returns API metadata and resource links.

---

# 📌 Room Endpoints

## Get All Rooms

GET:

```
/api/v1/rooms
```

---

## Create Room

POST:

```
/api/v1/rooms
```

Body:

```json
{
 "id": 1,
 "name": "Room A",
 "capacity": 20
}
```

---

## Get Room By ID

GET:

```
/api/v1/rooms/{id}
```

Example:

```
/api/v1/rooms/1
```

---

## Delete Room

DELETE:

```
/api/v1/rooms/{id}
```

Rule:

Room cannot be deleted if sensors exist.

Returns:

```
409 Conflict
```

---

# 📌 Sensor Endpoints

## Get All Sensors

GET:

```
/api/v1/sensors
```

---

## Filter Sensors by Type

GET:

```
/api/v1/sensors?type=Temperature
```

---

## Create Sensor

POST:

```
/api/v1/sensors
```

Body:

```json
{
 "id": 901,
 "type": "Temperature",
 "location": "Room A",
 "roomId": 1,
 "status": "ACTIVE"
}
```

Validation:

If room does not exist:

```
422 Unprocessable Entity
```

---

## Get Sensor by ID

GET:

```
/api/v1/sensors/{id}
```

---

# 📌 Sensor Reading Endpoints

## Get Sensor Readings

GET:

```
/api/v1/sensors/{id}/readings
```

---

## Add Sensor Reading

POST:

```
/api/v1/sensors/{id}/readings
```

Body:

```json
{
 "id": 1,
 "value": 30,
 "timestamp": 1714567890000
}
```

Side Effect:

```
Sensor currentValue is updated
```

---

# 📌 Error Handling

This API implements custom exception handling.

## 409 Conflict

Occurs when:

```
Room contains sensors and cannot be deleted
```

Example Response:

```json
{
 "error": "Room cannot be deleted because it has sensors."
}
```

---

## 422 Unprocessable Entity

Occurs when:

```
Sensor references non-existing room
```

Example:

```json
{
 "error": "Room ID does not exist"
}
```

---

## 403 Forbidden

Occurs when:

```
Sensor status = INACTIVE
```

Example:

```json
{
 "error": "Sensor is under maintenance"
}
```

---

## 404 Not Found

Occurs when:

```
Resource does not exist
```

---

## 500 Internal Server Error

Handles unexpected system errors.

---

# 📌 Logging

The API uses:

```
ContainerRequestFilter
ContainerResponseFilter
```

Logs include:

```
Request: GET http://localhost:8080/...
Response Status: 200
```

This ensures API observability.

---

# 📌 Sample curl Commands

## 1️⃣ Get Rooms

```
curl -X GET http://localhost:8080/SmartCampusAPI/api/v1/rooms
```

---

## 2️⃣ Create Room

```
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/rooms \
-H "Content-Type: application/json" \
-d "{\"id\":1,\"name\":\"Room A\",\"capacity\":20}"
```

---

## 3️⃣ Create Sensor

```
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors \
-H "Content-Type: application/json" \
-d "{\"id\":901,\"type\":\"Temperature\",\"location\":\"Room A\",\"roomId\":1,\"status\":\"ACTIVE\"}"
```

---

## 4️⃣ Filter Sensors

```
curl -X GET "http://localhost:8080/SmartCampusAPI/api/v1/sensors?type=Temperature"
```

---

## 5️⃣ Add Sensor Reading

```
curl -X POST http://localhost:8080/SmartCampusAPI/api/v1/sensors/901/readings \
-H "Content-Type: application/json" \
-d "{\"id\":1,\"value\":30,\"timestamp\":1714567890000}"
```

---

# 📌 Testing Tools Used

- Postman used for API testing
- All endpoints tested successfully
- Error responses validated
- Logging confirmed in server console

---

# 📌 Project Structure

```
config/
model/
resource/
exception/
mapper/
filter/
```

Each package contains:

- Resource classes
- Exception mappers
- Filters
- Models

---

# 📌 Conclusion

This project demonstrates:

- RESTful API design
- Resource linking
- Sub-resource handling
- Error handling
- Logging
- Query filtering

The API meets all coursework functional requirements and follows REST principles using JAX-RS.
#  Conceptual Report Answers

---

# Part 1 — Service Architecture & Setup

## Question 1  
**Explain the default lifecycle of a JAX-RS Resource class. Is a new instance created per request or treated as singleton? How does this affect in-memory data management?**

By default, JAX-RS resource classes follow a per-request lifecycle. This means that a new instance of the resource class is created for each incoming HTTP request.

This design prevents shared state conflicts because each request operates independently. In this project, in-memory data structures such as HashMap and ArrayList are used to store rooms, sensors, and readings. Since each request creates a new resource instance, these shared collections must be stored in static structures or shared services to prevent data loss between requests. This ensures that data persists across multiple requests in the application.

If resources were implemented as singletons, multiple threads could access shared data simultaneously, which could cause race conditions. In that case, synchronization techniques such as locking would be required to protect shared data.

---

## Question 2  
**Why is Hypermedia (HATEOAS) considered a hallmark of RESTful design? How does it benefit client developers?**

Hypermedia (HATEOAS) allows API responses to include links that guide clients to related resources. This improves usability because clients can dynamically navigate the API without relying on external documentation.

In this project, the Discovery endpoint provides resource links such as:

- `/api/v1/rooms`
- `/api/v1/sensors`
- `/api/v1/readings`

This approach benefits client developers because they can automatically discover available endpoints and navigate the API structure. It also improves maintainability since endpoint paths can change without breaking client applications.

---

# Part 2 — Room Management

## Question 1  
**What are the implications of returning only IDs versus returning full room objects?**

Returning only IDs reduces the amount of data transferred over the network, which improves performance and reduces bandwidth usage. However, clients must send additional requests to retrieve full details.

Returning full room objects increases response size but improves usability because all required data is available immediately. This reduces the number of API calls required by clients.

In this implementation, full room objects are returned because it simplifies client-side processing and improves usability.

---

## Question 2  
**Is the DELETE operation idempotent in your implementation? Explain what happens if the same DELETE request is sent multiple times.**

Yes, the DELETE operation is idempotent.

When a DELETE request is sent for a room:

- If the room exists and has no sensors, it is deleted successfully.
- If the same DELETE request is sent again, the room no longer exists, and the API returns a "Room not found" response.

The system state does not change after the first successful deletion, which satisfies the definition of idempotent behavior.

---

# Part 3 — Sensor Operations

## Question 1  
**What happens if incorrect content type is sent to a method using @Consumes(MediaType.APPLICATION_JSON)?**

The @Consumes(MediaType.APPLICATION_JSON) annotation ensures that the method only accepts JSON data.

If a client sends data in another format such as:

- text/plain  
- application/xml  

JAX-RS will automatically reject the request and return:

HTTP 415 Unsupported Media Type

This ensures that the server processes only valid JSON input and prevents data format errors.

---

## Question 2  
**Why is QueryParam generally superior to using path parameters for filtering collections?**

Query parameters are designed for optional filtering and searching operations.

Example:

```
/api/v1/sensors?type=Temperature
```

This approach allows flexible filtering without changing the resource structure.

Using path parameters such as:

```
/api/v1/sensors/type/Temperature
```

makes the API less flexible and harder to maintain because every filter would require a new path definition.

Therefore, QueryParam is better suited for filtering operations.

---

# Part 4 — Deep Nesting with Sub-Resources 

## Question  
**Discuss the architectural benefits of the Sub-Resource Locator pattern. How does delegating logic to separate classes help manage complexity in large APIs compared to defining every nested path in one massive controller class?**

The Sub-Resource Locator pattern is used to manage nested resources by delegating requests to dedicated resource classes instead of handling everything in one large class.

In this project, the SensorResource class contains a sub-resource locator method that returns an instance of SensorReadingResource when the path:

/api/v1/sensors/{sensorId}/readings

is accessed.

Instead of defining all nested endpoints such as:

/sensors/{id}/readings  
/sensors/{id}/readings/{rid}

inside one large controller class, the logic is separated into a dedicated SensorReadingResource class.

This architectural approach provides several important benefits:

**1. Improved Code Organization**  
Each resource class handles its own responsibility. SensorResource manages sensors, while SensorReadingResource manages readings. This separation keeps the code clean and structured.

**2. Reduced Complexity in Large APIs**  
If all nested paths were handled inside a single large controller class, the class would become very long and difficult to maintain. By delegating nested paths to sub-resource classes, the code remains manageable even as the API grows.

**3. Better Maintainability**  
Changes to reading-related functionality can be made inside SensorReadingResource without affecting SensorResource. This reduces the risk of introducing bugs into unrelated features.

**4. Improved Scalability**  
As the system grows and more nested resources are added, new resource classes can be created without modifying existing ones. This supports long-term scalability.

**5. Clear Separation of Responsibilities**  
Each class focuses on a specific part of the system, making debugging, testing, and enhancement easier.

Overall, the Sub-Resource Locator pattern helps create a modular, maintainable, and scalable RESTful API design, which is especially important for systems that manage hierarchical data such as sensors and their readings.

---
# Part 5 — Error Handling & Logging

## Question 1  
**Why is HTTP 422 more accurate than 404 when a referenced resource inside JSON does not exist?**

HTTP 422 Unprocessable Entity indicates that the request was correctly formatted but contains semantically invalid data.

For example, when creating a sensor using a roomId that does not exist:

- The endpoint exists and is valid
- The JSON structure is correct
- However, the referenced roomId does not exist in the system

Therefore, HTTP 422 is more accurate than HTTP 404.  
HTTP 404 indicates that the requested endpoint itself does not exist, while HTTP 422 correctly indicates that the request content contains invalid data even though the endpoint is valid.

This improves API accuracy and helps clients understand exactly what went wrong.


## Question 2  
**What are the risks of exposing Java stack traces to external users?**

Exposing Java stack traces can reveal sensitive internal system information such as:

- File system paths
- Class names and package structures
- Method names
- Internal logic flow
- Framework and library versions

Attackers can use this information to identify vulnerabilities, understand the system structure, and attempt targeted attacks.

By using custom exception mappers, the system returns controlled JSON error responses using Exception Mapper classes instead of raw stack traces. This protects system security and improves API reliability.


## Question 3  
**Why use JAX-RS filters for logging instead of manual logging inside every resource method?**

Using JAX-RS filters allows logging to be handled centrally rather than inside each individual resource method.

Filters automatically log:

- HTTP request method
- Request URI
- Response status code

This approach provides several benefits:

- Reduces duplicate logging code
- Improves maintainability
- Ensures consistent logging across all endpoints
- Allows logging logic to be updated in one place

Using filters follows good software engineering practices and supports separation of concerns.

