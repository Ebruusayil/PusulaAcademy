@medical
Feature:Tıbbi işlemler - iş listesi

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir

  Scenario: Tıbbi işlemler modülü muayene ekleme - düzenleme - silme
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Muayene ekraninda yeni form kartina tiklanir
    And Muayene formu turu olarak Muayene Formu secilir
    And Form listesi acilir
    And Kalp rahatsizligi formu secilir ve uygulanir
    When Muayene formu uzerine gelinir
    And Muayene formu duzenle ikonuna tiklanir
    And Sikayet alani temizlenir ve yeni deger girilir
    And Kaydet butonuna tiklanir
    Then Muayene formu basariyla guncellenir
    When Muayene formu uzerine gelinir
    And Muayene formu sil ikonuna tiklanir
    And Silme islemi onaylanir
    Then Muayene formu basariyla silinir


  Scenario: Tıbbi işlemler Ameliyat ekleme - düzenleme - silme
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Muayene ekraninda yeni ameliyat form kartina tiklanir
    And Muayene formu turu olarak Ameliyat Raporu secilir
    And Form listesi acilir
    And Kalp raporu secilir ve uygulanir
    And Kaydet butonuna tiklanir
    When Ameliyat Raporu uzerine gelinir
    And Ameliyat raporu duzenle ikonuna tiklanir
    And Ameliyat ekibi alani temizlenir ve "Dr. Ahmet Yılmaz, Dr. Elif Kaya" girilir
    And Kaydet butonuna tiklanir
    Then Ameliyat Raporu basariyla guncellenir
    When Ameliyat Raporu uzerine gelinir
    When Ameliyat raporu sil ikonuna tiklanir
    And Silme islemi onaylanir
    Then Muayene formu basariyla silinir

  Scenario: Tıbbi işlemler Vital Bulgular ekleme - düzenleme - silme
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Muayene ekraninda yeni vital bulgular form kartina tiklanir
    And Muayene formu turu olarak vital bulgular secilir
    And Form listesi acilir
    And deneme raporu secilir ve uygulanir
    And Kaydet butonuna tiklanir
    When Ilk Vital Bulgular karti uzerine gelinir
    And Vital Bulgular duzenle ikonuna tiklanir
    And Agri aciklamasi alani "sancılı ağrı" olarak guncellenir
    And Kaydet butonuna tiklanir
    Then Vital bulgular basariyla guncellenir
    When Ilk Vital Bulgular karti uzerine gelinir
    When Vital Bulgular sil ikonuna tiklanir
    And Silme islemi onaylanir
    Then vital bulgu formu basariyla silinir

  Scenario: Vucut olcum bilgileri girilir ve kaydedilir
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Vucut olcumleri alanindaki oka tiklanir
    Then Vucut Olcum Bilgisi popup acilir
    When Boy alani "170" olarak girilir
    And Kilo alani "65" olarak girilir
    And Vucut olcum bilgileri kaydedilir
    Then Boy degeri "170" olarak goruntulenmelidir
    And Kilo degeri "65" olarak goruntulenmelidir


  Scenario: Ayni gun ikinci vucut olcumu kaydi yapilamaz
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Vucut olcumleri alanindaki oka tiklanir
    And Boy alani "170" olarak girilir
    And Kilo alani "80" olarak girilir
    And Kaydet butonuna tiklanir
    Then Ayni gun icin tekrar kayit yapilamaz uyari mesaji gorunur


  Scenario: Aşı Ekle formu bosken kaydet uyarilari goruntulenir
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Asi takvimi icin oka tiklar
    And Asi Ekle butonuna tiklar
    When Asi Ekle formunda Kaydet butonuna tiklar
    Then Asi secilmelidir uyari mesaji gorulmelidir

  Scenario: Asi basariyla eklenir
    When Kullanici Tibbi Islemler modulune tiklar
    When Detayli filtre acilir temizlenir ve uygulanir
    When Kullanici hasta arama alanina "MERVE DENEME" yazar ve enter'a basar
    Then Hasta Bilgileri alaninda "MERVE DENEME" gorunur
    When Detay butonuna tiklanir ve muayene ekrani acilir
    When Asi takvimi icin oka tiklar
    And Asi Ekle butonuna tiklar
    And Asi Uygulama Tipi olarak "Gerçek Zamanlı" secer
    And Asi olarak "BCG AŞISI" secer
    And Doz olarak "ÖZEL DURUM AŞI DOZU" secer
    And Periyot Tipi olarak "Doğumda" secer
    And Kaydet butonuna tiklar
    Then Asi basariyla kaydedilmelidir



  Scenario: Ozel Ilaclar sayfasi goruntulenir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir

  Scenario: Ozel Ilac arama calisir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir
    When Arama alanina "Contramal 11" yazilip Entera basilir
    Then Liste yalnizca "Contramal 11" iceren kayitlari gostermelidir

  Scenario: Ozel ilac basariyla eklenir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir
    When Yeni Ekle butonuna tiklanir
    And Ad alanina "Otomasyon Deneme" yazilir
    And Barkod alanina "121211212121" yazilir
    And Recete Turu olarak "Kırmızı" secilir
    And Kaydet butonuna tiklanir
    Then Ozel ilac basariyla kaydedilmelidir

  Scenario: Zorunlu alanlar bos birakilarak kaydetmeye calisilir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir
    When Yeni Ekle butonuna tiklanir
    And Kaydet butonuna tiklanir
    Then Ad alani icin "Ad alanı gereklidir." uyarisi gorulmelidir
    And Barkod alani icin "Barkod alanı gereklidir." uyarisi gorulmelidir
    And Recete Turu alani icin "Reçete Türü alanı gereklidir." uyarisi gorulmelidir

  Scenario: Ozel Ilac tekrar pasif edilebilir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir
    When Arama alanina "AXYZ" yazilip Entera basilir
    When "AXYZ" icin uc nokta menusune tiklanir
    And Düzenle menüsünden Pasif Et seçilir
    And Aksiyon onaylanir


  Scenario: Ozel Ilac tekrar aktif edilebilir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    Then Ozel Ilaclar sayfasi yuklenmis olmalidir
    When Özel İlaç Detayli filtre acilir temizlenir ve uygulanir
    When Arama alanina "AXYZ" yazilip Entera basilir
    When "AXYZ" icin uc nokta menusune tiklanir
    And Düzenle menüsünden Aktif Et seçilir
    And Aksiyon onaylanir
    Then Kaydin durumu "Aktif" olmalidir

  Scenario: Muayene Zorunlu Alanlar Sayfasına Gidilir
    When Kullanici Tibbi Islemler modulune tiklar
    When Tanımlar menüsüne tıklanır
    When Muayene Zorunlu Alanlar menusune tiklanir


