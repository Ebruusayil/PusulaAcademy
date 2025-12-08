package tests.steps.medical;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import tests.pages.medical.medicalPage;
import tests.utilities.DriverFactory;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class MedicalSteps {

    private final medicalPage medicalPage;

    public MedicalSteps() {
        this.medicalPage = new medicalPage(DriverFactory.getDriver());
    }
    @When("Kullanici Tibbi Islemler modulune tiklar")
    public void kullanici_tibbi_islemler_modulune_tiklar() {
        medicalPage.clickTibbiIslemlerModule();
    }

    @When("Kullanici hasta arama alanina {string} yazar ve enter'a basar")
    public void kullanici_hasta_arama_alanina_yazar_ve_entera_basar(String hastaAdi) {
        medicalPage.searchPatientAndEnter(hastaAdi);
    }
    @Then("Hasta Bilgileri alaninda {string} gorunur")
    public void hasta_bilgileri_alaninda_gorunur(String hastaAdi) {
        medicalPage.assertPatientNameInTable(hastaAdi);
    }
    @When("Detayli filtre acilir temizlenir ve uygulanir")
    public void detayli_filtre_acilir_temizlenir_ve_uygulanir() {
        medicalPage.clearAndApplyDetailedFilter();
    }
    @When("Detay butonuna tiklanir ve muayene ekrani acilir")
    public void detay_butonuna_tiklanir_ve_muayene_ekrani_acilir() {
        medicalPage.clickDetayAndVerifyMuayenePageOpened();
    }
    @When("Muayene ekraninda yeni form kartina tiklanir")
    public void muayene_ekraninda_yeni_form_kartina_tiklanir() {
        medicalPage.clickNewExaminationCard();
    }
    @When("Muayene ekraninda yeni ameliyat form kartina tiklanir")
    public void muayene_ekraninda_yeni_ameliyat_form_kartina_tiklanir() {
        medicalPage.clickNewAmeliyatFormCard();
    }

    @When("Muayene ekraninda yeni vital bulgular form kartina tiklanir")
    public void muayene_ekraninda_yeni_vital_bulgular_kartina_tiklanir() {
        medicalPage.clickVitalBulgularFormCard();
    }

    @When("Muayene formu turu olarak Muayene Formu secilir")
    public void muayene_formu_turu_olarak_muayene_formu_secilir() {
        medicalPage.selectMuayeneFormType();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Muayene formu turu olarak Ameliyat Raporu secilir")
    public void muayene_formu_turu_olarak_Ameliyat_Raporu_secilir() {
        medicalPage.selectAmeliyatFormType();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Muayene formu turu olarak vital bulgular secilir")
    public void vital_oarak_vital_raporu_secilir() {
        medicalPage.selectVitalType();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Form listesi acilir")
    public void form_listesi_acilir() {
        medicalPage.openFormTemplateList();
    }

    @When("Kalp rahatsizligi formu secilir ve uygulanir")
    public void kalp_rahatsizligi_formu_secilir_ve_uygulanir() {
        medicalPage.selectKalpRahatsizligiFormAndApply();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Kalp raporu secilir ve uygulanir")
    public void kalp_raporu_secilir_ve_uygulanir() {
        medicalPage.selectKalpFormAndApply();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("deneme raporu secilir ve uygulanir")
    public void vital_bulgu_secilir_ve_uygulanir() {
        medicalPage.selectVitalAndApply();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @When("Ilk Vital Bulgular karti uzerine gelinir")
    public void hover_ilk_vital_bulgular() {
        medicalPage.hoverFirstVitalBulgular();
    }


    @When("Muayene formu uzerine gelinir")
    public void muayene_formu_uzerine_gelinir() {
        medicalPage.hoverMuayeneForm();
    }

    @When("Ameliyat Raporu uzerine gelinir")
    public void ameliyat_raporu_uzerine_gelinir() {
        medicalPage.hoverAmeliyatRaporu();
    }

    @And("Muayene formu duzenle ikonuna tiklanir")
    public void muayene_formu_duzenle_ikonuna_tiklanir() {
        medicalPage.clickEditIcon();
    }

    @And("Sikayet alani temizlenir ve yeni deger girilir")
    public void sikayet_alani_temizlenir_ve_yeni_deger_girilir() {
        medicalPage.updateSikayetText("kalp ağrısı düzenlendi 2");
    }


    @And("Kaydet butonuna tiklanir")
    public void kaydet_butonuna_tiklanir() {
        medicalPage.clickKaydet();
    }

    @Then("Muayene formu basariyla guncellenir")
    public void muayene_formu_basariyla_guncellenir() {
        medicalPage.verifyFormUpdated();
    }
    @Then("Ameliyat Raporu basariyla guncellenir")
    public void ameliyat_raporu_basariyla_guncellenir() {
        medicalPage.verifyAmeliyatEkibiUpdated(
                "Dr. Ahmet Yılmaz, Dr. Elif Kaya"
        );
    }

    @Then("Vital bulgular basariyla guncellenir")
    public void vital_bulgular_basariyla_guncellenir() {
        medicalPage.verifyVitalBulgularAgriAciklamasiUpdated("sancılı ağrı");
    }


    @And("Ameliyat ekibi alani temizlenir ve {string} girilir")
    public void ameliyat_ekibi_duzenlenir(String ekip) {
        medicalPage.editAmeliyatEkibi(ekip);
    }

    @And("Agri aciklamasi alani {string} olarak guncellenir")
    public void agri_aciklamasi_alani_guncellenir(String text) {
        medicalPage.editVitalAgriAciklamasi(text);
    }


    @When("Muayene formu sil ikonuna tiklanir")
    public void muayene_formu_sil_ikonuna_tiklanir() {
        medicalPage.clickDeleteIcon();
    }
    @When("Ameliyat raporu sil ikonuna tiklanir")
    public void ameliyat_raporu_sil_ikonuna_tiklanir() {
        medicalPage.clickDeleteIconInAmeliyatRaporu();
    }
    @When("Ameliyat raporu duzenle ikonuna tiklanir")
    public void ameliyat_raporu_duzenle_ikonuna_tiklanir() {
        medicalPage.clickEditIconInAmeliyatRaporu();
    }
    @When("Vital Bulgular duzenle ikonuna tiklanir")
    public void click_edit_icon_in_vital_bulgular() {
        medicalPage.clickEditIconInVitalBulgular();
    }
    @When("Vital Bulgular sil ikonuna tiklanir")
    public void click_delete_icon_in_vital_bulgular() {
        medicalPage.clickDeleteIconInVitalBulgular();
    }

    @And("Silme islemi onaylanir")
    public void silme_islemi_onaylanir() {
        medicalPage.confirmDelete();
    }

    @Then("Muayene formu basariyla silinir")
    public void muayene_formu_basariyla_silinir() {
        Assert.assertTrue(medicalPage.isMuayeneFormDeleted());
    }
    @Then("vital bulgu formu basariyla silinir")
    public void vital_bulgular_basariyla_silinir() {
        Assert.assertTrue(medicalPage.isVitalBulgularDeleted());
    }

    @When("Vucut olcumleri alanindaki oka tiklanir")
    public void vucut_olcumleri_okuna_tiklanir() {
        medicalPage.clickVucutOlcumleriArrow();
    }

    @Then("Vucut Olcum Bilgisi popup acilir")
    public void vucut_olcum_popup_acilir() {
        medicalPage.waitForVucutOlcumDialog();
    }

    @When("Boy alani {string} olarak girilir")
    public void boy_girilir(String boy) {
        medicalPage.enterBoy(boy);
    }

    @And("Kilo alani {string} olarak girilir")
    public void kilo_girilir(String kilo) {
        medicalPage.enterKilo(kilo);
    }

    @And("Vucut olcum bilgileri kaydedilir")
    public void vucut_olcum_kaydedilir() {
        medicalPage.clickVucutOlcumKaydet();
    }
    @Then("Boy degeri {string} olarak goruntulenmelidir")
    public void boy_degeri_kontrol(String boy) {
        Assert.assertTrue(
                "Boy degeri ekranda goruntulenmedi!",
                medicalPage.isBoyValueDisplayed(boy)
                );
    }

    @Then("Kilo degeri {string} olarak goruntulenmelidir")
    public void kilo_degeri_kontrol(String kilo) {
        Assert.assertTrue(
                "Kilo degeri ekranda goruntulenmedi!",
                medicalPage.isKiloValueDisplayed(kilo)
                );
    }
    @Then("Ayni gun icin tekrar kayit yapilamaz uyari mesaji gorunur")
    public void ayni_gun_icin_tekrar_kayit_yapilamaz_uyarisi_kontrol_edilir() {
        Assert.assertTrue(
                "Ayni gun icin kayit yapilabilir olmamali!",
                medicalPage.isDuplicateDateWarningDisplayed()
                );
    }

    @And("Alerjiler kartindaki oka tiklar")
    public void alerjiler_okuna_tiklar() {
        medicalPage.clickAlerjilerArrow();
    }

    @Then("Hasta ozgecmisi ekrani acilmalidir")
    public void hasta_ozgecmisi_ekrani_acilir() {
        medicalPage.verifyHastaOzgecmisiOpened();
    }

    @When("Alerjiler alanindaki arti butonuna tiklar")
    public void alerjiler_arti_butonuna_tiklar() {
        medicalPage.clickAlerjiPlus();
    }

    @And("Alerji turu olarak {string} secer")
    public void alerji_turu_secer(String tur) {
        medicalPage.selectAlerjiTuru(tur);
    }

    @And("Alerji adi olarak {string} secer")
    public void alerji_adi_secer(String ad) {

        medicalPage.selectAlerjiAdi(ad);
    }

    @And("Ekle butonuna tiklar")
    public void ekle_butonuna_tiklar() {
        medicalPage.clickEkle();
    }

    @Then("Alerji basariyla eklenmis olmalidir")
    public void alerji_eklenmis_olmali() {
        Assert.assertTrue(medicalPage.isAlerjiAdded("Polen"));
    }
    @When("Aliskanlik adi olarak {string} girilir")
    public void aliskanlik_adi_girilir(String value) {
        medicalPage.enterAliskanlikAdi(value);
    }
    @When("Soygecmis kartindaki arti butonuna tiklar")
    public void soygecmis_artiya_tiklar() {
        medicalPage.clickSoygecmisPlusButton();
    }

    @When("Soygecmis kisisi olarak {string} secer")
    public void soygecmis_kisi_secer(String kisi) {
        medicalPage.selectSoygecmisKisi(kisi);
    }
    @When("Asi takvimi icin oka tiklar")
    public void asi_takvimi_oka_tiklar() {

        medicalPage.clickAsiTakvimiArrow();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @Then("Asi takvimi ekrani acilmalidir")
    public void asi_takvimi_ekrani_acilmalidir() {
        Assert.assertTrue(medicalPage.isAsiTakvimiDialogOpen());
    }

    @And("Asi Ekle butonuna tiklar")
    public void asi_ekle_butonuna_tiklar() {
        medicalPage.clickAsiEkleButton();
    }

    @When("Asi Ekle formunda Kaydet butonuna tiklar")
    public void asi_ekle_formunda_kaydet_butonuna_tiklar() {
        medicalPage.clickAsiKaydetButton();
    }

    @Then("Asi secilmelidir uyari mesaji gorulmelidir")
    public void asi_secilmelidir_uyari_mesaji_gorulmelidir() {
        Assert.assertTrue(medicalPage.isAsiRequiredWarningVisible());
    }


    @When("Asi Uygulama Tipi olarak {string} secer")
    public void asi_uygulama_tipi_olarak_secer(String value) {
        medicalPage.selectDropdownByLabel("Aşı Uygulama Tipi", value);
    }

    @When("Asi olarak {string} secer")
    public void asi_olarak_secer(String value) {
        medicalPage.selectDropdownByLabel("Aşı", value);
    }

    @When("Doz olarak {string} secer")
    public void doz_olarak_secer(String value) {
        medicalPage.selectDropdownByLabel("Doz", value);
    }

    @When("Periyot Tipi olarak {string} secer")
    public void periyot_tipi_olarak_secer(String value) {
        medicalPage.selectDropdownByLabel("Periyot Tipi", value);
    }

    @When("Kaydet butonuna tiklar")
    public void kaydet_butonuna_tiklar() {
        medicalPage.clickKaydetButton();
    }

    @Then("Asi basariyla kaydedilmelidir")
    public void asi_basariyla_kaydedilmelidir() {
        medicalPage.verifyAsiSaved();
    }
    @Given("Randevu sayfası yüklendi")
    public void randevu_sayfasi_yuklendi() {
        medicalPage.waitAppointmentPageLoaded();
    }
    @When("Servis öğesi bulunamadı kartına tıklanır")
    public void servis_ogesi_kartina_tiklanir() {
        medicalPage.clickEmptyServiceItemCard();
    }

    @When("{string} hizmeti aranır ve seçilir2")
    public void hizmet_aranir_ve_secilir(String hizmet) {
        medicalPage.searchAndSelectService(hizmet);
    }

    @Then("{string} hizmetinin listede olduğu görülür")
    public void hizmetin_listede_oldugu_gorulur(String hizmet) {
        Assert.assertTrue(
                "❌ Hizmet grid listesinde bulunamadı: " + hizmet,
                medicalPage.isServiceListedInGrid(hizmet)
        );
    }
    @When("Servis öğesi kaydet butonuna basılır")
    public void servis_ogesi_kaydet_butonuna_basilir() {
        medicalPage.clickSaveServiceItem();
    }
    @Then("Hizmet listesi görüntülenir")
    public void hizmet_listesi_goruntulenir() {
        medicalPage.waitHizmetListesiVisible();
    }

    @Then("Hizmet listesinde {string} yer alır")
    public void hizmet_listesinde_yer_alir(String hizmetAdi) {
        medicalPage.verifyServiceListedInHizmetListesi(hizmetAdi);
    }
    BigDecimal invoiceAmount;
    BigDecimal halfAmount;

    @When("Fatura satırındaki ekle butonuna tıklanır")
    public void fatura_ekle_butonuna_tiklanir() {
        medicalPage.clickInvoiceAddButton();
    }

    @Then("Fatura tutarı alınır")
    public void fatura_tutari_alinir() {
        invoiceAmount = medicalPage.getInvoiceTotalAmount();
    }
    @When("Finans kartina gider")
    public void finans_kartina_gider() {
        medicalPage.clickFinansKarti();
    }

    @When("Fatura tutarının yarısı ödeme alanına girilir")
    public void fatura_tutarinin_yarisi_girilir() {
        halfAmount = invoiceAmount.divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);
        medicalPage.enterPaymentAmount(halfAmount);
    }

    @When("Ödeme ekle butonuna basılır")
    public void odeme_ekle_butonuna_basilir() {
        medicalPage.clickAddPaymentButton();
    }

    @Then("Ödeme başarıyla eklendiği görülür")
    public void odeme_basarili_eklenir() {
        medicalPage.verifyPaymentAdded(halfAmount);
    }
    @When("Kredi Kartı ödeme yöntemi seçilir")
    public void kredi_karti_odeme_yontemi_secilir() {
        medicalPage.selectCreditCardPayment();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

    }
    @When("Nakit ödeme yöntemi seçilir")
    public void nakt_karti_odeme_yontemi_secilir() {
        medicalPage.selectCaschPayment();
    }

    @When("Fatura Olustur butonuna tiklar")
    public void fatura_olustur_butonuna_tiklar() {
        medicalPage.clickCreateInvoice();
    }
    @When("Ödeme Al butonuna tiklar")
    public void ödeme_al_butonuna_tiklar() {
        medicalPage.clickGetPayment();
    }
    @When("Indirim yapilir ve hizmet bedeli guncellendi mi kontrol edilir")
    public void indirim_yapilir_ve_kontrol_edilir() {

        BigDecimal firstBedel = medicalPage.getHizmetBedeli();
        medicalPage.clickIndirimPlus();

        BigDecimal indirimTutar = new BigDecimal("50");

        medicalPage.selectIndirimTutarRadio();
        medicalPage.enterIndirimTutar(indirimTutar);
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        medicalPage.clickKaydet();

    }
    @When("Tedavi plani artiya tiklar")
    public void tedavi_plani_artiya_tiklar() {
        medicalPage.clickTedaviPlanlariPlus();
    }

    @And("Tedavi paketi olarak {string} secilir")
    public void tedavi_paketi_olarak_secilir(String paketAdi) {
        medicalPage.searchAndSelectTreatmentPackage(paketAdi);
    }

    @And("Tedavi plani cop butonuna tiklayarak silinir")
    public void tedavi_plani_cop_butonuna_tiklayarak_silinir() {
        medicalPage.clickDeleteTreatmentPlan();
    }

    @Then("Tedavi plani tutari sifir dolar olmalidir")
    public void tedavi_plani_tutari_sifir_dolar_olmalidir() {
        medicalPage.assertTotalIsZero();
    }

    @And("Tedavi plani Kaydet butonuna basar")
    public void tedavi_plani_kaydet_butonuna_basar() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        medicalPage.clickKaydet();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Tedavi Planlari ok butonuna tiklar")
    public void tedavi_planlari_ok_butonuna_tiklar() {
        medicalPage.clickTedaviPlanlariOkButton();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Tedavi plani {string} icin uc nokta menusune tiklar")
    public void tedavi_plani_uc_nokta_menusune_tiklar(String planAdi) {
        medicalPage.clickTedaviPlaniMoreButton(planAdi);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @And("Acilan menude {string} secenegine tiklar")
    public void acilan_menude_secenegine_tiklar(String menuText) {
        medicalPage.clickMenuItemByText(menuText);
    }

    @When("Fatura ve Odeme ok butonuna tiklar")
    public void fatura_ve_odeme_ok_butonuna_tiklar() {
        medicalPage.clickFaturaVeOdemeOkButton();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    @And("Acilan menude Odeme Al secenegine tiklar")

    public void acilan_menude_odeme_al_secenegine_tiklar() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        medicalPage.clickGetPayment();

    }

    @When("Hasta {string} icin fatura uc nokta menusune tiklar")
    public void hasta_icin_fatura_uc_nokta_menusune_tiklar(String hastaAdi) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        medicalPage.clickInvoiceMoreButtonByPatient(hastaAdi);
    }

    @Then("Odeme durumu {string} olarak gorulmelidir")
    public void odeme_durumu_olarak_gorulmelidir(String expectedStatus) {
        medicalPage.verifyPaymentStatus(expectedStatus);
    }
    @And("Acilan menude iptal secenegine tiklar")
    public void iptal_secenegine_tiklar() {

        medicalPage.clickCancelMenuItem();

    }

    @When("Iptal onayi verilir")
    public void iptal_onayi_verilir() {
        medicalPage.confirmCancelPopup();
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @When("Acilan iptal popupi kapatilir")
    public void acilan_iptal_popupi_kapatilir() {
        medicalPage.closeCancelPopup();
    }
    @Then("Tabloda odeme durumu {string} olarak gorulmelidir")
    public void tabloda_odeme_durumu_olarak_gorulmelidir(String expectedStatus) {
        medicalPage.assertPaymentStatusInTable(expectedStatus);
    }

    @When("Ilgili servis satirindaki uc nokta butonuna tiklar")
    public void ilgili_servis_satirindaki_uc_nokta_butonuna_tiklar() {
        medicalPage.clickMoreButtonOnServiceRow();
    }

    @When("Servis Ogesini Iptal Et secenegine tiklar")
    public void servis_ogesini_iptal_et_secenegine_tiklar() {
        medicalPage.clickCancelServiceItem();
    }

    @Then("Servis ogesi basariyla iptal edilmelidir")
    public void servis_ogesi_basariyla_iptal_edilmelidir() {
        medicalPage.verifyServiceItemCancelled();
    }

    @When("Tanımlar menüsüne tıklanır")
    public void tanimlar_menusune_tiklanir() {
        medicalPage.clickDefinitionsMenu();
    }

    @Then("Ozel Ilaclar sayfasi yuklenmis olmalidir")
    public void ozel_ilaclar_sayfasi_yuklenmis_olmali() {
        medicalPage.verifyCustomDrugsPageLoaded();
    }
    @When("Arama alanina {string} yazilip Entera basilir")
    public void arama_alanina_yazilir(String text) {
        medicalPage.searchDrugByName(text);
    }

    @Then("Liste yalnizca {string} iceren kayitlari gostermelidir")
    public void liste_kontrol_edilir(String text) {
        Assert.assertTrue(
                "Filtrelenen kayitlar beklenen sonucu icermiyor!",
                medicalPage.verifyDrugNameFiltered(text)
                );
    }

    @When("Yeni Ekle butonuna tiklanir")
    public void yeni_ekle_tiklanir() {

        medicalPage.clickYeniEkle();
    }

    @When("Ad alanina {string} yazilir")
    public void ad_alanina_yazilir(String text) {
        medicalPage.fillAd(text);
    }
    @When("Ad alani düzenlenir {string} yazilir")
    public void ad_alaninı_düzenlenir(String text) {
        medicalPage.editAd(text);
    }

    @When("Barkod alanina {string} yazilir")
    public void barkod_alanina_yazilir(String barkod) {
        medicalPage.fillBarkod(barkod);
    }

    @When("Recete Turu olarak {string} secilir")
    public void recete_turu_secilir(String tur) {
        medicalPage.selectReceteTuru(tur);
    }


    @Then("Ozel ilac basariyla kaydedilmelidir")
    public void kayit_dogrulanir() {
        Assert.assertTrue(
                medicalPage.isDrugCreated("Otomasyon Deneme")
        );
    }

    @Then("Ad alani icin {string} uyarisi gorulmelidir")
    public void ad_validation(String text) {
        Assert.assertTrue(medicalPage.isValidationMessageVisible(text));
    }

    @Then("Barkod alani icin {string} uyarisi gorulmelidir")
    public void barkod_validation(String text) {
        Assert.assertTrue(medicalPage.isValidationMessageVisible(text));
    }

    @Then("Recete Turu alani icin {string} uyarisi gorulmelidir")
    public void recete_validation(String text) {
        Assert.assertTrue(medicalPage.isValidationMessageVisible(text));
    }



    @Then("{string} icin uc nokta menusune tiklanir")
    public void click_three_dots(String drugName) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        medicalPage.clickThreeDotsForDrug(drugName);
    }

    @Then("Duzenle secenegi secilir")
    public void click_edit() {
        medicalPage.clickEditOption();
    }
    @When("Düzenle menüsünden Pasif Et seçilir")
    public void pasif_et_secili() {
        medicalPage.clickPasifEtOption();
    }

    @When("Düzenle menüsünden Aktif Et seçilir")
    public void aktif_et_secili() {
        medicalPage.clickAktifEtOption();
    }

    @And("Aksiyon onaylanir")
    public void aksiyon_onaylanir() {
        medicalPage.confirmAction();
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    @Then("Kaydin durumu {string} olmalidir")
    public void kaydin_durumu_olmalidir(String expectedStatus) {
        Assert.assertTrue(medicalPage.verifyStatus(expectedStatus));
    }
    @When("Özel İlaç Detayli filtre acilir temizlenir ve uygulanir")
    public void clear_and_apply_detailed_filter() {
        medicalPage.clearAndApplyDetailedFilterForDrugs();
    }
    @When("Muayene Zorunlu Alanlar menusune tiklanir")
    public void open_examination_required_fields_page() {
        medicalPage.openExaminationRequiredFieldsPage();
    }

    @And("Muayene formu turu olarak {string} secilir")
    public void form_turu_secilir(String formType) {
        medicalPage.selectDropdownByLabel("Form Türü", formType);
    }


}
