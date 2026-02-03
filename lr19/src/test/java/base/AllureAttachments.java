package base;

import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;

import com.codeborne.selenide.Selenide;

import io.qameta.allure.Allure;

public class AllureAttachments {

    private AllureAttachments() {}

    public static void attachScreenshot(String name) {
        byte[] screenshot = Selenide.screenshot(OutputType.BYTES);
        if (screenshot != null) {
            Allure.addAttachment(name, new ByteArrayInputStream(screenshot));
        }
    }

    public static void attachPageSource() {
        String pageSource = Selenide.webdriver().driver().source();
        Allure.addAttachment("Page Source", "text/html", pageSource, "html");
    }

    public static void attachCurrentUrl() {
        String url = Selenide.webdriver().driver().url();
        Allure.addAttachment("Current URL", "text/plain", url);
    }

    public static void attachBrowserLogs() {
        String logs = String.join("\n", Selenide.getWebDriverLogs("browser"));
        if (!logs.isEmpty()) {
            Allure.addAttachment("Browser Console Logs", "text/plain", logs);
        }
    }
}