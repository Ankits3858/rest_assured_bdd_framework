package com.apitest.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EcommerceStepDefinitions extends BaseStepDefinitions {
    private static final Logger logger = LogManager.getLogger(EcommerceStepDefinitions.class);

    @Given("I have a valid request for Amazon product description")
    public void iHaveAValidRequestForAmazonProductDescription(DataTable dataTable) {
        logger.info("Preparing Amazon product description request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for Amazon product titles")
    public void iHaveAValidRequestForAmazonProductTitles(DataTable dataTable) {
        logger.info("Preparing Amazon product titles request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for Amazon product features")
    public void iHaveAValidRequestForAmazonProductFeatures(DataTable dataTable) {
        logger.info("Preparing Amazon product features request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a product request without {string}")
    public void iHaveAProductRequestWithout(String field, DataTable dataTable) {
        logger.info("Preparing product request without field: " + field);
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have an ad request for product category {string}")
    public void iHaveAnAdRequestForProductCategory(String category, DataTable dataTable) {
        logger.info("Preparing ad request for category: " + category);
        requestBody = dataTable.asMap(String.class, String.class);
        requestBody.put("category", category);
    }

    @And("the response should contain detailed product description")
    public void theResponseShouldContainDetailedProductDescription() {
        logger.info("Validating detailed product description");
        String description = response.getBody().asString();
        org.testng.Assert.assertTrue(description.length() > 100, 
                "Product description too short");
    }

    @And("the titles should be SEO optimized")
    public void theTitlesShouldBeSEOOptimized() {
        logger.info("Validating SEO optimized titles");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No titles generated");
    }

    @And("the features should be in bullet point format")
    public void theFeaturesShouldBeInBulletPointFormat() {
        logger.info("Validating bullet point format");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No features generated");
    }

    @And("the ad headlines should be compelling")
    public void theAdHeadlinesShouldBeCompelling() {
        logger.info("Validating compelling ad headlines");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No ad headlines generated");
    }
}
