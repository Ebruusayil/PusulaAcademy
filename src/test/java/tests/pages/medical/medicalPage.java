package tests.pages.medical;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.util.List;

public class medicalPage extends BasePage {
    public medicalPage(WebDriver driver) {
        super(driver);
    }

    public void clickTibbiIslemlerModule() {
        WebElement tibbiIslemlerBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//a[@href='treatment-service/work-list']")
                )
        );
        tibbiIslemlerBtn.click();
        waitFor(800);
    }

    public void searchPatientAndEnter(String patientName) {
        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("search-input"))
        );

        searchInput.clear();
        searchInput.sendKeys(patientName);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void assertPatientNameInTable(String expectedName) {

        WebElement cell = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "//td[contains(@class,'e-rowcell')]//p[normalize-space()='" + expectedName + "']"
                        )
                )
        );

        String actualText = cell.getText().trim();

        if (!actualText.equals(expectedName)) {
            throw new AssertionError(
                    "❌ Beklenen hasta adı bulunamadı. Beklenen: "
                            + expectedName + " | Bulunan: " + actualText
            );
        }
    }

    public void clearAndApplyDetailedFilter() {

        WebElement filterButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[data-testid='detailed-filter-button']")
                )
        );
        filterButton.click();
        WebElement clearButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Temizle']")
                )
        );
        clearButton.click();
        WebElement applyButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Uygula']")
                )
        );
        applyButton.click();
    }

    public void clickDetayAndVerifyMuayenePageOpened() {


        WebElement detayButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Detay']")
                )
        );
        detayButton.click();


        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//p[normalize-space()='Vücut Ölçümleri']")
                )
        );
    }

    public void clickNewExaminationCard() {

        By latestVisitCard =
                By.xpath("(//p[@class='text-sm font-semibold']/ancestor::div[contains(@class,'flex')])[1]");

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(latestVisitCard)
        );

        By addFormBtnInsideCard =
                By.xpath(".//button[.//i[contains(@class,'hgs-editor-post-add')]]");

        WebElement addBtn = card.findElement(addFormBtnInsideCard);
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();

        WebElement muayeneBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//button[normalize-space()='Muayene Formu']")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", muayeneBtn
        );

    }
    public void clickNewAmeliyatFormCard() {

        By latestVisitCard =
                By.xpath("(//p[@class='text-sm font-semibold']/ancestor::div[contains(@class,'flex')])[1]");

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(latestVisitCard)
        );

        By addFormBtnInsideCard =
                By.xpath(".//button[.//i[contains(@class,'hgs-editor-post-add')]]");

        WebElement addBtn = card.findElement(addFormBtnInsideCard);
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();

        WebElement ameliyatBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//button[normalize-space()='Ameliyat Raporu']")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", ameliyatBtn
        );

    }

    public void clickVitalBulgularFormCard() {

        By latestVisitCard =
                By.xpath("(//p[@class='text-sm font-semibold']/ancestor::div[contains(@class,'flex')])[1]");

        WebElement card = wait.until(
                ExpectedConditions.visibilityOfElementLocated(latestVisitCard)
        );

        By addFormBtnInsideCard =
                By.xpath(".//button[.//i[contains(@class,'hgs-editor-post-add')]]");

        WebElement addBtn = card.findElement(addFormBtnInsideCard);
        wait.until(ExpectedConditions.elementToBeClickable(addBtn)).click();

        WebElement vitalBulgularBtn = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//button[normalize-space()='Vital Bulgular']")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", vitalBulgularBtn
        );

    }

    public void selectMuayeneFormType() {


        wait.until(driver ->
                !driver.findElements(
                        By.xpath("//button[normalize-space()='Muayene Formu']")
                ).isEmpty()
        );

        WebElement btn = driver.findElement(
                By.xpath("//button[normalize-space()='Muayene Formu']")
        );


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                btn
        );
    }

    public void selectAmeliyatFormType() {


        wait.until(driver ->
                !driver.findElements(
                        By.xpath("//button[normalize-space()='Ameliyat Raporu']")
                ).isEmpty()
        );

        WebElement btn = driver.findElement(
                By.xpath("//button[normalize-space()='Ameliyat Raporu']")
        );


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                btn
        );
    }

    public void selectVitalType() {


        wait.until(driver ->
                !driver.findElements(
                        By.xpath("//button[normalize-space()='Vital Bulgular']")
                ).isEmpty()
        );

        WebElement btn = driver.findElement(
                By.xpath("//button[normalize-space()='Vital Bulgular']")
        );


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                btn
        );
    }

    public void openFormTemplateList() {
        By notesIconBtn = By.xpath("//button[.//span[contains(@class,'hgo-notes-01')]]");

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(notesIconBtn)
        );
        safeClick(btn);
    }


    public void selectKalpRahatsizligiFormAndApply() {


        By kalpText = By.xpath(
                "//p[normalize-space()='kalp rahatsızlığı']"
        );

        WebElement kalp = wait.until(
                ExpectedConditions.visibilityOfElementLocated(kalpText)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                kalp
        );

        By applyBtn = By.xpath("//button[normalize-space()='Uygula']");
        WebElement uygula = wait.until(
                ExpectedConditions.presenceOfElementLocated(applyBtn)
        );

        wait.until(driver -> uygula.isEnabled());

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", uygula);
    }

    public void selectKalpFormAndApply() {


        By kalpText = By.xpath(
                "//p[normalize-space()='kalp']"
        );

        WebElement kalp = wait.until(
                ExpectedConditions.visibilityOfElementLocated(kalpText)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                kalp
        );

        By applyBtn = By.xpath("//button[normalize-space()='Uygula']");
        WebElement uygula = wait.until(
                ExpectedConditions.presenceOfElementLocated(applyBtn)
        );

        wait.until(driver -> uygula.isEnabled());
waitFor(750);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", uygula);
    }

    public void selectVitalAndApply() {


        By kalpText = By.xpath(
                "//p[normalize-space()='deneme']"
        );

        WebElement kalp = wait.until(
                ExpectedConditions.visibilityOfElementLocated(kalpText)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'}); arguments[0].click();",
                kalp
        );

        By applyBtn = By.xpath("//button[normalize-space()='Uygula']");
        WebElement uygula = wait.until(
                ExpectedConditions.presenceOfElementLocated(applyBtn)
        );

        wait.until(driver -> uygula.isEnabled());
        waitFor(750);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", uygula);
    }

    public void hoverMuayeneForm() {
        Actions actions = new Actions(driver);
        WebElement card = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[.//text()[normalize-space()='Muayene Formu']]")
        ));
        actions.moveToElement(card).perform();
    }


    public void editAmeliyatEkibi(String text) {

        By textarea = By.xpath(
                "//textarea[@placeholder='Ameliyat Ekibini Lütfen Girin']"
        );

        WebElement alan = wait.until(
                ExpectedConditions.elementToBeClickable(textarea)
        );

        alan.click();
        alan.sendKeys(Keys.CONTROL, "a");
        alan.sendKeys(Keys.DELETE);
        alan.sendKeys(text);
    }
    public void editVitalAgriAciklamasi(String text) {

        By textarea = By.xpath(
                "//textarea[contains(@class,'e-textarea')]"
        );

        WebElement alan = wait.until(
                ExpectedConditions.elementToBeClickable(textarea)
        );

        alan.click();
        alan.sendKeys(Keys.CONTROL, "a");
        alan.sendKeys(Keys.DELETE);
        alan.sendKeys(text);
    }


    public void hoverAmeliyatRaporu() {
        Actions actions = new Actions(driver);

        WebElement firstCard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "(//span[normalize-space()='Ameliyat Raporu']" +
                                        "/ancestor::div[contains(@class,'flex flex-col py-3')])[1]"
                        )
                )
        );

        actions.moveToElement(firstCard)
                .pause(Duration.ofMillis(400))
                .perform();
    }

    public void hoverFirstVitalBulgular() {
        Actions actions = new Actions(driver);

        WebElement firstCard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath(
                                "(//span[normalize-space()='Vital Bulgular']" +
                                        "/ancestor::div[contains(@class,'flex flex-col py-3')])[1]"
                        )
                )
        );

        actions.moveToElement(firstCard)
                .pause(Duration.ofMillis(400))
                .perform();
    }

    public void clickEditIcon() {
        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[.//span[contains(@class,'hgo-notes-01')]]")
        ));
        editBtn.click();
    }

    public void updateSikayetText(String text) {
        WebElement textarea = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//textarea[contains(@class,'e-textarea')]")
        ));
        textarea.sendKeys(Keys.CONTROL + "a");
        textarea.sendKeys(Keys.DELETE);
        textarea.sendKeys(text);
    }

    public void clickKaydet() {
        WebElement kaydetBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and normalize-space()='Kaydet']")
        ));
        kaydetBtn.click();
        waitFor(500);
    }

    public void verifyFormUpdated() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'kalp ağrısı düzenlendi')]")
        ));
    }

    public void verifyAmeliyatEkibiUpdated(String expectedText) {

        By ameliyatEkibiText = By.xpath(
                "//span[contains(@class,'truncate') and normalize-space()='" + expectedText + "']"
        );

        WebElement text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(ameliyatEkibiText)
        );

        Assert.assertTrue(text.isDisplayed());
    }
    public void verifyVitalBulgularAgriAciklamasiUpdated(String expectedText) {

        By agriAciklamasi = By.xpath(
                "//span[normalize-space()='Ağrı Açıklaması']" +
                        "/following-sibling::span[contains(normalize-space(),'" + expectedText + "')]"
        );

        WebElement text = wait.until(
                ExpectedConditions.visibilityOfElementLocated(agriAciklamasi)
        );

        Assert.assertTrue(text.isDisplayed());
    }


    public void clickDeleteIcon() {

        By deleteBtn = By.xpath(
                "//button[contains(@class,'e-icon-btn')]" +
                        "[.//span[contains(@class,'e-trash')]]"
        );

        WebElement delete = wait.until(
                ExpectedConditions.presenceOfElementLocated(deleteBtn)
        );


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", delete
        );
    }
    public void clickEditIconInAmeliyatRaporu() {

        By editBtn = By.xpath(
                "//span[normalize-space()='Ameliyat Raporu']" +
                        "/ancestor::div[contains(@class,'flex flex-col')]" +
                        "//button[.//span[contains(@class,'hgo-education-pencil')]]"
        );

        WebElement edit = wait.until(
                ExpectedConditions.elementToBeClickable(editBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", edit
        );
    }

    public void clickDeleteIconInAmeliyatRaporu() {

        By deleteBtn = By.xpath(
                "//span[normalize-space()='Ameliyat Raporu']" +
                        "/ancestor::div[contains(@class,'flex flex-col')]" +
                        "//button[.//span[contains(@class,'e-trash')]]"
        );

        WebElement delete = wait.until(
                ExpectedConditions.elementToBeClickable(deleteBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", delete
        );
    }


    public boolean isMuayeneFormDeleted() {

        By deletedItem = By.xpath(
                "//div[.//text()[normalize-space()='kalp ağrısı düzenlendi 2']]"
        );

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(deletedItem)
        );
    }
    public boolean isVitalBulgularDeleted() {

        By deletedItem = By.xpath(
                "//div[.//text()[normalize-space()='sancılı ağrı']]"
        );

        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(deletedItem)
        );
    }

    public void confirmDelete() {

        By evetBtn = By.xpath("//button[normalize-space()='Evet']");

        WebElement evet = wait.until(
                ExpectedConditions.elementToBeClickable(evetBtn)
        );

        evet.click();

        waitFor(750);
    }

    public void clickVucutOlcumleriArrow() {

        By arrowBtn = By.xpath(
                "//p[normalize-space()='Vücut Ölçümleri']/ancestor::div[contains(@class,'flex')]" +
                        "//button[contains(@class,'e-icon-btn')]"
        );

        WebElement arrow = wait.until(
                ExpectedConditions.presenceOfElementLocated(arrowBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", arrow
        );
    }

    public void waitForVucutOlcumDialog() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'e-dlg-header') and normalize-space()='Vücut Ölçüm Bilgisi']")
                )
        );
    }

    public void enterBoy(String boy) {

        By boyInput = By.xpath(
                "//label[normalize-space()='Boy']" +
                        "/following-sibling::div//input"
        );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(boyInput)
        );

        input.click();


        input.sendKeys(boy);
        input.sendKeys(Keys.TAB);
    }

    public void enterKilo(String kilo) {

        By kiloInput = By.xpath(
                "//label[normalize-space()='Kilo']" +
                        "/following-sibling::div//input"
        );


        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(kiloInput)
        );

        input.click();


        input.sendKeys(kilo);
        input.sendKeys(Keys.TAB);
    }

    public void clickVucutOlcumKaydet() {

        By kaydetBtn = By.xpath("//button[@type='submit' and normalize-space()='Kaydet']");

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(kaydetBtn)
        );

        btn.click();
    }

    public boolean isBoyValueDisplayed(String expectedBoy) {
        By boyValue = By.xpath(
                "//span[normalize-space()='Boy']" +
                        "/ancestor::div[contains(@class,'flex-col')]" +
                        "//span[contains(@class,'text-l') and normalize-space()='" + expectedBoy + "']"
        );

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(boyValue));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isKiloValueDisplayed(String expectedKilo) {
        By kiloValue = By.xpath(
                "//span[normalize-space()='Kilo']" +
                        "/ancestor::div[contains(@class,'flex-col')]" +
                        "//span[contains(@class,'text-l') and normalize-space()='" + expectedKilo + "']"
        );

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(kiloValue));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isDuplicateDateWarningDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'validation-message') " +
                        "and normalize-space()='Bu tarih için zaten bir kayıt var.']")
        )).isDisplayed();
    }

    public void verifyHastaOzgecmisiOpened() {

        By header = By.xpath(
                "//div[contains(@class,'e-dlg-header')]//h3[normalize-space()='Hasta Özgeçmişi']"
        );

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(header)
        );
    }

    public void clickAlerjilerArrow() {

        By arrowBtn = By.xpath(
                "//p[starts-with(normalize-space(),'Alerjiler')]" +
                        "/ancestor::div[contains(@class,'group')]" +
                        "/following-sibling::button" +
                        "[.//span[contains(@class,'hio-arrow')]]"
        );

        WebElement arrow = wait.until(
                ExpectedConditions.presenceOfElementLocated(arrowBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", arrow
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", arrow
        );
    }


    public void enterAliskanlikAdi(String value) {


        By comboInput = By.xpath(
                "//input[contains(@class,'e-combobox') and @role='combobox']"
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;

        for (int i = 0; i < 3; i++) {
            try {
                WebElement input = wait.until(
                        ExpectedConditions.presenceOfElementLocated(comboInput)
                );


                js.executeScript(
                        "arguments[0].focus();" +
                                "arguments[0].value = arguments[1];" +
                                "arguments[0].dispatchEvent(new Event('input'));" +
                                "arguments[0].dispatchEvent(new Event('change'));",
                        input,
                        value
                );


                wait.until(d ->
                        d.findElements(By.xpath("//li[@role='option']")).size() > 0
                );


                input.sendKeys(Keys.ENTER);

                return;

            } catch (StaleElementReferenceException ignored) {

            }
        }

        throw new RuntimeException("Alışkanlık adı girilemedi: " + value);
    }


    public void clickAlerjiPlus() {
        By plusBtn = By.xpath(
                "//h4[normalize-space()='Alerjiler']" +
                        "/ancestor::div[contains(@class,'flex')]" +
                        "//button[.//i[contains(@class,'hio-plus')]]"
        );

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(plusBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public void clickEkle() {
        By ekleBtn = By.xpath("//button[normalize-space()='Ekle']");
        wait.until(ExpectedConditions.elementToBeClickable(ekleBtn)).click();
    }

    public void selectAlerjiTuru(String tur) {
        By dropdown = By.xpath("//input[@placeholder='Seçiniz']");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(dropdown));
        input.click();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[normalize-space()='" + tur + "']")
                )
        );
        option.click();
    }

    public void selectAlerjiAdi(String value) {

        By comboInput = By.xpath(
                "//input[contains(@class,'e-combobox') and @role='combobox']"
        );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(comboInput)
        );
        input.click();

        input.sendKeys(value);

        try {
            Thread.sleep(700);
        } catch (InterruptedException ignored) {
        }
        WebElement refreshedInput = wait.until(
                ExpectedConditions.elementToBeClickable(comboInput)
        );

        refreshedInput.sendKeys(Keys.ENTER);
    }


    public boolean isAlerjiAdded(String alerji) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[normalize-space()='" + alerji + "']")
                )
        ).isDisplayed();
    }

    public void clickSoygecmisPlusButton() {

        By plusButton = By.xpath(
                "//h4[normalize-space()='Soygeçmiş']" +
                        "/ancestor::div[contains(@class,'flex')][1]" +
                        "//button"
        );

        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(plusButton)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", button);
    }

    public void selectSoygecmisKisi(String value) {

        By dropdown = By.xpath(
                "//input[contains(@class,'e-dropdownlist') and @placeholder='Seçiniz']"
        );

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(dropdown)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", input);


        By option = By.xpath(
                "//li[normalize-space()='" + value + "']"
        );

        WebElement li = wait.until(
                ExpectedConditions.elementToBeClickable(option)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", li);
    }

    public void clickAsiTakvimiArrow() {

        By arrowButton = By.xpath(
                "//p[normalize-space()='Aşı Takvimi']/following-sibling::button"
        );

        WebElement arrow = wait.until(
                ExpectedConditions.elementToBeClickable(arrowButton)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", arrow);
    }

    public boolean isAsiTakvimiDialogOpen() {

        By dialogTitle = By.id("dialog-5c950afc-e08e-4513-993c-9ce669a0125f_title");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(dialogTitle)
        ).isDisplayed();
    }

    public boolean isAsiRequiredWarningVisible() {
        By warning = By.xpath("//div[text()='Aşı seçilmelidir.']");

        return wait.until(ExpectedConditions.visibilityOfElementLocated(warning))
                .isDisplayed();
    }

    public void clickAsiKaydetButton() {
        By kaydet = By.xpath("//button[normalize-space()='Kaydet']");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(kaydet));
        btn.click();
    }

    public void clickAsiEkleButton() {
        By asiEkleBtn = By.xpath(
                "//button[contains(@class,'e-btn') and contains(.,'Aşı Ekle')]"
        );

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(asiEkleBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
    }

    public void selectDropdownByLabel(String labelText, String optionText) {
        By dropdownWrapper = By.xpath(
                "//label[normalize-space()='" + labelText + "']" +
                        "/following-sibling::*//span[contains(@class,'e-ddl')]"
        );

        WebElement wrapper = wait.until(
                ExpectedConditions.elementToBeClickable(dropdownWrapper)
        );

        wrapper.click();

        By option = By.xpath(
                "//li[normalize-space()='" + optionText + "']"
        );

        WebElement optionEl = wait.until(
                ExpectedConditions.elementToBeClickable(option)
        );

        optionEl.click();
    }

    public void verifyAsiSaved() {

        By successRow = By.xpath(
                "//tr[.//td[normalize-space()='BCG AŞISI']]" +
                        "[.//span[contains(@class,'his-check-circle')]]"
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(successRow));
    }

    public void clickKaydetButton() {
        By kaydetBtn = By.xpath("//button[normalize-space()='Kaydet']");
        wait.until(ExpectedConditions.elementToBeClickable(kaydetBtn)).click();
    }

    public void waitAppointmentPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='Finansal Dökümanlar']")
        ));

        System.out.println("✅ Randevu sayfası yüklendi (Finansal Dökümanlar göründü)");
    }

    public void clickEmptyServiceItemCard() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By emptyCard = By.xpath(
                "//p[normalize-space()='Servis Öğesi Bulunamadı.']/ancestor::div[contains(@class,'cursor-pointer')]"
        );

        WebElement card = wait.until(ExpectedConditions.elementToBeClickable(emptyCard));
        scrollIntoView(card);

        try {
            card.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(card);
        }

        System.out.println("✅ Servis Öğesi Bulunamadı kartına tıklandı");
    }

    public void searchAndSelectService(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        By searchInput = By.cssSelector("input[data-testid='admission-procedure-search']");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));

        input.clear();
        input.sendKeys(serviceName);

        By resultItem = By.xpath(
                "//p[@data-testid and normalize-space()='" + serviceName + "']"
        );

        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(resultItem));

        scrollIntoView(result);

        try {
            result.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(result);
        }

        System.out.println("✅ Hizmet seçildi → " + serviceName);
    }

    public boolean isServiceListedInGrid(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        By cellWithServiceName = By.xpath(
                "//td[@aria-colindex='2' and normalize-space()='" + serviceName + "']"
        );

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cellWithServiceName));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickSaveServiceItem() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By saveButton = By.xpath("//button[@type='submit' and normalize-space()='Kaydet']");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        scrollIntoView(btn);

        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(btn);
        }

        System.out.println("✅ Servis öğesi için Kaydet butonuna basıldı");
    }

    public void waitHizmetListesiVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By header = By.xpath("//th//div[normalize-space()='Hizmet Öğesi']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(header));

        System.out.println("✅ Hizmet Listesi tablosu açıldı");
    }

    public void verifyServiceListedInHizmetListesi(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By serviceRow = By.xpath(
                "//div[@title='Hizmet Öğesi']/ancestor::table//td//*[normalize-space()='" + serviceName + "']"
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(serviceRow));

        System.out.println("✅ Hizmet listesinde görünüyor → " + serviceName);
    }

    public void verifyPaymentAdded(BigDecimal expectedAmount) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String expectedText = formatTurkishAmount(expectedAmount);

        By priceCell = By.xpath(
                "//td[contains(@class,'e-rowcell')]//p[matches(normalize-space(),'.*" + expectedText + ".*')]"
        );


        WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(priceCell));

        Assert.assertTrue(
                "❌ Girilen tutar Fiyat kolonunda görünmüyor!",
                cell.getText().contains(expectedText)
        );

        System.out.println("✅ Fiyat kolonunda tutar görünüyor → " + expectedText);


    }

    private String formatTurkishAmount(BigDecimal amount) {
        return amount
                .setScale(2, RoundingMode.HALF_UP)
                .toString()
                .replace(".", ",");
    }

    public void clickAddPaymentButton() {
        waitFor(5000);
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit']//span[contains(@class,'e-plus')]")
        ));
        btn.click();
        waitFor(1000);
    }

    public void enterPaymentAmount(BigDecimal amount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input.e-numerictextbox")
        ));

        String value = amount.toPlainString();

        JavascriptExecutor js = (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].value = ''; " +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].value = arguments[1]; " +
                        "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));" +
                        "arguments[0].dispatchEvent(new Event('change', { bubbles: true }));",
                input,
                value.replace(".", ",")
        );

        System.out.println("✅ Ödeme tutarı girildi → " + value);
    }

    public BigDecimal getInvoiceTotalAmount() {
        WebElement amount = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='Toplam']/following-sibling::p")
        ));
        return parseTurkishAmount(amount.getText());
    }

    public void clickInvoiceAddButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[normalize-space()='Fatura']/following-sibling::div//button")
        ));

        try {
            btn.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();", btn
            );
        }


    }

    public BigDecimal parseTurkishAmount(String text) {
        if (text == null || text.isBlank())
            return BigDecimal.ZERO;

        String cleaned = text
                .replace("₺", "")
                .replace("TRY", "")
                .replaceAll("\\s", "")
                .replace(".", "")
                .replace(",", ".");

        return new BigDecimal(cleaned);
    }

    public void selectCreditCardPayment() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement creditCard = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[.//span[contains(@class,'his-credit-card')] and normalize-space()='Kredi Kartı']")
                )
        );

        scrollIntoView(creditCard);
        try {
            creditCard.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(creditCard);
        }

        System.out.println("✅ Ödeme yöntemi seçildi → Kredi Kartı");
    }

    public void selectCaschPayment() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement banknot = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[.//span[contains(@class,'his-banknotes')] and normalize-space()='Nakit']")
                )
        );

        scrollIntoView(banknot);
        try {
            banknot.click();
        } catch (ElementClickInterceptedException e) {
            jsClick(banknot);
        }

    }

    public void clickCreateInvoice() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Fatura Oluştur']")
        )).click();
        waitFor(1500);
    }

    public void clickGetPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Ödeme Al']")
        )).click();
        waitFor(1500);
    }

    public BigDecimal getUpdatedHizmetBedeli() {
        return getHizmetBedeli();
    }

    public void clickIndirimPlus() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[text()='İndirim']/following::button[1]")
        )).click();
    }

    public BigDecimal getHizmetBedeli() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[text()='Hizmet Bedeli']/following-sibling::p")
        )).getText();

        return new BigDecimal(
                text.replace("₺", "").trim().replace(".", "").replace(",", ".")
        );
    }


    public void clickFinansKarti() {

        By finansLink = By.xpath(
                "//a[normalize-space()='Finans' and contains(@href,'finance-card')]"
        );

        WebElement finans = wait.until(
                ExpectedConditions.elementToBeClickable(finansLink)
        );

        finans.click();
    }

    public void enterIndirimTutar(BigDecimal amount) {

        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[contains(@class,'e-numerictextbox')]")
        ));

        wait.until(ExpectedConditions.elementToBeClickable(input));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('change'));",
                input,
                amount.toPlainString());
        input.sendKeys(Keys.TAB);
    }

    public void selectIndirimTutarRadio() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[text()='Tutar']/ancestor::label")
        )).click();
    }

    public void assertTotalIsZero() {

        String totalText = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[text()='0,00 $']")
        )).getText();

        Assert.assertEquals(
                "Toplam tutar 0,00 $ değil!",
                "0,00 $",
                totalText
        );
    }

    public void clickDeleteTreatmentPlan() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(@class,'e-trash')]/ancestor::button")
        )).click();
    }

    public void searchAndSelectTreatmentPackage(String packageName) {

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Tedavi Paketi Ara']")
        ));
        input.click();
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(Keys.DELETE);
        input.sendKeys(packageName);

        By packageCard = By.xpath(
                "//p[normalize-space()='" + packageName + "']" +
                        "/ancestor::div[contains(@class,'cursor-pointer')]"
        );

        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(packageCard)
        );


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block:'center'});", card
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", card);
    }


    public void clickTedaviPlanlariPlus() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[contains(text(),'Tedavi Planları')]/ancestor::div[contains(@class,'justify-between')]//button[.//span[contains(@class,'hio-plus')]]")
        )).click();
    }

    public void clickTedaviPlanlariOkButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(
                        "//p[contains(text(),'Tedavi Planları')]" +
                                "/ancestor::div[contains(@class,'justify-between')]" +
                                "//span[contains(@class,'hio-arrow-rtl')]/ancestor::button"
                )
        )).click();
    }

    public void clickTedaviPlaniMoreButton(String planAdi) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(
                        "//p[normalize-space()='" + planAdi + "']" +
                                "/ancestor::tr" +
                                "//span[contains(@class,'e-caret')]/ancestor::button"
                )
        )).click();
    }

    public void clickMenuItemByText(String menuText) {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(text())='" + menuText + "']")
        )).click();
    }

    public void clickFaturaVeOdemeOkButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath(
                        "//p[contains(text(),'Fatura ve Ödeme')]" +
                                "/ancestor::div[contains(@class,'justify-between')]" +
                                "//span[contains(@class,'hio-arrow-rtl')]/ancestor::button"
                )
        )).click();
    }

    public void clickOdemeAlMenuItem() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(text())='Ödeme Al']")
        )).click();
    }

    public void clickInvoiceMoreButtonByPatient(String patientName) {

        WebElement panel = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='Fatura Listesi']/ancestor::div[contains(@class,'fixed') or contains(@class,'relative')]")
                )
        );


        WebElement caretButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//table[contains(@id,'content_table')]//tr[.//p[normalize-space()='" + patientName + "']]" +
                                        "//button[.//span[contains(@class,'e-caret')]]"
                        )
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", caretButton);
    }

    public void verifyPaymentStatus(String expectedStatusKeyword) {
        WebElement statusDiv = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'truncate') and contains(normalize-space(), '"
                                + expectedStatusKeyword + "')]")
                )
        );

        Assert.assertTrue(
                "Beklenen ödeme durumu: " + expectedStatusKeyword +
                        " fakat görünen: " + statusDiv.getText(),
                statusDiv.getText().contains(expectedStatusKeyword)
        );
    }

    public void confirmCancelPopup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[.//text()[contains(.,'Evet')]]")
        ));
        confirmButton.click();
    }


    public void clickCancelMenuItem() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space(text())='Fatura ve Ödemeleri İptal Et']")
        )).click();
    }

    public void closeCancelPopup() {


        WebElement closeBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//h2[normalize-space()='Fatura Listesi']" +
                                        "/following-sibling::button"
                        )
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closeBtn);

        System.out.println("✅ Fatura Listesi drawer kapatıldı");
    }

    public void assertPaymentStatusInTable(String expectedStatus) {

        WebElement statusCell = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//td[contains(@aria-colindex,'4')]//div[contains(@class,'rounded-md')]")
                )
        );

        String actual = statusCell.getText().trim();

        Assert.assertTrue(
                "Beklenen: " + expectedStatus + " fakat gorunen: " + actual,
                actual.contains(expectedStatus)
        );

        System.out.println("✅ Ödeme durumu doğrulandı → " + actual);
    }

    public void clickMoreButtonForService(String serviceName) {

        By moreButton = By.xpath(
                "//tr[.//p[normalize-space()='" + serviceName + "']]//button[contains(@class,'e-dropdown-btn')]"
        );

        WebElement more = wait.until(
                ExpectedConditions.elementToBeClickable(moreButton)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", more);
    }

    public void clickCancelServiceItem() {

        By cancelItem = By.xpath(
                "//*[normalize-space()='Servis Öğesini İptal Et']"
        );

        WebElement cancel = wait.until(
                ExpectedConditions.elementToBeClickable(cancelItem)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", cancel);
    }

    public void verifyServiceItemCancelled() {

        By successMessage = By.xpath(
                "//*[contains(normalize-space(),'iptal')]"
        );

        wait.until(ExpectedConditions.visibilityOfElementLocated(successMessage));
    }

    public void verifyServiceRowNotVisible(String serviceName) {

        By row = By.xpath(
                "//tr[.//p[normalize-space()='" + serviceName + "']]"
        );

        wait.until(ExpectedConditions.invisibilityOfElementLocated(row));
    }

    public void clickMoreButtonOnServiceRow() {

        By moreButton = By.xpath(
                "//tbody//button[contains(@class,'e-dropdown-btn')]"
        );

        WebElement more = wait.until(
                ExpectedConditions.elementToBeClickable(moreButton)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", more);
    }
    public void clickDefinitionsMenu() {

        By definitionsMenu = By.id("MenuItem_TreatmentService");

        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(definitionsMenu)
        );

        try {
            menu.click();
        } catch (Exception e) {
            jsClick(menu);
        }
    }
    public void verifyCustomDrugsPageLoaded() {

        By customDrugMenu = By.id("MenuItem_TreatmentService_CustomDrug");

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(customDrugMenu)
        );
    }
    public void searchDrugByName(String text) {

        By searchBox = By.xpath("//input[@placeholder='Ara']");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchBox)
        );

        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);
        waitFor(750);
    }
    public boolean verifyDrugNameFiltered(String expectedText) {

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//tbody//tr")
                )
        );

        if (rows.isEmpty()) {
            throw new RuntimeException("Liste bos geldi!");
        }

        for (WebElement row : rows) {
            String drugName = row
                    .findElement(By.cssSelector("td:nth-child(1)"))
                    .getText()
                    .trim();

            if (!drugName.contains(expectedText)) {
                return false;
            }
        }
        return true;
    }

    public boolean isDrugCreated(String expectedName) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[1][contains(normalize-space(),'" + expectedName + "')]")
        )).isDisplayed();
    }

    public void selectReceteTuru(String optionText) {

        By dropdown = By.xpath(
                "//label[normalize-space()='Reçete Türü']" +
                        "/following-sibling::*//span[contains(@class,'e-ddl')]"
        );

        WebElement ddl = wait.until(ExpectedConditions.elementToBeClickable(dropdown));
        ddl.click();
waitFor(300);
        By option = By.xpath("//li[normalize-space()='" + optionText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(option)).click();
        waitFor(700);
    }
    public void fillAd(String text) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[normalize-space()='Ad']/following::input[1]")
                )
        );
        input.sendKeys(text);
    }

    public void editAd(String text) {

        By adInput = By.xpath(
                "//label[normalize-space()='Ad']/following::input[1]"
        );

        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(adInput)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", input);

        try {
            input.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", input);
        }
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(Keys.DELETE);
        input.sendKeys(text);
    }


    public void fillBarkod(String barkod) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[normalize-space()='Barkod']/following::input[1]")
                )
        );
        input.sendKeys(barkod);
    }
    public void clickYeniEkle() {
        By yeniEkleBtn = By.xpath("//button[.//text()[normalize-space()='Yeni Ekle']]");
        wait.until(ExpectedConditions.elementToBeClickable(yeniEkleBtn)).click();
    }
    public boolean isValidationMessageVisible(String messageText) {

        By message = By.xpath(
                "//div[contains(@class,'validation-message') and normalize-space()='" + messageText + "']"
        );

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(message)
        ).isDisplayed();
    }
    public void clickEditOption() {

        By editOption = By.xpath(
                "//li[.//text()[normalize-space()='Düzenle']]"
        );

        WebElement edit = wait.until(
                ExpectedConditions.elementToBeClickable(editOption)
        );

        edit.click();
    }

    public void confirmAction() {

        By confirmButton = By.xpath(
                "//button[normalize-space()='Evet' or normalize-space()='Onayla']"
        );

        WebElement confirm = wait.until(
                ExpectedConditions.elementToBeClickable(confirmButton)
        );

        confirm.click();
    }
    public void clickPasifEtOption() {

        By pasifEtOption = By.xpath(
                "//li[.//text()[normalize-space()='Pasif Et']]"
        );

        WebElement pasifEt = wait.until(
                ExpectedConditions.elementToBeClickable(pasifEtOption)
        );

        pasifEt.click();
    }
    public void clickAktifEtOption() {

        By aktifEtOption = By.xpath(
                "//li[.//text()[normalize-space()='Aktif Et']]"
        );

        WebElement aktifEt = wait.until(
                ExpectedConditions.elementToBeClickable(aktifEtOption)
        );

        aktifEt.click();
    }

    public void clickThreeDotsForDrug(String text) {

        By caretButton = By.xpath(
                "//tr[td[contains(normalize-space(),'" + text + "')]]//button[contains(@class,'e-dropdown-btn')]"
        );

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(caretButton)
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", btn);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", btn);
    }

    public boolean verifyStatus(String expectedStatus) {

        List<WebElement> headers = driver.findElements(
                By.xpath("//th[.//span[@class='e-headertext']]")
        );

        int durumIndex = -1;

        for (int i = 0; i < headers.size(); i++) {
            String headerText = headers.get(i)
                    .findElement(By.cssSelector("span.e-headertext"))
                    .getText().trim();

            if (headerText.equalsIgnoreCase("Durum")) {
                durumIndex = i + 1;
                break;
            }
        }

        if (durumIndex == -1)
            throw new RuntimeException("Durum kolonu bulunamadı!");
        By durumCell = By.xpath("//tr[1]/td[" + durumIndex + "]//div");
        WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(durumCell));

        String cellText = cell.getText().trim();

        return cellText.equalsIgnoreCase(expectedStatus);
    }
    public void clearAndApplyDetailedFilterForDrugs() {

        By filterButton = By.xpath(
                "//button[.//span[contains(@class,'e-filter')]]"
        );

        WebElement filterBtn = wait.until(
                ExpectedConditions.elementToBeClickable(filterButton)
        );
        jsClick(filterBtn);
        By clearButton = By.xpath("//button[normalize-space()='Temizle']");
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(clearButton)
        );
        jsClick(clearBtn);
        By applyButton = By.xpath("//button[normalize-space()='Uygula']");
        WebElement applyBtn = wait.until(
                ExpectedConditions.elementToBeClickable(applyButton)
        );
        jsClick(applyBtn);
    }
    public void openExaminationRequiredFieldsPage() {

        By menuItem = By.id("MenuItem_TreatmentService_ExaminationRequirement");

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(menuItem)
        );

        jsClick(btn);
    }
    public void clickDeleteIconInVitalBulgular() {

        By deleteBtn = By.xpath(
                "//span[normalize-space()='Vital Bulgular']" +
                        "/ancestor::div[contains(@class,'flex flex-col')]" +
                        "//button[.//span[contains(@class,'e-trash')]]"
        );

        WebElement delete = wait.until(
                ExpectedConditions.elementToBeClickable(deleteBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", delete
        );
    }
    public void clickEditIconInVitalBulgular() {

        By editBtn = By.xpath(
                "//span[normalize-space()='Vital Bulgular']" +
                        "/ancestor::div[contains(@class,'flex flex-col')]" +
                        "//button[.//span[contains(@class,'hgo-education-pencil')]]"
        );

        WebElement edit = wait.until(
                ExpectedConditions.elementToBeClickable(editBtn)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", edit
        );
    }


}






