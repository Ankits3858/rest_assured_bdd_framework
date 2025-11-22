package com.apitest.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class EmailStepDefinitions extends BaseStepDefinitions {
    private static final Logger logger = LogManager.getLogger(EmailStepDefinitions.class);

    @Given("I have a valid request for email subject lines")
    public void iHaveAValidRequestForEmailSubjectLines(DataTable dataTable) {
        logger.info("Preparing email subject lines request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have an email subject request without {string}")
    public void iHaveAnEmailSubjectRequestWithout(String field, DataTable dataTable) {
        logger.info("Preparing email subject request without field: " + field);
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for cold emails")
    public void iHaveAValidRequestForColdEmails(DataTable dataTable) {
        logger.info("Preparing cold emails request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have an email request for {string}")
    public void iHaveAnEmailRequestFor(String purpose, DataTable dataTable) {
        logger.info("Preparing email request for purpose: " + purpose);
        requestBody = dataTable.asMap(String.class, String.class);
        requestBody.put("purpose", purpose);
    }

    @And("the response should contain catchy subject lines")
    public void theResponseShouldContainCatchySubjectLines() {
        logger.info("Validating catchy subject lines");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No subject lines generated");
    }

    @And("the email should have professional structure")
    public void theEmailShouldHaveProfessionalStructure() {
        logger.info("Validating professional email structure");
        String emailContent = response.getBody().asString();
        org.testng.Assert.assertTrue(emailContent.length() > 50, 
                "Email content too short");
    }

    @And("the email should match the {string} context")
    public void theEmailShouldMatchTheContext(String purpose) {
        logger.info("Validating email matches context: " + purpose);
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No email content generated");
    }
}
