package com.example.gatling;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

/**
 * Gatling performance test for the Product management API.
 *
 * This simulation:
 * 1. Signs up a test user and logs in to get a JWT token
 * 2. Creates a product via POST /api/products
 * 3. Fetches all products via GET /api/products
 * 4. Measures response times under load with 10 concurrent users
 *
 * Prerequisites: The application must be running on localhost:8080.
 * Run with: mvn gatling:test -Dgatling.simulationClass=com.example.gatling.ProductSimulation
 */
public class ProductSimulation extends Simulation {

    HttpProtocolBuilder httpProtocol = http
            .baseUrl("http://localhost:8080/SpringMvcHelloWorld")
            .acceptHeader("application/json")
            .contentTypeHeader("application/json");

    ScenarioBuilder productScenario = scenario("Product Management")
            // Step 1: Sign up test user (ignore if exists)
            .exec(
                    http("Sign Up Test User")
                            .post("/signup")
                            .header("Content-Type", "application/x-www-form-urlencoded")
                            .body(StringBody("username=gatlinguser&password=gatlingpass123&email=gatling@example.com"))
                            .check(status().in(200, 302))
            )
            // Step 2: Login to get JWT
            .exec(
                    http("Login to Get JWT")
                            .post("/api/auth/login")
                            .body(StringBody("{\"username\":\"gatlinguser\",\"password\":\"gatlingpass123\"}"))
                            .check(status().is(200))
                            .check(jsonPath("$.token").saveAs("jwtToken"))
            )
            // Step 3: Create a product
            .exec(
                    http("Create Product")
                            .post("/api/products")
                            .header("Authorization", "Bearer #{jwtToken}")
                            .body(StringBody(
                                    "{\"name\":\"Gatling Product\"," +
                                    "\"title\":\"Load Test Item\"," +
                                    "\"price\":29.99," +
                                    "\"imageUrl\":\"\"," +
                                    "\"notes\":\"Created by Gatling load test\"}"
                            ))
                            .check(status().is(200))
            )
            // Step 4: Get all products
            .exec(
                    http("Get All Products")
                            .get("/api/products")
                            .header("Authorization", "Bearer #{jwtToken}")
                            .check(status().is(200))
            );

    // Load profile: ramp 10 users over 10 seconds
    {
        setUp(
                productScenario.injectOpen(
                        rampUsers(10).during(10)
                )
        ).protocols(httpProtocol)
         .assertions(
                 global().responseTime().max().lt(5000),
                 global().successfulRequests().percent().gt(95.0)
         );
    }
}