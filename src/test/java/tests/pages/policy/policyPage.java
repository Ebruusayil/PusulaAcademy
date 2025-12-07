package tests.pages.policy;

import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.time.Duration;
import java.util.List;

public class policyPage extends BasePage {

    public policyPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    WebDriverWait wait;

    public void goToPackagesPage() {
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By policyMenu = By.xpath("//p[normalize-space()='Poliçe']/ancestor::a");

        wait.until(ExpectedConditions.elementToBeClickable(policyMenu));
        click(policyMenu);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='Para Birimi']")));
    }

    public void verifyPackagesPageLoaded() {
        By currencyHeader = By.xpath("//span[normalize-space()='Para Birimi']");

        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(currencyHeader));

        if (!header.isDisplayed()) {
            throw new RuntimeException("Paketler sayfası yüklenmedi!");
        }
    }


    public void clickNewPolicy() {
        By yeniEkleBtn = By.xpath("//button[.//span[contains(@class,'e-plus')]]");
        wait.until(ExpectedConditions.elementToBeClickable(yeniEkleBtn)).click();
    }

    public void setDescription(String description) {
        WebElement descInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Açıklama']/following-sibling::div//input | //label[normalize-space()='Açıklama']/following-sibling::div//textarea")
        ));
        descInput.clear();
        descInput.sendKeys(description);
    }
    public void setDays(String days) {
        WebElement daysInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Süre (Gün)']/following::input[1]")));
        daysInput.clear();
        daysInput.sendKeys(days);
    }
    public void setPackageName(String name) {
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Ad']/following::input[1]")));
        nameInput.clear();
        nameInput.sendKeys(name);
    }


    public void selectServiceItem(String serviceName) {

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Servis Öğesi Ara']")));
        searchBox.click();
        searchBox.sendKeys(serviceName);

        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + serviceName + "']/ancestor::div[contains(@class,'cursor-pointer')]")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }


    public void clickKaydet() {
        By saveBtn = By.xpath("//button[normalize-space()='Kaydet']");
        wait.until(ExpectedConditions.elementToBeClickable(saveBtn)).click();
    }
    public void verifyPackageAdded(String packageName) {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(12));

            try {
                wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        By.xpath("//h2[normalize-space()='Yeni Ekle']")));
            } catch (Exception ignored) {
                System.out.println("Uyarı: Modal zaten kapalı olabilir.");
            }

            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//th//span[normalize-space()='Ad']")));

            By addedPackage = By.xpath("//td[normalize-space()='" + packageName + "']");

            try {
                WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(addedPackage));
                if (!row.isDisplayed()) {
                    throw new AssertionError("Paket listede görünmüyor!");
                }
            } catch (Exception e) {
                throw new AssertionError("Paket bulunamadı: " + packageName);
            }

            System.out.println("✔ Paket başarıyla eklendi: " + packageName);
        }
    public void searchAndVerify(String keyword) {

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Ara']")
        ));
        searchBox.clear();
        searchBox.sendKeys(keyword);
        searchBox.sendKeys(Keys.TAB);
        waitFor(1000);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[contains(@class,'e-rowcell')]")
        ));

        WebElement firstCell = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[1]/td[1]")
        ));
        String actualText = firstCell.getText().trim();

        if (!actualText.equalsIgnoreCase(keyword)) {
            throw new AssertionError("Arama sonucu yanlış! Beklenen: " + keyword + " - Gelen: " + actualText);
        }
    }
    public void clickEditOnPackage(String packageName) {

            wait = new WebDriverWait(driver, Duration.ofSeconds(15));

            String rowXpath = "//tr[.//td[normalize-space()='" + packageName + "']]";
            By dotsBtn = By.xpath(rowXpath + "//button[contains(@class,'e-dropdown-btn')]");

            WebElement threeDots = wait.until(ExpectedConditions.elementToBeClickable(dotsBtn));
            threeDots.click();

            By dropdownContainer = By.xpath("//div[contains(@class,'e-dropdown-popup') and contains(@style,'display: block')]");
            wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownContainer));

        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Düzenle']")
        ));

            WebElement edit = wait.until(ExpectedConditions.elementToBeClickable(editButton));
            edit.click();
        }

    public void clickDeleteOnPackage(String packageName) {

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        String rowXpath = "//tr[.//td[normalize-space()='" + packageName + "']]";
        By dotsBtn = By.xpath(rowXpath + "//button[contains(@class,'e-dropdown-btn')]");

        WebElement threeDots = wait.until(ExpectedConditions.elementToBeClickable(dotsBtn));
        threeDots.click();

        By dropdownContainer = By.xpath("//div[contains(@class,'e-dropdown-popup') and contains(@style,'display: block')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(dropdownContainer));

        WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Sil']")
        ));

        WebElement delete = wait.until(ExpectedConditions.elementToBeClickable(deleteButton));
        delete.click();
    }
    public void verifyPackageUpdated(String packageName) {

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String rowXpath = "//tr[.//td[normalize-space()='" + packageName + "']]";
        WebElement currencyCell = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath(rowXpath + "/td[2]")
        ));

        if (!currencyCell.getText().contains("USD")) {
            throw new AssertionError("Para birimi USD olarak güncellenmemiş!");
        }

        try {
            WebElement descCell = driver.findElement(By.xpath(rowXpath + "//td[contains(.,'Açıklama düzenlendi')]"));
            if (!descCell.isDisplayed()) {
                throw new AssertionError("Açıklama güncellenmemiş!");
            }
        } catch (Exception e) {
            System.out.println("Açıklama tabloda gösterilmiyor, bu normal olabilir.");
        }

        System.out.println("✔ Paket başarıyla güncellendi: " + packageName);
    }
    public void editPackageDetails() {

        WebElement descriptionArea = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Açıklama']/following::textarea[1]")
        ));
        descriptionArea.clear();
        descriptionArea.sendKeys("Açıklama düzenlendi");

        selectCurrency("USD");

    }


    public void selectCurrency(String option) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement formGroup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Para Birimi']/parent::div[contains(@class,'e-form-group')]")
        ));

        WebElement arrow = formGroup.findElement(
                By.xpath(".//span[contains(@class,'e-input-group-icon') and contains(@class,'e-ddl-icon')]")
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", arrow);
        }

        WebElement optionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[normalize-space()='" + option + "']"))
        );

        try {
            optionElement.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", optionElement);
        }

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]")
        ));

        WebElement input = formGroup.findElement(By.xpath(".//input[contains(@class,'e-dropdownlist')]"));
        String selectedValue = input.getAttribute("value");

        if (!selectedValue.equals(option))
            throw new AssertionError("Dropdown '" + option + "' değerini seçmedi! Bulunan: " + selectedValue);

        System.out.println("Para birimi seçildi: " + selectedValue);
    }

    public void verifyPackageDeleted(String packageName) {
     waitFor(1500);
        List<WebElement> rows = driver.findElements(
                By.xpath("//td[normalize-space()='" + packageName + "']")
        );
        if (!rows.isEmpty()) {
            throw new AssertionError("Paket silinemedi! Hâlâ listede görünüyor: " + packageName);
        }
        System.out.println("✔ Paket başarıyla silindi ve listede bulunmuyor: " + packageName);
    }
    public void clickDeleteConfirmYes() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Evet']")
        ));
        yesBtn.click();
    }
    public void verifyPackageNotAdded(String packageName) {
        waitFor(300);
        List<WebElement> items = driver.findElements(
                By.xpath("//td[normalize-space()='" + packageName + "']")
        );

        if (!items.isEmpty()) {
            throw new AssertionError("HATA: İptal'e basıldı ama paket yine de eklendi → " + packageName);
        }

        System.out.println("✔ Paket eklenmedi, test başarılı: " + packageName);
    }
    public void clickCancel() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='İptal']")
        ));
        cancelBtn.click();
    }

    public void clickDeleteServiceItem() {
        WebElement deleteButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(@class,'e-trash')]")
        ));

        try {
            deleteButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteButton);
        }
    }
    public void verifyServiceItemInsidePopup(String expectedItem) {

        WebElement popup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'e-popup') and contains(@style,'display: block')]")
        ));

        List<WebElement> items = popup.findElements(
                By.xpath(".//td//div[contains(@class,'flex') and contains(@class,'items-center')]")
        );

        boolean found = false;

        for (WebElement item : items) {
            String text = item.getText().trim();
            System.out.println("Popup hücresi: " + text);

            if (text.equalsIgnoreCase(expectedItem)) {
                found = true;
                break;
            }
        }

        if (!found) {
            throw new AssertionError("Servis öğesi popup içinde bulunamadı! Beklenen: " + expectedItem);
        }

        System.out.println("✔ Popup içinde servis öğesi bulundu: " + expectedItem);
    }
    public void selectPageSize(String size) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dropdownArrow = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'e-pagerdropdown')]//span[contains(@class,'e-ddl-icon')]")
        ));
        dropdownArrow.click();

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='" + size + "']")
        ));
        option.click();
    }

    public void openDetailedFilter() {
        WebElement filterBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[.//span[contains(@class,'e-filter')]]")
        ));
        filterBtn.click();
    }

    public void enterMaxPrice(String value) {
        WebElement maxPrice = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(),'Max. Fiyat')]/following::input[1]")
        ));

        maxPrice.clear();
        maxPrice.sendKeys(value);
    }

    public void applyFilter() {
        WebElement applyButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Uygula']")
        ));

        try {
            applyButton.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", applyButton);
        }

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//div[contains(@class,'e-dialog')]")
        ));

        System.out.println("Filtre uygulandı");
    }

    public void verifyAllAmountsAreUnder(int maxValue) {

        waitFor(1500);

        int columnIndex = -1;
        List<WebElement> headers = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//table/thead/tr/th")
                )
        );

        for (int i = 0; i < headers.size(); i++) {
            if (headers.get(i).getText().trim().equalsIgnoreCase("Tutar")) {
                columnIndex = i + 1;
                break;
            }
        }

        if (columnIndex == -1)
            throw new AssertionError("Tutar sütunu bulunamadı!");

        List<WebElement> amountCells = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.xpath("//table/tbody/tr/td[" + columnIndex + "]")
                )
        );

        for (WebElement cell : amountCells) {

            String raw = cell.getText().trim();

            if (raw.isEmpty()) continue;
            raw = raw.replace("₺", "").replace("$", "").trim();
            raw = raw.replace(".", "");
            raw = raw.replace(",", ".");

            double value = Double.parseDouble(raw);

            if (value > maxValue) {
                throw new AssertionError("Tutar filtresi hatalı! Bulunan değer: " + value);
            }
        }

        System.out.println("Tüm tutar değerleri " + maxValue + " altında.");
    }
}


