@catalog
Feature:Katalog modülü

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir

  Scenario: Katalog modülüne giriş
    Given Katalog modülüne girer
    Then katalog sayfası başarıyla yüklenmiş olmalıdır

  Scenario: Kategori Tipi başarılı şekilde oluşturulmalı
    Given Katalog modülüne girer
    When kullanıcı kategori tiplerinde Yeni Ekle butonuna tıklar
    And kullanıcı kategori adını "Otomasyon Deneme" olarak girer
    And kullanıcı servis türünü "İlaç" olarak seçer
    And kullanıcı kategori eklerken açıklama olarak "test açıklama" yazar
    And kullanıcı kategori kaydını tamamlar
    Then kategori tipi "Otomasyon Deneme" başarıyla oluşturulmuş olmalıdır
    Then kategori tipi "Otomasyon Deneme" kategori sayfasında görünmelidir

  Scenario: Kategori Tipi zorunlu alanlar boş bırakıldığında uyarı gösterilmelidir
    Given Katalog modülüne girer
    When kullanıcı kategori tiplerinde Yeni Ekle butonuna tıklar
    And kullanıcı kategori adını "" olarak girer
    And kullanıcı servis türünü "İlaç" olarak seçer
    And kullanıcı kategori eklerken açıklama olarak "test açıklama" yazar
    And kullanıcı kategori kaydını tamamlar
    Then zorunlu alan hata mesajı "Adı alanı gereklidir." gösterilmelidir

  Scenario: Sayfa büyüklüğü değiştirildiğinde sayfa sayısı doğru hesaplanmalıdır
    Given Katalog modülüne girer
    When kullanıcı sayfa büyüklüğünü 10 olarak seçer
    Then sayfa büyüklüğü 10 seçildiğinde sayfa sayısı doğru olmalıdır

  Scenario: Arama yapılarak kategori silme
    Given Katalog modülüne girer
    When kullanıcı kategori tiplerinde Yeni Ekle butonuna tıklar
    And kullanıcı kategori adını "Otomasyon Deneme" olarak girer
    And kullanıcı servis türünü "İlaç" olarak seçer
    And kullanıcı kategori eklerken açıklama olarak "test açıklama" yazar
    And kullanıcı kategori kaydını tamamlar
    Then kategori tipi "Otomasyon Deneme" başarıyla oluşturulmuş olmalıdır
    When kullanıcı kategori tipi arama alanına "Otomasyon Deneme" yazar
    Then ilk satırın adı "Otomasyon Deneme" içermelidir
    When kullanıcı ilk satırı siler

  Scenario: Arama yapılarak kategori düzenleme
    Given Katalog modülüne girer
    When kullanıcı kategori tipi arama alanına "Otomasyon Deneme" yazar
    Then ilk satırın adı "Otomasyon Deneme" içermelidir
    When kullanıcı ilk satırı düzenler
    And kullanıcı açıklamayı "Test Açıklama Düzenlendi" olarak düzeltti
    And kullanıcı kategori kaydını tamamlar
    Then Düzenleme işlemi tamamlanmalıdır

  Scenario: Kategori sayfasında alt kategori ekleme
    Given Katalog modülüne girer
    Then kategori sayfasına gidilir
    And kategoriye "Özel Liste" alt kategori olarak "deneme" eklenir

  Scenario: Kategori sayfasında 2 adet alt kategori ekleme
    Given Katalog modülüne girer
    Then kategori sayfasına gidilir
    And kategoride "Muayene" duzenlenir
    And kullanıcı kategori adını "Muayene düzenlendi" olarak günceller
    And kullanıcı kategori kaydet butonuna tıklar
    And kategori popup kapanmalıdır
    Then kategori adı "Muayene düzenlendi" olarak güncellenmiş olmalıdır
    And kategoride "Muayene düzenlendi" duzenlenir
    And kullanıcı kategori adını "Muayene" olarak günceller
    And kullanıcı kategori kaydet butonuna tıklar
    And kategori popup kapanmalıdır
    Then kategori adı "Muayene" olarak güncellenmiş olmalıdır

  Scenario: Kategori sayfasında alt kategori ekleme ve silme
    Given Katalog modülüne girer
    Then kategori sayfasına gidilir
    And kategoriye "Özel Liste" alt kategori olarak "deneme 5" eklenir
    And kategoride "deneme 5" sil butonuna tıklanır
    And Açılan pencereden onay verilir
    And kategori "deneme 5" listede bulunmamalıdır

  Scenario: Kategori sayfasında servis öğesi silme
    Given Katalog modülüne girer
    Then kategori sayfasına gidilir
    When kullanıcı Kan Testleri kategorisine gider
    When kullanıcı servis öğesi olarak "Açlık Kan Şekeri" arar ve seçer
    And kullanıcı "Açlık Kan Şekeri" servisine ait üç noktaya tıklar
    And kullanıcı silme işlemine tıklar
    And Açılan pencereden onay verilir


  Scenario: Hizmet listesinde Arama kutu ile arama
    Given Katalog modülüne girer
    Then Hizmetler sayfasına gidilir
    When arama alanına "Dahiliye" yazılır

  Scenario: Hizmetlerde arama alanı ile filtreleme
    Given Katalog modülüne girer
    Then Hizmetler sayfasına gidilir
    And Detaylı arama butonuna tıklar
    When Alt tür alanına "Laboratuvar Hizmeti" yazılır
    When Durum alanına "Aktif" yazılır
    When Detaylı arama panelinde uygula butonuna tıklar
    Then liste sadece "Aktif" içeren hizmetleri göstermelidir

  Scenario: Yeni hizmet ekleme, boş alan kontrol etme ve aramma kutusu ile arama
    Given Katalog modülüne girer
    And Hizmetler sayfasına gidilir
    When Yeni Ekle butonuna tıklar
    And boş şekilde Kaydet butonuna basar
    Then zorunlu alan uyarıları görünmelidir
    When Ad alanına "Deneme Hizmet" yazılır
    When Alt tür alanına "Laboratuvar Hizmeti" yazılır
    And Kaydet butonuna basar
    When sayfa boyutu 100 yapılır
    When arama alanına "Deneme Hizmet" yazılır

  Scenario: Akttif hizmeti Pasif hale getirmek
    Given Katalog modülüne girer
    And Hizmetler sayfasına gidilir
    When arama alanına "Deneme Hizmet" yazılır
    When kullanıcı "Deneme Hizmet" servisini pasif etmek için  üç noktaya tıklar
    And kullanıcı pasif et butonuna tıklar
    And Açılan pencereden onay verilir