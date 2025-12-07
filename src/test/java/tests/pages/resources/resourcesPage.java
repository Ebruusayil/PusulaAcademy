package tests.pages.resources;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class resourcesPage extends BasePage {
    public resourcesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void goToResourceModule() {

        WebElement ResourceButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[normalize-space()='Kaynaklar']/ancestor::a")
        ));
        ResourceButton.click();
        waitFor(1000);
    }

    public void verifyResourcePageLoaded() {

        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='Departman Türü']")
        ));

        if (!header.isDisplayed()) {
            throw new AssertionError("Kaynaklar sayfası yüklenmedi!");
        }

        System.out.println("Kaynaklar sayfası başarıyla yüklendi.");
    }

    public void openKaynaklarModule() {
        wait.until(ExpectedConditions.elementToBeClickable(kaynaklarButton)).click();
    }

    private By kaydetBtn = By.xpath("//button[contains(.,'Kaydet')]");
    private By errorMessages = By.xpath("//div[contains(@class,'error') or contains(text(),'zorunlu') or contains(text(),'girilmelidir')]");
    private By kaynaklarButton = By.xpath("//a[@href='resource-service/departments']");
    private By yeniEkleBtn = By.xpath("//button[contains(.,'Yeni Ekle')]");

    public void clickAddNewDepartment() {
        wait.until(ExpectedConditions.elementToBeClickable(yeniEkleBtn)).click();
    }

    public void clickSaveDepartment() {
        wait.until(ExpectedConditions.elementToBeClickable(kaydetBtn)).click();
    }

    public boolean areErrorMessagesDisplayed() {
        List<WebElement> errors = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(errorMessages));

        List<String> texts = errors.stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());

        System.out.println("Bulunan hata mesajları: " + texts);

        return !errors.isEmpty();
    }

    private By kodInput = By.xpath("//label[contains(text(),'Kod')]/following::input[1]");
    private By adInput = By.xpath("//label[contains(text(),'Ad')]/following::input[1]");

    private By successToast = By.xpath("//*[contains(@class,'toast') or contains(text(),'başarı') or contains(text(),'eklendi')]");

    public void writeKod(String kod) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(kodInput));
        el.clear();
        el.sendKeys(kod);
    }

    public void writeAd(String ad) {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(adInput));
        el.clear();
        el.sendKeys(ad);
    }


    public void selectDropdown(String label, String option) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By formGroupLocator = By.xpath("//label[normalize-space()='" + label + "']/parent::div[contains(@class,'e-form-group')]");

        WebElement formGroup = wait.until(ExpectedConditions.visibilityOfElementLocated(formGroupLocator));

        By arrowLocator = By.xpath(".//span[contains(@class,'e-input-group-icon') and contains(@class,'e-ddl-icon')]");

        for (int i = 0; i < 3; i++) {
            try {
                WebElement arrow = formGroup.findElement(arrowLocator);
                wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
                Thread.sleep(300);

                break;
            } catch (StaleElementReferenceException ex) {
                System.out.println("Dropdown arrow stale oldu → tekrar bulunuyor...");
                formGroup = wait.until(ExpectedConditions.visibilityOfElementLocated(formGroupLocator));
            } catch (InterruptedException ignored) {
            }
        }
        By optionLocator = By.xpath("//li[normalize-space()='" + option + "']");
        waitFor(300);
        WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        try {
            optionElement.click();
        } catch (StaleElementReferenceException e) {
            optionElement = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
            optionElement.click();
        }

    }


    public void updateAd(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(adInput));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='';", input);

        input.click();

        try {
            Thread.sleep(200);
        } catch (InterruptedException e) {
        }

        input.sendKeys(text);

        js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", input);
    }


    public void selectBrans(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By arrowLocator = By.xpath("//label[normalize-space()='Branş']/following::span[contains(@class,'e-ddl-icon')][1]");

        By overlay = By.xpath("//div[contains(@class,'e-dlg-overlay') and contains(@style,'display: block')]");
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(overlay));
        } catch (Exception ignored) {
        }
        WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(arrowLocator));
        arrow.click();
        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(optionLocator));
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Branş seçildi: " + value);
    }


    public boolean isRecordPresentInTable(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By tableText = By.xpath("//td//p[normalize-space()='" + text + "']");

        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(tableText));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRecordNotPresentInTable(String text) {
        By recordLocator = By.xpath("//td//p[normalize-space()='" + text + "']");

        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }

        return driver.findElements(recordLocator).isEmpty();
    }

    private By iptalBtn = By.xpath("//button[contains(.,'İptal')]");

    public void clickIptal() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(iptalBtn));
        btn.click();
    }

    public boolean isNamePresentInTable(String expectedName) {
        By nameCell = By.xpath("//td[contains(@class,'e-rowcell')]/div/p[normalize-space()='" + expectedName + "']");
        return !driver.findElements(nameCell).isEmpty();
    }

    private By searchBox = By.xpath("//input[@placeholder='Ara']");

    public void search(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));
        input.clear();
        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(500);
        } catch (Exception ignored) {
        }
    }

    public boolean isPageSizeSelected(String size) {
        By inputLocator = By.xpath("//input[contains(@class,'e-dropdownlist')]");
        WebElement input = driver.findElement(inputLocator);

        String currentValue = input.getAttribute("value");

        System.out.println("Dropdown şu an gösteriyor: " + currentValue);

        return currentValue.equals(size);
    }

    private By pageSizeDropdownArrow = By.xpath("//span[contains(@class,'e-ddl-icon')]");

    private By pageSizeOption(String size) {
        return By.xpath("//li[normalize-space()='" + size + "']");
    }

    public void selectPageSize(String size) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(pageSizeDropdownArrow));
        arrow.click();
        By optionLocator = pageSizeOption(size);
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Sayfa boyutu seçildi: " + size);
    }

    public void selectFilterDropdown(String label, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By arrowLocator = By.xpath("//label[normalize-space()='" + label + "']/following::span[contains(@class,'e-ddl-icon')][1]");
        WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(arrowLocator));
        arrow.click();

        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
    }

    public void clickUygula() {
        driver.findElement(uygulaBtn).click();
        try {
            Thread.sleep(800);
        } catch (Exception ignored) {
        }
    }

    public void clickClear() {
        driver.findElement(temizleBtn).click();
    }

    public void openFilter() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(filterButton));
        btn.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private By temizleBtn = By.xpath("//button[contains(text(),'Temizle')]");
    private By uygulaBtn = By.xpath("//button[contains(text(),'Uygula')]");
    private By filterButton = By.xpath("//button[span[contains(@class,'e-filter')]]");
    private By departmanCol = By.xpath("//td[contains(@aria-colindex,'3')]/div/p");
    private By durumCol = By.xpath("//td[contains(@aria-colindex,'4')]//span");

    public boolean isAllDepartmanTuru(String expected) {
        List<WebElement> cells = driver.findElements(departmanCol);

        for (WebElement cell : cells) {
            if (!cell.getText().trim().equals(expected)) {
                return false;
            }
        }
        return true;
    }

    public boolean isAllDurum(String expected) {
        List<WebElement> cells = driver.findElements(durumCol);

        for (WebElement cell : cells) {
            if (!cell.getText().trim().equals(expected)) {
                return false;
            }
        }
        return true;
    }

    public void clickServiceActions(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[td[contains(normalize-space(),'" + serviceName + "')]]")
        ));

        WebElement dotsButton = row.findElement(By.xpath(".//button[contains(@id,'sfdropdownbutton')]"));
        wait.until(ExpectedConditions.elementToBeClickable(dotsButton)).click();
        waitFor(3400);
    }

    public void clickEditInActionMenu() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By editOption = By.xpath("//li[normalize-space()='Düzenle']");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(editOption));
        el.click();
    }

    public void selectPassiveOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By editOption = By.xpath("//li[normalize-space()='Pasif Et']");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(editOption));
        el.click();
    }

    public void selectActiveOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By editOption = By.xpath("//li[normalize-space()='Aktif Et']");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(editOption));
        el.click();
    }


    public void clickYesBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='Evet' or contains(text(),'Evet')]")
        ));

