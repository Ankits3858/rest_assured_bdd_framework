package com.apitest.utils;

import com.apitest.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;
import java.util.concurrent.TimeUnit;

public class RestAssuredUtil {
    private static final Logger logger = LogManager.getLogger(RestAssuredUtil.class);
    private static RequestSpecification requestSpec;

    static {
        setupRequestSpecification();
    }

    private static void setupRequestSpecification() {
        RestAssured.baseURI = ConfigReader.getBaseUrl();
        
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.getBaseUrl())
                .setContentType(ContentType.JSON)
                .setAccept(ContentType.JSON)
                .addHeader("X-API-KEY", ConfigReader.getApiKey())
                .setRelaxedHTTPSValidation()
                .log(LogDetail.ALL)
                .build();

        logger.info("Request Specification initialized for base URL: " + ConfigReader.getBaseUrl());
    }

    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .spec(requestSpec)
                .filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
    }

    public static RequestSpecification getRequestSpecWithAuth() {
        return getRequestSpec()
                .header("X-API-KEY", ConfigReader.getApiKey())
                .header("Content-Type", "application/json");
    }

    public static Response post(String endpoint, Object body) {
        logger.info("Sending POST request to: " + endpoint);
        logger.debug("Request Body: " + body);
        
        Response response = getRequestSpecWithAuth()
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response post(String endpoint, Map<String, ?> body) {
        logger.info("Sending POST request to: " + endpoint);
        logger.debug("Request Body: " + body);
        
        Response response = getRequestSpecWithAuth()
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response get(String endpoint) {
        logger.info("Sending GET request to: " + endpoint);
        
        Response response = getRequestSpecWithAuth()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response get(String endpoint, Map<String, ?> queryParams) {
        logger.info("Sending GET request to: " + endpoint);
        logger.debug("Query Parameters: " + queryParams);
        
        Response response = getRequestSpecWithAuth()
                .queryParams(queryParams)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response put(String endpoint, Object body) {
        logger.info("Sending PUT request to: " + endpoint);
        logger.debug("Request Body: " + body);
        
        Response response = getRequestSpecWithAuth()
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response delete(String endpoint) {
        logger.info("Sending DELETE request to: " + endpoint);
        
        Response response = getRequestSpecWithAuth()
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    public static Response patch(String endpoint, Object body) {
        logger.info("Sending PATCH request to: " + endpoint);
        logger.debug("Request Body: " + body);
        
        Response response = getRequestSpecWithAuth()
                .body(body)
                .when()
                .patch(endpoint)
                .then()
                .extract()
                .response();
        
        logResponse(response);
        return response;
    }

    private static void logResponse(Response response) {
        logger.info("Response Status Code: " + response.getStatusCode());
        logger.info("Response Time: " + response.getTimeIn(TimeUnit.MILLISECONDS) + " ms");
        logger.debug("Response Body: " + response.getBody().asString());
    }

    public static void resetRequestSpec() {
        setupRequestSpecification();
    }
}
