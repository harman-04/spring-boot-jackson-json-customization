#  Mastering JSON with Jackson Annotations

## Project Overview
By default, Spring Boot uses the Jackson library to convert Java objects into JSON. However, the default "one-to-one" mapping isn't always ideal for security or frontend requirements. This project demonstrates how to use **Jackson Annotations** to fine-tune your API's JSON output without changing your Java logic.



---
## What is Jackson
 Jackson is a popular Java library for JSON processing. Spring Boot automatically configures Jackson via the spring-boot-starter-web dependency. This means you don’t need to manually add Jackson unless you need additional modules (e.g., for date/time formatting with jackson-datatype-jsr310).

* Serialization: **Java -> JSON**
* Deserialization: **JSON -> Java**

---
##  Technical Concepts

### 1. Renaming Properties (`@JsonProperty`)
In Java, we use `camelCase` (e.g., `name`). However, many APIs require `snake_case` (e.g., `full_name`).
- **Usage**: `@JsonProperty("full_name")` tells Jackson to use the custom key in the JSON while keeping the Java variable as `name`.

### 2. Hiding Sensitive Data (`@JsonIgnore`)
Security is paramount. You should never send passwords or internal tokens over an API.
- **Usage**: Adding `@JsonIgnore` to the `password` field ensures that even though the password exists in the Java object, it will **never** appear in the JSON response sent to the client.

### 3. Handling Null Values (`@JsonInclude`)
To keep JSON payloads small and clean, you might want to omit fields that are empty.
- **Usage**: `@JsonInclude(JsonInclude.Include.NON_NULL)` ensures that if `email` is null, the `email` key is completely removed from the JSON rather than showing `"email": null`.

### 4. Date Formatting (`@JsonFormat`)
Java's `LocalDate` can be rendered in many ways.
- **Usage**: `@JsonFormat(pattern = "yyyy-MM-dd")` forces a standardized ISO-style date format, preventing regional formatting issues on the frontend.



---

##  Component Reference

### `User.java` (The Model)
This is the heart of the project. It showcases four distinct Jackson strategies:
* **Property Mapping**: `name` ⮕ `full_name`.
* **Security**: `password` is ignored.
* **Date Formatting**: `dob` follows `yyyy-MM-dd`.
* **Optimization**: Null fields are excluded.

### `UserController.java` (The REST Provider)
Uses an in-memory `CopyOnWriteArrayList` to simulate a database.
* **Thread Safety**: `CopyOnWriteArrayList` and `AtomicInteger` ensure that the API remains stable even if multiple users try to create or read data at the exact same time.
* **ResponseEntity**: Demonstrates returning standard HTTP status codes like `201 Created` for new users and `404 Not Found` for missing IDs.

---

##  Key Learning Points

| Annotation | Purpose | Benefit |
| :--- | :--- | :--- |
| `@JsonProperty` | Rename keys | Frontend compatibility |
| `@JsonIgnore` | Hide fields | Security/Privacy |
| `@JsonFormat` | Style Dates | Uniformity |
| `@JsonInclude` | Filter Nulls | Smaller Payload |

---

##  How to Test

1. **Run**: Start the `JsonUsingJacksonApplication`.
2. **Check Default User**:
    - Perform a `GET` request to `http://localhost:8080/api/users`.
    - **Notice**: The password is missing, the name is `full_name`, and the date is formatted.
3. **Add a User (with Nulls)**:
    - Perform a `POST` to `/api/users` with: `{"full_name": "New User", "dob": "2026-01-20"}`.
    - **Notice**: Since `email` was not provided, the key will be absent from the result due to `@JsonInclude`.