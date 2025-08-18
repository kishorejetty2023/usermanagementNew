package com.java.user.management.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort; // Correct import for random port
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * End-to-End tests for the User Management controller.
 * These tests will start the Spring Boot application on a random port.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ControllerE2E {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    /**
     * This is a placeholder DTO.
     * IMPORTANT: You should replace this with your actual User DTO class
     * (e.g., from a com.java.user.management.dto package).
     * The fields (id, username, email, password) are examples; adjust them
     * to match your User entity and API contract.
     */
    static class UserDto {
        private Long id;
        private String username;
        private String email;
        private String password; // Often part of creation request, but not always in response

        // Constructors
        public UserDto() {}

        public UserDto(String username, String email, String password) {
            this.username = username;
            this.email = email;
            this.password = password;
        }

        // Getters and Setters (Lombok @Data is also an option for your actual DTO)
        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }
        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }
        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    @Test
    void shouldCreateUserAndThenRetrieveUser() {
        String baseUrl = "http://localhost:" + port;

        // ---- 1. Create User ----
        // TODO: Adjust the UserDto fields and values as per your application's requirements.
        UserDto newUserRequest = new UserDto("e2eTestUser", "e2e@example.com", "securePassword123");

        // TODO: Replace "/api/users" with your actual endpoint for creating users.
        String createUserEndpoint = baseUrl + "/api/users";

        ResponseEntity<UserDto> createResponse = restTemplate.postForEntity(
                createUserEndpoint,
                newUserRequest,
                UserDto.class // Expecting the created user DTO in response
        );

        // Assertions for user creation
        assertThat(createResponse.getStatusCode()).isEqualTo(HttpStatus.CREATED);
        UserDto createdUser = createResponse.getBody();
        assertThat(createdUser).isNotNull();
        assertThat(createdUser.getId()).isNotNull(); // Assuming the ID is generated and returned
        assertThat(createdUser.getUsername()).isEqualTo(newUserRequest.getUsername());
        assertThat(createdUser.getEmail()).isEqualTo(newUserRequest.getEmail());
        // Typically, the password is not returned in the response for security reasons.

        // ---- 2. Retrieve The Created User ----
        Long createdUserId = createdUser.getId();

        // TODO: Replace "/api/users/{id}" with your actual endpoint for fetching a user by ID.
        String getUserEndpoint = baseUrl + "/api/users/" + createdUserId;

        ResponseEntity<UserDto> getResponse = restTemplate.getForEntity(
                getUserEndpoint,
                UserDto.class // Expecting the user DTO in response
        );

        // Assertions for user retrieval
        assertThat(getResponse.getStatusCode()).isEqualTo(HttpStatus.OK);
        UserDto retrievedUser = getResponse.getBody();
        assertThat(retrievedUser).isNotNull();
        assertThat(retrievedUser.getId()).isEqualTo(createdUserId);
        assertThat(retrievedUser.getUsername()).isEqualTo(newUserRequest.getUsername());
        assertThat(retrievedUser.getEmail()).isEqualTo(newUserRequest.getEmail());

        // ---- 3. (Optional but Recommended) Clean up ----
        // If you have a DELETE endpoint, it's good practice to clean up the created test data.
        // This is especially important if your tests run against a persistent database.
        // Example:
        // String deleteUserEndpoint = baseUrl + "/api/users/" + createdUserId;
        // restTemplate.delete(deleteUserEndpoint);
        // ResponseEntity<Void> deleteResponse = restTemplate.exchange(deleteUserEndpoint, HttpMethod.DELETE, null, Void.class);
        // assertThat(deleteResponse.getStatusCode()).isIn(HttpStatus.OK, HttpStatus.NO_CONTENT);
    }

    // You can add more E2E test methods here for other scenarios:
    // - Attempting to create a user with an existing username/email (expecting a conflict/bad request)
    // - Retrieving a non-existent user (expecting a 404 Not Found)
    // - Updating an existing user
    // - Deleting a user and verifying it's gone
    // - Testing validation rules (e.g., invalid email format, missing required fields)
}