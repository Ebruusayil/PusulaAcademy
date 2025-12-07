@RoomDevice
Feature:Kaynaklar modülü - Oda Cihaz Yönetimi
  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    Given Kaynaklar modülüne girer

  Scenario: Oda ve Cihaz kayıt formunda zorunlu alan uyarıları görüntülenmelidir
    When Kullanıcı Oda ve Cihaz sayfasına gider
    Then Oda ve Cihaz sayfasının yüklendiğini doğrular
    And Kullanıcı Yeni Ekle butonuna tıklar
    And Kullanıcı Oda ve Cihaz formunu boş bırakarak Kaydet butonuna basar
    Then Oda Cihaz zorunlu alan uyarıları görünmelidir

  Scenario: Kullanıcı Oda ve Cihaz Ekleme Akışı
    When Kullanıcı Oda ve Cihaz sayfasına gider
    Then Oda ve Cihaz sayfasının yüklendiğini doğrular
    And Kullanıcı Yeni Ekle butonuna tıklar
    And Kullanıcı OdaCihaz Ad olarak "__Test Cihazı 02" yazar
    And Kullanıcı Tip olarak "Cihaz" seçer
    And Kullanıcı yeni oda cihaz Departmanı olarak "Aile Terapisti 6" seçer
    And Kullanıcı Şube olarak "Altındağ" seçer
    And Kullanıcı Oda ve Cihaz sayfasında Ekle butonuna basar


  Scenario: Kullanıcı Oda ve Cihaz kaydı pasif etme Akışı
    When Kullanıcı Oda ve Cihaz sayfasına gider
    Then Oda ve Cihaz sayfasının yüklendiğini doğrular
    Then Listede "__Test Cihazı 02" ismi görünmelidir
    When Kullanıcı "__Test Cihazı 02" isimli personelin aksiyon menüsünü açar
    When Kullanıcı "__Test Cihazı 02" kodlu kaydın düzenle menüsünden Pasif Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir

  Scenario: Kullanıcı Oda ve Cihaz düzenleme Akışı
    When Kullanıcı Oda ve Cihaz sayfasına gider
    Then Oda ve Cihaz sayfasının yüklendiğini doğrular
    Then Listede "108" ismi görünmelidir
    When Kullanıcı "108" isimli personelin aksiyon menüsünü açar
    When Kullanıcı "108" kodlu kaydın düzenle menüsünden düzenle butonuna tıklar
    And Ad alanını "109" olarak günceller
    And Düzenleme kaydet butonuna basar

  Scenario: Kullanıcı Oda ve Cihaz Detaylı Filtreleme Akışı
    When Kullanıcı Oda ve Cihaz sayfasına gider
    Then Oda ve Cihaz sayfasının yüklendiğini doğrular
    And Kullanıcı filtre butonuna tıklar
    And Kullanıcı yeni oda cihaz Departmanı olarak "Aile Terapisti 6" seçer
    And Kullanıcı filteleme ekranında Şube olarak "Altındağ" seçer
    And Detaylı Filtre Uygula butonuna basar