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
 * Cucumber step definitions for Product Management.
 *
 * Flow:
 * 1. POST /signup       - register test account (ignored if exists)
 * 2. POST /api/auth/login - get JWT token
 * 3. POST /api/products   - create product
 * 4. DELETE /api/products/{id} - delete product
 *
 * App must be running on localhost:8080 before running these tests.
 */
public class ProductStepDefinitions {

    private static final String BASE_URL = "http://localhost:8080/SpringMvcHelloWorld";
    private static final String TEST_USERNAME = "testuser";
    private static final String TEST_PASSWORD = "testpass123";
    private static final String TEST_EMAIL    = "testuser@example.com";

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private String jwtToken;
    private HttpResponse<String> lastResponse;
    private Map<String, Object> lastResponseBody;
    private Long lastProductId;

    @Before
    public void setUp() throws IOException, InterruptedException {
        if (jwtToken != null) return;

        // Sign up test user (ignore if already exists)
        String signupPayload = String.format(
                "username=%s&password=%s&email=%s", TEST_USERNAME, TEST_PASSWORD, TEST_EMAIL);
        HttpRequest signupRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/signup"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(signupPayload))
                .build();
        httpClient.send(signupRequest, HttpResponse.BodyHandlers.ofString());

        // Login to get JWT
        String loginPayload = objectMapper.writeValueAsString(
                Map.of("username", TEST_USERNAME, "password", TEST_PASSWORD));
        HttpRequest loginRequest = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/auth/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(loginPayload))
                .build();
        HttpResponse<String> loginResponse = httpClient.send(loginRequest, HttpResponse.BodyHandlers.ofString());

        @SuppressWarnings("unchecked")
        Map<String, Object> loginBody = objectMapper.readValue(loginResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
        jwtToken = (String) loginBody.get("token");
        assertNotNull(jwtToken, "Failed to obtain JWT token. Is the server running on localhost:8080?");
    }

    @Given("the product API is available")
    public void theProductApiIsAvailable() {
        assertNotNull(jwtToken, "JWT token should be available after login");
    }

    @When("I submit a product with the following data:")
    public void iSubmitAProductWithTheFollowingData(DataTable dataTable)
            throws IOException, InterruptedException {

        Map<String, String> row = dataTable.asMaps().get(0);

        java.util.HashMap<String, Object> payload = new java.util.HashMap<>();
        payload.put("name",     row.getOrDefault("name", ""));
        payload.put("title",    row.getOrDefault("title", ""));
        payload.put("imageUrl", row.getOrDefault("imageUrl", ""));
        payload.put("notes",    row.getOrDefault("notes", ""));

        String priceStr = row.getOrDefault("price", "0");
        try {
            payload.put("price", Double.parseDouble(priceStr));
        } catch (NumberFormatException e) {
            payload.put("price", 0.0);
        }

        String jsonPayload = objectMapper.writeValueAsString(payload);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/products"))
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer " + jwtToken)
                .POST(HttpRequest.BodyPublishers.ofString(jsonPayload))
                .build();

        lastResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        lastResponseBody = objectMapper.readValue(lastResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));

        // Save product ID for delete step
        if (lastResponseBody.containsKey("product")) {
            @SuppressWarnings("unchecked")
            Map<String, Object> product = (Map<String, Object>) lastResponseBody.get("product");
            if (product != null && product.containsKey("id")) {
                lastProductId = ((Number) product.get("id")).longValue();
            }
        }
    }

    @When("I delete the product by ID")
    public void iDeleteTheProductById() throws IOException, InterruptedException {
        assertNotNull(lastProductId, "No product ID available. Was the product created successfully?");

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BASE_URL + "/api/products/" + lastProductId))
                .header("Authorization", "Bearer " + jwtToken)
                .DELETE()
                .build();

        lastResponse = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        lastResponseBody = objectMapper.readValue(lastResponse.body(),
                objectMapper.getTypeFactory().constructMapType(Map.class, String.class, Object.class));
    }

    @Then("the product should be created successfully")
    public void theProductShouldBeCreatedSuccessfully() {
        assertEquals(200, lastResponse.statusCode(),
                "Expected 200 but got " + lastResponse.statusCode() + ". Body: " + lastResponse.body());
        assertEquals("success", lastResponseBody.get("status"));
    }

    @Then("the product creation should fail with validation errors")
    public void theProductCreationShouldFailWithValidationErrors() {
        assertEquals(400, lastResponse.statusCode(),
                "Expected 400 but got " + lastResponse.statusCode() + ". Body: " + lastResponse.body());
        assertEquals("error", lastResponseBody.get("status"));
    }

    @Then("the product should be deleted successfully")
    public void theProductShouldBeDeletedSuccessfully() {
        assertEquals(200, lastResponse.statusCode(),
                "Expected 200 but got " + lastResponse.statusCode() + ". Body: " + lastResponse.body());
        assertEquals("success", lastResponseBody.get("status"));
    }

    @And("the response should contain the product name {string}")
    public void theResponseShouldContainTheProductName(String expectedName) {
        @SuppressWarnings("unchecked")
        Map<String, Object> product = (Map<String, Object>) lastResponseBody.get("product");
        assertNotNull(product, "Response should contain a 'product' object");
        assertEquals(expectedName, product.get("name"));
    }

    @And("the product error response should contain a message for field {string}")
    public void theProductErrorResponseShouldContainAMessageForField(String fieldName) {
        @SuppressWarnings("unchecked")
        Map<String, String> errors = (Map<String, String>) lastResponseBody.get("errors");
        assertNotNull(errors, "Response should contain an 'errors' map");
        assertTrue(errors.containsKey(fieldName),
                "Errors should include field '" + fieldName + "', but got: " + errors.keySet());
    }
}