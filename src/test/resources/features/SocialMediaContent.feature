@social-media @smoke @regression
Feature: Social Media Content Generation APIs
  As a social media manager
  I want to generate engaging social media content
  So that I can improve my brand's online presence

  Background:
    Given the Demo API is accessible
    And I have valid API credentials

  @positive @linkedin
  Scenario: Successfully generate LinkedIn post
    Given I have a valid request for LinkedIn post
      | topic         | Remote work productivity tips |
      | tone_of_voice | professional                  |
    When I send a POST request to "/v2/business/content/linkedin-posts-v2"
    Then the response status code should be 200
    And the response should contain LinkedIn post content
    And the response time should be less than 120000 milliseconds

  @positive @instagram
  Scenario: Successfully generate Instagram captions
    Given I have a valid request for Instagram captions
      | post_description | Beautiful sunset at the beach |
      | tone_of_voice    | excited                       |
    When I send a POST request to "/v2/business/content/instagram-captions"
    Then the response status code should be 200
    And the response should be an array
    And each item should have engaging caption text

  @positive @twitter
  Scenario: Successfully generate Twitter tweets
    Given I have a valid request for Twitter tweets
      | topic         | AI and Machine Learning trends |
      | tone_of_voice | witty                          |
    When I send a POST request to "/v2/business/content/twitter-tweets"
    Then the response status code should be 200
    And the tweets should be within character limit

  @negative @linkedin
  Scenario: Fail to generate LinkedIn post without topic
    Given I have a LinkedIn post request without "topic"
      | tone_of_voice | professional |
    When I send a POST request to "/v2/business/content/linkedin-posts-v2"
    Then the response status code should be 400

  @positive @tiktok
  Scenario: Successfully generate TikTok video hooks
    Given I have a valid request for TikTok video hooks
      | video_description | Dance challenge tutorial  |
      | tone_of_voice     | excited                   |
    When I send a POST request to "/v2/business/content/tiktok-video-hooks"
    Then the response status code should be 200
    And the hooks should be attention-grabbing

  @positive @instagram-hashtags
  Scenario Outline: Generate Instagram hashtags for different niches
    Given I have a hashtag request for "<niche>"
      | post_description | <description> |
    When I send a POST request to "/v2/business/content/instagram-hashtags"
    Then the response status code should be 200
    And the response should contain relevant hashtags

    Examples:
      | niche      | description                    |
      | fitness    | Morning workout routine        |
      | food       | Healthy breakfast ideas        |
      | travel     | Exploring beautiful landscapes |
      | technology | Latest smartphone review       |
