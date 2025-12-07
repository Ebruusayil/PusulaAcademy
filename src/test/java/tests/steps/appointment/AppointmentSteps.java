package tests.steps.appointment;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import tests.pages.appointment.appointmentPage;
import tests.utilities.DriverFactory;
import static junit.framework.TestCase.assertTrue;

public class AppointmentSteps {
    private final appointmentPage appointmentPage;

    public AppointmentSteps() {
        this.appointmentPage = new appointmentPage(DriverFactory.getDriver());
    }
    @When("Kullanıcı Randevu modülüne gider")
    public void kullanici_randevu_modulune_gider() {
        appointmentPage.goToAppointmentModule();
    }

    @When("Kullanıcı Tanımlar sayfasına gider")
    public void kullanici_tanimlar_sayfasina_gider() {
        appointmentPage.goToDefinitions();
    }
    @Then("Randevu modülü açılmalıdır")
    public void randevu_modulu_acilmalidir() {
        Assert.assertTrue(appointmentPage.isAppointmentPageOpened());
    }
    @Then("Randevu modülü Tanımlar sayfası açılmalıdır")
    public void tanimlar_sayfasi_acilmalidir() {
        Assert.assertTrue(appointmentPage.isDefinitionsPageOpened());
    }
    @When("Yeni randevu tipi Ekle butonuna tıklar")
    public void yeniEkleTiklar() {
        appointmentPage.clickAddNewAppointmentType();
    }

    @When("Randevu Tipi Ad alanına {string} yazar")
    public void adAlaninaYazar(String ad) {
        appointmentPage.fillName(ad);
    }
    @When("Randevu Tipi Adını  {string} olarak düzenler")
    public void adAlaninıDüzenler(String ad) {
        appointmentPage.fillNameEdit(ad);
    }
    @When("Randevu Tip olarak {string} seçer")
    public void tipOlarakSecer(String tip) {
        appointmentPage.selectDropdownByLabel("Tip", tip);
    }

    @When("Renk olarak {string} seçer")
    public void renkOlarakSecer(String renk) {
        appointmentPage.selectDropdownByLabel("Renk", renk);
    }

    @When("Yeni Randevu Tipi Kaydet butonuna basar")
    public void kaydetButonunaBasar() {
        appointmentPage.clickSaveAppointmentType();
    }

    @Then("Yeni randevu tipi başarıyla eklenmiş olmalıdır")
    public void kayitBasariylaEklendi() {
        Assert.assertTrue(appointmentPage.isSuccessToastVisible());
    }
    @Then("Yeni eklenen kaydın listede {string} olarak görünmesi gerekir")
    public void yeniKaydinListedeGorunmesiGerekir(String ad) {
        Assert.assertTrue(appointmentPage.isRecordPresentInTable(ad));
    }

    @When("Kullanıcı İptal butonuna basar")
    public void kullanici_iptal_butonuna_basar() {
        appointmentPage.clickCancel();
    }


    @When("Kullanıcı detaylı filtre butonuna tıklar")
    public void detayliFiltreTiklar() {
        appointmentPage.clickDetailFilterButton();
    }

    @When("Kullanıcı detaylı filtre Temizle butonuna basar")
    public void temizleBasar() {
        appointmentPage.clickClear();
    }


    @When("Kullanıcı Uygula butonuna basar")
    public void uygulaBasar() {
        appointmentPage.clickUygula();
    }
    @Then("Liste {string} rengine göre filtrelenmiş olmalıdır")
    public void liste_renge_gore_filtrelenmeli(String renk) {
        Assert.assertTrue(appointmentPage.isColorFilteredCorrectly(renk));
    }
    @When("Kullanıcı {string} isimli randevu tipinin aksiyon menüsünü açar")
    public void kullanıcı_randevu_tipinin_aksiyon_menusunu_acar(String randevuType) {
        appointmentPage.clickAppointmetTypeActions(randevuType);
    }

