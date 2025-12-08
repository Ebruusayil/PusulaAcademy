package tests.pages.appointment;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class appointmentPage extends BasePage {
    public appointmentPage(WebDriver driver) {
        super(driver);
    }

    By menuRandevu = By.xpath("//a[contains(@href,'appointment-service/appointments')]");
    By menuTanimlar = By.id("MenuItem_AppointmentService");

    public void goToAppointmentModule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement randevu = wait.until(ExpectedConditions.elementToBeClickable(menuRandevu));
        randevu.click();
        waitFor(700);
        System.out.println("➡️ Randevu modülüne tıklandı");
    }

    public void goToDefinitions() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement tanimlar = wait.until(ExpectedConditions.elementToBeClickable(menuTanimlar));
        tanimlar.click();
        waitFor(700);
        System.out.println("➡️ Tanımlar modülüne tıklandı");
    }

    public boolean isAppointmentPageOpened() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            By locator = By.xpath("//span[@class='e-tbar-btn-text' and normalize-space()='Gündem']");
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDefinitionsPageOpened() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            By locator = By.xpath("//h2[normalize-space()='Tanımlar']");
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void selectDropdownByLabel(String label, String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By arrowLocator = By.xpath(
                "//label[normalize-space()='" + label + "']/following::span[contains(@class,'e-input-group-icon')][1]"
        );
        WebElement arrow = wait.until(ExpectedConditions.elementToBeClickable(arrowLocator));
        arrow.click();

        waitFor(500);
        waitFor(500);
        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        waitFor(500);
        option.click();

        System.out.println(label + " seçildi → " + value);
        waitFor(500);
    }

    public void fillName(String ad) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By inputLocator = By.xpath("//label[normalize-space()='Ad']/following::input[1]");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));
        input.clear();
        input.sendKeys(ad);

        System.out.println("Ad alanına yazıldı → " + ad);
        waitFor(500);
    }

    public boolean isSuccessToastVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            By toast = By.xpath("//*[contains(@class,'toast') or contains(text(),'başarı')]");
            WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(toast));
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickSaveAppointmentType() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By kaydetBtn = By.xpath("//button[contains(text(),'Kaydet')]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(kaydetBtn));
        btn.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("💾 Kaydet butonuna basıldı");
    }

    public void clickAddNewAppointmentType() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By yeniEkleBtn = By.xpath("//button[.//span[contains(@class,'e-plus')]]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(yeniEkleBtn));
        btn.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public boolean isRecordPresentInTable(String ad) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            By rowLocator = By.xpath("//table//tr[td[1][normalize-space()='" + ad + "']]");
            WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));

            return row.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickClear() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By temizleBtn = By.xpath("//button[contains(text(),'Temizle')]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(temizleBtn));
        btn.click();
        waitFor(500);
    }

    public void clickDetailFilterButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By detailFilterBtn = By.xpath("//button[span[contains(@class,'e-filter')]]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(detailFilterBtn));
        btn.click();
    }

    public void clickUygula() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By uygulaBtn = By.xpath("//button[contains(text(),'Uygula')]");

        waitFor(500);
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(uygulaBtn));
        btn.click();

        waitFor(1500);
    }

    public boolean isColorFilteredCorrectly(String expectedRenk) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By renkCellsLocator = By.xpath("//td[@aria-colindex='3']");
        List<WebElement> renkCells = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(renkCellsLocator));

        if (renkCells.isEmpty()) {
            return false;
        }

        for (WebElement cell : renkCells) {
            String cellText = cell.getText().trim();

            System.out.println("Bulunan Renk: " + cellText);

            if (!cellText.equalsIgnoreCase(expectedRenk)) {
                System.out.println("❌ Hatalı satır → " + cellText);
                return false;
            }
        }

        return true;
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

    public void selectEditOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By editOption = By.xpath("//li[normalize-space()='Düzenle']");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(editOption));
        el.click();
    }

    public void selectDeleteOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By editOption = By.xpath("//li[normalize-space()='Sil']");
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(editOption));
        el.click();
    }

    public boolean isAppointmetTypeInList(String name) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By nameCell = By.xpath("//tr/td[1][contains(normalize-space(),'" + name + "')]");
