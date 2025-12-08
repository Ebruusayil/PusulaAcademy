package tests.steps.admission;

import io.cucumber.java.en.*;
import org.junit.Assert;
import tests.pages.Admission.AdmissionPage;
import tests.utilities.DriverFactory;

public class AdmissionSteps {

    private final AdmissionPage admissionPage;
    private String searchedTc;
    private String searchedName;
    private String searchedTag;
    public AdmissionSteps() {
        this.admissionPage = new AdmissionPage(DriverFactory.getDriver());
    }

    @When("kullanıcı Hasta Kabul modülüne gider")
    public void kullanici_hasta_kabul_modulune_gider() {
        admissionPage.goToAdmissionModule();
    }

    @Then("Hasta Arama ekranı görüntülenmiş olmalıdır")
    public void hasta_arama_ekrani_goruntulenmis_olmalidir() {
        Assert.assertTrue("Hasta Arama ekranı açılmadı!",
                admissionPage.isPatientSearchDisplayed());
    }

    @When("kullanıcı TC {string} ile hasta arar")
    public void kullanici_tc_ile_hasta_arar(String tc) {
        searchedTc = tc;
        admissionPage.searchPatientByTc(tc);
    }
    @When("Kullanici admission arama alanini temizler ve enter'a basar")
    public void kullanici_admission_arama_alanini_temizler() {
        admissionPage.clearAdmissionSearchAndEnter();
    }

    @Then("hasta arama sonuçlarında ilgili hasta görünmelidir")
    public void hasta_arama_sonuclarinda_ilgili_hasta_gorunmelidir() {
        Assert.assertTrue(
                "Aranan TC ilk sonuçla eşleşmedi! Aranan: " + searchedTc,
                admissionPage.isFirstResultTcEquals(searchedTc)
        );
    }

    @Then("hasta arama sonuçlarında ilgili hasta görünmemelidir")
    public void hasta_arama_sonuclarinda_ilgili_hasta_gorunmemelidir() {
        Assert.assertTrue("Geçersiz TC sonuç döndürdü!",
                admissionPage.isNoResultShown());
    }

    @Then("hasta arama sonuçlarında TC {string} görünmelidir")
    public void hasta_arama_sonuclarinda_tc_gorunmelidir(String tc) {
        Assert.assertTrue("Aranan TC ilk sonuçla eşleşmedi! Aranan: " + tc,
                admissionPage.isFirstResultTcEquals(tc));
    }

    @Then("hasta arama sonuçlarında TC {string} görünmemelidir")
    public void hasta_arama_sonuclarinda_tc_gorunmemelidir(String tc) {
        Assert.assertTrue("TC sonuçlarda göründü ama görünmemeliydi: " + tc,
                !admissionPage.isPatientVisibleInResults(tc) || admissionPage.isNoResultShown());
    }



    @When("kullanıcı Ad {string} ile hasta arar")
    public void kullanici_ad_ile_hasta_arar(String name) {
        searchedName = name;
        admissionPage.searchPatientByName(name);
    }

    @Then("hasta arama sonuçlarında ilgili ad görünmelidir")
    public void hasta_arama_sonuclarinda_ilgili_ad_gorunmelidir() {
        Assert.assertTrue(
                "Aranan Ad sonuçlarda yok! Aranan: " + searchedName,
                admissionPage.isAnyResultNameContains(searchedName)
        );
    }
    @When("kullanıcı etikete göre {string} hastaları arar")
    public void kullanici_etikete_gore_hastalari_arar(String tag) {
        searchedTag = tag;
        admissionPage.searchPatientByTag(tag);
    }

    @Then("hasta arama sonuçlarında etiket olarak {string} görünmelidir")
    public void hasta_arama_sonuclarinda_etiket_olarak_gorunmelidir(String tag) {
        Assert.assertTrue("Sonuçlarda beklenen etiket yok: " + tag,
                admissionPage.isAnyResultContainsTag(tag));
    }

