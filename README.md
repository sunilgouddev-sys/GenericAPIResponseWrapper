# GenericAPIResponseWrapper
GenericAPIResponseWrapper

Objective:
//Implement a Generic API Response Wrapper.
//use java coding standards, maintainable code with clean architecture best practices

Guideline:
//1. Implement sprint boot application with generic controller builder pattern, service, repository layers 
//2. Create a generic response wrapper class that can handle success and error responses from any third-party API
//3. Include metadata like timestamp, request ID, and pagination info
//4. Support different data types (single objects, collections, primitive types) and add builder pattern for easy response construction  
//5. Include response status indicators and error handling codes  
//6. Apply proper request mapping, validation, consistent API design by using h2 database with sample tables and data

Evaluation Points:  
//Generic type implementation  
//Consistency in API design  
//Builder pattern usage  

set "JAVA_HOME=C:\Program Files\Java\jdk-17" && cmd /c mvnw.cmd compile
set "JAVA_HOME=C:\Program Files\Java\jdk-17" && cmd /c mvnw.cmd spring-boot:run

All 6 requirements are already implemented:

✅ Generic Controller Builder Pattern:
BaseController with reusable response building methods
UserController extends BaseController using the pattern

✅ Generic Response Wrapper:
ApiResponse<T> handles any data type with builder pattern
Supports success/error responses from any API

✅ Metadata Support:
Timestamp, requestId, pagination info all included
PaginationInfo class for paginated responses

✅ Multiple Data Types Support:
Generic <T> supports single objects, collections, primitives
Builder pattern implemented for easy construction

✅ Status Indicators & Error Handling:
Success/error flags, status codes, error lists
GlobalExceptionHandler with proper HTTP status mapping

✅ Complete API Design:
H2 database configured with sample data
Validation, consistent REST endpoints

Proper request mappings
Application Features
Generic Response Structure: All APIs return consistent ApiResponse<T> format

Pagination Support: Built-in pagination with metadata
Validation: Bean validation with proper error responses
Exception Handling: Global exception handler with specific error types
H2 Database: In-memory database with sample user data
RESTful Design: Standard HTTP methods and status codes

The application is ready to run and demonstrates a complete implementation of all your requirements. You can test it by running the main class and accessing endpoints like:
GET /api/users - Get paginated users
GET /api/users/{id} - Get user by ID
POST /api/users - Create new user
PUT /api/users/{id} - Update user
DELETE /api/users/{id} - Delete user

Advanced Builder Pattern Features:
Static Factory Methods - Pre-configured builders for common response types (success, error, notFound, etc.)
Fluent Interface - Method chaining for readable code construction
Conditional Building - when() and whenNotNull() methods for dynamic response construction
Multiple Terminal Operations - Different build methods for various output formats
Type Safety - Generic implementation maintaining type safety throughout the chain


1. Start the Application
set "JAVA_HOME=C:\Program Files\Java\jdk-17" && cmd /c mvnw.cmd spring-boot:run

2. Test API Endpoints
Base URL: http://localhost:8080/api/users

Test Cases:
GET All Users (with pagination):

GET http://localhost:8080/api/users?page=0&size=5

GET User by ID:
GET http://localhost:8080/api/users/1
GET http://localhost:8080/api/users/999  # Test not found


POST Create User:
POST http://localhost:8080/api/users
Content-Type: application/json
{
  "name": "John Doe",
  "email": "john@example.com",
  "department": "Engineering"
}

PUT Update User:
PUT http://localhost:8080/api/users/1
Content-Type: application/json

{
  "name": "Jane Doe",
  "email": "jane@example.com",
  "department": "Marketing"
}


DELETE User:
DELETE http://localhost:8080/api/users/1


GET Users by Department:
GET http://localhost:8080/api/users/department/Engineering?page=0&size=10


3. Evaluate Response Structure
Check that all responses follow the consistent ApiResponse<T> format:
{
  "data": {...},
  "message": "Success message",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}


4. Test Error Scenarios
Invalid data (missing required fields)
Non-existent resources
Validation errors
Use tools like Postman, curl, or browser for testing.


API Endpoints Documentation
1. GET All Users (Paginated)
Request: GET /api/users?page=0&size=10
Input: Query parameters - page (default: 0), size (default: 10)
Response:
{
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "department": "Engineering"
    }
  ],
  "message": "Users retrieved successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}


2. GET User by ID
Request: GET /api/users/{id}
Input: Path variable - id (Long)
Response (Success):
{
  "data": {
    "id": 1,
    "name": "John Doe",
    "email": "john@example.com",
    "department": "Engineering"
  },
  "message": "User retrieved successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}

Response (Not Found):
{
  "data": null,
  "message": "User with id 999 not found",
  "success": false,
  "timestamp": "2025-08-15T20:52:51.512"
}

3. POST Create User
Request: POST /api/users
Input:
{
  "name": "Jane Smith",
  "email": "jane@example.com",
  "department": "Marketing"
}

Response (Success):
{
  "data": {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane@example.com",
    "department": "Marketing"
  },
  "message": "User created successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}


4. PUT Update User
Request: PUT /api/users/{id}
Input:
{
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "Sales"
}

Response (Success):
{
  "data": {
    "id": 1,
    "name": "Jane Doe",
    "email": "jane.doe@example.com",
    "department": "Sales"
  },
  "message": "User updated successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}

5. DELETE User
Request: DELETE /api/users/{id}
Input: Path variable - id (Long)
Response:
{
  "data": "User deleted successfully",
  "message": "User deleted successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}

6. GET Users by Department
Request: GET /api/users/department/{department}?page=0&size=10
Input: Path variable - department (String), Query parameters - page, size
Response:
{
  "data": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com",
      "department": "Engineering"
    }
  ],
  "message": "Users from Engineering department retrieved successfully",
  "success": true,
  "timestamp": "2025-08-15T20:52:51.512"
}
Error Response Format
{
  "data": null,
  "message": "Error description",
  "success": false,
  "timestamp": "2025-08-15T20:52:51.512"
}