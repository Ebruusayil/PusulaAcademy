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









