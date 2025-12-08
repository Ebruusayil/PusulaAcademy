@appointment
Feature:Randevu->tanımlar->randevu Tipleri

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir

  Scenario: Kullanıcı Randevu modülüne gider ve Tanımlar sayfasını açar
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    When Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır

  Scenario: Kullanıcı yeni bir randevu tipi ekler
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Yeni randevu tipi Ekle butonuna tıklar
    And Randevu Tipi Ad alanına "Akşam Seansı 5" yazar
    And Randevu Tip olarak "Genel Muayene" seçer
    And Renk olarak "Kırmızı" seçer
    And Yeni Randevu Tipi Kaydet butonuna basar
    Then Yeni eklenen kaydın listede "Akşam Seansı 5" olarak görünmesi gerekir

  Scenario: Kullanıcı Detaylı Filtre ile Renk seçerek filtreleme yapar
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı detaylı filtre butonuna tıklar
    And Kullanıcı detaylı filtre Temizle butonuna basar
    And Renk olarak "Mavi" seçer
    And Kullanıcı Uygula butonuna basar
    Then Liste "Mavi" rengine göre filtrelenmiş olmalıdır

  Scenario: Kullanıcı Randevu Tipini Pasif Yapar
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı detaylı filtre butonuna tıklar
    And Kullanıcı detaylı filtre Temizle butonuna basar
    And Kullanıcı Uygula butonuna basar
    Then randevu tipi Listesinde "Akşam Seansı 5" ismi görünmelidir
    When Kullanıcı "Akşam Seansı 5" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "Akşam Seansı 5" isimli randevu tipinin düzenle menüsünden Paisf Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir
    Then "Akşam Seansı 5" kaydının durumu "Pasif" olmalıdır
    Then randevu tipi Listesinde "Akşam Seansı 5" ismi görünmelidir
    When Kullanıcı "Akşam Seansı 5" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "Akşam Seansı 5" isimli randevu tipinin düzenle menüsünden Aktif Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir
    Then "Akşam Seansı 5" kaydının durumu "Aktif" olmalıdır

  Scenario: Kullanıcı Randevu Tanımlar ekranında arama yapar
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı arama alanına "Akşam" yazar
    Then Arama sonucunda "Akşam" görünmelidir

  Scenario: Kullanıcı Randevu Tipini düzenleme Akışı
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı detaylı filtre butonuna tıklar
    And Kullanıcı detaylı filtre Temizle butonuna basar
    And Kullanıcı Uygula butonuna basar
    When Kullanıcı arama alanına "nkl" yazar
    Then randevu tipi Listesinde "nkl" ismi görünmelidir
    When Kullanıcı "nkl" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "nkl" isimli randevu tipinin düzenle menüsünden Düzenle butonuna tıklar
    And Randevu Tipi Adını  "nkl düzenlendi" olarak düzenler
    And Yeni Randevu Tipi Kaydet butonuna basar
    Then Yeni eklenen kaydın listede "nkl düzenlendi" olarak görünmesi gerekir
    Then randevu tipi Listesinde "nkl düzenlendi" ismi görünmelidir
    When Kullanıcı "nkl düzenlendi" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "nkl düzenlendi" isimli randevu tipinin düzenle menüsünden Düzenle butonuna tıklar
    And Randevu Tipi Adını  "nkl" olarak düzenler
    And Yeni Randevu Tipi Kaydet butonuna basar
    Then randevu tipi Listesinde "nkl" ismi görünmelidir


  Scenario: Kullanıcı Randevu Tipini düzenleme iptal Akışı
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı detaylı filtre butonuna tıklar
    And Kullanıcı detaylı filtre Temizle butonuna basar
    And Kullanıcı Uygula butonuna basar
    When Kullanıcı arama alanına "nkl" yazar
    Then randevu tipi Listesinde "nkl" ismi görünmelidir
    When Kullanıcı "nkl" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "nkl" isimli randevu tipinin düzenle menüsünden Düzenle butonuna tıklar
    And Renk olarak "Mavi" seçer
    When Kullanıcı İptal butonuna basar

  Scenario: Kullanıcı kurallar sayfasına gider
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı Kurallar sayfasına gider
    Then Kurallar sayfası açılmalıdır
    When Kullanıcı Yeni kural Ekle butonuna tıklar
    And Kullanıcı Randevu Kural Türü olarak "Yaş" seçer
    When Minimum yaş olarak "1" girer
    And Maksimum yaş olarak "17" girer
    And Departman olarak "Çocuk Onkoloji 1" seçer
    And Açıklama olarak "Çocuk Hastalara özel alan" yazar
    And Yeni Randevu Tipi Kaydet butonuna basar
    When Kullanıcı "Yaş" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "Yaş" isimli randevu tipinin düzenle menüsünden Düzenle butonuna tıklar
    And Açıklama "Çocuk Hastalara özel alan düzenlendi" olarak düzenlenir
    And Yeni Randevu Tipi Kaydet butonuna basar


  Scenario: Kullanıcı kurallar tablosunda arama yapar
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı Kurallar sayfasına gider
    Then Kurallar sayfası açılmalıdır
    When Kullanıcı arama alanına "Çocuk Hastalara özel alan düzenlendi" yazar
    Then Arama sonucunda "Çocuk Hastalara özel alan düzenlendi" görünmelidir

  Scenario: Kullanıcı kurallar tablosunda silme işlemi
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    Given Kullanıcı Tanımlar sayfasına gider
    Then Randevu modülü Tanımlar sayfası açılmalıdır
    When Kullanıcı Kurallar sayfasına gider
    Then Kurallar sayfası açılmalıdır
    When Kullanıcı "Yaş" isimli randevu tipinin aksiyon menüsünü açar
    When Kullanıcı "Yaş" isimli randevu kuralının düzenle menüsünden sil butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir
    Then Tip "Yaş" listede olmamalidir