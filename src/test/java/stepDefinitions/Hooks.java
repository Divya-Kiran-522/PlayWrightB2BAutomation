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
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Hooks extends BaseClass {
	public static ConfigFileReader configFileReader = new ConfigFileReader();

	private static final String SCREENSHOT_DIR = "target/extent-report/screenshots/";
	private static final String VIDEO_REPORT_DIR = "target/extent-report/videos/";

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
				// Take screenshot as byte array
				byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));

				// Save screenshot to file for Extent Report
				String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
				String screenshotName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".png";
				Path screenshotDir = Paths.get(SCREENSHOT_DIR);
				Files.createDirectories(screenshotDir);
				Path screenshotPath = screenshotDir.resolve(screenshotName);
				Files.write(screenshotPath, screenshot);

				// Attach as byte[] for Cucumber/Extent adapter to embed as Base64
				scenario.attach(screenshot, "image/png", screenshotName);
			}
		}
		BaseClass.closeContext();

		// Handle video attachment - copy to report directory and attach as link
		if (video != null) {
			Path videoPath = video.path();
			if (videoPath != null && Files.exists(videoPath)) {
				String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
				String videoName = scenario.getName().replaceAll("[^a-zA-Z0-9]", "_") + "_" + timestamp + ".webm";
				Path videoReportDir = Paths.get(VIDEO_REPORT_DIR);
				Files.createDirectories(videoReportDir);
				Path destVideoPath = videoReportDir.resolve(videoName);
				Files.copy(videoPath, destVideoPath, StandardCopyOption.REPLACE_EXISTING);

				// Attach video bytes to scenario
				scenario.attach(Files.readAllBytes(destVideoPath), "video/webm", videoName);
			}
		}
	}
}