yesBtn.click();
    }

    private By staffManagementMenu = By.id("MenuItem_ResourceService_StaffManagement");
    private By staffPageHeader = By.xpath("//span[normalize-space()='Görünen Ad']");

    public void goToStaffManagement() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(staffManagementMenu));
        menu.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(staffPageHeader));
    }
    public boolean isValidationMessageVisible(String message) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            By locator = By.xpath("//div[contains(@class,'validation-message') and normalize-space()='" + message + "']");
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return el.isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }

    }
    public void enterTextByLabel(String label, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By inputLocator = By.xpath("//label[normalize-space()='" + label + "']/following::input[1]");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
        input.clear();
        input.sendKeys(value);

    }
    public void setDatePickerValue(By locator, int day, int month, int year) {
        WebElement input = driver.findElement(locator);
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String script =
                "var elem = arguments[0];" +
                        "var inst = elem.ej2_instances ? elem.ej2_instances[0] : null;" +
                        "if (inst) {" +
                        "inst.value = new Date(arguments[1], arguments[2] - 1, arguments[3]);" +
                        "inst.dataBind();" +

                        "elem.value = inst.value.toLocaleDateString('tr-TR');" +

                        "var event = new Event('change', { bubbles: true });" +
                        "elem.dispatchEvent(event);" +
                        "}";

        js.executeScript(script, input, year, month, day);
    }



    private WebDriverWait waitFor() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }



    public void clickYeniEkle() {
        waitFor().until(ExpectedConditions.elementToBeClickable(yeniEkleBtn)).click();
    }

    public void clickKaydet() {
        waitFor().until(ExpectedConditions.elementToBeClickable(kaydetBtn)).click();
    }
    public boolean isPersonVisible(String displayName) {
        By row = By.xpath("//td[normalize-space()='" + displayName + "']");
        try {
            waitFor().until(ExpectedConditions.visibilityOfElementLocated(row));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
    public void selectDepartman(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath("//label[normalize-space()='Departmanlar']/following::div[contains(@class,'e-multi-select-wrapper')][1]");
        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();
waitFor(1200);

        By panelLocator = By.cssSelector("ul.e-list-parent");
        WebElement panel = wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));


        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Departman seçildi → " + value);
    }
    public void selectAnaDepartman(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By wrapperLocator = By.xpath("//label[normalize-space()='Ana Departman']/following::span[contains(@class,'e-ddl')][1]");
        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));

        wrapper.click();

        waitFor(800);


        By listLocator = By.cssSelector("ul.e-list-parent");
        wait.until(ExpectedConditions.visibilityOfElementLocated(listLocator));

        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Ana Departman seçildi → " + value);
    }

    public void clickPersonelActions(String personelName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By rowLocator = By.xpath("//tr[td[normalize-space()='" + personelName + "']]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));


        By dotsBtnLocator = By.xpath(".//button[contains(@id,'sfdropdownbutton')]");
        WebElement dotsBtn = row.findElement(dotsBtnLocator);


        wait.until(ExpectedConditions.elementToBeClickable(dotsBtn)).click();

        System.out.println("Action menüsü açıldı → " + personelName);
    }


    public boolean isPersonInList(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By nameCell = By.xpath("//tr/td[1][contains(normalize-space(),'" + name + "')]");

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameCell));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void searchPerson(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By searchBox = By.xpath("//input[contains(@class,'e-textbox') and @type='text']");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchBox));
        input.clear();
        input.sendKeys(text);

        System.out.println("Arama kutusuna yazıldı → " + text);
    }

    public void goToOdaCihazPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By odaCihazMenu = By.id("MenuItem_ResourceService_HealthcareResourceManagement");
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(odaCihazMenu));
        menu.click();
        System.out.println("➡️ Oda & Cihaz menüsüne tıklandı");
    }

    public void verifyOdaCihazPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By tipHeader = By.xpath("//th//span[normalize-space()='Tip']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(tipHeader));
    }

    public void addNewDevice() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By yeniEkleBtn = By.xpath("//button[.//span[contains(@class,'e-plus')]]");
        WebElement yeniEkle = wait.until(ExpectedConditions.elementToBeClickable(yeniEkleBtn));
        yeniEkle.click();
    }
    public void writeOdaCihazAd(String ad) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(text(),'Ad')]/following::input[1]")
        ));
        input.clear();
        input.sendKeys(ad);
    }
    public void selectTip(String tip) {
        WebElement tipBox = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(text(),'Tip')]/following::span[contains(@class,'e-input')][1]")
        ));
        tipBox.click();

        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[normalize-space()='" + tip + "']")
        ));
        option.click();
    }
    public void selectSube(String subeName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath(
                "//label[contains(.,'Şube')]/ancestor::div[contains(@class,'e-form-group')]//div[contains(@class,'e-multi-select-wrapper')]"
        );

        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();

        waitFor(800);
        By optionLocator = By.xpath("//li[normalize-space()='" + subeName + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Şube seçildi → " + subeName);

        waitFor(300);
        WebElement label = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(.,'Şube')]")
        ));
        label.click();

        System.out.println("Şube dropdown kapatıldı.");
    }

    public void selectSubeDetailFiler(String subeName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath(
                "//label[contains(.,'Şube')]/ancestor::div[contains(@class,'e-form-group')]//div[contains(@class,'e-multi-select-wrapper')]"
        );

        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();

        waitFor(800);

        By optionLocator = By.xpath("//li[normalize-space()='" + subeName + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Şube seçildi → " + subeName);

        waitFor(300);
        WebElement floatLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(@class,'e-float-text') and normalize-space()='Şube']")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", floatLabel);

        System.out.println("Şube dropdown JS ile kapatıldı.");
    }
    public void clickSaveDevice() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Kaydet')]")
        ));
        btn.click();
    }
    public void selectDepartmanNewDevice(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath("//label[normalize-space()='Departmanlar']/ancestor::div[contains(@class,'e-form-group')]//div[contains(@class,'e-multi-select-wrapper')]");
        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();
        waitFor(300);

        By panelLocator = By.cssSelector("ul.e-list-parent");
        wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[contains(@class,'e-list-parent')]//li")));
        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        waitFor(1000);
        option.click();
        waitFor(1000);
        System.out.println("Departman seçildi → " + value);
    }
    public void selectDepartment(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.cssSelector(
                "div[data-testid='department-filter'] span.e-ddl"
        );

        WebElement wrapper = wait.until(
                ExpectedConditions.elementToBeClickable(wrapperLocator)
        );

        wrapper.click();

        By panelLocator = By.cssSelector("ul.e-list-parent");
        wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]//li")
        ));

        By optionLocator = By.xpath(
                "//li[normalize-space()='" + value + "']"
        );

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(optionLocator)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                option
        );

        System.out.println(" Departman seçildi → " + value);
    }

    public void clickDetailFilterUygula() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        closeOpenPanels();
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Uygula')]")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        System.out.println("Uygula butonuna JS ile tıklandı");
    }
    public void closeOpenPanels() {
        try {

            driver.switchTo().activeElement().sendKeys(Keys.ESCAPE);
            waitFor(300);
        } catch (Exception ignored) {}
    }

}