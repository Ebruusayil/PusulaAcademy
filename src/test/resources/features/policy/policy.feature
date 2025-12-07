@policy
Feature:Poliçe modülü

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir

  Scenario: Paketler sayfasının yüklenmesi
  And kullanıcı Paketler sayfasına gider
  Then Paketler sayfasının açıldığını doğrular

  Scenario: Yeni paket ekleme
    Given kullanıcı Paketler sayfasına gider
    And kullanıcı Yeni Poliçe Ekle butonuna tıklar
    And kullanıcı paket adı olarak "deneme" yazar
    And kullanıcı süre olarak "12" gün girer
    And kullanıcı para birimi olarak "TRY" seçer
    And kullanıcı açıklama olarak "deneme açıklaması" yazar
    And kullanıcı Servis Öğesi olarak "Açlık Kan Şekeri" seçer
    And kullanıcı paket kaydını tamamlar
    Then paket "deneme" başarıyla eklenmiş olmalıdır


  Scenario: Paket düzenleme
    Given kullanıcı Paketler sayfasına gider
    Then kullanıcı "deneme" araması yapar ve sonuç doğru gelmelidir
    When kullanıcı "deneme" paketini düzenlemek için açar
    Then kullanıcı paket bilgilerini düzenler
    And kullanıcı paket kaydını tamamlar
    And paket "deneme" başarıyla güncellenmiş olmalıdır

  Scenario: Paket Silme
    Given kullanıcı Paketler sayfasına gider
    Then kullanıcı "deneme" araması yapar ve sonuç doğru gelmelidir
    When kullanıcı "deneme" paketini silmek için açar
    And kullanıcı police silme işlemini onaylar
    And paket "deneme" başarıyla silinmiş olmalıdır

  Scenario: Yeni paket ekleme sayfasında iptal butonuna basılması
    Given kullanıcı Paketler sayfasına gider
    And kullanıcı Yeni Poliçe Ekle butonuna tıklar
    And kullanıcı paket adı olarak "deneme 3" yazar
    And kullanıcı süre olarak "12" gün girer
    And kullanıcı para birimi olarak "TRY" seçer
    And kullanıcı açıklama olarak "deneme açıklaması" yazar
    And kullanıcı Servis Öğesi olarak "Açlık Kan Şekeri" seçer
    And kullanıcı iptal butonuna basar
    Then paket "deneme 3" eklenmemiş olmalıdır

  Scenario: Servis Öğesi düzenleme
    Given kullanıcı Paketler sayfasına gider
    Then kullanıcı "parol" araması yapar ve sonuç doğru gelmelidir
    When kullanıcı "parol" paketini düzenlemek için açar
    And kullanıcı servis öğesini siler
    And kullanıcı Servis Öğesi olarak "Açlık Kan Şekeri" seçer
    And kullanıcı paket kaydını tamamlar


  Scenario: Sayfa başına öğe sayısı değiştirme
    Given kullanıcı Paketler sayfasına gider
    When kullanıcı sayfa başına "10" kayıt seçer

  Scenario: Detaylı filtreleme ile USD ve max fiyat kullanma
    Given kullanıcı Paketler sayfasına gider
    When kullanıcı detaylı filtreleme ekranını açar
    And kullanıcı detaylı filtrelemede max fiyata "100" yazar
    And kullanıcı filtreyi kaydeder
    Then listedeki tutarlar 100 değerinin altında olmalıdır
