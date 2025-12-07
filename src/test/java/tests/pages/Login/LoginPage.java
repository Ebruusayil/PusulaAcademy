package tests.pages.Login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.time.Duration;

public class LoginPage extends BasePage {

    private WebDriverWait wait;
    private String url = "https://testapp.biklinik.com/";
    private By loginTitle = By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div[1]/h2");
    private By usernameInput = By.xpath("//*[@id='LoginInput_UserNameOrEmailAddress']");
    private By passwordInput = By.xpath("//*[@id='password-input']");
    private By loginButton = By.xpath("//form//button[@type='submit' and @name='Action' and @value='Login']");
    private By changeCustomerButton = By.xpath("//*[@id='AbpTenantSwitchLink']");
    private By customerNameInput    = By.xpath("//*[@id='Input_Name']");
    private By customerModalContainer = By.xpath("//*[starts-with(@id,'Abp_Modal_') and contains(@id,'Container')]");
    private By customerNameLabel = By.xpath("/html/body/div/div/div/div/div/div/div[2]/div/div[2]/div/div[1]/h6");
    private By usernameValidation   = By.xpath("//*[contains(text(),'Kullanıcı') or contains(text(),'kullanıcı')]");
    private By passwordValidation   = By.xpath("//*[contains(text(),'Şifre') or contains(text(),'Sifre')]");
    private By loginErrorMessage    = By.xpath("//*[@id='AbpPageAlerts']/div");
    public LoginPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public void open()
    {openUrl(url);}
//Github Deneme commit

    public boolean isOnLoginPage() {
        return isDisplayed(loginTitle);
    }

    public void openChangeCustomerDialog() {
        click(changeCustomerButton);
    }

    public void setCustomerName(String name) {
        type(customerNameInput, name);
    }

    public void saveCustomerSelection() {
        By saveCustomerButton =
                By.xpath("//*[starts-with(@id,'Abp_Modal_') and contains(@id,'Container')]//button[contains(@class,'btn-primary')]");
        click(saveCustomerButton);

        wait.until(ExpectedConditions.invisibilityOfElementLocated(customerModalContainer));
    }



    public void loginWithCredentials(String user, String password) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameInput));
        click(usernameInput);
        type(usernameInput, user);
        type(passwordInput, password);

        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        click(loginButton);
    }

    public void clickLoginWithoutFilling() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        click(loginButton);
    }

    public boolean isUsernameValidationVisible() {
        return isDisplayed(usernameValidation);
    }

    public boolean isPasswordValidationVisible() {
        return isDisplayed(passwordValidation);
    }

    public boolean isLoginErrorMessageVisible() {
        return isDisplayed(loginErrorMessage);
    }
}
