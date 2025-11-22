@youtube @smoke @regression
Feature: YouTube Content Generation APIs
  As an API consumer
  I want to generate YouTube content using content generation API
  So that I can create engaging video titles, descriptions, and intros

  Background:
    Given the Demo API is accessible
    And I have valid API credentials

  @positive @youtube-titles
  Scenario: Successfully generate YouTube video titles with valid data
    Given I have a valid request for YouTube titles
      | video_description | How To Spend Every Night - Elon Musk |
      | search_term      | Elon Musk about sleep                 |
      | tone_of_voice    | excited                               |
    When I send a POST request to "/v2/business/content/youtube-titles"
    Then the response status code should be 200
    And the response should be an array
    And each item in the response should have a "text" field
    And the response time should be less than 120000 milliseconds

  @negative @youtube-titles
  Scenario: Fail to generate YouTube titles with missing video description
    Given I have a YouTube titles request without "video_description"
      | search_term   | Elon Musk about sleep |
      | tone_of_voice | excited               |
    When I send a POST request to "/v2/business/content/youtube-titles"
    Then the response status code should be 400

  @negative @youtube-titles
  Scenario: Fail to generate YouTube titles with invalid API key
    Given I have a valid request for YouTube titles
      | video_description | Test Video Description |
      | search_term      | Test Search            |
      | tone_of_voice    | excited                |
    And I use an invalid API key
    When I send a POST request to "/v2/business/content/youtube-titles"
    Then the response status code should be 401

  @negative @youtube-titles
  Scenario: Fail to generate YouTube titles with empty request body
    Given I have an empty request body
    When I send a POST request to "/v2/business/content/youtube-titles"
    Then the response status code should be 400

  @positive @youtube-descriptions
  Scenario: Successfully generate YouTube video descriptions
    Given I have a valid request for YouTube descriptions
      | video_title   | The Ultimate Guide to Success |
      | search_term   | success tips                  |
      | tone_of_voice | professional                  |
    When I send a POST request to "/v2/business/content/youtube-descriptions"
    Then the response status code should be 200
    And the response should contain generated descriptions

  @positive @youtube-intros
  Scenario Outline: Generate YouTube intros with different tones
    Given I have a YouTube intro request with tone "<tone>"
      | video_title | <title>       |
      | video_topic | <topic>       |
    When I send a POST request to "/v2/business/content/youtube-intros-v2"
    Then the response status code should be 200
    And the response should contain engaging intro content

    Examples:
      | tone         | title                        | topic             |
      | excited      | Amazing Tech Review          | technology        |
      | professional | Business Growth Strategies   | entrepreneurship  |
      | witty        | Funny Life Hacks             | lifestyle         |
