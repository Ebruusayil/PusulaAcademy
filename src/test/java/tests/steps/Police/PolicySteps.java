package tests.steps.Police;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tests.pages.policy.policyPage;
import tests.utilities.DriverFactory;

public class PolicySteps {

    private final policyPage policyPage;

    public PolicySteps() {
        this.policyPage = new policyPage(DriverFactory.getDriver());
    }

    @And("kullanıcı Paketler sayfasına gider")
    public void goToPackagesPage() {
        policyPage.goToPackagesPage();
    }

    @Then("Paketler sayfasının açıldığını doğrular")
    public void verifyPackagesPageLoaded() {
        policyPage.verifyPackagesPageLoaded();
    }

    @And("kullanıcı Yeni Poliçe Ekle butonuna tıklar")
    public void clickYeniEkle() {
        policyPage.clickNewPolicy();
    }

    @And("kullanıcı paket adı olarak {string} yazar")
    public void kullaniciPaketAdiYazar(String name) {
        policyPage.setPackageName(name);
    }

    @And("kullanıcı süre olarak {string} gün girer")
    public void kullaniciSureGirer(String days) {
        policyPage.setDays(days);
    }

    @And("kullanıcı para birimi olarak {string} seçer")
    public void kullaniciParaBirimiSecer(String currency) {
        policyPage.selectCurrency(currency);
    }

    @And("kullanıcı açıklama olarak {string} yazar")
    public void kullaniciAciklamaYazar(String desc) {
        policyPage.setDescription(desc);
    }

    @And("kullanıcı Servis Öğesi olarak {string} seçer")
    public void selectServiceItem(String serviceName) {
        policyPage.selectServiceItem(serviceName);
    }

    @And("kullanıcı paket kaydını tamamlar")
    public void savePackage() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        policyPage.clickKaydet();
    }
    @Then("paket {string} başarıyla eklenmiş olmalıdır")
    public void paket_basariyla_eklenmis_olmalidir(String packageName) {
        policyPage.verifyPackageAdded(packageName);
    }

    @Then("kullanıcı {string} araması yapar ve sonuç doğru gelmelidir")
    public void search_and_verify(String text) {
        policyPage.searchAndVerify(text);
    }
    @When("kullanıcı {string} paketini düzenlemek için açar")
    public void paketiDuzenlemekIcinAcar(String name) {
        policyPage.clickEditOnPackage(name);
    }
    @Then("kullanıcı paket bilgilerini düzenler")
    public void paketBilgileriniDuzenler() {
        policyPage.editPackageDetails();
    }
    @When("kullanıcı {string} paketini silmek için açar")
    public void paketiSilmekIcinAcar(String name) {
        policyPage.clickDeleteOnPackage(name);
    }
    @Then("paket {string} başarıyla güncellenmiş olmalıdır")
    public void paketBasariylaGuncellenmisOlmalidir(String name) {
        policyPage.verifyPackageUpdated(name);
    }
    @Then("paket {string} başarıyla silinmiş olmalıdır")
    public void paketBasariylaSilinmisOlmalidir(String packageName) {
        policyPage.verifyPackageDeleted(packageName);
    }
    @And("kullanıcı police silme işlemini onaylar")
    public void confirmDelete() {
        policyPage.clickDeleteConfirmYes();
    }
    @Then("paket {string} eklenmemiş olmalıdır")
    public void paketEklenmemisOlmalidir(String packageName) {
        policyPage.verifyPackageNotAdded(packageName);
    }
    @And("kullanıcı iptal butonuna basar")
    public void clickCancel() {
        policyPage.clickCancel();
    }
    @And("kullanıcı servis öğesini siler")
    public void kullaniciServisOgesiniSiler() {
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        policyPage.clickDeleteServiceItem();
    }
    @And("kullanıcı {string} paketini açar ve servis öğelerini kontrol eder")
    public void kullaniciPaketiAcarVeServisOgesiniKontrolEder(String packageName) {
        policyPage.clickEditOnPackage(packageName);
    }
    @Then("popup içinde {string} servis öğesi görünmelidir")
    public void popupIcindekiServisOgesiGorunmelidir(String item) {
        policyPage.verifyServiceItemInsidePopup(item);
    }
    @When("kullanıcı sayfa başına {string} kayıt seçer")
    public void select_page_size(String size) {
        policyPage.selectPageSize(size);
    }
    @When("kullanıcı detaylı filtreleme ekranını açar")
    public void kullanici_detayli_filtreleme_acar() {
        policyPage.openDetailedFilter();
    }

    @And("kullanıcı detaylı filtrelemede max fiyata {string} yazar")
    public void kullanici_max_fiyat_yazar(String value) {
        policyPage.enterMaxPrice(value);
    }
    @And("kullanıcı filtreyi kaydeder")
    public void kullanici_filtreyi_kaydeder() {
        policyPage.applyFilter();
    }
    @Then("listedeki tutarlar {int} değerinin altında olmalıdır")
    public void listedeki_tutarlar_altinda_olmalidir(Integer maxValue) {
        policyPage.verifyAllAmountsAreUnder(maxValue);
    }

}
