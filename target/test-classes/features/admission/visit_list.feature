@VisitList
Feature: Vizit Listesi Yönetimi
  Kullanıcı vizit kayıtlarını görüntülemek için
  vizit listesi sayfasını açabilmelidir.

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    And kullanıcı Hasta Kabul modülüne gider

  Scenario: Vizit Listesi sayfası menüden açılabilmelidir
    When kullanıcı Vizit Listesi menüsüne tıklar
    Then Vizit Listesi sayfası açılmalıdır

  Scenario: Detaylı Arama paneli açılıp kapanabilmelidir
    When kullanıcı Vizit Listesi menüsüne tıklar
    And kullanıcı Detaylı Arama butonuna tıklar
    Then Detaylı Arama paneli görüntülenmelidir
    When kullanıcı Detaylı Arama panelini kapatır
    Then Detaylı Arama paneli kapanmış olmalıdır

  Scenario: Şube filtresi ile vizitler şubeye göre filtrelenmelidir
    When kullanıcı Vizit Listesi menüsüne tıklar
    And kullanıcı Detaylı Arama butonuna tıklar
    And kullanıcı Şube alanından "Çankaya" şubesini seçer
    And kullanıcı Detaylı Arama filtresini uygular
    Then listelenen tüm vizit kayıtlarının şubesi "Çankaya" olmalıdır

  Scenario: Tüm filtrelerin uygulanması ve ardından temizlenmesi ile kayıt sayısının değişmesi gerekir
    When kullanıcı Vizit Listesi menüsüne tıklar
    When arama alani temizlenir ve enter tusuna basilir
    And kullanıcı Detaylı Arama butonuna tıklar
    And kullanıcı Şube alanından "Çankaya" şubesini seçer
    And kullanıcı Departman olarak "KBB" seçer
    And kullanıcı Doktor olarak "Uzm. Dt. Aişe YILMAZ" seçer
    And kullanıcı Geliş Tipi olarak "Poliklinik" seçer
    And kullanıcı Detaylı Arama filtresini uygular
    Then tüm vizit kayıtları seçilen filtrelere uygun listelenmelidir
    And kullanıcı filtre sonrası kayıt sayısını kaydeder
    And kullanıcı Detaylı Arama butonuna tıklar
    And kullanıcı filtreleri temizler ve paneli kapatır
    Then kayıt sayısının temizle sonrası değişmiş olması gerekir

  Scenario: Sayfa başına öğe sayısı değiştiğinde tablo güncellenmelidir
    When kullanıcı Vizit Listesi menüsüne tıklar
    And kullanıcı Sayfa başına öğe sayısını "10" olarak seçer
    Then pagination doğrulanmalıdır

  Scenario: Bu Ay filtresi kayıt sayısını artırmalıdır
    When kullanıcı Vizit Listesi menüsüne tıklar
    And kullanıcı tarih filtresine tıklar
    And kullanıcı bu ay seçeneğini seçmeden önce kayıt sayısını alır
    And kullanıcı bu ay seçeneğine tıklar
    Then kullanıcı bu ay seçeneğini seçtikten sonra kayıt sayısını alır


