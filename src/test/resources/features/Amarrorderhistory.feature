@Multipleordes2
Feature: Placing an order using Amarr US registered Payment Terms user

  Scenario Outline: Placing an order using Amarr US registered Payment Terms user

    Given User will log in as Amarr US Order History registered Payment Term user
    And User verify log in is successful
    And User will clear cart if there are any products present
    Then User will Add products to cart using quick order "<ProductCode1>"
    And User will click on Mini cart flyer
    And User will proceed to cart page from mini cart flyer
    When User click on Checkout button in cart page
    Then User Navigates to Checkout page
    And I will select ship to delivery address
    And User will select shipping method
    And User will Click on shipping delivery Save button
    Then User will fill details in review order section
    And click on place order
    Then User will be redirected to order confirmation page

    Examples:
      |ProductCode1|
      |041-0031|
      |041B1986-10|
      |041A7756-1|
      |041C0296|
      |G3708CH|
      |G1710|
      |G1710|
      |G2770|
      |G3707CH|
      |041AB050-2M|
      |041C4220A-6P|
      |041A6287|
      |041A7766|
      |041A7442|
      |041AC075-2S|
      |041A6102|
      |041A5483-13B|
      |041-0347-000|
      |041A3589-2|
      |041A4945-5C|
      |041A6095|
      |041A5831|
      |041A7767|
      |041AS050R2M|
      |041A5434-14A|
      |041A5507-7C|
      |041A5250-2|
      |041A5629-2A|
      |041A5507-12C|
      |041A5483-1C|
      |041A5389-1E|
      |041A5021-9G-315|
      |041A5483C|
      |041AC050-1M|
      |041A5507-6C|
      |041C4842|
      |041AS050R1M|
      |041AS050-1|
      |041A6241|
      |041A5021-1M-315|
      |041AC050-2M|
      |050ACTWFLKMC|
      |050DCRJWFMC|
      |050DCTBFMC|
      |050DCTBFLKMC|
      |041DJ002MC|
      |041D9042|
      |050ACTBLKMC|
      |041D1624-2|
      |050ACTBMC|
      |041D5563|
      |045DCT125|
      |041D7440|
      |041K4554|
      |047DCT|
      |041-0031|
      |041B1986-10|
      |041A7756-1|
      |041C0296|
      |G3708CH|
      |G1710|
      |G1710|
      |G2770|
      |G3707CH|
      |041AB050-2M|
      |041C4220A-6P|
      |041A6287|
      |041A7766|
      |041A7442|
      |041AC075-2S|
      |041A6102|
      |041A5483-13B|
      |041-0347-000|
      |041A3589-2|
      |041A4945-5C|
      |041A6095|
      |041A5831|
      |041A7767|
      |041AS050R2M|
      |041A5434-14A|
      |041A5507-7C|
      |041A5250-2|
      |041A5629-2A|
      |041A5507-12C|
      |041A5483-1C|
      |041A5389-1E|
      |041A5021-9G-315|
      |041A5483C|
      |041AC050-1M|
      |041A5507-6C|
      |041C4842|
      |041AS050R1M|
      |041AS050-1|
      |041A6241|
      |041A5021-1M-315|
      |041AC050-2M|
      |050ACTWFLKMC|
      |050DCRJWFMC|
      |050DCTBFMC|
      |050DCTBFLKMC|
      |041DJ002MC|
      |041D9042|
      |050ACTBLKMC|
      |041D1624-2|
      |050ACTBMC|
      |041D5563|
      |045DCT125|
      |041D7440|
      |041K4554|
      |047DCT|