    @When("kullanıcı detaylı arama filtrelerini temizler")
    public void kullanici_detayli_arama_filtrelerini_temizler() {
        admissionPage.openDetailedSearchPanel();
        admissionPage.clearFiltersInDetailedSearch();
    }
    @When("kullanıcı yeni hasta ekleme formunu açar")
    public void kullanici_yeni_hasta_ekleme_formunu_acar() {
        admissionPage.openNewPatientForm();
    }

    @Then("Hasta kayıt formu görüntülenmiş olmalıdır")
    public void hasta_kayit_formu_goruntulenmis_olmalidir() {
        Assert.assertTrue(
                "Hasta kayıt formu açılmadı!",
                admissionPage.isPatientRegistrationFormDisplayed()
        );
    }
    @When("kullanıcı TC {string} ad {string} soyad {string} doğum tarihi {string} cinsiyet {string} telefon {string} e-posta {string} ile zorunlu hasta bilgilerini doldurur")
    public void kullanici_zorunlu_hasta_bilgilerini_doldurur(
            String tcNo,
            String ad,
            String soyad,
            String dogumTarihi,
            String cinsiyet,
            String telefon,
            String email) {

        admissionPage.fillNewPatientForm(tcNo, ad, soyad, dogumTarihi, cinsiyet, telefon, email);
            admissionPage.setDogumTarihi("12.05.1998");


    }

    @When("kullanıcı hasta kaydını kaydeder")
    public void kullanıcı_hasta_kaydını_kaydeder() {
        admissionPage.saveNewPatient();
    }

    @Then("hasta kaydı başarıyla tamamlanmış olmalıdır")
    public void hasta_kaydı_başarıyla_tamamlanmış_olmalıdır() {
        admissionPage.verifyNewPatientSaved();
    }
    @Then("{string} uyarı mesajı görüntülenmiş olmalıdır")
    public void uyari_mesaji_goruntulenmis_olmalidir(String mesaj) {
        Assert.assertTrue(admissionPage.isValidationMessageVisible(mesaj));
    }
    @Then("{string} validasyon mesajı görüntülenmiş olmalıdır")
    public void validasyon_mesaji_goruntulenmis_olmalidir(String mesaj) {
        Assert.assertTrue(
                "Beklenen validasyon mesajı görünmedi: " + mesaj,
                admissionPage.isValidationMessageVisible(mesaj)
        );
    }
    @Then("e-posta alanı için tarayıcı validasyon uyarısı görünmelidir")
    public void email_validation_should_be_visible() {
        String msg = admissionPage.getEmailValidationMessage();
        System.out.println("Browser validation: " + msg);

        Assert.assertTrue(
                "Tarayıcı validasyon mesajı gelmedi!",
                msg != null && msg.contains("@")
        );
    }
    @When("kullanıcı hasta listesinde {int}. sayfaya geçer")
    public void kullanici_sayfaya_gecer(int pageNumber) {
        admissionPage.goToPage(pageNumber);
    }

    @Then("aktif sayfa numarası {int} olmalıdır")
    public void aktif_sayfa_numarasi_olmalidir(int expected) {
        Assert.assertEquals(expected, admissionPage.getCurrentPageNumber());
    }


    @Then("en fazla {int} kayıt görüntülenmelidir")
    public void en_fazla_kayıt_görüntülenmelidir(Integer size) {
        int rowCount = admissionPage.getRowCountOnPage();
        Assert.assertTrue(
                "Beklenen en fazla " + size + " satır, ama: " + rowCount,
                rowCount <= size
        );
    }
    @When("kullanıcı Vizit Listesi menüsüne tıklar")
    public void kullanıcı_vizit_listesi_menüsüne_tıklar() {
        admissionPage.openVisitList();
    }

    @Then("Vizit Listesi sayfası açılmalıdır")
    public void vizit_listesi_sayfası_açılmalıdır() {
        Assert.assertTrue(
                "Visit listesi sayfası açılmadı",
                admissionPage.isVisitListPageOpened()
        );
    }
    @When("kullanıcı Detaylı Arama butonuna tıklar")
    public void kullanıcı_detaylı_arama_butonuna_tıklar() {
        admissionPage.clickDetailedSearchButton();
    }

