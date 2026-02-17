package runners;
import baseClass.BaseClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import java.io.IOException;

@RunWith(Cucumber.class)

@CucumberOptions(
        features = "src/test/resources/features",
        glue = {"stepDefinitions"},
        plugin = {"pretty", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"},
        tags = "@ATC088",
        monochrome = true
)

public class TestRunner {

    public static String globaldate = "";

    @BeforeClass
    public static void mainfunc() throws IOException {
        BaseClass.browserlaunch();
    }

    @AfterClass
    public static void quitdriver() {
        BaseClass.quitDriver();
    }
}

