package tests.steps.resources;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import tests.pages.resources.resourcesPage;
import tests.utilities.DriverFactory;

public class ResourceSteps {
    private final resourcesPage resourcesPage;

    public ResourceSteps() {
        this.resourcesPage = new resourcesPage(DriverFactory.getDriver());
    }
    @Given("Kaynaklar modülüne girer")
    public void kaynaklar_modülüne_girer() {
        resourcesPage.goToResourceModule();
    }


    @Then("Kaynaklar sayfası başarıyla yüklenmiş olmalıdır")
    public void kaynaklar_sayfasi_basariyla_yuklenmis_olmalidir() {
        resourcesPage.verifyResourcePageLoaded();
    }
    @When("Yeni departman ekle butonuna basar")
    public void yeni_ekle_butonuna_basar() {
        resourcesPage.clickAddNewDepartment();
    }

    @When("Departman kaydet butonuna basar")
    public void kaydet_butonuna_basar() {
        resourcesPage.clickSaveDepartment();
    }

    @Then("Zorunlu alan uyarı mesajları görünmelidir")
    public void zorunlu_alan_uyarı_mesajları_görünmelidir() {
        Assert.assertTrue(resourcesPage.areErrorMessagesDisplayed());
    }
    @When("Kod alanına {string} yazar")
    public void kod_alanına_yazar(String kod) {
        resourcesPage.writeKod(kod);
    }

    @When("Ad alanına {string} yazar")
    public void ad_alanına_yazar(String ad) {
        resourcesPage.writeAd(ad);
    }

    @When("Departman Türü olarak {string} seçer")
    public void departman_türü_olarak_seçer(String value) {
        resourcesPage.selectDropdown("Departman Türü", value);
    }

    @When("Branş olarak {string} seçer")
    public void branş_olarak_seçer(String value) {
        resourcesPage.selectBrans(value);
    }

