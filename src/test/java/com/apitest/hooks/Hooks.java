package com.apitest.hooks;

import com.apitest.config.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.restassured.RestAssured;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Hooks {
    private static final Logger logger = LogManager.getLogger(Hooks.class);

    @Before
    public void setUp(Scenario scenario) {
        logger.info("========================================");
        logger.info("Starting Scenario: " + scenario.getName());
        logger.info("Tags: " + scenario.getSourceTagNames());
        logger.info("Environment: " + ConfigReader.getEnvironment());
        logger.info("Base URL: " + ConfigReader.getBaseUrl());
        logger.info("========================================");
        
        // Setup Rest Assured base configuration
        RestAssured.baseURI = ConfigReader.getBaseUrl();
        RestAssured.useRelaxedHTTPSValidation();
    }

    @After
    public void tearDown(Scenario scenario) {
        logger.info("========================================");
        logger.info("Scenario: " + scenario.getName());
        logger.info("Status: " + scenario.getStatus());
        
        if (scenario.isFailed()) {
            logger.error("Scenario FAILED: " + scenario.getName());
            // Add screenshot or additional logging here if needed
        } else {
            logger.info("Scenario PASSED: " + scenario.getName());
        }
        
        logger.info("========================================");
        
        // Reset Rest Assured
        RestAssured.reset();
    }

    @Before("@positive")
    public void beforePositiveScenario(Scenario scenario) {
        logger.info("Running POSITIVE test scenario");
    }

    @Before("@negative")
    public void beforeNegativeScenario(Scenario scenario) {
        logger.info("Running NEGATIVE test scenario");
    }

    @After("@smoke")
    public void afterSmokeTest(Scenario scenario) {
        logger.info("Completed SMOKE test");
    }

    @After("@regression")
    public void afterRegressionTest(Scenario scenario) {
        logger.info("Completed REGRESSION test");
    }
}
