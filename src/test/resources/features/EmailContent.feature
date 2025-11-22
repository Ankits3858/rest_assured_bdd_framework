@email @smoke @regression
Feature: Email Content Generation APIs
  As a marketing professional
  I want to generate compelling email content
  So that I can improve email campaign performance

  Background:
    Given the Demo API is accessible
    And I have valid API credentials

  @positive @email-subject
  Scenario: Successfully generate email subject lines
    Given I have a valid request for email subject lines
      | email_body    | Check out our new product launch with 50% discount |
      | tone_of_voice | excited                                              |
    When I send a POST request to "/v2/business/content/email-subject-lines"
    Then the response status code should be 200
    And the response should contain catchy subject lines
    And the response time should be less than 120000 milliseconds

  @positive @cold-emails
  Scenario: Successfully generate cold email content
    Given I have a valid request for cold emails
      | company_name  | TechStart Solutions      |
      | product       | AI-powered CRM software  |
      | tone_of_voice | professional             |
    When I send a POST request to "/v2/business/content/cold-emails-v2"
    Then the response status code should be 200
    And the email should have professional structure

  @negative @email-subject
  Scenario: Fail to generate email subject without email body
    Given I have an email subject request without "email_body"
      | tone_of_voice | professional |
    When I send a POST request to "/v2/business/content/email-subject-lines"
    Then the response status code should be 400

  @positive @email-templates
  Scenario Outline: Generate emails for different purposes
    Given I have an email request for "<purpose>"
      | recipient_type | <recipient> |
      | tone_of_voice  | <tone>      |
    When I send a POST request to "/v2/business/content/emails-v2"
    Then the response status code should be 200
    And the email should match the "<purpose>" context

    Examples:
      | purpose       | recipient | tone         |
      | sales         | prospect  | professional |
      | follow-up     | client    | friendly     |
      | introduction  | partner   | formal       |
