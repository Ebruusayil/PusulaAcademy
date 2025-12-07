
@Resource
Feature:Kaynaklar modülü
Background:
Given kullanıcı giriş sayfasındadır
And giriş sayfası görüntülenmiş olmalıdır
And kullanıcı "Hacettepe" müşterisini seçer
And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
And kullanıcı kontrol panelini görmelidir

Scenario: Kaynaklar modülüne giriş
Given Kaynaklar modülüne girer
Then Kaynaklar sayfası başarıyla yüklenmiş olmalıdır

  Scenario: Zorunlu alanların boş bırakılması durumunda uyarı mesajları görünmelidir
    Given Kaynaklar modülüne girer
    When Yeni departman ekle butonuna basar
    And Departman kaydet butonuna basar
    Then Zorunlu alan uyarı mesajları görünmelidir

  Scenario: Kullanıcı yeni bir kaynak başarıyla ekler
    Given Kaynaklar modülüne girer
    When Yeni departman ekle butonuna basar
    And Kod alanına "KOD123" yazar
    And Ad alanına "Test Departman" yazar
    And Branş olarak "ACİL TIP" seçer
    And Departman kaydet butonuna basar
    Then Kaynak "Test Departman" listelenmiş olmalıdır

  Scenario: Kullanıcı bilgileri doldurur ama İptal'e basarak kaydı eklemez
    Given Kaynaklar modülüne girer
    When Yeni departman ekle butonuna basar
    And Kod alanına "TEST123" yazar
    And Ad alanına "İptal Test" yazar
    And Branş olarak "ACİL TIP" seçer
    And İptal butonuna basar
    Then Tabloda "İptal Test" kaydı görünmemelidir

  Scenario: Kullanıcı arama kutusunu kullanarak departman arar
    Given Kaynaklar modülüne girer
    When Kullanıcı arama kutusuna "Test Departman" yazar ve Enter'a basar
    Then Kaynak "Test Departman" listelenmiş olmalıdır

  Scenario: Kullanıcı sayfa başına öğe sayısını 10 olarak değiştirir
    Given Kaynaklar modülüne girer
    When Kullanıcı sayfa başına öğe sayısını "10" olarak seçer
    Then Sayfa başına öğe sayısı "10" olarak ayarlanmış olmalıdır

  Scenario: Kullanıcı detaylı filtre ile İdari Birim ve Pasif filtrelerini uygular
    Given Kaynaklar modülüne girer
    When Kullanıcı filtre butonuna tıklar
    And Temizle butonuna basar
    And Uygula butonuna basar
    And Kullanıcı filtre butonuna tıklar
    And Detaylı filtre ekranında Departman Türü olarak "İdari Birim" seçer
    And Detaylı filtre ekranında Durum olarak "Pasif" seçer
    And Uygula butonuna basar
    Then Listedeki tüm sonuçların Departman Türü kolonunda "İdari Birim" olmalıdır
    And Listedeki tüm sonuçların Durum kolonunda "Pasif" olmalıdır

  Scenario: Kullanıcı aktif departmanı pasif hale getirir
    Given Kaynaklar modülüne girer
    When Kullanıcı filtre butonuna tıklar
    And Temizle butonuna basar
    And Uygula butonuna basar
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünü açar
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünden düzenle butonuna tıklar
    And Ad alanını "Test Departman Düzenlendi" olarak günceller
    And Düzenleme kaydet butonuna basar
    Then Tabloda ad kolonunda "Test Departman Düzenlendi" görünmelidir
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünü açar
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünden Pasif Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünü açar
    When Kullanıcı "KOD123" kodlu kaydın düzenle menüsünden Aktif Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir



