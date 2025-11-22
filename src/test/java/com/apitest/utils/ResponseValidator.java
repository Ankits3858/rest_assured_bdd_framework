package com.apitest.utils;

import io.restassured.module.jsv.JsonSchemaValidator;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class ResponseValidator {
    private static final Logger logger = LogManager.getLogger(ResponseValidator.class);

    public static void validateStatusCode(Response response, int expectedStatusCode) {
        int actualStatusCode = response.getStatusCode();
        logger.info("Validating status code. Expected: " + expectedStatusCode + ", Actual: " + actualStatusCode);
        Assert.assertEquals(actualStatusCode, expectedStatusCode, 
                "Status code validation failed");
    }

    public static void validateResponseTime(Response response, long maxTimeInMillis) {
        long responseTime = response.getTimeIn(TimeUnit.MILLISECONDS);
        logger.info("Validating response time. Actual: " + responseTime + "ms, Max allowed: " + maxTimeInMillis + "ms");
        Assert.assertTrue(responseTime <= maxTimeInMillis, 
                "Response time exceeded. Expected: <= " + maxTimeInMillis + "ms, Actual: " + responseTime + "ms");
    }

    public static void validateContentType(Response response, String expectedContentType) {
        String actualContentType = response.getContentType();
        logger.info("Validating content type. Expected: " + expectedContentType + ", Actual: " + actualContentType);
        assertThat(actualContentType, containsString(expectedContentType));
    }

    public static void validateJsonPath(Response response, String jsonPath, Object expectedValue) {
        Object actualValue = response.jsonPath().get(jsonPath);
        logger.info("Validating JSON path '" + jsonPath + "'. Expected: " + expectedValue + ", Actual: " + actualValue);
        Assert.assertEquals(actualValue, expectedValue, 
                "JSON path validation failed for: " + jsonPath);
    }

    public static void validateJsonPathExists(Response response, String jsonPath) {
        Object value = response.jsonPath().get(jsonPath);
        logger.info("Validating JSON path exists: " + jsonPath);
        Assert.assertNotNull(value, "JSON path does not exist: " + jsonPath);
    }

    public static void validateJsonPathNotEmpty(Response response, String jsonPath) {
        String value = response.jsonPath().getString(jsonPath);
        logger.info("Validating JSON path is not empty: " + jsonPath);
        Assert.assertNotNull(value, "JSON path value is null: " + jsonPath);
        Assert.assertFalse(value.isEmpty(), "JSON path value is empty: " + jsonPath);
    }

    public static void validateArraySize(Response response, String jsonPath, int expectedSize) {
        List<?> list = response.jsonPath().getList(jsonPath);
        logger.info("Validating array size for '" + jsonPath + "'. Expected: " + expectedSize + ", Actual: " + list.size());
        Assert.assertEquals(list.size(), expectedSize, 
                "Array size validation failed for: " + jsonPath);
    }

    public static void validateArrayNotEmpty(Response response, String jsonPath) {
        List<?> list = response.jsonPath().getList(jsonPath);
        logger.info("Validating array is not empty: " + jsonPath);
        Assert.assertNotNull(list, "Array is null: " + jsonPath);
        Assert.assertFalse(list.isEmpty(), "Array is empty: " + jsonPath);
    }

    public static void validateArrayContains(Response response, String jsonPath, Object expectedValue) {
        List<?> list = response.jsonPath().getList(jsonPath);
        logger.info("Validating array contains value '" + expectedValue + "' at: " + jsonPath);
        assertThat(list, hasItem(expectedValue));
    }

    public static void validateHeaderExists(Response response, String headerName) {
        String headerValue = response.getHeader(headerName);
        logger.info("Validating header exists: " + headerName);
        Assert.assertNotNull(headerValue, "Header does not exist: " + headerName);
    }

    public static void validateHeaderValue(Response response, String headerName, String expectedValue) {
        String actualValue = response.getHeader(headerName);
        logger.info("Validating header '" + headerName + "'. Expected: " + expectedValue + ", Actual: " + actualValue);
        Assert.assertEquals(actualValue, expectedValue, 
                "Header value validation failed for: " + headerName);
    }

    public static void validateSchema(Response response, String schemaFilePath) {
        logger.info("Validating JSON schema: " + schemaFilePath);
        response.then().assertThat()
                .body(JsonSchemaValidator.matchesJsonSchema(new File(schemaFilePath)));
    }

    public static void validateResponseBodyContains(Response response, String expectedText) {
        String responseBody = response.getBody().asString();
        logger.info("Validating response body contains: " + expectedText);
        assertThat(responseBody, containsString(expectedText));
    }

    public static void validateResponseBodyNotEmpty(Response response) {
        String responseBody = response.getBody().asString();
        logger.info("Validating response body is not empty");
        Assert.assertNotNull(responseBody, "Response body is null");
        Assert.assertFalse(responseBody.isEmpty(), "Response body is empty");
    }

    public static void validateFieldType(Response response, String jsonPath, Class<?> expectedType) {
        Object value = response.jsonPath().get(jsonPath);
        logger.info("Validating field type for '" + jsonPath + "'. Expected: " + expectedType.getSimpleName());
        Assert.assertTrue(expectedType.isInstance(value), 
                "Field type validation failed. Expected: " + expectedType.getSimpleName() + 
                ", Actual: " + (value != null ? value.getClass().getSimpleName() : "null"));
    }

    public static void validateAllFieldsNotNull(Response response, String jsonPath, List<String> fieldNames) {
        for (String fieldName : fieldNames) {
            String fullPath = jsonPath + "." + fieldName;
            validateJsonPathExists(response, fullPath);
        }
    }

    public static void validateErrorMessage(Response response, String expectedMessage) {
        String actualMessage = response.jsonPath().getString("message");
        logger.info("Validating error message. Expected: " + expectedMessage + ", Actual: " + actualMessage);
        assertThat(actualMessage, containsString(expectedMessage));
    }

    public static void validateSuccessResponse(Response response) {
        validateStatusCode(response, 200);
        validateResponseBodyNotEmpty(response);
    }

    public static void validateCreatedResponse(Response response) {
        validateStatusCode(response, 201);
        validateResponseBodyNotEmpty(response);
    }

    public static void validateBadRequestResponse(Response response) {
        validateStatusCode(response, 400);
    }

    public static void validateUnauthorizedResponse(Response response) {
        validateStatusCode(response, 401);
    }

    public static void validateNotFoundResponse(Response response) {
        validateStatusCode(response, 404);
    }
}