    @Then("Kaynak {string} listelenmiş olmalıdır")
    public void yeni_kaynak_başarıyla_eklenmiş_olmalıdır(String text) {
        Assert.assertTrue(resourcesPage.isRecordPresentInTable(text));
    }
    @Then("Tabloda {string} kaydı görünmemelidir")
    public void tabloda_kayıt_görünmemelidir(String value) {
        Assert.assertTrue(resourcesPage.isRecordNotPresentInTable(value));
    }
    @When("İptal butonuna basar")
    public void iptal_butonuna_basar() {
        resourcesPage.clickIptal();
    }
    @When("Kullanıcı arama kutusuna {string} yazar ve Enter'a basar")
    public void kullanici_arama_yapar(String text) {
        resourcesPage.search(text);
    }
    @When("Kullanıcı sayfa başına öğe sayısını {string} olarak seçer")
    public void kullanici_sayfa_boyutu_secer(String size) {
        resourcesPage.selectPageSize(size);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("Sayfa başına öğe sayısı {string} olarak ayarlanmış olmalıdır")
    public void sayfa_boyutu_ayarlanmis_olmalidir(String size) {
        Assert.assertTrue(resourcesPage.isPageSizeSelected(size));
    }

    @When("Kullanıcı filtre butonuna tıklar")
    public void kullanici_filtre_butonuna_tiklar() {
        resourcesPage.openFilter();

    }

    @When("Temizle butonuna basar")
    public void temizle_basar() {
        resourcesPage.clickClear();
    }

    @When("Uygula butonuna basar")
    public void uygula_basar() {
        resourcesPage.clickUygula();
    }

    @When("Detaylı filtre ekranında Departman Türü olarak {string} seçer")
    public void departman_turu_sec(String value) {
        resourcesPage.selectFilterDropdown("Departman Türü", value);
    }

    @When("Detaylı filtre ekranında Durum olarak {string} seçer")
    public void durum_sec(String value) {
        resourcesPage.selectFilterDropdown("Durum", value);
    }

    @Then("Listedeki tüm sonuçların Departman Türü kolonunda {string} olmalıdır")
    public void departman_kolon_kontrol(String expected) {
        Assert.assertTrue(resourcesPage.isAllDepartmanTuru(expected));
    }

    @Then("Listedeki tüm sonuçların Durum kolonunda {string} olmalıdır")
    public void durum_kolon_kontrol(String expected) {
        Assert.assertTrue(resourcesPage.isAllDurum(expected));
    }
    @When("Kullanıcı {string} kodlu kaydın düzenle menüsünü açar")
    public void kullanici_action(String kod) {
        resourcesPage.clickServiceActions(kod);

    }
    @When("Kullanıcı {string} kodlu kaydın düzenle menüsünden düzenle butonuna tıklar")
    public void kullanici_edit_action(String kod) {
        resourcesPage.clickEditInActionMenu();
    }
    @When("Kullanıcı {string} kodlu kaydın düzenle menüsünden Pasif Et butonuna tıklar")
    public void kullaniciPasifEtİslemYapar(String kod ) {
        resourcesPage.selectPassiveOption();
    }
    @When("Kullanıcı {string} kodlu kaydın düzenle menüsünden Aktif Et butonuna tıklar")
    public void kullaniciAkifEtİslemYapar(String kod ) {
        resourcesPage.selectActiveOption();
    }


    @When("Ad alanını {string} olarak günceller")
    public void ad_guncelle(String yeniAd) {
        resourcesPage.updateAd(yeniAd);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Düzenleme kaydet butonuna basar")
    public void duzenleme_kaydet() {
        resourcesPage.clickSaveDepartment();
    }

    @Then("Tabloda ad kolonunda {string} görünmelidir")
    public void ad_kolon_kontrol(String ad) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        Assert.assertTrue(resourcesPage.isNamePresentInTable(ad));
    }
    @And("Açılan pencereden durum değişikliğine onay verilir")
    public void clickYesyBtn() {
        resourcesPage.clickYesBtn();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @Given("Kullanıcı Personel Yönetimi sayfasına gider")
    public void kullanici_personel_yonetimi_sayfasina_gider() {
        resourcesPage.goToStaffManagement();
    }

    @When("Kullanıcı Yeni Ekle butonuna tıklar")
    public void kullanıcı_yeni_ekle_butonuna_tıklar() {
        resourcesPage.clickYeniEkle();
    }

    @When("Kullanıcı boş kaydet butonuna basar")
    public void kullanıcı_boş_kaydet_butonuna_basar() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        resourcesPage.addNewDevice();
    }

    @Then("Zorunlu alan uyarıları görünmelidir")
    public void zorunlu_alan_uyarilari_gorunmelidir() {
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Ad zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Soyad zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Görünen Ad zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Cinsiyet zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Doğum Tarihi zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Departmanlar zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Ana Departman zorunludur"));
    }

    @When("Kullanıcı Ad alanına {string} yazar")
    public void kullanıcı_ad_alanına_yazar(String ad) {
        resourcesPage.enterTextByLabel("Ad", ad);
    }

    @When("Kullanıcı Soyad alanına {string} yazar")
    public void kullanıcı_soyad_alanına_yazar(String soyad) {
        resourcesPage.enterTextByLabel("Soyad", soyad);
    }

    @When("Kullanıcı Görünen Ad alanına {string} yazar")
    public void kullanıcı_gorunen_ad_alanına_yazar(String gorunenAd) {
        resourcesPage.enterTextByLabel("Görünen Ad", gorunenAd);
    }

    @When("Kullanıcı Cinsiyet olarak {string} seçer")
    public void kullanıcı_cinsiyet_olarak_secer(String cinsiyet) {
        resourcesPage.selectDropdown("Cinsiyet", cinsiyet);
    }

    @When("Kullanıcı Doğum Tarihi alanına {string} yazar")
    public void kullanıcı_dogum_tarihi_alanına_yazar(String tarih) {
        resourcesPage.setDatePickerValue(By.cssSelector("input[aria-label='datepicker']"), 15, 2, 2025);

    }
    @When("Kullanıcı Departmanlar olarak {string} seçer")
    public void kullanıcı_departmanlar_olarak_secer(String dep) {
        resourcesPage.selectDepartman(dep);
    }

    @When("Kullanıcı Ana Departman olarak {string} seçer")
    public void kullanıcı_ana_departman_olarak_secer(String dep) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        resourcesPage.selectAnaDepartman(dep);
    }

