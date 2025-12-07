@appointment
Feature:Randevu modülü - Raporlar

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır

  Scenario: Kullanıcı raporlar ekranına gider
    When Kullanıcı raporlar menüsüne tıklar
    Then Raporlar sayfası başarılı şekilde açılmalıdır
    When Kullanıcı Durum filtresinden "Bekliyor" değerini seçer
    Then Tablodaki tüm durum değerleri "Bekliyor" olmalıdır

  Scenario: Kullanıcı Bu Ay tarih filtresini uygular
    When Kullanıcı raporlar menüsüne tıklar
    Then Raporlar sayfası başarılı şekilde açılmalıdır
    When Kullanıcı tarih filtresinden "Bu Ay" seçimini yapar
    Then Listelenen kayıtların tamamı bu aya ait olmalıdır

  Scenario: Detaylı filtre ile hasta adı TAHA olan kaydı arar
    When Kullanıcı raporlar menüsüne tıklar
    Given Kullanıcı rapor sayfasında detaylı filtre butonuna tıklar
    When Kullanıcı rapor sayfasında hasta adı olarak "TAHA" girer
    And Kullanıcı rapor sayfasında detaylı filtreyi uygular
    Then Listede hasta adı olarak "TAHA" içeren kayıt bulunur

  Scenario: Rama Aalnı ile hasta adı TAHA olan kaydı arar
    When Kullanıcı raporlar menüsüne tıklar
    When Kullanıcı hasta arama alanına "Hastanur" yazar
    Then Listede hasta adı olarak "Hastanur" içeren kayıt bulunur

  Scenario: Özet Raporu ekranını görüntüleme
    When Kullanıcı raporlar menüsüne tıklar
    When Kullanıcı Özet Raporu butonuna tıklar
    Then Özet Raporu ekranı açılır
    And Kullanıcı tarih filtresini açar
    And Kullanıcı tarih filtresinden "Bu Ay" seçer
    Then Tabloda ayın biri ile bugün arasındaki tarih bilgisi gösterilmelidir


