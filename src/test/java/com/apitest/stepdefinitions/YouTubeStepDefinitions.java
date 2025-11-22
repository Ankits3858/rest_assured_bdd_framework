package com.apitest.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class YouTubeStepDefinitions extends BaseStepDefinitions {
    private static final Logger logger = LogManager.getLogger(YouTubeStepDefinitions.class);

    @Given("I have a valid request for YouTube descriptions")
    public void iHaveAValidRequestForYouTubeDescriptions(DataTable dataTable) {
        logger.info("Preparing YouTube descriptions request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a YouTube intro request with tone {string}")
    public void iHaveAYouTubeIntroRequestWithTone(String tone, DataTable dataTable) {
        logger.info("Preparing YouTube intro request with tone: " + tone);
        requestBody = dataTable.asMap(String.class, String.class);
        requestBody.put("tone_of_voice", tone);
    }

    @And("the response should contain generated descriptions")
    public void theResponseShouldContainGeneratedDescriptions() {
        logger.info("Validating YouTube descriptions in response");
        List<?> list = response.jsonPath().getList("$");
        org.testng.Assert.assertNotNull(list, "Response is null");
        org.testng.Assert.assertTrue(list.size() > 0, "No descriptions generated");
    }

    @And("the response should contain engaging intro content")
    public void theResponseShouldContainEngagingIntroContent() {
        logger.info("Validating engaging intro content");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No intro content generated");
    }
}
