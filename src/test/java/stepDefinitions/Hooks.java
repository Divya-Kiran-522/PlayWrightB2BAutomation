package stepDefinitions;

import baseClass.BaseClass;
import baseClass.ConfigFileReader;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Video;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Hooks extends BaseClass {
	public static ConfigFileReader configFileReader = new ConfigFileReader();
	@Before
	public void beforeScenario() {
		BaseClass.createContextAndPage(configFileReader.getBrowserName(), configFileReader.getApplicationUrl());
	}

	@After(order = 1)
	public void afterScenario(Scenario scenario) throws IOException {
		Video video = null;
		if (page != null) {
			video = page.video();
			if (scenario.isFailed()) {
				byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
				scenario.attach(screenshot, "image/png", "failure");
			}
		}
		BaseClass.closeContext();
		if (video != null) {
			Path videoPath = video.path();
			if (videoPath != null && Files.exists(videoPath)) {
				scenario.attach(Files.readAllBytes(videoPath), "video/webm", "video");
			}
		}
	}
}
