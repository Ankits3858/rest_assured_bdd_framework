package com.apitest.stepdefinitions;

import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class BaseStepDefinitions {
    protected Response response;
    protected Map<String, Object> requestBody = new HashMap<>();
    protected String apiKey;
    protected String endpoint;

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