waitFor(820);
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(nameCell));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickAppointmetTypeActions(String personelName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        By rowLocator = By.xpath("//tr[td[normalize-space()='" + personelName + "']]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));

        By dotsBtnLocator = By.xpath(".//button[contains(@id,'sfdropdownbutton')]");
        WebElement dotsBtn = row.findElement(dotsBtnLocator);

        wait.until(ExpectedConditions.elementToBeClickable(dotsBtn)).click();

    }

    public boolean isRowStatus(String name, String expectedStatus) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By rowLocator = By.xpath("//tr[td[@aria-colindex='1' and normalize-space()='" + name + "']]");
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(rowLocator));

        WebElement durumCell = row.findElement(By.xpath("./td[@aria-colindex='4']"));

        String actual = durumCell.getText().trim();
        System.out.println("Beklenen Durum: " + expectedStatus);
        System.out.println("Gerçek Durum: " + actual);

        return actual.equalsIgnoreCase(expectedStatus);
    }

    public void searchInAppointment(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By searchLocator = By.xpath("//input[@placeholder='Ara']");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchLocator));

        input.clear();
        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);

        System.out.println("Arama kutusuna yazıldı → " + text);
    }

    public boolean isSearchResultVisible(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By cellLocator = By.xpath("//td[contains(normalize-space(),'" + text + "')]");
        try {
            WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(cellLocator));
            return cell.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void fillNameEdit(String ad) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By inputLocator = By.xpath("//label[normalize-space()='Ad']/following::input[contains(@class,'e-textbox')][1]");

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(inputLocator));

        input.click();
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.DELETE);

        input.sendKeys(ad);

        System.out.println("Düzenleme ekranında Ad alanı güncellendi → " + ad);

        waitFor(500);
    }

    public void clickCancel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By cancelBtn = By.xpath("//button[normalize-space()='İptal']");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        btn.click();

        System.out.println("İptal butonuna tıklandı");
        waitFor(500);
    }

    public boolean isAppointmentRulesPageOpened() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/appointment-service/appointment-rules"));
        return driver.getCurrentUrl().equals("https://testapp.biklinik.com/appointment-service/appointment-rules");
    }

    public void goToAppointmentRules() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By rulesMenu = By.xpath("//a[contains(@href,'appointment-rules')]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(rulesMenu));
        btn.click();

        System.out.println("➡️ Kurallar menüsüne tıklandı");
    }

    public void clickAddNewRule() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By AddNewRuleBtn = By.xpath("//button[contains(.,'Yeni Ekle')]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(AddNewRuleBtn));
        btn.click();

    }

    public void setMinimumYas(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By minYasLocator = By.xpath("//label[normalize-space()='Minimum Yaş']/following::input[@role='spinbutton'][1]");
        WebElement minInput = wait.until(ExpectedConditions.elementToBeClickable(minYasLocator));

        minInput.click();
        minInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        minInput.sendKeys(value);

        System.out.println("Minimum Yaş → " + value);
        waitFor(300);
    }

    public void setMaximumYas(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By maxYasLocator = By.xpath("//label[normalize-space()='Maksimum Yaş']/following::input[@role='spinbutton'][1]");
        WebElement maxInput = wait.until(ExpectedConditions.elementToBeClickable(maxYasLocator));

        maxInput.click();
        maxInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        maxInput.sendKeys(value);

        System.out.println("Maksimum Yaş → " + value);
        waitFor(300);
    }

    public void selectRuleDepartman(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath(
                "//label[normalize-space()='Departman']/ancestor::div[contains(@class,'e-form-group')]//div[contains(@class,'e-multi-select-wrapper')]"
        );

        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();
        waitFor(400);

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.e-list-parent")));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[contains(@class,'e-list-parent')]//li")));

        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));

        waitFor(600);
        option.click();

        System.out.println("Departman seçildi → " + value);
        waitFor(400);
    }

    public void fillAciklama(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By descLocator = By.xpath("//label[normalize-space()='Açıklama']/following::input[1]");
        WebElement desc = wait.until(ExpectedConditions.elementToBeClickable(descLocator));

        desc.clear();
        desc.sendKeys(text);

        System.out.println("Açıklama yazıldı → " + text);
        waitFor(300);

    }

    public void fillEditAciklama(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By descLocator = By.xpath("//label[normalize-space()='Açıklama']/following::input[1]");
        WebElement desc = wait.until(ExpectedConditions.elementToBeClickable(descLocator));

        desc.click();
        desc.sendKeys(Keys.CONTROL, "a");
        desc.sendKeys(Keys.DELETE);
        desc.sendKeys(text);

        System.out.println("Açıklama güncellendi → " + text);
        waitFor(300);
    }


    public boolean isRulePresentInTable(String expectedTip) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By cellsLocator = By.xpath("//td[@aria-colindex='1']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(cellsLocator));

        List<WebElement> cells = driver.findElements(cellsLocator);

        System.out.println("Tabloda kontrol edilen Tip değerleri:");

        for (WebElement cell : cells) {
            String text = cell.getText().trim();
            System.out.println(" - " + text);

            if (text.equalsIgnoreCase(expectedTip)) {
                return true;
            }
        }
        return false;
    }

    public void selectRuleType(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By wrapperLocator = By.xpath("//label[normalize-space()='Randevu Kural Türü']/following::input[1]");
        WebElement wrapper = wait.until(ExpectedConditions.elementToBeClickable(wrapperLocator));
        wrapper.click();
        waitFor(300);

        By panelLocator = By.cssSelector("ul.e-list-parent");
        wait.until(ExpectedConditions.visibilityOfElementLocated(panelLocator));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[contains(@class,'e-list-parent')]//li")));

        By optionLocator = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();

        System.out.println("Randevu Kural Türü seçildi → " + value);
        waitFor(300);
    }

    public boolean isTipInList(String tip) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        List<WebElement> tipCells = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(
                        By.xpath("//td[@aria-colindex='1']")
                )
        );

        for (WebElement cell : tipCells) {
            if (cell.getText().trim().equalsIgnoreCase(tip)) {
                return true;
            }
        }

        return false;
    }

    public boolean isToastMessageVisible(String title, String message) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            WebElement titleEl = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".e-toast-title")
            ));
            WebElement msgEl = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".e-toast-content")
            ));

            return titleEl.getText().trim().equals(title)
                    && msgEl.getText().trim().contains(message);

        } catch (TimeoutException e) {
            return false;
        }
    }

    public void verifyReportsPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By header = By.xpath("//h2[normalize-space()='Raporlar']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(header));
    }

    public void goToReportsPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By reportsMenu = By.xpath("//a[@id='MenuItem_AppointmentService' and @href='appointment-service/appointment-list']");

        WebElement menuItem = wait.until(ExpectedConditions.elementToBeClickable(reportsMenu));
        menuItem.click();

        System.out.println("➡️ Raporlar menüsüne tıklandı");
        waitFor(500);
    }

    public void selectDurum(String value) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


        By wrapper = By.xpath("//input[@placeholder='Durum']/ancestor::div[contains(@class,'e-multi-select-wrapper')]");
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(wrapper));
        dropdown.click();
        waitFor(300);

        By panel = By.cssSelector("ul.e-list-parent");
        wait.until(ExpectedConditions.visibilityOfElementLocated(panel));

        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//ul[contains(@class,'e-list-parent')]//li")));

        By option = By.xpath("//li[normalize-space()='" + value + "']");
        WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(option));
        optionElement.click();
        waitFor(500);

        System.out.println("Durum seçildi → " + value);
        By column = By.xpath("//th[.//span[normalize-space()='Hasta Bilgileri']]");
        WebElement col = wait.until(ExpectedConditions.elementToBeClickable(column));

        col.click();
        waitFor(300);

    }
    public void scrollTableRight() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement tableContainer = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.cssSelector("div.e-gridcontent")
                )
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollLeft = arguments[0].scrollWidth",
                tableContainer
        );
    }


    public void verifyDurumColumn(String expected) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
