package tests.steps.Login;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import tests.pages.Login.LoginPage;
import tests.utilities.DriverFactory;

import static org.junit.Assert.assertTrue;

public class LoginSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);



    @And("kullanıcı {string} müşterisini seçer")
    public void kullanici_musterisini_secer(String musteriAdi) {
        loginPage.openChangeCustomerDialog();
        loginPage.setCustomerName(musteriAdi);
        loginPage.saveCustomerSelection();


    }

    @When("kullanıcı kullanıcı adı olarak {string} ve şifre olarak {string} ile giriş yapar")
    public void kullanici_kullanici_adi_olarak_ve_sifre_olarak_ile_giris_yapar(String kullaniciAdi, String sifre) {
        loginPage.loginWithCredentials(kullaniciAdi, sifre);
    }

    @When("kullanıcı boş bilgilerle giriş yapmaya çalışır")
    public void kullanici_bos_bilgilerle_giris_yapmaya_calisir() {
        loginPage.clickLoginWithoutFilling();
    }

    @Then("kullanıcı adı ve şifre için uyarı mesajları görünmelidir")
    public void kullanici_adi_ve_sifre_icin_uyari_mesajlari_gorunmelidir() {
        assertTrue("Kullanıcı adı uyarısı görünmüyor", loginPage.isUsernameValidationVisible());
        assertTrue("Şifre uyarısı görünmüyor", loginPage.isPasswordValidationVisible());
    }

    @Then("giriş hatası mesajı görünmelidir")
    public void giris_hatasi_mesaji_gorunmelidir() {
        assertTrue("Giriş hatası mesajı görünmüyor", loginPage.isLoginErrorMessageVisible());
    }
}
