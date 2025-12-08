package tests.steps.catalog;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import tests.pages.catalog.catalogPage;
import tests.utilities.DriverFactory;

public class CatalogSteps {
    private final catalogPage catalogPage;

    public CatalogSteps() {
        this.catalogPage = new catalogPage(DriverFactory.getDriver());
    }
    @Given("Katalog modülüne girer")
    public void katalog_modülüne_girer() {
        catalogPage.goToCatalogModule();
    }


    @Then("katalog sayfası başarıyla yüklenmiş olmalıdır")
    public void katalog_sayfasi_basariyla_yuklenmis_olmalidir() {
        catalogPage.verifyCatalogPageLoaded();
    }


    @When("kullanıcı kategori tiplerinde Yeni Ekle butonuna tıklar")
    public void kullanici_yeni_ekle_tiklar() {
        catalogPage.clickNewCategoryTypeButton();
    }

    @And("kullanıcı kategori adını {string} olarak girer")
    public void kullanici_kategori_adi_girer(String ad) {
        catalogPage.enterCategoryTypeName(ad);
    }

    @And("kullanıcı servis türünü {string} olarak seçer")
    public void kullanici_servis_turu_secer(String tur) {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        catalogPage.selectServiceType(tur);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @And("kullanıcı kategori eklerken açıklama olarak {string} yazar")
    public void kullanici_aciklama_yazar(String aciklama) {
        catalogPage.enterDescription(aciklama);
    }

    @And("kullanıcı kategori kaydını tamamlar")
    public void kullanici_kaydet() {
        catalogPage.saveCategoryType();
    }

    @Then("kategori tipi {string} başarıyla oluşturulmuş olmalıdır")
    public void kategori_tipi_olusturulmus_olmalidir(String ad) {
        catalogPage.verifyCategoryTypeCreated(ad);
    }

    @Then("kategori tipi {string} kategori sayfasında görünmelidir")
    public void kategori_tipi_kategori_sayfasinda_gorunmelidir(String ad) {
        catalogPage.goToCategoryPage();

        catalogPage.verifyCategoryExistsInList(ad);
    }
    @Then("zorunlu alan hata mesajı {string} gösterilmelidir")
    public void zorunlu_alan_hata_mesaji_gosterilmelidir(String mesaj) {
        catalogPage.verifyRequiredFieldMessage(mesaj);
    }
    @Then("kullanıcı sayfa büyüklüğünü {int} olarak seçer")
    public void page_count_should_be_correct(int size) {
        catalogPage.selectPageSize(size);
    }
    @Then("sayfa büyüklüğü {int} seçildiğinde sayfa sayısı doğru olmalıdır")
    public void sayfa_sayisi_dogru_olmalidir(int size) {
        catalogPage.verifyPageCount(size);
    }

    @When("kullanıcı kategori tipi arama alanına {string} yazar")
    public void kullanici_arama_yapar(String text) {
        catalogPage.searchCategoryByName(text);
    }

    @Then("ilk satırın adı {string} içermelidir")
    public void ilk_satir_kontrol(String expected) {
        String actual = catalogPage.getFirstRowName();
        if (!actual.toLowerCase().contains(expected.toLowerCase()))
            throw new AssertionError("Beklenen: " + expected + " ama bulunan: " + actual);
    }

    @When("kullanıcı ilk satırı siler")
    public void ilk_satiri_siler() {
        catalogPage.deleteFirstRow();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("kullanıcı ilk satırı düzenler")
    public void ilk_satiri_düzenler() {
        catalogPage.editFirstRow();
    }
    @Then("silme işlemi başarıyla tamamlanmalıdır")
    public void silme_islemi_basarili_olmalidir() {
        catalogPage.verifyNoRecordsMessage();
    }
    @And("kullanıcı açıklamayı {string} olarak düzeltti")
    public void kullaniciAciklamayiDuzenler(String text) {
        catalogPage.editDescription(text);
    }

    @Then("Düzenleme işlemi tamamlanmalıdır")
    public void düzenleme_islemi_basarili_olmalidir() {
        catalogPage.verifyEditRecordsMessage();
    }
    @Then("kategori sayfasına gidilir")
    public void goToCategoryPage()
    {
        catalogPage.goToCategoryPage();
    }
    @And("kategoriye {string} alt kategori olarak {string} eklenir")
    public void kategoriye_alt_kategori_eklenir(String kategori, String altKategori) {
        catalogPage.addSubCategory(kategori, altKategori);
    }
    @And("kategoride {string} duzenlenir")
    public void kategoride_duzenlenir(String altKategoriAdi) {
        catalogPage.clickEditForSubCategory(altKategoriAdi);
    }
    @When("kullanıcı kategori adını {string} olarak günceller")
    public void kullanici_kategori_adini_gunceller(String yeniAd) {
        catalogPage.updateCategoryName(yeniAd);
    }

    @When("kullanıcı kategori kaydet butonuna tıklar")
    public void kullanici_kaydet_butonuna_tiklar() {
        catalogPage.clickSave();
    }

    @Then("kategori popup kapanmalıdır")
    public void kategori_popup_kapanmalidir() {
        catalogPage.waitForPopupToClose();
    }
    @Then("kategori adı {string} olarak güncellenmiş olmalıdır")
    public void kategori_adi_guncellenmis_olmalidir(String beklenenAd) {
        Assert.assertTrue(
                "Kategori ismi güncellenmedi!",
                catalogPage.isCategoryUpdated(beklenenAd)
                );
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @Then("kategori {string} listede bulunmamalıdır")
    public void kategori_listede_bulunmamalidir(String kategoriAdi) {

        Assert.assertTrue(
                "Kategori silinmemiş veya halen listede görünüyor!", catalogPage.isCategoryDeleted(kategoriAdi)
                );
    }

    @And("kategoride {string} sil butonuna tıklanır")
    public void deleteSubCategory(String altKategoriAdi) {
        catalogPage.clickDeleteForSubCategory(altKategoriAdi);
    }

    @And("Açılan pencereden onay verilir")
    public void clickYesyBtn() {
        catalogPage.clickYesBtn();

    }

    @When("kullanıcı Kan Testleri kategorisine gider")
    public void kullanici_kan_testleri_kategorisine_gider() {
        catalogPage.clickLeftCategory("Kan Testleri");
    }
    @When("kullanıcı {string} servisine ait üç noktaya tıklar")
    public void kullanici_servisine_uc_noktaya_tiklar(String servisAdi) {
        catalogPage.clickServiceActions(servisAdi);
    }
    @When("kullanıcı silme işlemine tıklar")
    public void kullanici_silme_islemine_tiklar() {
        catalogPage.clickDeleteAction();
    }

    @When("kullanıcı servis öğesi olarak {string} arar ve seçer")
    public void kullanici_servis_ogesi_olarak_arar_ve_secer(String itemName) {
        catalogPage.searchAndSelectServiceItem(itemName);
        catalogPage.clickServiceFromSearchResults(itemName);

    }
    @Then("Hizmetler sayfasına gidilir")
    public void goToServicesPage()
    {
        catalogPage.goToServicesPage();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("arama sonucunda ilgili hizmetler listelenmelidir {string}")
    public void arama_sonucunda_ilgili_hizmetler_listelenmelidir(String expected) {
        Assert.assertTrue(
                "Arama sonuçları beklenen değeri içermiyor!",
                catalogPage.isSearchResultCorrect(expected)
                );
    }
    @When("Durum alanına {string} yazılır")
    public void durum_alanina_yazilir(String option) {
        catalogPage.selectFromServiceItemDropdown("Durum", option);
    }
    @When("Alt tür alanına {string} yazılır")
    public void alt_tür_alanina_yazilir(String option) {
        catalogPage.selectFromServiceItemDropdown("Alt Tür", option);
    }


    @Then("liste sadece {string} içeren hizmetleri göstermelidir")
    public void liste_sadece_icerene_gostermelidir(String text) {
        Assert.assertTrue(
                "Filtreleme hatalı! Beklenen içerik bulunamadı.",
                catalogPage.isServiceNameFilteredCorrectly(text)
                );
    }
    @When("Detaylı arama butonuna tıklar")
    public void detayli_arama_butonuna_tiklar() {
        catalogPage.clickDetailedFilterButton();
    }

    @When("Detaylı arama panelinde uygula butonuna tıklar")
    public void detayli_arama_panelinde_uygula_tiklar() {
        catalogPage.clickApplyFilterButton();
    }
    @When("Yeni Ekle butonuna tıklar")
    public void yeni_ekle_butonuna_tiklar() {
        catalogPage.clickAddNewButton();
    }
    @When("boş şekilde Kaydet butonuna basar")
    public void bos_kaydet_butonuna_basar() {
        catalogPage.clickSaveButton();
    }
    @Then("zorunlu alan uyarıları görünmelidir")

    public void zorunlu_alan_uyarilari_gorunmelidir() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue(
                "Uyarılar görünmedi!",
                catalogPage.isRequiredWarningsVisible()
        );
    }
    @When("Ad alanına {string} yazılır")
    public void ad_alanina_yazilir(String name) {
        catalogPage.writeServiceName(name);
    }
    @When("Kaydet butonuna basar")
    public void kaydet_butonuna_basar() {
        catalogPage.clickSaveButton();
    }

    @When("sayfa boyutu 100 yapılır")
    public void sayfa_boyutu_100_yapilir() {
        catalogPage.changePageSizeTo100();
    }
    @When("arama alanına {string} yazılır")
    public void arama_alanina_yazilir(String text) {
        catalogPage.searchServiceByName(text);
    }
    @Then("arama sonucunda servis adı {string} olarak gelmelidir")
    public void arama_sonucunda_servis_adi_olarak_gelmelidir(String expected) {
        Assert.assertTrue(
                "Adı kolonu filtre sonucunu doğru göstermiyor!",
                catalogPage.isServiceCreatedAndListed(expected)
        );
    }
    @When("kullanıcı {string} servisini pasif etmek için  üç noktaya tıklar")
    public void kullanici_uc_noktaya_tiklar(String servisAdi) {
        catalogPage.clickServiceActionsToPassive(servisAdi);
    }
    @And("kullanıcı pasif et butonuna tıklar")
    public void kullanici_pasif_butonuna_tiklar() {
        catalogPage.clickPassiveBtn();
    }
}

