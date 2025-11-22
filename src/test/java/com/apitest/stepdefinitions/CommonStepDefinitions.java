package com.apitest.stepdefinitions;

import com.apitest.config.ConfigReader;
import com.apitest.utils.RestAssuredUtil;
import com.apitest.utils.ResponseValidator;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommonStepDefinitions {
    private static final Logger logger = LogManager.getLogger(CommonStepDefinitions.class);
    
    private Response response;
    private Map<String, Object> requestBody;
    private String apiKey;
    private String endpoint;

    public CommonStepDefinitions() {
        this.requestBody = new HashMap<>();
        this.apiKey = ConfigReader.getApiKey();
    }

    @Given("the Demo API is accessible")
    public void theDemoAPIIsAccessible() {
        logger.info("Verifying API accessibility");
        logger.info("Base URL: " + ConfigReader.getBaseUrl());
        logger.info("Environment: " + ConfigReader.getEnvironment());
    }

    @And("I have valid API credentials")
    public void iHaveValidAPICredentials() {
        logger.info("Using valid API credentials");
        this.apiKey = ConfigReader.getApiKey();
        logger.info("API Key configured: " + (apiKey != null && !apiKey.isEmpty()));
    }

    @Given("I have a valid request for YouTube titles")
    public void iHaveAValidRequestForYouTubeTitles(DataTable dataTable) {
        logger.info("Preparing YouTube titles request");
        requestBody = dataTable.asMap(String.class, String.class);
        logger.info("Request body: " + requestBody);
    }

    @Given("I have a YouTube titles request without {string}")
    public void iHaveAYouTubeTitlesRequestWithout(String field, DataTable dataTable) {
        logger.info("Preparing YouTube titles request without field: " + field);
        requestBody = dataTable.asMap(String.class, String.class);
        logger.info("Request body: " + requestBody);
    }

    @Given("I have an empty request body")
    public void iHaveAnEmptyRequestBody() {
        logger.info("Preparing empty request body");
        requestBody = new HashMap<>();
    }

    @And("I use an invalid API key")
    public void iUseAnInvalidAPIKey() {
        logger.info("Using invalid API key");
        this.apiKey = "invalid-api-key-12345";
    }

    @When("I send a POST request to {string}")
    public void iSendAPOSTRequestTo(String endpoint) {
        logger.info("Sending POST request to: " + endpoint);
        this.endpoint = endpoint;
        
        response = RestAssuredUtil.getRequestSpec()
                .header("X-API-KEY", apiKey)
                .header("Content-Type", "application/json")
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        
        logger.info("Response received with status code: " + response.getStatusCode());
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        logger.info("Validating status code: " + expectedStatusCode);
        ResponseValidator.validateStatusCode(response, expectedStatusCode);
    }

    @And("the response should be an array")
    public void theResponseShouldBeAnArray() {
        logger.info("Validating response is an array");
        List<?> list = response.jsonPath().getList("$");
        org.testng.Assert.assertNotNull(list, "Response is not an array");
        org.testng.Assert.assertTrue(list.size() > 0, "Response array is empty");
    }

    @And("each item in the response should have a {string} field")
    public void eachItemInTheResponseShouldHaveAField(String fieldName) {
        logger.info("Validating each item has field: " + fieldName);
        List<Map<String, Object>> items = response.jsonPath().getList("$");
        for (Map<String, Object> item : items) {
            org.testng.Assert.assertTrue(item.containsKey(fieldName), 
                    "Item missing field: " + fieldName);
            org.testng.Assert.assertNotNull(item.get(fieldName), 
                    "Field value is null: " + fieldName);
        }
    }

    @And("the response time should be less than {int} milliseconds")
    public void theResponseTimeShouldBeLessThanMilliseconds(int maxTime) {
        logger.info("Validating response time");
        ResponseValidator.validateResponseTime(response, maxTime);
    }

    @And("the response should contain {string}")
    public void theResponseShouldContain(String text) {
        logger.info("Validating response contains: " + text);
        ResponseValidator.validateResponseBodyContains(response, text);
    }

    // Getter methods for sharing context between step definitions
    public Response getResponse() {
        return response;
    }

    public void setResponse(Response response) {
        this.response = response;
    }

    public Map<String, Object> getRequestBody() {
        return requestBody;
    }

    public void setRequestBody(Map<String, Object> requestBody) {
        this.requestBody = requestBody;
    }
}
