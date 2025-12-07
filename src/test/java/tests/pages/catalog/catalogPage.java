package tests.pages.catalog;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.time.Duration;
import java.util.List;

public class catalogPage  extends BasePage {
    public catalogPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void goToCatalogModule() {

        WebElement catalogButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[normalize-space()='Katalog']/ancestor::a")
        ));
        catalogButton.click();
        waitFor(1000);
    }

    public void verifyCatalogPageLoaded() {

        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='Servis Türü']")
        ));

        if (!header.isDisplayed()) {
            throw new AssertionError("Katalog sayfası yüklenmedi!");
        }

        System.out.println("Katalog sayfası başarıyla yüklendi.");
    }

    public void clickNewCategoryTypeButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By yeniEkleBtn = By.xpath("//button[normalize-space()='Yeni Ekle']");

        WebElement btn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(yeniEkleBtn)
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
        } catch (Exception e) {
            clickElement(btn);
        }


        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[contains(@id,'textbox')]")
        ));
    }

    public void enterCategoryTypeName(String name) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Adı']/following::input[1]")
        ));
        input.clear();
        input.sendKeys(name);
    }

    public void selectServiceType(String option) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement formGroup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Servis Türü']/parent::div[contains(@class,'e-form-group')]")
        ));
        WebElement arrow = formGroup.findElement(
                By.xpath(".//span[contains(@class,'e-input-group-icon') and contains(@class,'e-ddl-icon')]")
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
        } catch (Exception e) {
            clickElement(arrow);
        }

        WebElement optionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[normalize-space()='" + option + "']"))
        );

        try {
waitFor(1300);
            optionElement.click();
        } catch (Exception e) {
            clickElement(optionElement);
        }

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]")
        ));

        WebElement input = formGroup.findElement(By.xpath(".//input[contains(@class,'e-dropdownlist')]"));
        String selectedValue = input.getAttribute("value");

        if (!selectedValue.equals(option))
            throw new AssertionError("Servis Türü '" + option + "' olarak seçilmedi! Bulunan: " + selectedValue);

        System.out.println("Servis Türü seçildi: " + selectedValue);
    }

    public void enterDescription(String description) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(),'Açıklama')]/following::input[1]")
        ));
        input.clear();
        input.sendKeys(description);
    }

    public void saveCategoryType() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(),'Kaydet')]")
        ));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        clickElement(btn);
        waitFor(1500);
    }

    public void verifyCategoryTypeCreated(String expectedName) {
        waitFor(1500);
        WebElement cell = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[normalize-space()='" + expectedName + "']")
        ));
        if (!cell.isDisplayed())
            throw new AssertionError("Category not found in list: " + expectedName);
    }
    public void verifyCategoryExistsInList(String categoryName) {
        waitFor(3500);
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + categoryName + "']")
        ));

        if (!result.isDisplayed()) {
            throw new AssertionError("Kategori listede bulunamadı: " + categoryName);
        }

        System.out.println("Kategori başarıyla listede bulundu: " + categoryName);
    }

    public void goToCategoryPage() {
        WebElement kategoriMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Kategori' and contains(@href,'category-list')]")
        ));

        clickElement(kategoriMenu);
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.e-treecolumn-container")
        ));

    }
    public void verifyRequiredFieldMessage(String expectedMessage) {
        WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='validation-message' and normalize-space()='" + expectedMessage + "']")));

        if (!message.isDisplayed()) {
            throw new AssertionError("Zorunlu alan uyarısı görüntülenmedi: " + expectedMessage);
        }

        System.out.println("Zorunlu alan doğrulandı: " + expectedMessage);
    }
    public void verifyPageCount(int pageSize) {
        waitFor(300);
        int expected = calculateExpectedPageCount(pageSize);
        int actual = getTotalPageCountFromUI();

        if (expected != actual) {
            throw new AssertionError("Sayfa sayısı yanlış! Beklenen: "
                    + expected + " Bulunan: " + actual);
        }

        System.out.println("Sayfa sayısı doğru: " + actual);
    }
    public int calculateExpectedPageCount(int pageSize) {
        int totalItems = getTotalItemCount();
        return (int) Math.ceil((double) totalItems / pageSize);
    }
    public int getTotalPageCountFromUI() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'sayfanın')]")
        ));

        String text = element.getText();
        String totalPage = text.split("sayfanın")[0].trim();

        return Integer.parseInt(totalPage);
    }
    public int getTotalItemCount() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(text(),'öğe')]")
        ));

        String text = element.getText();

        String items = text.substring(text.indexOf("(") + 1, text.indexOf("öğe")).trim();
        return Integer.parseInt(items);
    }
    public void selectPageSize(int size) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(@class,'e-ddl') and contains(@class,'e-input-group')]")
        ));
        clickElement(dropdown);

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='" + size + "']")
        ));
        clickElement(option);
    }
    public String getFirstRowName() {
        WebElement firstCell = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("(//table//tr[contains(@class,'e-row')]//td)[1]")
        ));
        return firstCell.getText().trim();
    }
    public void searchCategoryByName(String text) {
        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Ara']")
        ));

        searchInput.clear();
        searchInput.sendKeys(text);
        searchInput.sendKeys(Keys.TAB);

        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.xpath("//table//tr[contains(@class,'e-row')]"), 0
        ));
    }
    public void deleteFirstRow() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[contains(@class,'e-row')]")
        ));

        WebElement actionBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//tr[contains(@class,'e-row')]//button[contains(@class,'e-dropdown-btn')])[1]")
        ));
        clickElement(actionBtn);

        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[.//span[contains(@class,'e-trash')]]")
        ));
        deleteBtn.click();

        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Evet']")
        ));
        clickElement(yesBtn);

        wait.until(ExpectedConditions.invisibilityOf(yesBtn));
    }

    public void editFirstRow() {

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[contains(@class,'e-row')]")
        ));

        WebElement actionBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("(//tr[contains(@class,'e-row')]//button[contains(@class,'e-dropdown-btn')])[1]")
        ));
        clickElement(actionBtn);

        WebElement editBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[.//span[contains(@class,'e-edit')]]")
        ));
        editBtn.click();

    }

    public void verifyNoRecordsMessage() {

        WebElement emptyMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Gösterilecek kayıt yok')]")
        ));

        Assert.assertTrue(emptyMessage.isDisplayed());
    }

    public void verifyEditRecordsMessage() {

        WebElement emptyMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'Test Açıklama Düzenlendi')]")
        ));

        Assert.assertTrue(emptyMessage.isDisplayed());
    }
    public void editDescription(String text) {
        WebElement descriptionInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[contains(text(),'Açıklama')]/following::input[1]")
        ));
        descriptionInput.clear();
        descriptionInput.sendKeys(text);
    }
    public void addSubCategory(String kategoriAdi, String altKategoriAdi) {

        WebElement kategoriRow = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + kategoriAdi + "']/ancestor::tr")));


        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", kategoriRow);


        WebElement dots = kategoriRow.findElement(
                By.xpath(".//button[contains(@id,'sfdropdownbutton')]"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", dots);


        WebElement ekleButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[contains(@class,'e-item') and .//span[contains(@class,'e-plus')]]")
                )
        );

        waitFor(1500);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", ekleButton);
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class,'e-dialog')]//input[@id='update-name']")
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", input);

        input.click();
        input.clear();
        input.sendKeys(altKategoriAdi);

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Kaydet']")));
        saveBtn.click();
    }

    public void clickEditForSubCategory(String subCategoryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + subCategoryName + "']/ancestor::tr")
        ));

        WebElement dotsButton = row.findElement(By.xpath(".//button[contains(@id,'sfdropdownbutton')]"));

        wait.until(ExpectedConditions.elementToBeClickable(dotsButton)).click();

        By editLocator = By.xpath("//*[text()='Düzenle' or contains(text(),'Düzenle')]");

        WebElement editBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(editLocator));


        try {
            wait.until(ExpectedConditions.elementToBeClickable(editBtn)).click();
        } catch (Exception e) {

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", editBtn);
        }
    }
    public boolean isCategoryUpdated(String updatedName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[text()='" + updatedName + "']")
            ));

            return true;
        } catch (Exception e) {
            return false;
        }
    }
    public void waitForPopupToClose() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//*[contains(@class,'modal') or contains(@class,'dialog')]")
        ));
    }
    public void clickSave() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='Kaydet' or contains(text(),'Kaydet')]")
        ));

        try {
            saveBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
        }
    }
    public void updateCategoryName(String newName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("update-name")
        ));

        input.clear();
        input.sendKeys(newName);
    }

    public void clickDeleteForSubCategory(String subCategoryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + subCategoryName + "']/ancestor::tr")
        ));

        WebElement dotsButton = row.findElement(By.xpath(".//button[contains(@id,'sfdropdownbutton')]"));
        wait.until(ExpectedConditions.elementToBeClickable(dotsButton)).click();
        By editLocator = By.xpath("//*[text()='Sil' or contains(text(),'Sil')]");
        WebElement deleteBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(editLocator));

        try {
            wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", deleteBtn);
        }
    }
    public void clickYesBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='Evet' or contains(text(),'Evet')]")
        ));

        try {
            yesBtn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesBtn);
        }
        waitFor(3400);
    }
    public boolean isCategoryDeleted(String categoryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//p[normalize-space()='" + categoryName + "']")
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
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

    public void clickLeftCategory(String categoryName) {
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[normalize-space()='" + categoryName + "']/ancestor::tr")
        ));

       row.click();
    }
    public void clickDeleteAction() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='Sil' or contains(text(),'Sil')]")
        ));

        deleteBtn.click();

    }
    public void clickServiceFromSearchResults(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement result = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//p[@title='" + serviceName + "']")
        ));
        result.click();
    }

    public void searchAndSelectServiceItem(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//input[@placeholder='Servis Öğesi Ara']")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", input);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", input);

        try {
            input.clear();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].value='';", input);
        }


        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);

    }
    public void goToServicesPage() {
        WebElement kategoriMenu = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Hizmetler' and contains(@href,'catalogue-service/procedures')]")
        ));
        clickElement(kategoriMenu);
