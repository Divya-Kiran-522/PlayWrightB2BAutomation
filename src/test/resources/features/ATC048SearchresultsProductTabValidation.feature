@Regression @High @SearchResult @ATC048 @Failed
Feature: ATC048 Validation of Products tab in search results page

Scenario: Verification of web elements in product tab search results Page

Given User will log in as US registered Payment Term user
And User verify log in is successful
When User enter text into product search box "374ut"
Then Verify Search results page header elements
And verify products tab is displaying results

#Scenario: Verification of facets in product tab search result page

#When User enter CDO Product into product search box "GT"
#Then User verifies category facet section in product tab
#And user verifies price facet section in product tab

Scenario: Verification of product cards in product tab search result page

When User enter CDO Product into product search box "GT"
Then user verifies the first product card resulted in search
And user verifies first product is redirected to PDP page
When User enter single SKU product into product search box "878MAX"
Then user verifies product name summary price image qty box and CTA for the resultant single sku product
