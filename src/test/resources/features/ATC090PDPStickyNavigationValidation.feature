@Regression @High @TC090 @StickyHeader @Failed
Feature: ATC090 Validation Sticky header in PDP page

Scenario: Verification of add to cart CTA in sticky header

Given User will log in as US registered Payment Term user
And User verify log in is successful
When User navigates to PDP page of product "041D9042"
And Scroll to bottom for sticky navigation
Then user verifies Add to cart CTA in sticky navigation of PDP page

Scenario: Verification of get support CTA in sticky header

When User navigates to PDP page of product "84501MC"
And Scroll to bottom for sticky navigation
Then user verifies get support CTA in sticky navigation of PDP page

Scenario: Verification of get Replacement CTA in sticky header

When User navigates to PDP page of product "8550W7"
And Scroll to bottom for sticky navigation
Then user verifies Replacement CTA in sticky navigation of PDP page

Scenario: Verification of NotifyME CTA in sticky header

When User navigates to PDP page of product "8550WLB"
And Scroll to bottom for sticky navigation
##Then user verifies Notify ME CTA in sticky navigation of PDP page

Scenario: Verification of Add to Cart CTA in sticky header for CDO products

When User navigates to PDP page of product "041D3058"
And Scroll to bottom for sticky navigation
##Then user verifies configurable products CTA in sticky navigation of PDP page

Scenario: Verification of add to cart CTA in sticky header for GDO products

When User navigates to PDP page of product "98022MC"
And Scroll to bottom for sticky navigation
Then user verifies GDO products CTA in sticky navigation of PDP page
