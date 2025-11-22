@ecommerce @smoke @regression
Feature: E-commerce Content Generation APIs
  As an e-commerce seller
  I want to generate product descriptions and titles
  So that I can improve product listings and conversions

  Background:
    Given the Demo API is accessible
    And I have valid API credentials

  @positive @amazon-description
  Scenario: Successfully generate Amazon product description
    Given I have a valid request for Amazon product description
      | product_name            | Wireless Bluetooth Headphones    |
      | product_characteristics | Noise cancelling, 30hr battery   |
      | tone_of_voice           | professional                     |
    When I send a POST request to "/v2/business/content/amazon-product-description"
    Then the response status code should be 200
    And the response should contain detailed product description
    And the response time should be less than 120000 milliseconds

  @positive @amazon-titles
  Scenario: Successfully generate Amazon product titles
    Given I have a valid request for Amazon product titles
      | product_name            | Portable Power Bank       |
      | product_characteristics | 20000mAh, Fast charging   |
      | tone_of_voice           | professional              |
    When I send a POST request to "/v2/business/content/amazon-product-titles"
    Then the response status code should be 200
    And the titles should be SEO optimized

  @positive @amazon-features
  Scenario: Successfully generate Amazon product features
    Given I have a valid request for Amazon product features
      | product_name            | Smart Fitness Watch           |
      | product_characteristics | Heart rate monitor, GPS, IP68 |
      | tone_of_voice           | excited                       |
    When I send a POST request to "/v2/business/content/amazon-product-features"
    Then the response status code should be 200
    And the features should be in bullet point format

  @negative @amazon-description
  Scenario: Fail to generate product description without product name
    Given I have a product request without "product_name"
      | product_characteristics | High quality material |
      | tone_of_voice           | professional          |
    When I send a POST request to "/v2/business/content/amazon-product-description"
    Then the response status code should be 400

  @positive @amazon-ads
  Scenario Outline: Generate Amazon ad headlines for different products
    Given I have an ad request for product category "<category>"
      | product_name            | <product>           |
      | product_characteristics | <characteristics>   |
    When I send a POST request to "/v2/business/content/amazon-ad-headlines"
    Then the response status code should be 200
    And the ad headlines should be compelling

    Examples:
      | category    | product                    | characteristics           |
      | electronics | Smartphone                 | 5G, 128GB, Triple camera  |
      | home        | Air Purifier               | HEPA filter, Quiet mode   |
      | fashion     | Running Shoes              | Lightweight, Breathable   |