    @Then("Detaylı Arama paneli görüntülenmelidir")
    public void detaylı_arama_paneli_görüntülenmelidir() {
        Assert.assertTrue("Detaylı Arama paneli açılmadı",
                admissionPage.isDetailedSearchPanelVisible());
    }

    @When("kullanıcı Detaylı Arama panelini kapatır")
    public void kullanıcı_detaylı_arama_panelini_kapatır() {
        admissionPage.closeDetailedSearchPanel();
    }

    @Then("Detaylı Arama paneli kapanmış olmalıdır")
    public void detaylı_arama_paneli_kapanmış_olmalıdır() {
        Assert.assertTrue("Detaylı Arama paneli kapanmadı",
                admissionPage.isDetailedSearchPanelClosed());
    }
    @When("kullanıcı Şube alanından {string} şubesini seçer")
    public void selectBranch(String sube) {
        admissionPage.selectBranch(sube);
    }

    @Then("listelenen tüm vizit kayıtlarının şubesi {string} olmalıdır")
    public void verifyAllBranches(String branchName) {
        Assert.assertTrue(admissionPage.allBranchesAre(branchName));
    }

    @When("kullanıcı Departman olarak {string} seçer")
    public void selectDepartment(String department) {
        admissionPage.selectDepartment(department);
    }

    @When("kullanıcı Doktor olarak {string} seçer")
    public void selectDoctor(String doctor) {
        admissionPage.selectDoctor(doctor);
    }

    @When("kullanıcı Geliş Tipi olarak {string} seçer")
    public void selectVisitType(String visitType) {
        admissionPage.selectVisitType(visitType);
    }

    @When("kullanıcı Detaylı Arama filtresini uygular")
    public void applyFilters() {

        admissionPage.clickApplyButton();
    }

    @Then("tüm vizit kayıtları seçilen filtrelere uygun listelenmelidir")
    public void verifyAllFilters() {
        admissionPage.waitForResults();
        Assert.assertTrue(
                admissionPage.allFiltersMatch(
                        "Çankaya",
                        "Uzm. Dt. Aişe YILMAZ",
                        "Poliklinik"

                )
        );
    }
    int filteredCount;
    int cleanedCount;

    @Then("kullanıcı filtre sonrası kayıt sayısını kaydeder")
    public void saveFilteredCount() {
        filteredCount = admissionPage.getTotalItemCount();
    }

    @And("kullanıcı filtreleri temizler ve paneli kapatır")
    public void cleanFiltersAndClosePanel() {
        admissionPage.VisitListFilterclickClear();
        admissionPage.closePanel();
        admissionPage.waitForResults();
    }

    @Then("kayıt sayısının temizle sonrası değişmiş olması gerekir")
    public void verifyCountAfterClean() {
        cleanedCount = admissionPage.getTotalItemCount();
        Assert.assertNotEquals(filteredCount, cleanedCount);
    }

    @And("kullanıcı Sayfa başına öğe sayısını {string} olarak seçer")
    public void selectPageSize(String size) {
        admissionPage.selectPageSize(size);
        admissionPage.waitForResults();
    }

    @Then("pagination doğrulanmalıdır")
    public void verifyPagination() {

        int totalItems = admissionPage.getTotalItemCount();
        int pageSize = admissionPage.getSelectedPageSize();

        if (pageSize < totalItems) {
            admissionPage.goToLastPage();
        }

        int expectedLastRows;
        if (pageSize >= totalItems) {
            expectedLastRows = totalItems;
        } else {
            expectedLastRows = totalItems % pageSize == 0 ? pageSize : totalItems % pageSize;
        }
        int actualLastRows = admissionPage.getRowCount();
        Assert.assertEquals(expectedLastRows, actualLastRows);
    }

    int before;
    int after;

    @And("kullanıcı tarih filtresine tıklar")
    public void clickDateFilter() {
        admissionPage.clickDateFilter();
    }

    @And("kullanıcı bu ay seçeneğini seçmeden önce kayıt sayısını alır")
    public void getCountBefore() {
        before = admissionPage.getTotalItemCount();
        System.out.println("BEFORE = " + before);
    }