    @Then("randevu tipi Listesinde {string} ismi görünmelidir")
    public void listede_randevu_tipi_gorunmelidir(String name) {
        Assert.assertTrue("Arama sonucu bulunamadı!", appointmentPage.isAppointmetTypeInList(name));
    }
    @When("Kullanıcı {string} isimli randevu tipinin düzenle menüsünden Paisf Et butonuna tıklar")
    public void kullaniciPasifEtİslemYapar(String kod ) {
        appointmentPage.selectPassiveOption();
    }
    @When("Kullanıcı {string} isimli randevu tipinin düzenle menüsünden Düzenle butonuna tıklar")
    public void kullaniciDüzenleİslemYapar(String kod ) {
        appointmentPage.selectEditOption();
    }
    @When("Kullanıcı {string} isimli randevu kuralının düzenle menüsünden sil butonuna tıklar")
    public void kullaniciSilİslemYapar(String kod ) {
        appointmentPage.selectDeleteOption();
    }
    @When("Kullanıcı {string} isimli randevu tipinin düzenle menüsünden Aktif Et butonuna tıklar")
    public void kullaniciAktifEtİslemYapar(String kod ) {
        appointmentPage.selectActiveOption();
    }
    @Then("{string} kaydının durumu {string} olmalıdır")
    public void kaydin_durumu_olmalidir(String name, String durum) {
        Assert.assertTrue(appointmentPage.isRowStatus(name, durum));
    }

