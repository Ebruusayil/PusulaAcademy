package tests.pages.Admission;

import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import tests.pages.BasePage;

import java.time.Duration;
import java.util.List;
import java.util.Locale;

public class AdmissionPage extends BasePage {

    private By admissionModuleCard =
            By.xpath("/html/body/main/section/div[1]/div/div/div/div[2]/div/div/a[2]");

    private String patientSearchUrlPart = "/admission-service/patient-search";

    private By patientSearchHeader =
            By.xpath("//*[@id=\"Grid_header_table\"]/thead/tr/th[1]/div[1]/span");

    private By detailedFilterButton = By.cssSelector("[data-testid='detailed-filter-button']");

    private By detailedSearchModal =
            By.xpath("//*[contains(@id,'dialog-') and contains(@id,'_title')]");

    private By tcInputInModal =
            By.xpath("//input[contains(@id,'mask-') and (@role='textbox' or @type='text')]");

    private By nameInputInModal =
            By.xpath(
                    "//label[contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZİ','abcdefghijklmnopqrstuvwxyzı'),'ad') or " +
                            "contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZİ','abcdefghijklmnopqrstuvwxyzı'),'isim') or " +
                            "contains(translate(.,'ABCDEFGHIJKLMNOPQRSTUVWXYZİ','abcdefghijklmnopqrstuvwxyzı'),'name')]" +
                            "/following::input[1]" +
                            " | " +
                            "//input[contains(@placeholder,'Ad') or contains(@placeholder,'İsim') or " +
                            "contains(@placeholder,'Name') or contains(@name,'name') or contains(@id,'name')]"
            );

    private By applyFilterButton =
            By.xpath("//button[contains(.,'Uygula') or contains(.,'Apply') or contains(@class,'btn-primary')]");
    private By clearFilterButton      = By.xpath("//button[normalize-space()='Temizle']");

    private By resultRows =
            By.xpath("//table//tbody/tr");

    private By noResultText =
            By.xpath("//*[contains(.,'Kayıt bulunamadı') or contains(.,'Sonuç bulunamadı') or contains(.,'Gösterilecek kayıt yok')]");
    private By newPatientButton = By.xpath("//button[@data-testid='patient-add-new']");
    private By patientRegistrationTitle =
            By.xpath("//span[contains(text(),'Kayıt')]");

    private By visitListDetailedSearchPanelTitle =
             By.xpath("//*[contains(text(),'Detaylı Arama')]");


    By visitListDetailedSearchCloseButton =
            By.cssSelector("button.e-dlg-closeicon-btn");
    @FindBy(xpath = "//label[contains(text(),'Şube')]/following::span[contains(@class,'e-ddl')][1]")
    WebElement branchDropdown;


    public AdmissionPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void goToAdmissionModule() {
        click(admissionModuleCard);
        wait.until(driver -> driver.getCurrentUrl().contains(patientSearchUrlPart));
    }

    public boolean isOnPatientSearchPage() {
        return driver.getCurrentUrl().contains(patientSearchUrlPart);
    }

    public boolean isPatientSearchDisplayed() {
        return isOnPatientSearchPage() || isDisplayed(patientSearchHeader);
    }

