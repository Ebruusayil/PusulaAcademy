package tests.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.WebDriver;
import tests.pages.DashboardPage;
import tests.pages.Login.LoginPage;
import tests.utilities.DriverFactory;

import static org.junit.Assert.assertTrue;

public class CommonSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    DashboardPage dashboardPage = new DashboardPage(driver);

    @Given("kullanıcı giriş sayfasındadır")
    public void kullanici_giris_sayfasindadir() {
        loginPage.open();
    }

    @And("giriş sayfası görüntülenmiş olmalıdır")
    public void giris_sayfasi_goruntulenmis_olmalidir() {
        assertTrue("Giriş sayfası görüntülenemedi", loginPage.isOnLoginPage());
    }

    @Then("kullanıcı kontrol panelini görmelidir")
    public void kullanici_kontrol_panelini_gormelidir() {
        assertTrue("Dashboard yüklenmedi", dashboardPage.isLoaded());
    }
}
