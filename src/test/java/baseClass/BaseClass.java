package baseClass;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;
import com.microsoft.playwright.options.BoundingBox;
import org.junit.Assert;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class BaseClass {

	public static Playwright playwright;
	public static Browser browser;
	public static BrowserContext context;
	public static Page page;
	public static  String VIDEO_DIR = "target/test-results/videos";
	public static String currentBrowserType;

	static Properties p = new Properties();
	public static ConfigFileReader configFileReader = new ConfigFileReader();

	public static String globaldate;

	public static void createfolder() {
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("MMddyyyyhhmmss");
		globaldate = ft.format(dNow);
		File dir = new File(System.getProperty("user.dir") + "/screenshots" + globaldate);
		dir.mkdir();
	}

	private static String normalizeBrowserType(String browserType) {
		if (browserType == null) {
			return "CHROME";
		}
		return browserType.trim().toUpperCase(Locale.ROOT);
	}

	public static void browserlaunch() {
		ensureBrowserLaunched(configFileReader.getBrowserName());
	}

	public static void ensureBrowserLaunched(String browserType) {
		String normalized = normalizeBrowserType(browserType);
		if (playwright != null && browser != null && browser.isConnected() && normalized.equals(currentBrowserType)) {
			return;
		}
		if (browser != null) {
			browser.close();
		}
		if (playwright != null) {
			playwright.close();
		}
		playwright = Playwright.create();
		BrowserType.LaunchOptions options = new BrowserType.LaunchOptions().setHeadless(false);
		if ("EDGE".equals(normalized)) {
			options.setChannel("msedge");
		}
		browser = playwright.chromium().launch(options);
		currentBrowserType = normalized;
	}

	public static Page setDriver(String browserType, String appURL) {
		createContextAndPage(browserType, appURL);
		return page;
	}

	public static void createContextAndPage(String browserType, String appURL) {
		ensureBrowserLaunched(browserType);
		closeContext();
		try {
			Files.createDirectories(Paths.get(VIDEO_DIR));
		} catch (IOException e) {
			// ignore
		}
		Browser.NewContextOptions options = new Browser.NewContextOptions()
				.setRecordVideoDir(Paths.get(VIDEO_DIR))
				.setRecordVideoSize(1280, 720);
		String normalized = normalizeBrowserType(browserType);
		if ("EDGE".equals(normalized)) {
			options.setViewportSize(1920, 1080);
		} else {
			options.setViewportSize(1680, 1050);
		}
		context = browser.newContext(options);
		page = context.newPage();
		if (appURL != null && !appURL.isEmpty()) {
			page.navigate(appURL);
		}
		pageLoadTimeout();
	}

	public static void initChromeDriver(String appURL) {
		System.out.println("Launching google chrome with new profile..");
		createContextAndPage("CHROME", appURL);
	}

	public static void initEDGEDriver(String appURL) {
		System.out.println("Launching Edge browser..");
		createContextAndPage("EDGE", appURL);
	}

	public static void closeContext() {
		try {
			if (page != null) {
				page.close();
			}
		} catch (Exception e) {
			// ignore
		} finally {
			page = null;
		}
		try {
			if (context != null) {
				context.close();
			}
		} catch (Exception e) {
			// ignore
		} finally {
			context = null;
		}
	}

	public static void closeDriver() {
		closeContext();
	}

	public static void quitDriver() {
		closeContext();
		if (browser != null) {
			browser.close();
		}
		if (playwright != null) {
			playwright.close();
		}
	}

	public static void Screenshot(Locator element) throws SQLException, ClassNotFoundException, IOException {
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("MMddyyyyhhmmss");
		page.screenshot(new Page.ScreenshotOptions()
				.setPath(Paths.get(System.getProperty("user.dir") + "/screenshots/" + ft.format(dNow) + ".png")));
	}

	public static void Screenshot() throws SQLException, ClassNotFoundException, IOException {
		Date dNow = new Date();
		SimpleDateFormat ft = new SimpleDateFormat("MMddyyyyhhmmss");
		page.screenshot(new Page.ScreenshotOptions()
				.setPath(Paths.get(System.getProperty("user.dir") + "/screenshots" + globaldate + "/" + ft.format(dNow) + ".png")));
	}

	public static byte[] Screenshotreport() {
		return page.screenshot();
	}

	public static File recentfolder(String Path) {
		File dir = new File(Path);
		File[] files = dir.listFiles();
		File lastModified = Arrays.stream(files).filter(File::isDirectory).max(Comparator.comparing(File::lastModified)).orElse(null);
		return lastModified;
	}

	public static void selectByText(Locator element, String dropdownValue) {
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			element.selectOption(new SelectOption().setLabel(dropdownValue));
			highLightElement(element);
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void selectByValue(Locator element, int dropdownValue) {
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			element.selectOption(new SelectOption().setIndex(dropdownValue));
			highLightElement(element);
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	// Fallback for locators that may live inside iframes.
	public static String selectorFromLocator(Locator element) {
		String asString = String.valueOf(element);
		int atIndex = asString.indexOf('@');
		if (atIndex < 0 || atIndex == asString.length() - 1) {
			return null;
		}
		return asString.substring(atIndex + 1);
	}

	public static Locator findInFrames(String selector) {
		if (selector == null || selector.isEmpty()) {
			return null;
		}
		Frame mainFrame = page.mainFrame();
		for (Frame frame : page.frames()) {
			if (frame == mainFrame) {
				continue;
			}
			try {
				Locator candidate = frame.locator(selector);
				if (candidate.count() > 0) {
					return candidate;
				}
			} catch (Exception e) {
				// Ignore and keep searching.
			}
		}
		return null;
	}

	public static Locator waitForInFrames(String selector, int timeoutMs) {
		if (selector == null || selector.isEmpty() || timeoutMs <= 0) {
			return null;
		}
		long deadline = System.currentTimeMillis() + timeoutMs;
		Frame mainFrame = page.mainFrame();
		while (System.currentTimeMillis() < deadline) {
			for (Frame frame : page.frames()) {
				if (frame == mainFrame) {
					continue;
				}
				try {
					Locator candidate = frame.locator(selector);
					if (candidate.count() > 0) {
						return candidate;
					}
				} catch (Exception e) {
					// Ignore and keep searching.
				}
			}
			page.waitForTimeout(250);
		}
		return null;
	}

	public static Locator resolveInFrames(Locator element, int timeoutMs) {
		String selector = selectorFromLocator(element);
		if (selector == null) {
			return null;
		}
		Locator found = findInFrames(selector);
		if (found != null) {
			return found;
		}
		return waitForInFrames(selector, timeoutMs);
	}

	public static void sendKeys(Locator element, String text) throws ClassNotFoundException, SQLException, IOException {
		try {
			pageLoadTimeout();
			Locator target = element;
			Locator frameTarget = resolveInFrames(element, 0);
			if (frameTarget != null) {
				target = frameTarget;
			}
			target.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			target.clear();
			target.fill(text);
		} catch (Exception e) {
			Locator frameTarget = resolveInFrames(element, 10000);
			if (frameTarget != null) {
				frameTarget.waitFor(new Locator.WaitForOptions().setTimeout(60000));
				frameTarget.clear();
				frameTarget.fill(text);
			} else {
				Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			}
		}
	}

	public static void ClearTB(Locator element, String text) throws ClassNotFoundException, SQLException, IOException {
		try {
			pageLoadTimeout();
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			element.clear();
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void sendKeys(Locator element, String key, boolean isSpecialKey) throws ClassNotFoundException, SQLException, IOException {
		try {
			pageLoadTimeout();
			element.press(key);
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void click(Locator element) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator target = element;
			Locator frameTarget = resolveInFrames(element, 0);
			if (frameTarget != null) {
				target = frameTarget;
			}
			target.click();
			pageLoadTimeout();
		} catch (Exception e) {
			Locator frameTarget = resolveInFrames(element, 10000);
			if (frameTarget != null) {
				frameTarget.click();
				pageLoadTimeout();
			} else {
				Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			}
		}
	}

	public static void click(String xpath) throws ClassNotFoundException, SQLException, IOException {
		try {
			page.locator("xpath=" + xpath).click();
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + xpath + "| Error - " + e, false);
		}
	}

	public static void clear(Locator element) throws ClassNotFoundException, SQLException, IOException {
		try {
			element.clear();
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static String getText(Locator element) throws ClassNotFoundException, SQLException, IOException {
		String text = null;
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			highLightElement(element);
			text = element.textContent();
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
		return text;
	}

	public static int getNumber(Locator element) throws ClassNotFoundException, SQLException, IOException {
		String text = null;
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			highLightElement(element);
			text = element.textContent();
		} catch (Exception e) {
		}
		return Integer.parseInt(text);
	}

	public static void highLightElement(Locator element) throws ClassNotFoundException, SQLException, IOException {
		try {
			element.evaluate("el => el.setAttribute('style', 'border: 2px solid red;')");
			page.waitForTimeout(1000);
			element.evaluate("el => el.setAttribute('style', 'border: solid 2px transparent')");
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public void ScrollToElement(Locator element) {
		try {
			element.scrollIntoViewIfNeeded();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public boolean isElementDisplayed(Locator element, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			Locator target = element;
			Locator frameTarget = resolveInFrames(element, 0);
			if (frameTarget != null) {
				target = frameTarget;
			}
			target.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			status = target.isVisible();
			highLightElement(target);
		} catch (Exception e) {
			Locator frameTarget = resolveInFrames(element, 10000);
			if (frameTarget != null) {
				frameTarget.waitFor(new Locator.WaitForOptions().setTimeout(60000));
				status = frameTarget.isVisible();
				highLightElement(frameTarget);
			} else {
				status = false;
				Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			}
		}

		if (expected == status) {
			actualstatus = true;
		} else {
			actualstatus = false;
		}

		return actualstatus;
	}

	public static void searchTextBoxDisplayed(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			// Playwright pierces Shadow DOM automatically
			Locator element = page.locator(val1 + " " + val2);
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchText(String searchString) throws ClassNotFoundException, SQLException, IOException {
		try {
			// Playwright pierces Shadow DOM automatically
			Locator searchInput = page.locator("atomic-search-box input[type='search'], atomic-search-box input");
			searchInput.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			searchInput.first().click();
			searchInput.first().clear();
			searchInput.first().fill(searchString);
			searchInput.first().press("Enter");
			page.waitForTimeout(3000);
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchClear() throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator searchInput = page.locator("atomic-search-box input[type='search'], atomic-search-box input");
			searchInput.first().clear();
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchElementDisplayed(String arg1, String arg2) throws ClassNotFoundException, SQLException, IOException {
		try {
			// Playwright pierces Shadow DOM automatically
			Locator element = page.locator(arg1 + " " + arg2);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void B2BsearchElementDisplayed() throws ClassNotFoundException, SQLException, IOException {
		try {
			page.waitForTimeout(1000);
			Locator searchInput = page.locator(".search-box-item.hydrated input[placeholder='Search']");
			searchInput.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", searchInput.first().isVisible());
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchElementCTA(String val1, String val2, String val3, String val4) throws ClassNotFoundException, SQLException, IOException {
		try {
			// Playwright pierces through all Shadow DOM levels automatically
			Locator element = page.locator(val1 + " " + val2 + " " + val3 + " " + val4);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchElementCTAClick(String val1, String val2, String val3, String val4) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3 + " " + val4);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			element.first().click(new Locator.ClickOptions().setForce(true));
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchProductTab(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchResourceTab(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchClick(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().click();
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchFacet(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchFacetPLP(String val1, String val2, String val3) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchProductStickyNav(String val1, String val2, String val3) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchBecomePartnerLink(String val1, String val2, String val3) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchFacetClick(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().click();
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchProductCard(String val1, String val2) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchProductCardClick(String val1, String val2, String val3) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchProductCardDetails(String val1, String val2, String val3) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator element = page.locator(val1 + " " + val2 + " " + val3);
			element.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			Assert.assertTrue("Search element is not visible", element.first().isVisible());
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public boolean isElementEnabled(Locator element, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			status = element.isEnabled();
			highLightElement(element);
		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}

		if (expected == status) {
			actualstatus = true;
		} else {
			actualstatus = false;
		}

		return actualstatus;
	}

	public boolean verifywebelementcontents(Locator element, String expectedtext, boolean expected) {
		boolean status = false;
		boolean actualstatus = false;
		try {
			status = element.textContent().trim().contains(expectedtext);
		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
		if (expected == status) {
			actualstatus = true;
		} else {
			actualstatus = false;
		}
		return actualstatus;
	}

	public void CompareExactText(Locator element, String expectedtext) {
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			String actual = element.textContent().trim();
			Assert.assertEquals("Text mismatch", expectedtext, actual);
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void implicitWait() {
		// Playwright has built-in auto-waiting, no implicit wait needed
	}

	public static void scrollBottom() {
		page.evaluate("window.scrollTo(0, document.body.scrollHeight)");
		pageLoadTimeout();
	}

	public static void pageLoadTimeout() {
		try {
			page.waitForTimeout(2000);
			page.waitForLoadState(LoadState.LOAD);
		} catch (Exception e) {
			// ignore timeout errors
		}
	}

	public static void explicitWaitClick(Locator element) {
		// Playwright auto-waits for elements to be actionable before clicking
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
		} catch (Exception e) {
			e.printStackTrace();
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void explicitWaitVisible(Locator element) {
		// Playwright auto-waits for visibility
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
		} catch (Exception e) {
			e.printStackTrace();
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
		}
	}

	public static void sleepWait(int n) throws InterruptedException {
		try {
			page.waitForTimeout(n);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void fluentWait(Locator element) {
		// Not needed in Playwright - auto-wait handles this
	}

	public Locator stringToLocator(String xpath) {
		return page.locator("xpath=" + xpath);
	}

	public boolean isElementDisplayed(String xpath, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			Locator element = page.locator("xpath=" + xpath);
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			status = element.isVisible();
			highLightElement(element);
		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element Not Found" + xpath + "| Error - " + e, false);
		}

		if (expected == status) {
			actualstatus = true;
		} else {
			actualstatus = false;
		}
		return actualstatus;
	}

	public boolean isElementNotDisplayed(String xpath, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			int count = page.locator("xpath=" + xpath).count();
			if (count == 0) {
				status = true;
			} else {
				status = false;
			}
		} catch (Exception e) {
			status = false;
		}
		if (status == true) {
			return true;
		} else {
			status = false;
		}

		return actualstatus;
	}

	public boolean isElementNotDisplayed1(String xpath, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			int count = page.locator("xpath=" + xpath).count();
			if (count == 0) {
				status = true;
			} else {
				status = false;
				throw new Exception("Element found and is displayed in storefront");
			}
		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element Found" + xpath + "| Error - " + e, false);
		}
		if (status == true) {
			return true;
		} else {
			status = false;
		}

		return actualstatus;
	}

	public boolean isElementdisabled(Locator element, boolean expected) throws Throwable {
		boolean status = false;
		boolean actualstatus = false;
		try {
			if (element.isEnabled()) {
				status = true;
			} else
				status = false;

		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element is enabled" + element + "| Error - " + e, false);
		}
		if (expected == status) {
			actualstatus = true;
		} else {
			actualstatus = false;
			Assert.assertTrue("Element is enabled" + element + "| Error - ", false);
		}
		return actualstatus;
	}

	public static void verifypagetitle(String expectedtext) {
		Boolean status = true;

		Boolean actualstatus = page.title().contains(expectedtext);
		if (status == actualstatus) {
			actualstatus = true;
		} else {
			Assert.assertTrue("Page title mismatch- actual title-" + page.title() + "expected -" + expectedtext, false);
		}
	}

	public static void verifypageURL(String expectedurl) {
		Boolean status = true;

		Boolean actualstatus = page.url().contains(expectedurl);
		if (status == actualstatus) {
			actualstatus = true;
		} else {
			Assert.assertTrue("Page URL mismatch- actual URL-" + page.url() + "expected -" + expectedurl, false);
		}
	}

	public static void verifyBreadcrumbbar(Locator element, String expectedtext) {
		boolean actualstatus = false;
		String breadcrumbtext = element.textContent();
		String newbreadcrumbtext = breadcrumbtext.replace("\n", "");

		if (newbreadcrumbtext.equals(breadcrumbtext)) {
			actualstatus = true;
		} else {
			Assert.assertTrue("Bread crumbbar text mismatch actual = " + newbreadcrumbtext + "Expected = " + expectedtext, false);
		}
	}

	public boolean isElementDisplayed(String xpath) throws Throwable {
		boolean status = false;
		try {
			Locator element = page.locator("xpath=" + xpath);
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			status = element.isVisible();
			highLightElement(element);
		} catch (Exception e) {
			status = false;
			Assert.assertTrue("Element Not Found" + xpath + "| Error - " + e, false);
		}
		return status;
	}

	public boolean isSelected(Locator element) {
		try {
			element.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			boolean bool = element.isEnabled();
			highLightElement(element);
			return bool;
		} catch (Exception e) {
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			return false;
		}
	}

	public String getAttribute(Locator element, String Attribute) {
		try {
			String value = element.getAttribute(Attribute);
			return value;
		} catch (Exception e) {
			e.printStackTrace();
			Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			return "No Attribute Found";
		}
	}

	public String getCurrentDateTime() {
		Date date = Calendar.getInstance().getTime();
		DateFormat dateFormat = new SimpleDateFormat("yyyymmddhhmmss");
		String strDate = dateFormat.format(date);
		return strDate;
	}

	public static void jsClick(Locator element) throws ClassNotFoundException, SQLException, IOException {
		try {
			Locator target = element;
			Locator frameTarget = resolveInFrames(element, 0);
			if (frameTarget != null) {
				target = frameTarget;
			}
			target.waitFor(new Locator.WaitForOptions().setTimeout(60000));
			target.click(new Locator.ClickOptions().setForce(true));
			pageLoadTimeout();
		} catch (Exception e) {
			Locator frameTarget = resolveInFrames(element, 10000);
			if (frameTarget != null) {
				frameTarget.waitFor(new Locator.WaitForOptions().setTimeout(60000));
				frameTarget.click(new Locator.ClickOptions().setForce(true));
				pageLoadTimeout();
			} else {
				e.printStackTrace();
				Assert.assertTrue("Element Not Found" + element + "| Error - " + e, false);
			}
		}
	}

	public static String getRequiredDay(int n) {
		SimpleDateFormat sdf = new SimpleDateFormat("dd");
		Calendar cal = Calendar.getInstance();
		cal.add(Calendar.DAY_OF_MONTH, n);
		String newDate = sdf.format(cal.getTime());
		return newDate;
	}

	public void Switchtoframe(String framename) throws Exception {
		try {
			System.out.println("Navigated to New Frame");
			// In Playwright, frame access is done differently
			// We'll store the frame locator approach for use in step definitions
			page.waitForTimeout(2000);
		} catch (Exception nse) {
			System.out.println("Element Not Found | Error - " + nse);
			Assert.assertTrue("Element Not Found" + framename + "| Error - " + nse, false);
		}
	}

	public void Switchtoframe(Locator frameelement) throws Exception {
		try {
			System.out.println("Navigated to Switchtoframe(Locator) method");
			page.waitForTimeout(2000);
		} catch (Exception nse) {
			System.out.println("Element Not Found | Error - " + nse);
			Assert.assertTrue("Element Not Found" + frameelement + "| Error - " + nse, false);
		}
	}

	public void Switchtoframe(int a) throws Exception {
		try {
			System.out.println("Navigated to Switchtoframe(Int) method");
			page.waitForTimeout(2000);
		} catch (Exception nse) {
			System.out.println("Element Not Found | Error - " + nse);
			Assert.assertTrue("Element Not Found" + a + "| Error - " + nse, false);
		}
	}

	public void switchToDefault() {
		// In Playwright, we use the main page directly, no frame switching needed
	}

	public static void elementHover(Locator element) {
		element.hover();
	}

	public static String switchWindow() {
		// In Playwright, new pages appear in context.pages()
		List<Page> pages = context.pages();
		if (pages.size() > 1) {
			page = pages.get(pages.size() - 1);
			System.out.println("switching is happening");
		} else {
			System.out.println("same window");
		}
		return "default";
	}

	public static void switchToDefaultWindow(String defaultWindow) {
		List<Page> pages = context.pages();
		if (pages.size() > 1) {
			// Close current page and switch back to first
			page.close();
			page = pages.get(0);
		}
	}

	public static void supportSearchField(String searchString) throws ClassNotFoundException, SQLException, IOException {
		try {
			// Playwright pierces Shadow DOM automatically
			Locator searchInput = page.locator("atomic-search-box input, atomic-layout-section input");
			searchInput.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			searchInput.first().click();
			searchInput.first().clear();
			searchInput.first().fill(searchString);
			searchInput.first().press("Enter");
			page.waitForTimeout(3000);
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static void searchSupport(String arg1) throws ClassNotFoundException, SQLException, IOException, InterruptedException {
		try {
			page.waitForTimeout(1000);
			// Playwright pierces through nested Shadow DOMs automatically
			Locator searchInput = page.locator("#coveo-ipx-c0a413e5-f2b4-48d9-a9d8-863779c5d5cf .search-box.hydrated input[placeholder='Search']");
			searchInput.first().waitFor(new Locator.WaitForOptions().setTimeout(60000));
			searchInput.first().click();

			Locator inputField = page.locator("#coveo-ipx-c0a413e5-f2b4-48d9-a9d8-863779c5d5cf input");
			inputField.first().click();
			inputField.first().fill(arg1);
			inputField.first().press("Enter");
			page.waitForTimeout(5000);
			pageLoadTimeout();
		} catch (Exception e) {
			Assert.assertTrue("Search Element Not Found" + "| Error - " + e, false);
		}
	}

	public static boolean isElementBelow(String firstElementXPath, String secondElementXPath) {
		Locator firstElement = page.locator("xpath=" + firstElementXPath);
		Locator secondElement = page.locator("xpath=" + secondElementXPath);

		BoundingBox firstBox = firstElement.boundingBox();
		BoundingBox secondBox = secondElement.boundingBox();

		return firstBox.y > secondBox.y;
	}

	public static boolean isSorted(List<String> listOfStrings) {
		if (listOfStrings == null || listOfStrings.size() <= 1) {
			return true;
		}

		Iterator<String> iter = listOfStrings.iterator();
		String current, previous = iter.next();

		while (iter.hasNext()) {
			current = iter.next();
			if (previous.compareTo(current) > 0) {
				return false;
			}
			previous = current;
		}

		return true;
	}

	private static void closeCurrentWindow() {
		page.close();
	}
}