    @And("kullanıcı bu ay seçeneğine tıklar")
    public void selectThisMonth() {
        admissionPage.selectThisMonth();
    }
    @When("arama alani temizlenir ve enter tusuna basilir")
    public void arama_alani_temizlenir_ve_enter_tusuna_basilir() {
        admissionPage.clearSearchBoxAndEnter();
    }

    @Then("kullanıcı bu ay seçeneğini seçtikten sonra kayıt sayısını alır")
    public void getCountAfter() {
        after = admissionPage.getTotalItemCount();
        System.out.println("AFTER = " + after);
    }

    @Then("kayıt sayısı artmış olmalıdır")
    public void verifyIncrease() {
        Assert.assertTrue("Kayıt sayısı artmadı! ÖNCE=" + before + " SONRA=" + after,
                after > before);
    }

    @When("kullanıcı Tanımlar menüsüne tıklar")
    public void clickDefinitionsMenu() {
        admissionPage.clickDefinitionsMenu();

    }

    @Then("Tanımlar sayfası açılmalıdır")
    public void verifyDefinitionsPageOpened() {
        Assert.assertTrue(admissionPage.isDefinitionsPageOpened());
    }

    @When("kullanıcı vizit tipleri sayfasında detaylı arama penceresini açar")
    public void openVisitTypesDetailSearchDialog() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        admissionPage.openVisitTypesDetailSearch();
    }

    @When("kullanıcı detaylı arama penceresinde Ad alanına {string} yazar")
    public void fillDetailSearchName(String name) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }admissionPage.setVisitTypesDetailName(name);
    }

    @When("kullanıcı detaylı arama penceresinde Uygula butonuna tıklar")
    public void clickDetailSearchApply() {
       admissionPage.clickVisitTypesDetailApply();

    }

    @Then("vizit tipleri tablosunda listelenen kayıtların Ad kolonu {string} metnini içermelidir")
    public void verifyFilteredByName(String expectedName) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        boolean result = admissionPage.allVisitTypeRowsNameContains(expectedName);
        Assert.assertTrue("Tablodaki satırlardan en az biri beklenen ada göre filtrelenmedi.", result);
    }
    @When("kullanıcı detaylı arama penceresinde filtreleri temizler")
    public void clearDetailSearchFilters() {
        admissionPage.clickDetailSearchClear();
    }


    @When("kullanıcı detaylı arama penceresinde geliş tipini {string} olarak seçer")
    public void selectArrivalType(String arrivalType) {
        admissionPage.selectArrivalType(arrivalType);
    }

    @Then("vizit tipleri tablosundaki 2. satırın Geliş Tipi kolonu {string} olmalıdır")
    public void verifySecondRowArrivalType(String expected) {
        String actual = admissionPage.getArrivalTypeOfRow(2);
        Assert.assertEquals(expected, actual);
    }

    @Then("kullanıcı ilk satırdaki vizit tipinin işlem menüsünü \\(üç nokta butonunu) açar")
    public void kullanıcı_ilk_satırdaki_vizit_tipinin_işlem_menüsünü_üç_nokta_butonunu_açar() {
        admissionPage.openFirstRowActionMenu();
    }


    @And("kullanıcı ilk satırdaki vizit tipini pasif etmek için {string} seçeneğine tıklar")
    public void userClicksPassiveOption(String optionText) {

        admissionPage.clickPassiveOption();
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @And("kullanıcı ilk satırdaki vizit tipini Aktif etmek için {string} seçeneğine tıklar")
    public void userClicksActivOption(String optionText) {

        admissionPage.clickActiveOption();
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @And("kullanıcı vizit tipini pasife alma onay penceresinde {string} butonuna tıklar")
    public void userConfirmsDeactivation(String buttonText) {
        try {
            Thread.sleep(7000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        admissionPage.clickConfirmationButton(buttonText);
    }

    @Then("ilk satırdaki vizit tipi kaydının durumu Pasif olmalıdır")
    public void verifyFirstRowStatusPassive() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue(
                "İlk satırdaki vizit tipi durumu 'Pasif' değil!",
                admissionPage.isFirstRowStatusPassive()
        );
    }

    @Then("ilk satırdaki vizit tipi kaydının durumu Aktif olmalıdır")
    public void firstRowStatusShouldBeActive() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String status = admissionPage.getFirstRowStatus();
        System.out.println("İlk satır durum (son): " + status);
        Assert.assertEquals("İlk satır durumu Aktif değil!", "Aktif", status);
    }

    @And("kullanıcı vizit tipinin adını {string} olarak günceller")
    public void updateVisitType(String newName) {
        admissionPage.clickEditButton();
        admissionPage.updateVisitTypeName(newName);
        admissionPage.clickSaveButton();
    }
    @Then("yeni eklenen vizit tipinin listede {string} olarak göründüğü doğrulanır")
    public void verifyNewAdded(String name) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue(admissionPage.isVisitTypePresent(name));
    }
    @When("kullanıcı yeni vizit tipini kaydeder")
    public void saveNewVisitType() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        admissionPage.saveSaveNewType();

    }
    @When("kullanıcı Ad alanına {string} yazar")
    public void userTypesName(String name) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        admissionPage.typeNewVisitTypeName(name);
    }

    @When("kullanıcı Yeni servis öğesi Ekle butonuna tıklar")
    public void clickNewAutoServiceItemAddButton() {
        admissionPage.clickAutoServiceItemAddButton();
    }



    @Then("Ad alanının zorunlu olduğu uyarısı görünmelidir")
    public void verifyNameRequiredMessage() {
        admissionPage.verifyNameRequired();
    }

    @Given("kullanıcı Etiketler menüsüne tıklar")
    public void clickTagsMenu() {
        admissionPage.clickTagsMenu();
    }

    @Then("Etiketler sayfası Renk sütunu yüklenmiş olarak açılmalıdır")
    public void verifyTagsPageLoaded() {
        Assert.assertTrue(admissionPage.isColorColumnVisible());
    }
    @When("kullanıcı arama alanına {string} yazar")
    public void userWritesInSearchBox(String text) {
        admissionPage.typeInSearchBox(text);
    }

    @Then("liste sonuçları {string} içermelidir")
    public void listResultsShouldContain(String expected) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue(admissionPage.verifySearchResultsContain(expected));
    }
    @When("kullanıcı {string} butonuna tıklar")
    public void clickTagAddButton(String btnName) {
        admissionPage.clickTagAddButton();

    }

    @Then("Yeni Ekle popup'ının açıldığını {string} başlığını görerek doğrular")
    public void verifyTagPopup(String title) {
        admissionPage.verifyTagPopupOpened(title);
    }

    @When("kullanıcı Başlık alanına {string} yazar")
    public void enterTagTitle(String text) {
        admissionPage.enterTagTitle(text);
    }

    @When("kullanıcı Açıklama alanına {string} yazar")
    public void enterTagDescription(String text) {
        admissionPage.enterTagDescription(text);
    }

    @When("kullanıcı Tür alanını açar ve {string} seçeneğine tıklar")
    public void selectTagType(String option) {
        admissionPage.selectFromDropdown("Tür", "VIP");
    }

    @When("kullanıcı Renk alanını açar ve {string} seçeneğine tıklar")
    public void selectTagColor(String color) {
        admissionPage.selectFromDropdown("Renk", "Kırmızı");
    }

    @When("kullanıcı Yeni Etiket Kaydet butonuna tıklar")
    public void clickTagSave() {
        admissionPage.clickTagSaveButton();
    }

    @Then("kullanıcı yeni eklenen etiketin listede göründüğünü {string} ile doğrular")
    public void verifyNewTag(String text) {
        admissionPage.verifyTagExists(text);
    }

    @When("kullanıcı Yeni Etiket İptal butonuna tıklar")
    public void clickCancelInsteadOfSave() {
        admissionPage.clickTagCancelButton();
    }
    @Then("kullanıcı etiket listesinin {string} içermediğini doğrular")
    public void verifyTagNotExist(String tagName) {
        Assert.assertFalse("Etiket listede görünüyor fakat görünmemeliydi!",
                admissionPage.isTagPresent(tagName));
    }
    @When("kullanıcı Otomatik Servis Öğesi Kuralları menüsüne tıklar")
    public void clickAutoServiceItemRulesMenu() {
        admissionPage.clickAutoServiceItemRulesMenu();
    }
    @Then("Otomatik Servis Öğesi Kuralları sayfası açılmalıdır")
    public void verifyAutoServiceItemRulesPageLoaded() {
        admissionPage.verifyAutoServiceItemRulesPageLoaded();
    }
    @When("kullanıcı Sayfa Başına Öğe Sayısı alanını açar")
    public void openPageSizeDropdownStep() {
        admissionPage.openPageSizeDropdown();
    }

    @When("kullanıcı dropdown içinden {string} seçeneğine tıklar")
    public void selectPageSizeStep(String size) {
        admissionPage.selectAutoServiceItemPageSize(size);
    }

    @Then("sayfa başına öğe sayısı {string} olarak güncellenmiş olmalıdır")
    public void verifyPageSizeUpdated(String size) {
        admissionPage.verifyAutoServiceItemPageSize(size);
    }

    @When("kullanıcı Hizmet Öğesi olarak {string} seçer")
    public void selectServiceItem(String item) {
        admissionPage.selectFromServiceItemDropdown("Hizmet Öğesi", "EKG");;
    }

    @And("kullanıcı Servis Öğesi sayfasında Departman olarak {string} seçer")
    public void selectAutoServiceItemDepartment(String department) {
        admissionPage.selectFromServiceItemDropdown("Departman", "Dahiliye");;
    }
    @When("kullanıcı Şube olarak {string} seçer")
    public void selectAutoServiceItemDoctor(String sube) {
        admissionPage.selectFromServiceItemDropdown("Şube", "Çankaya");
    }
    @And("kullanıcı Servis Öğesi sayfasında Doktor olarak {string} seçer")
    public void selectAutoServiceItemSube(String doctor) {
        admissionPage.selectFromServiceItemDropdown("Doktor", "Uzm. Dr. Aykan BÜYÜKAYDIN");
    }

    @When("kullanıcı Vizit Tipi olarak {string} seçer")
    public void selectAutoServiceItemVisitType(String vt) {
        admissionPage.selectFromServiceItemDropdown("Vizit Tipi", "genel muayene");;
    }

    @Then("kullanıcı eklenen kuralın listede göründüğünü doğrular")
    public void verifyRuleList() {
        admissionPage.verifyRuleExists("EKG");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("kullanıcı Yeni Ekle butonuna tıklar")
    public void kullanıcı_yeni_ekle_butonuna_tıklar() {
        admissionPage.clickAutoServiceItemAddButton();
    }

    @When("kullanıcı yeni servis öğesi Kaydet butonuna tıklar")
    public void kullanıcı_kaydet_butonuna_tıklar() {
        admissionPage.clickAutoServiceItemSaveButton();
    }
    @And("kullanıcı {string} kuralı için düzenle butonuna tıklar")
    public void clickEdit(String ruleName) {
        admissionPage.clickEditForRule(ruleName);
    }
    @And("kullanıcı {string} kuralı için sil butonuna tıklar")
    public void clickdelete(String ruleName) {
        admissionPage.clickDeleteForRule(ruleName);
    }
    @Then("kullanıcı vizit tipinin {string} olarak güncellendiğini doğrular")
    public void verifyVisitTypeUpdated(String visitType) {
        admissionPage.verifyUpdatedVisitType(visitType);
    }
    @Then("kullanıcı {string} kuralının listede olmadığını doğrular")
    public void verifyRuleDeleted(String serviceItem) {
        admissionPage.verifyRuleNotExists(serviceItem);
    }
    @And("kullanıcı silme işlemini onaylar")
    public void confirmDelete() {
        admissionPage.clickDeleteConfirmYes();
    }


}


