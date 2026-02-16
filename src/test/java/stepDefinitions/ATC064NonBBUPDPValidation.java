package stepDefinitions;

import baseClass.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.PDPPage;

public class ATC064NonBBUPDPValidation extends BaseClass {
	PDPPage pdpPage = new PDPPage();

	@Then("^User clicks on click here for more information in non BBU PDP page$")
	public void user_clicks_on_click_here_for_more_information_in_non_BBU_PDP_page() throws Throwable {
	    jsClick(pdpPage.NonBBUClickHere);
	    page.waitForTimeout(2000);
	}

	@Then("^user verifies elements in Non BBU pop up section$")
	public void user_verifies_elements_in_Non_BBU_pop_up_section() throws Throwable {
		isElementDisplayed(pdpPage.CA969Heading, true);
		isElementDisplayed(pdpPage.WhatYouHeadingNonBBU, true);
		isElementDisplayed(pdpPage.LMCHeadingNonBBU, true);
		page.navigate(configFileReader.getApplicationUrl());
	}
}