waitFor(700);
        scrollTableRight();

        By durumCellsLocator = By.xpath("//td[@aria-colindex='7']//div");

        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(durumCellsLocator));

        List<WebElement> durumCells = driver.findElements(durumCellsLocator);

        if (durumCells.isEmpty()) {
            throw new AssertionError("Durum kolonu boş! Kontrol edilecek satır yok.");
        }

        for (WebElement cell : durumCells) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center', inline:'center'})",
                    cell
            );

            String text = cell.getText().trim();
            System.out.println("Bulunan Durum: " + text);

            if (!text.equals(expected)) {
                throw new AssertionError("Beklenen: " + expected + " fakat bulunan: " + text);
            }
        }

        System.out.println("✔ Durum kolonu başarıyla doğrulandı → " + expected);
    }

    public boolean areAllDatesInCurrentMonth() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By dateCells = By.xpath("//td[@aria-colindex='4']");
        List<WebElement> cells = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(dateCells));

        LocalDate now = LocalDate.now();
        int currentMonth = now.getMonthValue();
        int currentYear = now.getYear();

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d.M.yyyy");

        for (WebElement cell : cells) {
            String text = cell.getText().trim();
            System.out.println("⏱ Tarih bulundu: " + text);

            if (text.isEmpty()) continue;

            LocalDate d;
            try {
                d = LocalDate.parse(text.split(" ")[0], formatter);
            } catch (Exception e) {
                System.out.println("⚠ Tarih parse edilemedi: " + text);
                return false;
            }

            if (d.getMonthValue() != currentMonth || d.getYear() != currentYear) {
                System.out.println("❌ Hatalı tarih: " + d);
                return false;
            }
        }

        return true;
    }

    public void selectDateRange(String optionText) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement icon = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.cssSelector("span.e-input-group-icon.e-range-icon.e-icons")
        ));

        Actions actions = new Actions(driver);
        actions.moveToElement(icon).click().perform();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]")
        ));
    }

    By detailedFilterButton =
            By.cssSelector("button .e-filter");



    By applyButton =
            By.xpath("//button[normalize-space()='Uygula']");


    By patientNameCells =
            By.xpath("//td[@aria-colindex='1']");



    public void openDetailedFilter() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(detailedFilterButton));
        btn.click();
    }



    public void enterPatientName(String name) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//label[normalize-space()='Hasta Adı']/following::input[1]")
                )
        );
        input.clear();
        input.sendKeys(name);
    }



    public void applyDetailedFilter() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(applyButton));
        btn.click();
    }


    public boolean isPatientNameFilteredCorrectly(String expectedName) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(patientNameCells));

        List<WebElement> names = driver.findElements(patientNameCells);

        for (WebElement name : names) {
            if (!name.getText().toUpperCase().contains(expectedName.toUpperCase())) {
                return false;
            }
        }
        return true;
    }

    public boolean isPatientExistInList(String expectedName) {
        List<WebElement> patientCells = driver.findElements(
                By.xpath("//td[@aria-colindex='1']")
        );

        for (WebElement cell : patientCells) {
            String text = cell.getText().toUpperCase();
            if (text.contains(expectedName.toUpperCase())) {
                return true;
            }
        }
        return false;
    }

    public void searchByText(String text) {
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[@placeholder='Arama']")
                )
        );
        searchInput.clear();
        searchInput.sendKeys(text);
    }

    public void clickSummaryReport() {
        WebElement summaryReportBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("MenuItem_AppointmentService_AppointmentManagement_AppointmentSummaryReport")
                )
        );
        summaryReportBtn.click();
    }

    public void verifySummaryReportOpened() {
        wait.until(ExpectedConditions.urlContains("appointment-summary-report"));
    }

    public void openDateRangePreset() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dateInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input.e-daterangepicker")
                )
        );

        dateInput.click();
        waitFor(300);

        dateInput.sendKeys(Keys.ALT, Keys.ARROW_DOWN);

    }

    public void selectDatePreset(String presetText) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement preset = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[normalize-space()='" + presetText + "']")
                )
        );

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", preset);

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].click();", preset);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    public void expandAndValidateDateRange() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        WebElement expandIcon = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//div[contains(@class,'e-pivotcell-container')]//div[contains(@class,'e-expand')]")
                )
        );

        js.executeScript("arguments[0].click();", expandIcon);

        wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class,'e-headertext') and contains(text(),'.')]")
        ));

        List<WebElement> headers = driver.findElements(
                By.xpath("//div[contains(@class,'e-headertext')]")
        );

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        List<LocalDate> dates = new ArrayList<>();

        for (WebElement header : headers) {
            String text = header.getText().trim();
            if (text.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                dates.add(LocalDate.parse(text, formatter));
            }
        }

        if (dates.isEmpty()) {
            throw new AssertionError("Tabloda tarih bulunamadı!");
        }


        LocalDate now = LocalDate.now();
        int currentMonth = now.getMonthValue();
        int currentYear = now.getYear();

        List<WebElement> headers2 = driver.findElements(
                By.xpath("//th//div[contains(@class,'e-cellvalue')]")
        );

        boolean dateFound = false;

        for (WebElement header : headers2) {
            String text = header.getText().trim();

            if (!text.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                continue;
            }

            dateFound = true;

            LocalDate date = LocalDate.parse(text, formatter);

            if (date.getMonthValue() != currentMonth || date.getYear() != currentYear) {
                throw new AssertionError("Bu aya ait olmayan tarih bulundu: " + date);
            }

            if (date.getDayOfMonth() < 1) {
                throw new AssertionError("Geçersiz gün bulundu: " + date);
            }
        }

        if (!dateFound) {
            throw new AssertionError("Tabloda tarih kolonu bulunamadı!");
        }
    }
    public void clickFilterButton() {
        WebElement filterButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid='filter-button']")
        ));
        filterButton.click();
    }

    private final By filterOpenBtn   = By.xpath("/html/body/main/section/div[1]/div/div[1]/div/button[1]");
    private final By sourcesField    = By.xpath("/html/body/main/section/div[1]/div/div[2]/div/div[1]/div/div[3]/div/div");
    private final By sourcesCloseOne = By.xpath("/html/body/main/section/div[1]/div/div[2]/div/div[1]/div/div[3]/div/div/span[3]");
    private final By acceptFilterBtn = By.xpath("/html/body/main/section/div[1]/div/div[2]/div/div[1]/div/div[4]/button[2]");
    private final By anyChipClose = By.cssSelector("div[id*='div'][class*='chips'], .e-chips .e-chips-close, .e-chip .e-chip-close, span.e-chips-close");

    private By doctorOption(String name){
        String n = name.trim();
        return By.xpath("//li[normalize-space()='"+n+"'] | //li//span[normalize-space()='"+n+"']/ancestor::li[1]");
    }
    public void openFilterPanel(){
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(filterOpenBtn));
        scrollIntoView(btn);
        try { btn.click(); } catch (ElementClickInterceptedException e){ jsClick(btn); }
        waitFor(400);
        By branchDropdown = By.xpath("/html/body/main/section/div[1]/div/div[2]/div/div[1]/div/div[1]/span");
        By branchOption = By.xpath("//li[normalize-space()='Altındağ']");

        WebElement branch = wait.until(ExpectedConditions.elementToBeClickable(branchDropdown));
        scrollIntoView(branch);
        try { branch.click(); } catch (ElementClickInterceptedException e) { jsClick(branch); }

        WebElement branchOpt = wait.until(ExpectedConditions.elementToBeClickable(branchOption));
        scrollIntoView(branchOpt);
        try { branchOpt.click(); } catch (Exception e) { jsClick(branchOpt); }
        waitFor(400);
    }

    public void clearDoctorFilterTokens() {
        waitFor(300);

        wait.until(ExpectedConditions.visibilityOfElementLocated(sourcesField));
        new Actions(driver).moveToElement(driver.findElement(sourcesField)).perform();
        waitFor(300);

        boolean found;
        int safety = 0;
        do {
            found = false;
            List<WebElement> chips = driver.findElements(anyChipClose);

            for (WebElement chip : chips) {
                try {
                    if (chip.isDisplayed()) {
                        scrollIntoView(chip);
                        try {
                            chip.click();
                        } catch (Exception e) {
                            jsClick(chip);
                        }
                        waitFor(200);
                        found = true;
                        break;
                    }
                } catch (StaleElementReferenceException ignored) {}
            }
            safety++;
        } while (found && safety < 20);

        System.out.println("Doktor filtreleri temizlendi.");
    }

    public void selectDoctorAndApply(String doctorName) {
        WebElement field = wait.until(ExpectedConditions.elementToBeClickable(sourcesField));
        scrollIntoView(field);

        try { field.click(); } catch (ElementClickInterceptedException e){ jsClick(field); }
        waitFor(600);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("ul[role='listbox'], .e-popup-open")));
        waitFor(600);
        List<WebElement> options = driver.findElements(By.xpath("//li[starts-with(normalize-space(.),'DERYA KAAN')]"));

        if (options.isEmpty()) {
            throw new NoSuchElementException("Hiç doktor seçeneği bulunamadı!");
        }
        WebElement lastOpt = options.get(options.size() - 1);
        scrollIntoView(lastOpt);
        try { lastOpt.click(); } catch (Exception ex) { jsClick(lastOpt); }
    }
    public void clickAcceptButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement acceptBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("button[data-testid='accept-button']")
                )
        );
        acceptBtn.click();
    }

    public void clickTargetSlot() {
        By slotLocator = By.xpath("/html/body/main/section/div[1]/div/div[2]/div/div[1]/div[4]/div/table/tbody/tr[2]/td[2]/div/table/tbody/tr[18]/td");

        WebElement cell = wait.until(ExpectedConditions.presenceOfElementLocated(slotLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", cell);

        try {
            new org.openqa.selenium.interactions.Actions(driver)
                    .moveToElement(cell)
                    .pause(java.time.Duration.ofMillis(200))
                    .click()
                    .perform();
            System.out.println("Slot başarıyla Actions ile tıklandı.");
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cell);
            System.out.println("Slot JS ile tıklandı (fallback).");
        }

        try { Thread.sleep(100); } catch (InterruptedException ignored) {}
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

        System.out.println("✅ Departman seçildi → " + value);
    }
    private final By toastContainer = By.cssSelector(
            "#toast_default, " +
                    "#toast_default_container, " +
                    "div.e-toast-container[id^='toast'], " +
                    ".e-toast.e-toast-container"
    );

    private WebElement waitToastContainerVisible(int sec) {
        return new WebDriverWait(driver, Duration.ofSeconds(sec))
                .until(ExpectedConditions.visibilityOfElementLocated(toastContainer));
    }

    private String extractText(WebElement el) {
        try {
            String t = el.getText();
            if (t != null && !t.trim().isEmpty()) return t.trim();
        } catch (Exception ignored) {}

        try {
            String jsText = (String) ((JavascriptExecutor) driver)
                    .executeScript("return (arguments[0] && arguments[0].innerText) ? arguments[0].innerText.trim() : '';", el);
            return jsText == null ? "" : jsText.trim();
        } catch (Exception ignored) {}
        return "";
    }

    public String waitToastTextFromContainer(int timeoutSec) {
        WebElement cont = waitToastContainerVisible(timeoutSec);
        long end = System.currentTimeMillis() + timeoutSec * 1000L;
        try {
            WebElement msg = cont.findElement(By.cssSelector(".e-toast-message, .toast-success, .alert-success"));
            String t = extractText(msg);
            if (!t.isBlank()) return t;
        } catch (Exception ignored) {}

        String text = extractText(cont);
        while (text.isBlank() && System.currentTimeMillis() < end) {
            try { Thread.sleep(200); } catch (InterruptedException ignored) {}
            text = extractText(cont);
        }
        return text;
    }
    public void selectPatientFromList(String patientName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement patientItem = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath(
                                "//div[starts-with(@data-testid,'patient-item')]//p[normalize-space()='"
                                        + patientName + "']"
                        )
                )
        );

        patientItem.click();
    }
    public void searchPatient(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("input[data-testid='appointment-patient-search']")
                )
        );

        searchInput.clear();
        searchInput.sendKeys(text);
        searchInput.sendKeys(Keys.ENTER);
    }
    public void enterPastDateIntoAppointmentDate() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String yesterday = LocalDate.now()
                .minusDays(1)
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy"));

        By dateInputLocator = By.id("appointment-date");


        wait.until(ExpectedConditions.elementToBeClickable(dateInputLocator)).click();

        WebElement dateInput = wait.until(ExpectedConditions.presenceOfElementLocated(dateInputLocator));


        dateInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        dateInput.sendKeys(Keys.DELETE);
        dateInput.sendKeys(yesterday);

        dateInput.sendKeys(Keys.TAB);
    }
    public void verifyValidationMessage(String expectedMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement validationMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'validation-message') and normalize-space()='"
                                + expectedMessage + "']")
                )
        );

        Assert.assertTrue("Validation mesajı görüntülenmedi!",
                validationMessage.isDisplayed());
    }
    public void clickSaveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By saveBtn = By.cssSelector("button[data-testid='save-button']");

        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(saveBtn));
        button.click();
    }
    public void enterAppointmentNote(String note) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By noteLocator = By.id("appointment-note");

        WebElement noteInput = wait.until(ExpectedConditions.elementToBeClickable(noteLocator));
        noteInput.click();
        noteInput.clear();
        noteInput.sendKeys(note);
    }

    private final By btnCheckInText    = By.xpath("//button[normalize-space()='Check-in' or normalize-space()='Check In']");
    private final By btnAdmissionText  = By.xpath("//button[normalize-space()='Admission']");
    private final By btnSilText        = By.xpath("//button[normalize-space()='Sil']");
    private final By btnDuzenleText    = By.xpath("//button[normalize-space()='Düzenle']");
    private final By anyDrawerLike     = By.xpath("//*[contains(@class,'drawer') or contains(@class,'dialog') or contains(@class,'modal') or contains(@class,'sidebar') or @role='dialog']");
    private By apptCardWrapperByName(String patientName) {
        return By.xpath(
                "//span[normalize-space()='" + patientName + "']" +
                        "/ancestor::div[contains(@class,'e-appointment-details')]"
        );
    }

    public void openAppointmentCard(String patientName) {

        WebElement card = wait.until(
                ExpectedConditions.elementToBeClickable(
                        apptCardWrapperByName(patientName)
                )
        );

        scrollIntoView(card);
        safeClick(card);

        wait.until(driver ->
                !driver.findElements(btnCheckInText).isEmpty()
                        || !driver.findElements(btnAdmissionText).isEmpty()
                        || !driver.findElements(btnSilText).isEmpty()
                        || !driver.findElements(btnDuzenleText).isEmpty()
                        || !driver.findElements(anyDrawerLike).isEmpty()
        );
    }

    public void clickCheckInButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By checkInBtn = By.cssSelector("button[data-testid='status-button']");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(checkInBtn));
        btn.click();
    }
    public int getGeldiCount() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By geldiCountLocator = By.xpath(
                "//span[normalize-space()='Geldi']/ancestor::*[@data-testid][1]//span[contains(@data-testid,'status-count')]"
        );


        List<WebElement> direct = driver.findElements(geldiCountLocator);
        if (!direct.isEmpty() && direct.get(0).isDisplayed()) {
            return Integer.parseInt(direct.get(0).getText().trim());
        }


        By overflowBtn = By.cssSelector("div[id='_nav'][role='button']");
        if (!driver.findElements(overflowBtn).isEmpty()) {
            WebElement overflow = wait.until(ExpectedConditions.elementToBeClickable(overflowBtn));
            overflow.click();
        }


        WebElement popupCount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(geldiCountLocator)
        );

        return Integer.parseInt(popupCount.getText().trim());
    }


    private java.time.LocalDateTime clampToBusinessHours(java.time.LocalDateTime dt){
        java.time.LocalTime start = java.time.LocalTime.of(8, 0);
        java.time.LocalTime end   = java.time.LocalTime.of(18, 0);

        java.time.LocalDate d = dt.toLocalDate();
        java.time.LocalTime t = dt.toLocalTime();

        if (t.isBefore(start)) {
            t = start;
        } else if (!t.isBefore(end)) {
            d = d.plusDays(1);
            t = start;
        }
        return java.time.LocalDateTime.of(d, t);
    }

    public void waitGeldiCountChanged(int oldCount) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(driver -> {
            int newCount = getGeldiCount();
            return newCount != oldCount;
        });
    }
    private final By dateInput    = By.xpath("//*[@id='appointment-date']");
    private final By timeInput    = By.xpath("//*[@id='start-time']");
    public void fillDateTimeAndDurationForNow() {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        int m = now.getMinute();
        int rounded = ((m + 4) / 5) * 5;

        if (rounded >= 60) {
            now = now.plusHours(1).withMinute(0).withSecond(0).withNano(0);
        } else {
            now = now.withMinute(rounded).withSecond(0).withNano(0);
        }

        java.time.LocalDateTime slot = clampToBusinessHours(now);

        if (!isDateInputToday(dateInput)) {
            setDateSmart(dateInput, slot.toLocalDate());
        }

        setTimeSmart(timeInput, slot.toLocalTime());

        waitFor(150);
    }

    private boolean isDateInputToday(By locator){
        try {
            var el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            String v = el.getAttribute("value");
            if (v == null || v.isBlank()) return false;

            java.time.LocalDate today = java.time.LocalDate.now();

            if (v.matches("\\d{4}-\\d{2}-\\d{2}")) {
                return java.time.LocalDate.parse(v).isEqual(today);
            }

            if (v.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                var fmt = java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy");
                return java.time.LocalDate.parse(v, fmt).isEqual(today);
            }

            java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d{4})").matcher(v);
            if (m.find()) {
                int y = Integer.parseInt(m.group(1));
                return y == today.getYear();
            }
        } catch (Exception ignored) {}
        return false;
    }

    private void setDateSmart(By locator, java.time.LocalDate date){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);

        String vDate = date.toString();
        String tDate = date.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy"));


        String type = "";
        try { type = el.getAttribute("type"); } catch (Exception ignored) {}
        String valueToWrite = "date".equalsIgnoreCase(type) ? vDate : tDate;

        String jsSetValue = ""
                + "var el=arguments[0], val=arguments[1];"
                + "var proto=Object.getPrototypeOf(el);"
                + "var desc=Object.getOwnPropertyDescriptor(proto,'value');"
                + "if(desc && desc.set){desc.set.call(el,val);} else {el.value=val;}"
                + "el.dispatchEvent(new Event('input',{bubbles:true}));"
                + "el.dispatchEvent(new Event('change',{bubbles:true}));";

        try {
            ((JavascriptExecutor)driver).executeScript(jsSetValue, el, valueToWrite);
            Thread.sleep(120);
        } catch (InterruptedException ignored) {}

        String got = el.getAttribute("value");
        if (!isYearValid(got)) {

            String alt = valueToWrite.equals(vDate) ? tDate : vDate;
            ((JavascriptExecutor)driver).executeScript(jsSetValue, el, alt);
            try { Thread.sleep(120);} catch (InterruptedException ignored) {}
            got = el.getAttribute("value");
        }

        if (!isYearValid(got)) {
            try {
                el.click();
                By[] todayBtns = new By[]{
                        By.xpath("//*[normalize-space()='Bugün' or normalize-space()='Today']"),
                        By.cssSelector(".e-today, .datepicker-today, button[aria-label*='Bugün'], button[aria-label*='Today']")
                };
                for (By b : todayBtns) {
                    var btns = driver.findElements(b);
                    if (!btns.isEmpty() && btns.get(0).isDisplayed()) {
                        btns.get(0).click();
                        Thread.sleep(120);
                        break;
                    }
                }
            } catch (Exception ignored) {}
        }
    }

    private boolean isYearValid(String value){
        if (value == null || value.isEmpty()) return false;
        try {
            int year = -1;
            if (value.matches("\\d{4}-\\d{2}-\\d{2}")) {
                year = Integer.parseInt(value.substring(0,4));
            } else if (value.matches("\\d{2}\\.\\d{2}\\.\\d{4}")) {
                year = Integer.parseInt(value.substring(6,10));
            } else {
                java.util.regex.Matcher m = java.util.regex.Pattern.compile("(\\d{4})").matcher(value);
                if (m.find()) year = Integer.parseInt(m.group(1));
            }
            return year >= 1900;
        } catch (Exception e) {
            return false;
        }
    }

    private void setTimeSmart(By locator, java.time.LocalTime time){
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        ((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView({block:'center'});", el);

        String hhmm = time.format(java.time.format.DateTimeFormatter.ofPattern("HH:mm"));
        String type = ""; try { type = el.getAttribute("type"); } catch (Exception ignored) {}

        try {
            if ("time".equalsIgnoreCase(type)) {
                ((JavascriptExecutor)driver).executeScript(
                        "arguments[0].value = arguments[1];" +
                                "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));" +
                                "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                        el, hhmm
                );
            } else {
                el.click();
                try { el.clear(); } catch (Exception ignored) {}
                el.sendKeys(Keys.chord(Keys.CONTROL,"a"), Keys.DELETE);
                el.sendKeys(hhmm);
                el.sendKeys(Keys.TAB);
            }
            Thread.sleep(120);

            String v = el.getAttribute("value");
            if (v == null || !v.startsWith(hhmm)) throw new RuntimeException("time mismatch");
        } catch (Exception e) {
            ((JavascriptExecutor)driver).executeScript(
                    "arguments[0].value = arguments[1];" +
                            "arguments[0].dispatchEvent(new Event('input',{bubbles:true}));" +
                            "arguments[0].dispatchEvent(new Event('change',{bubbles:true}));",
                    el, hhmm
            );
            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
        }
    }
    public void clickAdmissionSimple(){
        waitFor(1000);
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("button[data-testid='status-button']")));
        scrollIntoView(btn);
        try { btn.click(); } catch (ElementClickInterceptedException e) { jsClick(btn); }
    }

    public void clickFinanceCardSimple(){
        waitFor(1000);
        WebElement financeBtnLocator = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
                "//button[@data-testid='status-button' and normalize-space()='Finans Kartı']"
        )));
        scrollIntoView(financeBtnLocator);
        try { financeBtnLocator.click(); } catch (ElementClickInterceptedException e) { jsClick(financeBtnLocator); }
    }

    public void saveAdmissionSimple(){
        waitFor(1000);
        WebElement save = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='submit' and (normalize-space()='Kaydet' or contains(@class,'e-primary'))]")));
        scrollIntoView(save);
        try { save.click(); } catch (ElementClickInterceptedException e) { jsClick(save); }
        waitFor(2000);
    }
    public void waitAppointmentPageLoaded() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='Finansal Dökümanlar']")
        ));

        System.out.println("✅ Randevu sayfası yüklendi (Finansal Dökümanlar göründü)");
    }
    public void clickKaydet() {
        By kaydetBtn = By.xpath("//button[normalize-space()='Kaydet']");

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(kaydetBtn)
        );

        jsClick(btn);
    }
    public void enterEtkinlikAciklama(String text) {
        By aciklama = By.id("repeating-description");

        WebElement textarea = wait.until(
                ExpectedConditions.visibilityOfElementLocated(aciklama)
        );

        textarea.click();
        textarea.sendKeys(text);
        textarea.sendKeys(Keys.TAB);

    }
    public void clickEtkinlikTab() {
        By etkinlikTab = By.xpath(
                "//div[contains(@class,'e-tab-text') and normalize-space()='Etkinlik']"
        );

        WebElement tab = wait.until(
                ExpectedConditions.elementToBeClickable(etkinlikTab)
        );

        jsClick(tab);
    }
    public void deleteEventAndConfirm() {
        By deleteBtn = By.cssSelector(
                "button[data-testid='closing-event-delete-button']"
        );

        WebElement deleteButton = wait.until(
                ExpectedConditions.elementToBeClickable(deleteBtn)
        );

        jsClick(deleteButton);
        By confirmDialog = By.xpath(
                "//div[contains(@class,'e-dialog') and not(contains(@style,'display: none'))]"
        );

        WebElement dialog = wait.until(
                ExpectedConditions.visibilityOfElementLocated(confirmDialog)
        );

        By confirmBtn = By.xpath(
                ".//button[.//text()[normalize-space()='Sil'] or normalize-space()='Tamam']"
        );

        WebElement confirmButton = dialog.findElement(confirmBtn);

        jsClick(confirmButton);

        wait.until(
                ExpectedConditions.invisibilityOf(dialog)
        );
    }


}





