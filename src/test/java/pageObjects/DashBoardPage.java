package pageObjects;

import com.microsoft.playwright.*;
import baseClass.BaseClass;

public class DashBoardPage extends BaseClass {

	public Locator DashboardClosepopup;

	public DashBoardPage() {
		DashboardClosepopup = page.locator("xpath=//body/div[@id='colorbox']/div[@id='cboxWrapper']/div[2]/div[2]/div[1]/div[1]/div[1]/button[1]");
	}
}
