// This line defines the "package" where this file belongs.
// A package is like a folder that groups related files together.
// Here, the package is called "com.springboot.json_using_jackson.model".
package com.springboot.json_using_jackson.model;

import com.fasterxml.jackson.annotation.JsonFormat;   // Controls how dates are formatted in JSON.
import com.fasterxml.jackson.annotation.JsonIgnore;   // Excludes a field from JSON serialization/deserialization.
import com.fasterxml.jackson.annotation.JsonInclude;  // Controls whether null values should be included in JSON.
import com.fasterxml.jackson.annotation.JsonProperty; // Renames a field in JSON output.
import lombok.AllArgsConstructor; // Lombok annotation → generates constructor with all fields.
import lombok.Data;              // Lombok annotation → generates getters, setters, toString, equals, hashCode.
import lombok.NoArgsConstructor; // Lombok annotation → generates default no-args constructor.

import java.time.LocalDate; // Represents a date (year-month-day) without time.

// @Data → Lombok annotation that automatically generates:
// - Getters and setters for all fields
// - toString(), equals(), and hashCode() methods
// This saves boilerplate code.
@Data

// @NoArgsConstructor → Generates a default constructor (required by frameworks like Jackson).
@NoArgsConstructor

// @AllArgsConstructor → Generates a constructor with all fields as parameters.
@AllArgsConstructor

// @JsonInclude(JsonInclude.Include.NON_NULL) → Ensures that only non-null fields are included in JSON.
// Example: If email = null, the "email" field will be omitted from the JSON response.
@JsonInclude(JsonInclude.Include.NON_NULL)
public class User {

    // Field 1: id
    // Represents the unique identifier of the user.
    private Integer id;

    // Field 2: name
    // @JsonProperty("full_name") → Renames the field in JSON.
    // Example: Instead of "name", JSON will show "full_name".
    // {
    //   "id": 1,
    //   "full_name": "Harman"
    // }
    @JsonProperty("full_name")
    private String name;

    // Field 3: password
    // @JsonIgnore → Excludes this field from JSON serialization and deserialization.
    // This ensures sensitive data (like passwords) is never exposed in API responses.
    @JsonIgnore
    private String password;

    // Field 4: dob (Date of Birth)
    // @JsonFormat(pattern = "yyyy-MM-dd") → Ensures the date is formatted as "YYYY-MM-DD".
    // Example: "1995-01-20"
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate dob;

    // Field 5: email
    // Represents the user's email address.
    // If email is null, it will be omitted from JSON because of @JsonInclude.
    private String email;
}