waitFor(500);
    }

    public boolean isSearchResultCorrect(String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        List<WebElement> nameCells = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(
                By.xpath("//td[@aria-colindex='7']")
        ));


        if (nameCells.isEmpty()) {
            return false;
        }


        for (WebElement cell : nameCells) {
            if (!cell.getText().toLowerCase().contains(expectedText.toLowerCase())) {
                return false;
            }
        }
        return true;
    }
    public boolean isServiceNameFilteredCorrectly(String expectedText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[@aria-colindex='7']//div")
        ));


        List<WebElement> statusCells = driver.findElements(
                By.xpath("//td[@aria-colindex='7']//div")
        );

        if (statusCells.isEmpty()) {
            System.out.println("Durum hücresi bulunamadı!");
            return false;
        }


        for (WebElement cell : statusCells) {
            String text = cell.getText().trim();
            System.out.println("Bulunan durum: " + text);

            if (!text.contains(expectedText)) {
                System.out.println("Hatalı satır → " + text);
                return false;
            }
        }

        return true;
    }

    public void selectFromServiceItemDropdown(String label, String option) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement formGroup = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='" + label + "']/parent::div[contains(@class,'e-form-group')]")
        ));

        WebElement arrow = formGroup.findElement(
                By.xpath(".//span[contains(@class,'e-input-group-icon') and contains(@class,'e-ddl-icon')]")
        );

        try {
            wait.until(ExpectedConditions.elementToBeClickable(arrow)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", arrow);
        }

        WebElement optionElement = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='" + option + "']")
        ));

        try {
            optionElement.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", optionElement);
        }}
    public void clickDetailedFilterButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By filterBtn = By.cssSelector("button[data-testid='detailed-filter-button']");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(filterBtn));

        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }
    public void clickApplyFilterButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By applyBtn = By.xpath("//button[contains(.,'Uygula')]");

        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(applyBtn));

        try {
            btn.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }
    public boolean isRequiredWarningsVisible() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {}
        List<WebElement> warnings = driver.findElements(
                By.xpath("//*[contains(text(),'Bu alan gereklidir')]")
        );

        return warnings.size() > 0;


    }
    public void writeServiceName(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Adı']/following::input[1]")
        ));

        input.clear();
        input.sendKeys(text);
    }
    public void clickSaveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        By saveBtn = By.xpath("//button[contains(.,'Kaydet')]");

        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(saveBtn));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        try { Thread.sleep(700); } catch (Exception ignored) {}
    }

    public void clickAddNewButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By addNewBtn = By.xpath("//button[contains(.,'Yeni Ekle')]");

        for (int i = 0; i < 3; i++) {
            try {
                WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addNewBtn));
                button.click();
                return;
            }
            catch (StaleElementReferenceException e) {
                System.out.println("Stale hatası → tekrar deneniyor...");

            }
            catch (Exception e) {

                try {
                    WebElement button = wait.until(ExpectedConditions.presenceOfElementLocated(addNewBtn));
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
                    return;
                } catch (Exception ignored) {}
            }
        }

        throw new RuntimeException("Yeni Ekle butonuna tıklanamadı!");
    }
    public boolean isServiceCreatedAndListed(String expectedName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));


        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table[contains(@class,'e-grid')]//tbody/tr[1]/td[@aria-colindex='2']")
        ));


        List<WebElement> nameCells = driver.findElements(
                By.xpath("//table[contains(@class,'e-grid')]//tbody/tr/td[@aria-colindex='2']")
        );

        if (nameCells.isEmpty()) {
            System.out.println("Adı kolonunda hiç satır yok!");
            return false;
        }

        for (WebElement cell : nameCells) {
            String text = cell.getText().trim();
            System.out.println("Bulunan: " + text);

            if (!text.equalsIgnoreCase(expectedName)) {
                System.out.println("Eşleşmeyen satır → " + text);
                return false;
            }
        }

        return true;
    }


    public void changePageSizeTo100() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement ddlWrapper = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(@class,'e-ddl') and contains(@class,'e-control-wrapper')]")
        ));


        WebElement arrow = ddlWrapper.findElement(By.xpath(".//span[contains(@class,'e-ddl-icon')]"));

        try {
            arrow.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", arrow);
        }

        WebElement option100 = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='100']")
        ));


        try {
            option100.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option100);
        }

        try { Thread.sleep(1000); } catch (Exception ignored) {}
    }
    public void searchServiceByName(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("search-input")
        ));

        searchBox.clear();
        searchBox.sendKeys(text);
        searchBox.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(300);
        } catch (InterruptedException ignored) {}
    }
    public void clickServiceActionsToPassive(String serviceName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[td[contains(normalize-space(),'" + serviceName + "')]]")
        ));

        WebElement dotsButton = row.findElement(By.xpath(".//button[contains(@id,'sfdropdownbutton')]"));
        wait.until(ExpectedConditions.elementToBeClickable(dotsButton)).click();
        waitFor(3400);
    }

    public void clickPassiveBtn() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement passiveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[text()='Pasif Et' or contains(text(),'Pasif Et')]")
        ));

        passiveBtn.click();
waitFor(2000);
    }

}
