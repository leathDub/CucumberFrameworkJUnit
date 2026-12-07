# ============================================================================
# Feature Purpose : Describe what functional area or user journey this file covers
# Owner / Module  : e.g., NetBanking / Auth / Account Management
# Step Definitions: e.g., stepDefinitions.MainSteps
# Common Tags     : @SmokeTest, @RegressionTest, @MobileTest, @NetBanking
# Tag Expression  : e.g., tags = "@SmokeTest or @RegressionTest" in runner / CLI
# Notes           : Keep steps declarative (business actions, not raw UI locators).
#                   Comment out full Scenario blocks (including the Scenario: line)
#                   when disabling scenarios so parsers do not report missing steps.
# ============================================================================

Feature: Search and PLace the order for Products
@OffersPage
Scenario Outline: Search and Place the order for Products
    Given User is on GreenCart Landing page
    When user searched with short name called <shortname> and extracted actual name of product
    Then user searched for <shortname> shortname in offers page
    And  validate product matches with Landing page

    Examples:
      | shortname |
      | Tom  |
      | Strawberry  |
      | Beet  |
#  @SmokeTest
#  Scenario: Search Experience for product search n both home and offers page
#    Given User is on GreenCart Landing page
#    When user searched with short name called "Tom" and extracted actual name of product
#    Then user searched for "Tom" shortname in offers page
#    And  validate product matches with Landing page



