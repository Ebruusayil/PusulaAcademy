Feature: Hasta Kabul - Tanımlar Sayfası

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    And kullanıcı Hasta Kabul modülüne gider

  Scenario: Kullanıcı Tanımlar sayfasını açabilmelidir
    When kullanıcı Tanımlar menüsüne tıklar
    Then Tanımlar sayfası açılmalıdır

  Scenario: Vizit tipleri sayfasında detaylı arama ile ada göre filtreleme yapılabilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı vizit tipleri sayfasında detaylı arama penceresini açar
    And kullanıcı detaylı arama penceresinde Ad alanına "Göz Ölçüm Odası 4" yazar
    And kullanıcı detaylı arama penceresinde Uygula butonuna tıklar
    Then vizit tipleri tablosunda listelenen kayıtların Ad kolonu "Göz Ölçüm Odası 4" metnini içermelidir

  Scenario: Vizit tipleri sayfasında geliş tipine göre filtreleme yapılabilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı vizit tipleri sayfasında detaylı arama penceresini açar
    And kullanıcı detaylı arama penceresinde filtreleri temizler
    And kullanıcı detaylı arama penceresinde Uygula butonuna tıklar
    When kullanıcı vizit tipleri sayfasında detaylı arama penceresini açar
    And kullanıcı detaylı arama penceresinde geliş tipini "Günübirlik" olarak seçer
    And kullanıcı detaylı arama penceresinde Uygula butonuna tıklar
    Then vizit tipleri tablosundaki 2. satırın Geliş Tipi kolonu "Günübirlik" olmalıdır

  Scenario: Vizit tipleri filtresi temizlenip Göz Ölçüm Odası 9 aranarak ilk kayıt aktif edilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı vizit tipleri sayfasında detaylı arama penceresini açar
    And kullanıcı detaylı arama penceresinde filtreleri temizler
    And kullanıcı detaylı arama penceresinde Ad alanına "Göz Ölçüm Odası 9" yazar
    And kullanıcı detaylı arama penceresinde Uygula butonuna tıklar
    Then kullanıcı ilk satırdaki vizit tipinin işlem menüsünü (üç nokta butonunu) açar
    And kullanıcı ilk satırdaki vizit tipini pasif etmek için "Pasif Et" seçeneğine tıklar
    And kullanıcı vizit tipini pasife alma onay penceresinde "Evet" butonuna tıklar
    Then ilk satırdaki vizit tipi kaydının durumu Pasif olmalıdır
    Then kullanıcı ilk satırdaki vizit tipinin işlem menüsünü (üç nokta butonunu) açar
    And kullanıcı ilk satırdaki vizit tipini Aktif etmek için "Aktif Et" seçeneğine tıklar
    And kullanıcı vizit tipini pasife alma onay penceresinde "Evet" butonuna tıklar

  Scenario: Vizit tipinin adı düzenlenerek Otomasyon_Deneme olarak güncellenmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    Then kullanıcı ilk satırdaki vizit tipinin işlem menüsünü (üç nokta butonunu) açar
    And kullanıcı vizit tipinin adını "Otomasyon_Deneme" olarak günceller

  Scenario: Yeni vizit tipi eklenerek kaydedilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı Yeni Ekle butonuna tıklar
    When kullanıcı Ad alanına "Yeni ekleme deneme" yazar
    And kullanıcı yeni vizit tipini kaydeder
    Then yeni eklenen vizit tipinin listede "Yeni ekleme deneme" olarak göründüğü doğrulanır

  Scenario: Ad alanı boş bırakıldığında uyarı mesajı gösterilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı Yeni Ekle butonuna tıklar
    And kullanıcı Ad alanına "" yazar
    And kullanıcı yeni vizit tipini kaydeder
    Then Ad alanının zorunlu olduğu uyarısı görünmelidir

  Scenario: Etiketler sayfasına başarıyla geçilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    Given kullanıcı Etiketler menüsüne tıklar
    Then Etiketler sayfası Renk sütunu yüklenmiş olarak açılmalıdır

  Scenario: Etiketler sayfasında arama yapılabilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    Given kullanıcı Etiketler menüsüne tıklar
    Then Etiketler sayfası Renk sütunu yüklenmiş olarak açılmalıdır
    When kullanıcı arama alanına "deneme" yazar
    Then liste sonuçları "deneme" içermelidir

  Scenario: Yeni etiket eklenerek kaydedilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    Given kullanıcı Etiketler menüsüne tıklar
    Then Etiketler sayfası Renk sütunu yüklenmiş olarak açılmalıdır
    When kullanıcı "Yeni Ekle" butonuna tıklar
    When kullanıcı Başlık alanına "Deneme Etiket" yazar
    When kullanıcı Açıklama alanına "Deneme Açıklama" yazar
    When kullanıcı Tür alanını açar ve "VIP" seçeneğine tıklar
    And kullanıcı Renk alanını açar ve "Kırmızı" seçeneğine tıklar
    When kullanıcı Yeni Etiket Kaydet butonuna tıklar
    Then kullanıcı yeni eklenen etiketin listede göründüğünü "Deneme Etiket" ile doğrular

  Scenario: Yeni etiket eklenmeye çalışılır ancak iptal edilir
    Given kullanıcı Tanımlar menüsüne tıklar
    And kullanıcı Etiketler menüsüne tıklar
    Then Etiketler sayfası Renk sütunu yüklenmiş olarak açılmalıdır
    When kullanıcı "Yeni Ekle" butonuna tıklar
    And kullanıcı Başlık alanına "Deneme İptal" yazar
    And kullanıcı Açıklama alanına "Deneme İptal" yazar
    And kullanıcı Tür alanını açar ve "VIP" seçeneğine tıklar
    And kullanıcı Renk alanını açar ve "Kırmızı" seçeneğine tıklar
    When kullanıcı Yeni Etiket İptal butonuna tıklar
    Then kullanıcı etiket listesinin "Deneme İptal" içermediğini doğrular

  Scenario: Otomatik Servis Öğesi Kuralları sayfası açılmalıdır
    Given kullanıcı Tanımlar menüsüne tıklar
    When kullanıcı Otomatik Servis Öğesi Kuralları menüsüne tıklar
    Then Otomatik Servis Öğesi Kuralları sayfası açılmalıdır


  Scenario: Sayfa başına öğe sayısı 10 olarak değiştirilmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    And kullanıcı Otomatik Servis Öğesi Kuralları menüsüne tıklar
    Then Otomatik Servis Öğesi Kuralları sayfası açılmalıdır
    When kullanıcı Sayfa Başına Öğe Sayısı alanını açar
    And kullanıcı dropdown içinden "10" seçeneğine tıklar
    Then sayfa başına öğe sayısı "10" olarak güncellenmiş olmalıdır

  Scenario: Otomatik Servis Öğesi Kuralı başarıyla eklenmelidir
    Given kullanıcı Tanımlar menüsüne tıklar
    Given kullanıcı Otomatik Servis Öğesi Kuralları menüsüne tıklar
    When kullanıcı Yeni Ekle butonuna tıklar
    And kullanıcı Hizmet Öğesi olarak "EKG" seçer
    And kullanıcı Servis Öğesi sayfasında Departman olarak "Dahiliye" seçer
    And kullanıcı Servis Öğesi sayfasında Doktor olarak "Uzm. Dr. Aykan BÜYÜKAYDIN" seçer
    And kullanıcı Şube olarak "Çankaya" seçer
    And kullanıcı Vizit Tipi olarak "genel muayene" seçer
    When kullanıcı yeni servis öğesi Kaydet butonuna tıklar
    Then kullanıcı eklenen kuralın listede göründüğünü doğrular
    And kullanıcı "EKG" kuralı için düzenle butonuna tıklar
    And kullanıcı Vizit Tipi olarak "kontrol muayene" seçer
    When kullanıcı yeni servis öğesi Kaydet butonuna tıklar
    Then kullanıcı vizit tipinin "kontrol muayene" olarak güncellendiğini doğrular
    And kullanıcı "EKG" kuralı için sil butonuna tıklar
    And kullanıcı silme işlemini onaylar
    Then kullanıcı "EKG" kuralının listede olmadığını doğrular