package com.example.cucumber;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Cucumber step definitions for the Employee Registration flow.
 *
 * Full flow tested:
 * 1. POST /signup            - register a new account (if not exists)
 * 2. POST /api/auth/login    - login and get JWT token
 * 3. POST /api/register      - submit employee form with JWT
 * 4. DELETE /api/employees/{id} - delete an employee by ID
 *
 * The application must be running on localhost:8080 before running these tests.
 * Run with: mvn verify
 */
public class EmployeeFormStepDefinitions {

    private static final String BASE_URL = "http://localhost:8080/SpringMvcHelloWorld";
    private static final String TEST_USERNAME = "testuser";
    private static final String TEST_PASSWORD = "testpass123";
    private static final String TEST_EMAIL = "testuser@example.com";

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private String jwtToken;
    private HttpResponse<String> lastResponse;
    private Map<String, Object> lastResponseBody;
    private Long lastEmployeeId;

    /**
     * Runs before each scenario.
     * Step 1: Sign up a test account (ignored if already exists).
     * Step 2: Login via API to get a JWT token for authenticated requests.
     */
    @Before
    public void setUp() throws IOException, InterruptedException {
        if (jwtToken != null) return;

        // Step 1: Sign up a test user (ignore if already exists)
        String signupPayload = String.format(
                "username=%s&password=%s&email=%s", TEST_USERNAME, TEST_PASSWORD, TEST_EMAIL);
        HttpRequest signupRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/signup"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(signupPayload))
                .build();
        httpClient.send(signupRequest, HttpResponse.BodyHandlers.ofString());

        // Step 2: Login via the API to get a JWT token
        String loginPayload = objectMapper.writeValueAsString(
                Map.of("username", TEST_USERNAME, "password", TEST_PASSWORD));
        HttpRequest loginRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(loginPayload))
                .build();
        HttpResponse<String> loginResponse = httpClient.send(
                loginRequest, HttpResponse.BodyHandlers.ofString());

        @SuppressWarnings("unchecked")
        Map<String, Object> loginBody = objectMapper.readValue(loginResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
        jwtToken = (String) loginBody.get("token");
        assertNotNull(jwtToken, "Failed to obtain JWT token. Is the server running on localhost:8080?");
    }

    // -------------------------------------------------------------------------
    // Given
    // -------------------------------------------------------------------------

    @Given("the employee registration API is available")
    public void theEmployeeRegistrationApiIsAvailable() {
        assertNotNull(jwtToken, "JWT token should be available after login setup");
    }

    // -------------------------------------------------------------------------
    // When
    // -------------------------------------------------------------------------

    /**
     * Submits the employee form via POST /api/register with JWT auth.
     * Saves the returned employee ID for use in delete steps.
     */
    @When("I fill in the employee form with the following data:")
    public void iFillInTheEmployeeFormWithTheFollowingData(DataTable dataTable)
            throws IOException, InterruptedException {

        Map<String, String> formData = dataTable.asMaps().get(0);

        // Use HashMap to allow empty/null values from the feature table
        java.util.HashMap<String, String> payload = new java.util.HashMap<>();
        payload.put("name",          formData.getOrDefault("name", ""));
        payload.put("email",         formData.getOrDefault("email", ""));
        payload.put("contactNumber", formData.getOrDefault("contactNumber", ""));
        payload.put("position",      formData.getOrDefault("position", ""));

        String jsonPayload = objectMapper.writeValueAsString(payload);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/register"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + jwtToken)
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        lastResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        lastResponseBody = objectMapper.readValue(lastResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));

        // Save employee ID from response for use in delete step
        if (lastResponseBody.containsKey("employee")) {
            @SuppressWarnings("unchecked")
            Map<String, Object> employee = (Map<String, Object>) lastResponseBody.get("employee");
            if (employee != null && employee.containsKey("id")) {
                lastEmployeeId = ((Number) employee.get("id")).longValue();
            }
        }
    }

    /**
     * Deletes the last registered employee via DELETE /api/employees/{id}.
     */
    @When("I delete the employee by ID")
    public void iDeleteTheEmployeeById() throws IOException, InterruptedException {
        assertNotNull(lastEmployeeId,
                "No employee ID available. Was the employee registered successfully?");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/employees/" + lastEmployeeId))
                .header("Authorization", "Bearer " + jwtToken)
                .DELETE()
                .build();

        lastResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println("DELETE response status: " + lastResponse.statusCode());
        System.out.println("DELETE response body: " + lastResponse.body());
        lastResponseBody = objectMapper.readValue(lastResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
    }

    // -------------------------------------------------------------------------
    // Then
    // -------------------------------------------------------------------------

    @Then("the employee should be registered successfully")
    public void theEmployeeShouldBeRegisteredSuccessfully() {
        assertEquals(200, lastResponse.statusCode(),
                "Expected HTTP 200 OK but got " + lastResponse.statusCode() +
                ". Body: " + lastResponse.body());
        assertEquals("success", lastResponseBody.get("status"));
    }

    @Then("the registration should fail with validation errors")
    public void theRegistrationShouldFailWithValidationErrors() {
        assertEquals(400, lastResponse.statusCode(),
                "Expected HTTP 400 Bad Request but got " + lastResponse.statusCode() +
                ". Body: " + lastResponse.body());
        assertEquals("error", lastResponseBody.get("status"));
    }

    @Then("the employee should be deleted successfully")
    public void theEmployeeShouldBeDeletedSuccessfully() {
        assertEquals(200, lastResponse.statusCode(),
                "Expected HTTP 200 OK but got " + lastResponse.statusCode() +
                ". Body: " + lastResponse.body());
        assertEquals("success", lastResponseBody.get("status"));
    }

    // -------------------------------------------------------------------------
    // And
    // -------------------------------------------------------------------------

    @And("the response should contain the employee name {string}")
    public void theResponseShouldContainTheEmployeeName(String expectedName) {
        @SuppressWarnings("unchecked")
        Map<String, Object> employee = (Map<String, Object>) lastResponseBody.get("employee");
        assertNotNull(employee, "Response should contain an 'employee' object");
        assertEquals(expectedName, employee.get("name"));
    }

    @And("the error response should contain a message for field {string}")
    public void theErrorResponseShouldContainAMessageForField(String fieldName) {
        @SuppressWarnings("unchecked")
        Map<String, String> errors = (Map<String, String>) lastResponseBody.get("errors");
        assertNotNull(errors, "Response should contain an 'errors' map");
        assertTrue(errors.containsKey(fieldName),
                "Errors should include field '" + fieldName + "', but got: " + errors.keySet());
    }
}