    @When("Kullanıcı arama alanına {string} yazar")
    public void kullanıcı_arama_alanina_yazar(String text) {
        appointmentPage.searchInAppointment(text);
    }
    @Then("Arama sonucunda {string} görünmelidir")
    public void arama_sonucunda_gorunmelidir(String text) {
        Assert.assertTrue(appointmentPage.isSearchResultVisible(text));
    }
    @Then("Kurallar sayfası açılmalıdır")
    public void kurallar_sayfasi_acilmalidir() {
        Assert.assertTrue(appointmentPage.isAppointmentRulesPageOpened());
        System.out.println("✔ Kurallar sayfası açıldı");
    }
    @When("Kullanıcı Kurallar sayfasına gider")
    public void kullanici_kurallar_sayfasina_gider() {
        appointmentPage.goToAppointmentRules();
    }
    @When("Kullanıcı Yeni kural Ekle butonuna tıklar")
    public void kullanici_yeni_ekle_butonuna_tiklar() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.clickAddNewRule();
    }
    @When("Minimum yaş olarak {string} girer")
    public void minimum_yas_girer(String value) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.setMinimumYas(value);
    }

    @When("Maksimum yaş olarak {string} girer")
    public void maksimum_yas_girer(String value) {
        appointmentPage.setMaximumYas(value);
    }

    @When("Departman olarak {string} seçer")
    public void departman_secer(String d) {
        appointmentPage.selectRuleDepartman(d);
    }

    @When("Açıklama olarak {string} yazar")
    public void aciklama_yazar(String text) {
        appointmentPage.fillAciklama(text);
    }
    @When("Açıklama {string} olarak düzenlenir")
    public void aciklama_düzenlenir(String text) {
        appointmentPage.fillEditAciklama(text);
    }
    @Then("Kural {string} başarılı şekilde eklenmelidir")
    public void kural_başarılı_şekilde_eklenmelidir(String expected) {
        Assert.assertTrue(
                "❌ Kural tabloya eklenmedi! Aranan Tip: " + expected,
                appointmentPage.isRulePresentInTable(expected)
                );
    }
    @And("Kullanıcı Randevu Kural Türü olarak {string} seçer")
    public void kullanici_randevu_kural_turu_olarak_secer(String tur) {
        appointmentPage.selectRuleType(tur);
    }

    @Then("Tip {string} listede olmamalidir")
    public void tip_listede_olmamalidir(String tip) {
        Assert.assertFalse(appointmentPage.isTipInList(tip));
    }
    @Then("Ayni kural uyarisi gosterilmelidir")
    public void ayni_kural_uyarisi_gosterilmelidir() {
        Assert.assertTrue(
                appointmentPage.isToastMessageVisible(
                        "Uyarı",
                        "Bu kural tipi için seçilen departman zaten başka bir kuralda tanımlanmış."
                )
        );
    }
    @When("Kullanıcı raporlar menüsüne tıklar")
    public void kullanıcı_raporlar_menüsüne_tıklar() {
        appointmentPage.goToReportsPage();
    }

    @Then("Raporlar sayfası başarılı şekilde açılmalıdır")
    public void raporlar_sayfası_başarılı_şekilde_açılmalıdır() {
        appointmentPage.verifyReportsPageLoaded();
    }
    @When("Kullanıcı Durum filtresinden {string} değerini seçer")
    public void kullanıcı_durum_filtresinden_değerini_seçer(String value) {
        appointmentPage.selectDurum(value);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @Then("Tablodaki tüm durum değerleri {string} olmalıdır")
    public void tablodaki_tum_durum_degerleri_olmalidir(String expected) {
        appointmentPage.verifyDurumColumn(expected);
    }
    @When("Kullanıcı tarih filtresinden {string} seçimini yapar")
    public void kullanıcı_tarih_filtresinden_bu_ay_seçimini_yapar(String text) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.selectDateRange(text);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("Listelenen kayıtların tamamı bu aya ait olmalıdır")
    public void listelenen_kayıtların_tamamı_bu_aya_ait_olmalıdır() {
        boolean result = appointmentPage.areAllDatesInCurrentMonth();
        Assert.assertTrue("Liste içinde bu aya ait olmayan tarih bulundu!", result);

        System.out.println("✔ Tüm tarihler bu aya ait.");
    }
    @When("Hasta  Ad alanına {string} yazar")
    public void hastaAdAlaninaYazar(String ad) {
        appointmentPage.fillName(ad);
    }
    @Given("Kullanıcı rapor sayfasında detaylı filtre butonuna tıklar")
    public void kullanıcı_detaylı_filtre_butonuna_tıklar() {
        appointmentPage.openDetailedFilter();
    }

    @When("Kullanıcı rapor sayfasında hasta adı olarak {string} girer")
    public void kullanıcı_hasta_adı_olarak_girer(String hastaAdi) {
        appointmentPage.enterPatientName(hastaAdi);
    }

    @When("Kullanıcı rapor sayfasında detaylı filtreyi uygular")
    public void kullanıcı_detaylı_filtreyi_uygular() {
        appointmentPage.applyDetailedFilter();
    }

    @Then("rapor sayfasında Listede hasta adı {string} olan kayıtlar görüntülenir")
    public void listede_hasta_adı_olan_kayıtlar_görüntülenir(String hastaAdi) {
        assertTrue(appointmentPage.isPatientNameFilteredCorrectly(hastaAdi));
    }

    @Then("Listede hasta adı olarak {string} içeren kayıt bulunur")
    public void listede_hasta_adı_kontrol_edilir(String name) {
        assertTrue(appointmentPage.isPatientExistInList(name));
    }
    @When("Kullanıcı hasta arama alanına {string} yazar")
    public void kullanıcı_arama_alani_yazar(String text) {
        appointmentPage.searchByText(text);
    }

    @When("Kullanıcı Özet Raporu butonuna tıklar")
    public void kullanıcı_özet_raporu_butonuna_tıklar() {
        appointmentPage.clickSummaryReport();
    }

    @Then("Özet Raporu ekranı açılır")
    public void özet_raporu_ekranı_açılır() {
        appointmentPage.verifySummaryReportOpened();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Kullanıcı tarih filtresini açar")
    public void kullanıcı_tarih_filtresini_açar() {
        appointmentPage.openDateRangePreset();
    }

    @When("Kullanıcı tarih filtresinden {string} seçer")
    public void kullanıcı_tarih_filtresinden_seçer(String text) {
        appointmentPage.selectDatePreset(text);
    }
    @Then("Tabloda ayın biri ile bugün arasındaki tarih bilgisi gösterilmelidir")
    public void tabloda_ayin_biri_ile_bugun_arasindaki_tarih_bilgisi_gosterilmelidir() {
        appointmentPage.expandAndValidateDateRange();
    }

    @When("Filtrele butonuna tıklar")
    public void filtrele_butonuna_tıklar() {
        appointmentPage.clickFilterButton();
    }

    @When("Filtre paneli açılır")
    public void filtre_paneli_acilir() { appointmentPage.openFilterPanel(); }

    @When("doktor filtresi temizlenir")
    public void doktor_filtresi_temizlenir() { appointmentPage.clearDoctorFilterTokens(); }

    @When("doktor olarak {string} seçilir ve filtre uygulanır")
    public void doktor_secilir_ve_filtre_uygulanir(String doktor) {
        appointmentPage.selectDoctorAndApply(doktor);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Randevu ekranında Departman olarak {string} seçer")
    public void randevu_ekraninda_departman_olarak_secer(String departman) {
        appointmentPage.selectDepartment(departman);
    }
    @When("Filtreleme işlemi kabul edilir")
    public void filtreleme_islemi_kabul_edilir() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.clickAcceptButton();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Uygun bir zaman dilimine tıklanır")
    public void uygun_bir_zaman_dilimine_tiklanir() {
        appointmentPage.clickTargetSlot();
    }

    @When("Hasta arama alanına {string} yazar")
    public void hasta_arama_alanina_yazar(String text) {
        appointmentPage.searchPatient(text);
    }

    @When("Hasta listesinden {string} seçer")
    public void hasta_listesinden_secer(String patientName) {
        appointmentPage.selectPatientFromList(patientName);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    @Then("Geçmiş tarih için uyarı mesajı gösterilmelidir")
    public void gecmis_tarih_uyari() {
        String toast = appointmentPage.waitToastTextFromContainer(5);
        assertTrue(toast.contains("Geçmiş tarihe randevu alınamaz"));
    }
    @When("Randevu tarih alanına dünden bir gün önceki tarih girilir")
    public void randevu_tarih_alanina_gecmis_tarih_girilir() {
        appointmentPage.enterPastDateIntoAppointmentDate();
    }

    @Then("{string} uyarı mesajı görüntülenmelidir")
    public void uyari_mesaji_goruntulenmelidir(String expectedMessage) {
        appointmentPage.verifyValidationMessage(expectedMessage);
    }
    @When("Randevu notu alanına {string} yazılır")
    public void randevu_notu_alanina_yazilir(String note) {
        appointmentPage.enterAppointmentNote(note);
    }

    @When("Kaydet butonuna tıklanır")
    public void kaydet_butonuna_tiklanir() {
        appointmentPage.clickSaveButton();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("{string} Randevu Kartına tıklanılır")
    public void kaydet_butonuna_tiklanir(String name) {
        appointmentPage.openAppointmentCard(name);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Check-in butonuna tıklanır")
    public void check_in_butonuna_tiklanir() {
        appointmentPage.clickCheckInButton();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    int initialGeldiCount;

    @When("Hasta kartında geldi sayısı alınır")
    public void hasta_kartinda_geldi_sayisi_alinir() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        initialGeldiCount = appointmentPage.getGeldiCount();
        System.out.println("İlk Geldi = " + initialGeldiCount);
    }

    @Then("Geldi sayısının arttığı görülür")
    public void geldi_sayisinin_arttigi_gorulur() {
        appointmentPage.waitGeldiCountChanged(initialGeldiCount);

        int newCount = appointmentPage.getGeldiCount();
        System.out.println("Yeni Geldi = " + newCount);

        Assert.assertNotEquals(initialGeldiCount, newCount);
    }

    @When("randevu tarihi bugün ve saat en yakın olarak girilir")
    public void randevu_tarih_saat_sure_otomatik() {
        appointmentPage.fillDateTimeAndDurationForNow();
    }

    @When("admission tiklanir")
    public void admission_tiklanir(){ appointmentPage.clickAdmissionSimple();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Finans kart butonuna tıklanır")
    public void finance_card_tiklanir(){ appointmentPage.clickFinanceCardSimple();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("hasta kabul kaydedilir")
    public void hasta_kabul_kaydedilir(){
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.saveAdmissionSimple(); }
    @When("Etkinlik tabina tiklanir")
    public void etkinlik_tabina_tiklanir() {
        appointmentPage.clickEtkinlikTab();
    }

    @When("Aciklama alanina {string} yazilir")
    public void aciklama_alanina_yazilir(String text) {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.enterEtkinlikAciklama(text);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Etkinlik Kaydet butonuna tiklanir")
    public void etkinlik_kaydet_butonuna_tiklanir() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        appointmentPage.clickKaydet();
    }
    @When("Etkinlik silinir ve onaylanir")
    public void etkinlik_silinir_ve_onaylanir() {
        appointmentPage.deleteEventAndConfirm();
    }

}