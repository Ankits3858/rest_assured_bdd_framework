package com.apitest.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.List;

public class SocialMediaStepDefinitions extends BaseStepDefinitions {
    private static final Logger logger = LogManager.getLogger(SocialMediaStepDefinitions.class);

    @Given("I have a valid request for LinkedIn post")
    public void iHaveAValidRequestForLinkedInPost(DataTable dataTable) {
        logger.info("Preparing LinkedIn post request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a LinkedIn post request without {string}")
    public void iHaveALinkedInPostRequestWithout(String field, DataTable dataTable) {
        logger.info("Preparing LinkedIn post request without field: " + field);
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for Instagram captions")
    public void iHaveAValidRequestForInstagramCaptions(DataTable dataTable) {
        logger.info("Preparing Instagram captions request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for Twitter tweets")
    public void iHaveAValidRequestForTwitterTweets(DataTable dataTable) {
        logger.info("Preparing Twitter tweets request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a valid request for TikTok video hooks")
    public void iHaveAValidRequestForTikTokVideoHooks(DataTable dataTable) {
        logger.info("Preparing TikTok video hooks request");
        requestBody = dataTable.asMap(String.class, String.class);
    }

    @Given("I have a hashtag request for {string}")
    public void iHaveAHashtagRequestFor(String niche, DataTable dataTable) {
        logger.info("Preparing hashtag request for niche: " + niche);
        requestBody = dataTable.asMap(String.class, String.class);
        requestBody.put("niche", niche);
    }

    @And("the response should contain LinkedIn post content")
    public void theResponseShouldContainLinkedInPostContent() {
        logger.info("Validating LinkedIn post content");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No LinkedIn post content generated");
    }

    @And("each item should have engaging caption text")
    public void eachItemShouldHaveEngagingCaptionText() {
        logger.info("Validating engaging caption text");
        List<String> captions = response.jsonPath().getList("text");
        org.testng.Assert.assertTrue(captions.size() > 0, "No captions generated");
    }

    @And("the tweets should be within character limit")
    public void theTweetsShouldBeWithinCharacterLimit() {
        logger.info("Validating tweet character limit");
        List<String> tweets = response.jsonPath().getList("text");
        for (String tweet : tweets) {
            org.testng.Assert.assertTrue(tweet.length() <= 280, 
                    "Tweet exceeds character limit: " + tweet.length());
        }
    }

    @And("the hooks should be attention-grabbing")
    public void theHooksShouldBeAttentionGrabbing() {
        logger.info("Validating attention-grabbing hooks");
        org.testng.Assert.assertTrue(response.getBody().asString().length() > 0, 
                "No hooks generated");
    }

    @And("the response should contain relevant hashtags")
    public void theResponseShouldContainRelevantHashtags() {
        logger.info("Validating relevant hashtags");
        org.testng.Assert.assertTrue(response.getBody().asString().contains("#"), 
                "No hashtags found in response");
    }
}