    public void openDetailedSearchPanel() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(detailedFilterButton));
        btn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(detailedSearchModal));
    }

    public void setTcInDetailedSearch(String tc) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(tcInputInModal));
        type(tcInputInModal, tc);
    }

    public void setNameInDetailedSearch(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInputInModal));
        type(nameInputInModal, name);
    }

    public void applyDetailedSearch() {
        click(applyFilterButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(detailedSearchModal));
    }
    public void clearFiltersInDetailedSearch() {
        click(clearFilterButton);
    }

    public void searchPatientByTc(String tc) {
        openDetailedSearchPanel();
        clearFiltersInDetailedSearch();
        waitFor(700);

        setTcInDetailedSearch(tc);
        applyDetailedSearch();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(resultRows),
                ExpectedConditions.visibilityOfElementLocated(noResultText)
        ));
    }

    public void searchPatientByName(String name) {
        openDetailedSearchPanel();
        clearFiltersInDetailedSearch();
        waitFor(700);

        setNameInDetailedSearch(name);
        applyDetailedSearch();
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(resultRows),
                ExpectedConditions.visibilityOfElementLocated(noResultText)
        ));
    }


    private By getTagOptionLocator(String tagText) {
        return By.xpath("//li[.//span[normalize-space()='" + tagText + "'] or normalize-space()='" + tagText + "']");
    }
    private By tagsDropdown =
            By.xpath("//label[contains(.,'Etiketler')]/following::*[contains(@class,'e-multiselect')][1]");
    private By tagsListContainer      =
            By.xpath("//ul[@role='listbox' or contains(@class,'e-list-parent')]");


    public void selectTagInDetailedSearch(String tagText) {

        By dropdownWrapper = By.xpath(
                "//label[normalize-space()='Etiketler']" +
                        "/following-sibling::div//div[contains(@class,'e-multi-select-wrapper')]"
        );

        WebElement wrapper = wait.until(
                ExpectedConditions.elementToBeClickable(dropdownWrapper)
        );

        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", wrapper
        );

        By popupList = By.xpath("//ul[contains(@class,'e-list-parent')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(popupList));

        By option = By.xpath(
                "//li[.//span[normalize-space()='" + tagText + "']]"
        );

        WebElement tag = wait.until(
                ExpectedConditions.visibilityOfElementLocated(option)
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", tag
        );
    }


    public void searchPatientByTag(String tagText) {

        openDetailedSearchPanel();
        waitFor(700);
        clearFiltersInDetailedSearch();
        selectTagInDetailedSearch(tagText);
        applyDetailedSearch();
    }

    public boolean isPatientVisibleInResults(String text) {
        List<WebElement> rows = driver.findElements(resultRows);
        for (WebElement row : rows) {
            if (row.getText().contains(text)) return true;
        }
        return false;
    }
    public boolean isFirstResultTcEquals(String tc) {
        List<WebElement> rows = driver.findElements(resultRows);
        if (rows.isEmpty()) return false;
        return rows.get(0).getText().contains(tc);
    }


    public boolean isAnyResultNameContains(String name) {
        List<WebElement> rows = driver.findElements(resultRows);
        if (rows.isEmpty()) return false;

        String lowerName = name.toLowerCase();

        for (WebElement row : rows) {
            String rowText = row.getText().toLowerCase();
            if (rowText.contains(lowerName)) {
                return true;
            }
        }
        return false;
    }
    public boolean isAnyResultContainsTag(String tagText) {
        List<WebElement> rows = driver.findElements(resultRows);
        if (rows.isEmpty()) return false;

        String lower = tagText.toLowerCase();
        for (WebElement row : rows) {
            if (row.getText().toLowerCase().contains(lower)) {
                return true;
            }
        }
        return false;
    }



    public boolean isNoResultShown() {
        return isDisplayed(noResultText);
    }


    public void openNewPatientForm() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(newPatientButton));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        wait.until(ExpectedConditions.visibilityOfElementLocated(patientRegistrationTitle));

        scrollIntoView(patientRegistrationTitle);

        try { Thread.sleep(1000); } catch (InterruptedException ignored) {}
    }


    public boolean isPatientRegistrationFormDisplayed() {
        return isDisplayed(patientRegistrationTitle);

    }

    public void fillNewPatientForm(String tcNo,
                                   String ad,
                                   String soyad,
                                   String dogumTarihi,
                                   String cinsiyet,
                                   String telefon,
                                   String email) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("admission-sidebar__registration-form")
        ));

        WebElement tcField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[normalize-space()='Kimlik Numarası']]//input[@aria-label='maskedinput']")
                )
        );
        tcField.click();
        tcField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        tcField.sendKeys(tcNo);

        WebElement firstNameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[contains(normalize-space(),'Ad')]]//input")
                )
        );
        firstNameField.click();
        firstNameField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        firstNameField.sendKeys(ad);

        WebElement lastNameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[contains(normalize-space(),'Soyad')]]//input")
                )
        );
        lastNameField.click();
        lastNameField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        lastNameField.sendKeys(soyad);

        WebElement birthDateField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[contains(normalize-space(),'Doğum Tarihi')]]//input")
                )
        );

        birthDateField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        birthDateField.sendKeys(dogumTarihi);
        birthDateField.sendKeys(Keys.TAB);

        if (cinsiyet != null && !cinsiyet.isBlank()) {
            WebElement genderField = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//div[label[contains(normalize-space(),'Cinsiyet')]]//input")
                    )
            );
            genderField.click();
            genderField.sendKeys(cinsiyet);
            genderField.sendKeys(Keys.ENTER);
        }



        fillPhoneNumber(telefon);

        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[contains(normalize-space(),'E-posta')]]//input")
                )
        );
        emailField.click();
        emailField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        emailField.sendKeys(email);
    }
    public void setDogumTarihi(String dogumTarihi) {

        By birthDate = By.xpath("//input[contains(@class,'e-datepicker')]");

        WebElement birthDateField = wait.until(
                ExpectedConditions.elementToBeClickable(birthDate)
        );

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
                "arguments[0].value = arguments[1];" +
                        "arguments[0].dispatchEvent(new Event('input'));" +
                        "arguments[0].dispatchEvent(new Event('change'));",
                birthDateField, dogumTarihi
        );

        birthDateField.sendKeys(Keys.TAB);
    }

    public void saveNewPatient() {
        By saveButton = By.xpath("//button[contains(.,'Kaydet')]");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        btn.click();
    }

    public void verifyNewPatientSaved() {
        By successToast = By.xpath("//div[contains(@class,'e-toast-content')]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(successToast));
    }
    public void fillPhoneNumber(String phone) {
        By phoneInput = By.xpath("//div[label[contains(.,'Cep Telefonu')]]//input[@type='tel']");

        WebElement phoneField = wait.until(
                ExpectedConditions.elementToBeClickable(phoneInput)
        );

        scrollIntoView(phoneField);

        phoneField.click();
        phoneField.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        phoneField.sendKeys(Keys.DELETE);
        phoneField.sendKeys(Keys.HOME);
        String digits = phone.replaceAll("\\D", "");
        phoneField.sendKeys(digits);
    }


    public boolean isValidationMessageVisible(String messageText) {
        By inlineValidation = By.xpath(
                "//div[contains(@class,'validation-message') and " +
                        "contains(normalize-space(),'" + messageText + "')]"
        );

        By toastValidation = By.xpath(
                "//*[contains(@class,'e-toast') or contains(@class,'toast')]" +
                        "//*[contains(normalize-space(),'" + messageText + "')]"
        );

        try {
            boolean visible = wait.until(
                    ExpectedConditions.or(
                            ExpectedConditions.visibilityOfElementLocated(inlineValidation),
                            ExpectedConditions.visibilityOfElementLocated(toastValidation)
                    )
            );
            return visible;
        } catch (TimeoutException e) {
            return false;
        }
    }


    public String getEmailValidationMessage() {
        WebElement emailField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[label[contains(normalize-space(),'E-posta')]]//input")
                )
        );

        return emailField.getAttribute("validationMessage");
    }

    private By currentPageButton =
            By.xpath("//div[contains(@class,'pager') or contains(@class,'e-pager')]//a[contains(@class,'active') or contains(@class,'e-currentpage')]");

    private By pageNumberButton(int page) {
        return By.xpath(
                "//div[contains(@class,'pager') or contains(@class,'e-pager')]//a[normalize-space()='" + page + "']"
        );
    }

    public void goToPage(int pageNumber) {
        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(pageNumberButton(pageNumber))
        );
        btn.click();
        wait.until(driver -> {
            try {
                WebElement current = driver.findElement(currentPageButton);
                return String.valueOf(pageNumber).equals(current.getText().trim());
            } catch (NoSuchElementException e) {
                return false;
            }
        });
    }

    public int getCurrentPageNumber() {
        WebElement current = wait.until(
                ExpectedConditions.visibilityOfElementLocated(currentPageButton)
        );
        return Integer.parseInt(current.getText().trim());
    }

    public int getRowCountOnPage() {
        return driver.findElements(resultRows).size();
    }
    private By visitListMenu = By.id("MenuItem_AdmissionService_VisitList");

    public void openVisitList() {
        WebElement menu = wait.until(
                ExpectedConditions.elementToBeClickable(visitListMenu)
        );
        menu.click();
        wait.until(ExpectedConditions.urlContains("/admission-service/visit-list"));
    }

    public boolean isVisitListPageOpened() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.startsWith("https://testapp.biklinik.com/admission-service/visit-list");
    }
    public void clickDetailedSearchButton() {

        WebElement button = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("button[data-testid='detailed-filter-button']"))
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", button);
waitFor(500);
    }


    public boolean isDetailedSearchPanelVisible() {
        WebElement title = wait.until(
                ExpectedConditions.visibilityOfElementLocated(visitListDetailedSearchPanelTitle)
        );
        return title.isDisplayed();
    }

    public void closeDetailedSearchPanel() {
        wait.until(ExpectedConditions.elementToBeClickable(visitListDetailedSearchCloseButton)).click();
    }
    public boolean isDetailedSearchPanelClosed() {
        try {
            return wait.until(
                    ExpectedConditions.invisibilityOfElementLocated(visitListDetailedSearchPanelTitle)
            );
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void openBranchDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(branchDropdown)).click();
    }


    public void selectBranch(String name) {

        openBranchDropdown();

        WebElement option = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//li[contains(@class,'e-list-item')][contains(.,'" + name + "')]")
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
        waitFor(500);
    }

    @FindBy(xpath = "//button[normalize-space()='Uygula']")
    private WebElement applyButton;
    public void clickApplyButton() {
        waitFor(500);
        applyButton.click();
        waitFor(500);
    }



    public boolean allBranchesAre(String expectedBranch) {
        int col = 2;
        List<WebElement> branchCells = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector("#VisitGrid_content_table tbody tr td:nth-child(" + col + ")")
                )
        );

        for (WebElement cell : branchCells) {
            String value = cell.getText().trim();

            if (!value.equals(expectedBranch)) {
                System.out.println("HATALI ŞUBE: " + value);
                return false;
            }
        }

        return true;
    }

    @FindBy(xpath = "//label[contains(text(),'Departmanlar')]/following::span[contains(@class,'e-ddl')][1]")
    private WebElement departmentDropdown;

    @FindBy(xpath = "//label[contains(text(),'Doktorlar')]/following::div[contains(@class,'e-multi-select-wrapper')][1]")
    private WebElement doctorInput;


    @FindBy(xpath = "//label[contains(text(),'Geliş Tipi')]/following::input[contains(@class,'e-multiselect')][1]")
    private WebElement visitTypeInput;


    private void selectFromDropdown(WebElement dropdown, String value) {
        dropdown.click();

        WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//li[contains(@class,'e-list-item')][normalize-space()='" + value + "']")
        ));
        option.click();
    }

    public void selectDepartment(String department) {
        selectFromDropdown(departmentDropdown, department);
        try {
            Thread.sleep(Duration.ofSeconds(2).toMillis());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public void selectDoctor(String doctorName) {

        doctorInput.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]")
        ));
        WebElement doctor = driver.findElement(
                By.xpath("//li[contains(.,'" + doctorName + "')]")
        );
        doctor.click();
        waitFor(300);

        WebElement header = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'e-dlg-header') and contains(text(),'Detaylı Arama')]")
                )
        );
        header.click();
    }


    public void selectVisitType(String type) {

        visitTypeInput.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//ul[contains(@class,'e-list-parent')]")
        ));

        WebElement typeName = driver.findElement(
                By.xpath("//li[contains(.,'" + type + "')]")
        );
        typeName.click();
        waitFor(300);

        WebElement header = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[contains(@class,'e-dlg-header') and contains(text(),'Detaylı Arama')]")
                )
        );
        header.click();
        waitFor(300);
    }
    private int getColumnIndexByHeader(String headerText) {

        List<WebElement> headers = driver.findElements(
                By.xpath("//span[contains(@class,'e-headertext')]")
        );

        for (int i = 0; i < headers.size(); i++) {
            String text = headers.get(i).getText().trim();

            if (text.equalsIgnoreCase(headerText)) {
                return i + 1;
            }
        }
        throw new RuntimeException("Header bulunamadı: " + headerText);
    }

    public void clearSearchBoxAndEnter() {

        By searchInput = By.id("search-input");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput)
        );

        input.click();
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(Keys.DELETE);

        input.sendKeys(Keys.ENTER);
    }


    public boolean allFiltersMatch(String branch, String doctor, String visitType) {

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector("#VisitGrid_content_table tbody tr")
                )
        );

        int branchCol    = getColumnIndexByHeader("Şube");
        int doctorCol    = getColumnIndexByHeader("Doktor");
        int visitTypeCol = getColumnIndexByHeader("Geliş Tipi");

        for (WebElement row : rows) {

            String rowBranch = row.findElement(
                    By.cssSelector("td:nth-child(" + branchCol + ")")
            ).getText().trim();

            String rowDoctor = row.findElement(
                    By.cssSelector("td:nth-child(" + doctorCol + ")")
            ).getText().trim();

            String rowVisitType = row.findElement(
                    By.cssSelector("td:nth-child(" + visitTypeCol + ")")
            ).getText().trim();

            if (!rowBranch.equals(branch)) return false;
            if (!rowDoctor.equals(doctor)) return false;
            if (!rowVisitType.equals(visitType)) return false;
        }

        return true;

    }
    public void waitForResults() {
     waitFor(3000);
        wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("tbody tr"), 0
        ));
    }
    @FindBy(xpath = "//button[contains(text(),'Temizle')]")
    public WebElement clearButton;

    public void VisitListFilterclickClear() {
        waitFor(500);
        safeClick(clearButton);
    }
    public int getTotalItemCount() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector(".e-spinner-pane.e-spin-show")
        ));

        waitFor(500);

        WebElement el = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//span[contains(@class,'e-pagecountmsg') and contains(text(),'öğe')]")
                )
        );

        String text = el.getText();
        return Integer.parseInt(text.replaceAll("\\D+", ""));
    }

    public void closePanel() {
        WebElement closeIcon = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[contains(@class,'e-icon-dlg-close')]")
                )
        );
        safeClick(closeIcon);
        waitFor(500);
    }
    public void selectPageSize(String size) {

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//span[contains(@class,'e-ddl') and contains(@class,'e-input-group')]")
        ));
        dropdown.click();
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[@class='e-list-item' and normalize-space(text())='" + size + "']")));
        option.click();

        waitForResults();
    }

    public void goToLastPage() {
        WebElement lastBtn = driver.findElement(By.cssSelector(".e-last"));
        if (lastBtn.getAttribute("class").contains("e-disable")) {
            return;
        }

        wait.until(ExpectedConditions.elementToBeClickable(lastBtn)).click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector(".e-spinner-pane.e-spin-show")
        ));
    }

    public int getSelectedPageSize() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[contains(@class,'e-ddl')]//input")
        ));
        return Integer.parseInt(el.getAttribute("value"));
    }
    public int getRowCount() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tbody//tr[contains(@class,'e-row')]")
        ));
        List<WebElement> rows = driver.findElements(
                By.xpath("//tbody//tr[contains(@class,'e-row')]")
        );
        return rows.size();
    }

    By dateFilterButton = By.cssSelector("span.e-range-icon");

    By thisMonthOption = By.xpath("//li[contains(text(),'Bu Ay')]");

    By spinner = By.cssSelector(".e-spinner-pane.e-spin-show");

    public void clickDateFilter() {
        wait.until(ExpectedConditions.elementToBeClickable(dateFilterButton)).click();
    }

    public void selectThisMonth() {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(thisMonthOption));
        el.click();

        wait.until(ExpectedConditions.invisibilityOfElementLocated(spinner));
    }

    By admissionModuleMenu = By.id("MenuItem_AdmissionService");
    By definitionsHeader = By.xpath("//h2[text()='Tanımlar']");

    public void clickDefinitionsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(admissionModuleMenu)).click();
        waitFor(750);
    }

    public boolean isDefinitionsPageOpened() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(definitionsHeader));
        return header.isDisplayed();
    }
    private By visitTypesDetailFilterButton =
            By.xpath("//*[@id=\"filter\"]/button");

    private By detailSearchDialogTitle =
            By.xpath("//*[@id=\"dialog-aa792860-e77a-4963-83ac-b5ce336a6ff3_title\"]");

    private By visitTypesDetailNameInput =
            By.xpath("//div[contains(@class,'e-dialog')]//*[normalize-space(text())='Ad']/following::input[1]");


    private By visitTypesDetailApplyButton =
            By.xpath("//button[normalize-space()='Uygula']");

    private By visitTypesTableRows = By.cssSelector("table tbody tr");



    public void setVisitTypesDetailName(String name) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(visitTypesDetailNameInput));

        ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", input);
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(Keys.DELETE);
      input.sendKeys(name);
    }


    public void clickVisitTypesDetailApply() {
        WebElement applyButton = wait.until(ExpectedConditions
                .elementToBeClickable(visitTypesDetailApplyButton));
        applyButton.click();
waitFor(750);

    }

    private By visitTypesLoadingSpinner =
            By.cssSelector("div.e-grid .e-spinner-pane.e-spin-show");

    public boolean allVisitTypeRowsNameContains(String expected) {

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(visitTypesLoadingSpinner));
        } catch (Exception ignored) { }

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(visitTypesTableRows)
        );

        if (rows.isEmpty()) {
            System.out.println("Tabloda hiç satır yok!");
            return false;
        }

        String expectedLower = expected.toLowerCase(Locale.ROOT);

        for (WebElement row : rows) {
            WebElement nameCell = row.findElement(By.cssSelector("td:nth-child(1)"));
            String cellText = nameCell.getText().trim();
            System.out.println("Ad hücresi: '" + cellText + "'");

            if (!cellText.toLowerCase(Locale.ROOT).contains(expectedLower)) {
                System.out.println("UYUMSUZ SATIR: '" + cellText + "'");
                return false;
            }
        }
        return true;
    }
    public void clearAdmissionSearchAndEnter() {

        By searchInput = By.id("search-input");

        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchInput)
        );


        input.click();
        input.sendKeys(Keys.CONTROL, "a");
        input.sendKeys(Keys.DELETE);
        input.sendKeys(Keys.ENTER);
        waitFor(500);
    }

    private By detailSearchClearButton = By.xpath("//button[normalize-space()='Temizle']");
    private By detailSearchApplyButton = By.xpath("//button[normalize-space()='Uygula']");

    @FindBy(xpath = "//label[normalize-space()='Geliş Tipi']/following::input[contains(@class,'e-dropdownlist')][1]")
    private WebElement arrivalTypeDropdown;
    private By detailSearchDialog = By.cssSelector(".e-dialog");
    private By arrivalTypeDropdownInsideDialog = By.xpath(
            ".//label[normalize-space()='Geliş Tipi']/following::input[contains(@class,'e-dropdownlist')][1]"
    );

    public void openArrivalTypeDropdown() {
        WebElement dialog = wait.until(ExpectedConditions
                .visibilityOfElementLocated(detailSearchDialog));

        WebElement dd = dialog.findElement(arrivalTypeDropdownInsideDialog);

        wait.until(ExpectedConditions.elementToBeClickable(dd));
        new Actions(driver)
                .moveToElement(dd)
                .pause(Duration.ofMillis(200))
                .click()
                .perform();
    }


    private By dropdownList = By.cssSelector("ul.e-list-parent");

    public void selectArrivalType(String text) {
        openArrivalTypeDropdown();

        WebElement list = wait.until(ExpectedConditions
                .visibilityOfElementLocated(dropdownList));

        WebElement option = list.findElement(
                By.xpath(".//li[normalize-space()='" + text + "']")
        );
        option.click();
        waitFor(750);
    }

    public String getArrivalTypeOfRow(int rowIndex) {
        List<WebElement> rows = wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(visitTypesTableRows)
        );

        WebElement row = rows.get(rowIndex - 1);
        WebElement cell = row.findElement(By.cssSelector("td:nth-child(2)"));
        return cell.getText().trim();
    }
    private By firstRowActionCell =
            By.cssSelector("table tbody tr:first-child td:last-child");

    private By passiveMenuItem =
            By.xpath("//span[normalize-space()='Pasif Et']");

    private By confirmYesButton =
            By.xpath("//*[@id=\"dialog-c0e0ed87-4a38-4896-830b-e626d24c457a\"]/div[4]/button[2]");


    public void clickDetailSearchClear() {
        WebElement clearBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[.='Temizle']")
                )
        );
        clearBtn.click();
    }

    private By toggleActivePassiveMenuItem = By.xpath(
            "//li[@role='menuitem' and contains(@class,'e-item') and " +
                    " (normalize-space()='Pasif Et' or normalize-space()='Aktif Et')]"
    );

    public void openVisitTypesDetailSearch() { WebElement filterBtn = wait.until( ExpectedConditions.elementToBeClickable( By.cssSelector("button .e-filter") ) ); filterBtn.click(); }

    private By firstRowStatusCell =
            By.cssSelector("table tbody tr:first-child td:nth-child(4)");

    @FindBy(xpath = "(//button[contains(@class,'action-cell') and .//span[contains(@class,'e-caret')]])[1]")
    private WebElement firstRowActionMenuButton;

    private By actionMenuPopup =
            By.cssSelector("div.e-dropdown-popup ul.e-dropdown-menu");



    public void openFirstRowActionMenu() {

        wait.until(ExpectedConditions.elementToBeClickable(firstRowActionMenuButton));


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", firstRowActionMenuButton);


        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();", firstRowActionMenuButton);


        wait.until(ExpectedConditions.visibilityOfElementLocated(actionMenuPopup));

    }

    public void clickPassiveOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(d -> d.getPageSource().contains("Pasif Et"));

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Pasif Et']")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }
    public void clickActiveOption() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(d -> d.getPageSource().contains("Aktif Et"));

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Aktif Et']")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }
    public void clickEditButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(d -> d.getPageSource().contains("Düzenle"));

        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[normalize-space()='Düzenle']")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", option);
    }
    public void updateVisitTypeName(String newName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement nameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//input[contains(@class,'e-input') and @type='text']")
                )
        );

        nameInput.clear();
        nameInput.sendKeys(newName);
    }
    public void clickSaveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement saveBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[normalize-space()='Kaydet']")
                )
        );

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
    }
    public void saveSaveNewType() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement saveBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Kaydet']")
        ));

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveBtn);
    }

    public void clickConfirmationButton(String buttonText) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        By btnLocator = By.xpath(
                "//div[contains(@class,'e-dialog')]//button[normalize-space()='" + buttonText + "']"
        );

        wait.until(ExpectedConditions.presenceOfElementLocated(btnLocator));

        WebElement yesBtn = wait.until(
                ExpectedConditions.elementToBeClickable(btnLocator)
        );
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", yesBtn);
    }

    public boolean isFirstRowStatusPassive() {
        WebElement statusCell = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstRowStatusCell)
        );
        String statusText = statusCell.getText().trim();
        System.out.println("İlk satır durum: '" + statusText + "'");
        return statusText.equalsIgnoreCase("Pasif");
    }

    public String getFirstRowStatus() {
        WebElement statusCell = wait.until(
                ExpectedConditions.visibilityOfElementLocated(firstRowStatusCell)
        );
        return statusCell.getText().trim();
    }
    public boolean isVisitTypePresent(String name) {
        return driver.getPageSource().contains(name);
    }
    public void typeNewVisitTypeName(String name) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[normalize-space()='Ad']/following::input[1]")
        ));
        input.clear();
        input.sendKeys(name);
        input.sendKeys(Keys.TAB);

    }
    public void verifyNameRequired() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement warning = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='validation-message' and contains(text(),'Ad alanı gereklidir')]")
        ));

        Assert.assertTrue("Uyarı mesajı görünmedi!", warning.isDisplayed());
    }

    private By colorColumnHeader = By.xpath("//span[@class='e-headertext' and normalize-space()='Renk']");

    public boolean isColorColumnVisible() {
        WebElement renkColumn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(colorColumnHeader)
        );
        return renkColumn.isDisplayed();
    }
    @FindBy(id = "MenuItem_AdmissionService_Definitions_Tags")
    private WebElement tagsMenu;

    public void clickTagsMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(tagsMenu)).click();
    }
    private By searchBox = By.xpath("//input[@placeholder='Ara']");
    private By titleCells = By.xpath("//td[contains(@class,'e-rowcell')][1]");

    public boolean verifySearchResultsContain(String expected) {
        List<WebElement> titles = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(titleCells)
        );

        for (WebElement title : titles) {
            if (!title.getText().toLowerCase().contains(expected.toLowerCase())) {
                return false;
            }
        }
        return true;
    }
    public void typeInSearchBox(String text) {
        WebElement input = wait.until(
                ExpectedConditions.elementToBeClickable(searchBox)
        );

        input.click();
        input.clear();
        input.sendKeys(text);
        input.sendKeys(Keys.TAB);
    }

    public void clickTagAddButton() {
        waitFor(750);
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Yeni Ekle')]")
        ));
        btn.click();
        waitFor(750);
    }


    public void verifyTagPopupOpened(String title) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//span[normalize-space()='" + title + "']")
        ));
    }

    public void enterTagTitle(String text) {

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[normalize-space()='Başlık']/parent::div//input")
        ));

        input.click();
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.DELETE);
        input.sendKeys(text);
    }


    public void enterTagDescription(String text) {

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[normalize-space()='Açıklama']/parent::div//input")
        ));

        input.click();
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(Keys.DELETE);
        input.sendKeys(text);
    }


    public void clickTagSaveButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Kaydet')]")
        ));
        btn.click();
    }

    public void verifyTagExists(String text) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//td[contains(.,'" + text + "')]")
        ));
    }
    public void selectFromDropdown(String label, String option) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[normalize-space()='" + label + "']/ancestor::div[contains(@class,'e-input-group')]")
        ));
        dropdown.click();

        WebElement optionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(@class,'e-popup')]//*[normalize-space()='" + option + "']")
        ));

        try {
            optionElement.click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView(true);", optionElement);
            js.executeScript("arguments[0].click();", optionElement);
        }
    }
    public void clickTagCancelButton() {
        WebElement cancelBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='İptal']")
        ));

        cancelBtn.click();
    }
    public boolean isTagPresent(String tagName) {
        return driver.findElements(
                By.xpath("//td[normalize-space()='" + tagName + "']")
        ).size() > 0;
    }
    public void clickAutoServiceItemRulesMenu() {
        WebElement menu = wait.until(ExpectedConditions.elementToBeClickable(
                By.id("MenuItem_AdmissionService_AutoServiceItemRule")
        ));
        menu.click();
    }
    public void verifyAutoServiceItemRulesPageLoaded() {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[@id=\"Grid_header_table\"]/thead/tr/th[1]/div[1]/span")
        ));

        Assert.assertTrue("Otomatik Servis Öğesi Kuralları sayfası yüklenmedi!", header.isDisplayed());
    }
    public void openPageSizeDropdown() {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[contains(@class,'e-pagerdropdown')]//span[contains(@class,'e-input-group-icon')]")));
        dropdown.click();
    }

    public void selectAutoServiceItemPageSize(String size) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='" + size + "']")));
        js.executeScript("arguments[0].scrollIntoView(true);", option);
        js.executeScript("arguments[0].click();", option);
    }
    public void verifyAutoServiceItemPageSize(String expectedSize) {
        WebElement currentValue = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[contains(@class,'e-pagerdropdown')]//input")
        ));

        String actualValue = currentValue.getAttribute("value");
        Assert.assertEquals("Sayfa başına öğe sayısı yanlış!", expectedSize, actualValue);
    }

    public void verifyRuleExists(String ruleName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".e-loading-indicator")));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//table")
        ));

        boolean exists = wait.until(driver ->
                driver.findElements(By.xpath("//td[normalize-space()='" + ruleName + "']")).size() > 0
        );

        Assert.assertTrue("Kural listede bulunamadı!", exists);
    }

    public void clickAutoServiceItemAddButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/main/section/div[1]/div/div[1]/div/button")
        ));
        btn.click();
    }
    public void clickAutoServiceItemSaveButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(.,'Kaydet')]")
        )).click();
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

    public void clickEditForRule(String ruleName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[td[normalize-space()='" + ruleName + "']]")
        ));

        WebElement actionButton = row.findElement(By.xpath(".//button[contains(@class,'e-dropdown-btn')]"));

        actionButton.click();

        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Düzenle']")
        ));

        editButton.click();
    }
    public void clickDeleteForRule(String ruleName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement row = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[td[normalize-space()='" + ruleName + "']]")
        ));

        WebElement actionButton = row.findElement(By.xpath(".//button[contains(@class,'e-dropdown-btn')]"));

        actionButton.click();

        WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//li[normalize-space()='Sil']")
        ));

        editButton.click();
    }
    public void verifyUpdatedVisitType(String visitType) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement updatedValue = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//tr[contains(@class,'e-row')]//td[normalize-space()='" + visitType + "']")
        ));

        Assert.assertTrue("Güncellenen vizit tipi listede görünmüyor!", updatedValue.isDisplayed());
    }
    public void verifyRuleNotExists(String serviceItem) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.xpath("//tr[contains(@class,'e-row')]//td[normalize-space()='" + serviceItem + "']")
        ));
    }
    public void clickDeleteConfirmYes() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement yesBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[normalize-space()='Evet']")
        ));
        yesBtn.click();
    }

}

