    @When("Kullanıcı personeli kaydeder")
    public void kullanıcı_personeli_kaydeder() {
        resourcesPage.clickKaydet();
    }

    @Then("Personel listede {string} olarak görünmelidir")
    public void personel_listede_olarak_gorunmelidir(String gorunenAd) {
        Assert.assertTrue(resourcesPage.isPersonVisible(gorunenAd));
    }
    @When("Kullanıcı Kulanıcı olarak {string} seçer")
    public void kullanıcı_kullanıcı_olarak_secer(String user) {
        resourcesPage.selectDropdown("Kullanıcı", user);
    }
    @When("Kullanıcı {string} isimli personelin aksiyon menüsünü açar")
    public void kullanıcı_personelin_aksiyon_menusunu_acar(String personelName) {
        resourcesPage.clickPersonelActions(personelName);
    }
    @When("Kullanıcı arama alanına {string} yazar ve Enter'a basar")
    public void kullanıcı_arama_yapar(String name) {
        resourcesPage.searchPerson(name);
    }
    @Then("Listede {string} ismi görünmelidir")
    public void listede_isim_gorunmelidir(String name) {
        Assert.assertTrue("Arama sonucu bulunamadı!", resourcesPage.isPersonInList(name));
    }
    @When("Kullanıcı Oda ve Cihaz sayfasına gider")
    public void kullanıcı_oda_ve_cihaz_sayfasina_gider() {
        resourcesPage.goToOdaCihazPage();
    }

    @Then("Oda ve Cihaz sayfasının yüklendiğini doğrular")
    public void oda_ve_cihaz_sayfasinin_yuklendigini_dogrular() {
        resourcesPage.verifyOdaCihazPageLoaded();
    }
    @When("Kullanıcı Oda ve Cihaz sayfasında Yeni Ekle butonuna basar")
    public void kullanıcı_oda_ve_cihaz_sayfasinda_yeni_ekle_butonuna_basar() {
        resourcesPage.clickYeniEkle();
    }
    @Then("Oda Cihaz zorunlu alan uyarıları görünmelidir")
    public void oda_cihaz_zorunlu_alan_uyarilari() {
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Ad zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Departmanlar zorunludur"));
        Assert.assertTrue(resourcesPage.isValidationMessageVisible("Şube zorunludur"));

    }
    @When("Kullanıcı Oda ve Cihaz formunu boş bırakarak Kaydet butonuna basar")
    public void oda_cihaz_formunu_bos_kaydet() {
        resourcesPage.clickKaydet();
    }
    @When("Kullanıcı Şube olarak {string} seçer")
    public void subeSecer(String sube) {
        resourcesPage.selectSube(sube);
    }
    @When("Kullanıcı filteleme ekranında Şube olarak {string} seçer")
    public void subeSecerDetailFilter(String sube) {
        resourcesPage.selectSubeDetailFiler(sube);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Kullanıcı Tip olarak {string} seçer")
    public void tipSecer(String tip) {
        resourcesPage.selectTip(tip);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Kullanıcı OdaCihaz Ad olarak {string} yazar")
    public void odaCihazAdYazar(String ad) {
        resourcesPage.writeOdaCihazAd(ad);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }

    @When("Kullanıcı Oda ve Cihaz sayfasında Ekle butonuna basar")
    public void kullanıcı_oda_ve_cihaz_sayfasinda_ekle_butonuna_basar() {
        resourcesPage.clickSaveDevice();
    }

    @When("Kullanıcı yeni oda cihaz Departmanı olarak {string} seçer")
    public void kullanıcı_departmanlar_oda_olarak_secer(String dep) {
        resourcesPage.selectDepartmanNewDevice(dep);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Detaylı Filtre Uygula butonuna basar")
    public void detail_filter_uygula_basar() {
        resourcesPage.clickDetailFilterUygula();
    }
}
