package tests.pages;

import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isLoaded() {
        return driver.getTitle() != null && !driver.getTitle().isEmpty();
    }
}
