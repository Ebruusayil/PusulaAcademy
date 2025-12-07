@admission
Feature: Hasta Kabul modülü - navigasyon ve hasta arama

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir

  @navigation @smoke @positive
  Scenario: Hasta Kabul modülüne gidildiğinde varsayılan olarak Hasta Arama ekranı açılmalıdır
    When kullanıcı Hasta Kabul modülüne gider
    Then Hasta Arama ekranı görüntülenmiş olmalıdır
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı TC "54198529185" ile hasta arar
    Then hasta arama sonuçlarında ilgili hasta görünmelidir
  @patientSearch @positive
  Scenario: TC kimlik numarasına göre hasta aranabilmelidir
   Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
   When kullanıcı TC "54198529185" ile hasta arar
    Then hasta arama sonuçlarında ilgili hasta görünmelidir

  @patientSearch @negative
  Scenario: Geçersiz TC ile hasta bulunamamalıdır
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı TC "99620921644" ile hasta arar
    Then hasta arama sonuçlarında ilgili hasta görünmemelidir
  @patientSearch @positive
  Scenario: Ada göre hasta aranabilmelidir
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı Ad "Deneme" ile hasta arar
    Then hasta arama sonuçlarında ilgili ad görünmelidir

  @tags @positive
  Scenario: Hamile ve Üye Yakını etiketine göre hasta filtreleme
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı etikete göre "Hamile" hastaları arar
    Then hasta arama sonuçlarında etiket olarak "Hamile" görünmelidir

  @patientCreate @smoke @positive
  Scenario: Yeni hasta ekleme formunun açılması
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    Then Hasta kayıt formu görüntülenmiş olmalıdır
  @patientRegistration @positive
  Scenario: Zorunlu alanlar doldurularak yeni hasta kaydı yapılabilmelidir
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    And kullanıcı TC "12345678902" ad "Ebru" soyad "Sayil" doğum tarihi " 01.01.1990" cinsiyet "Kadın" telefon "5551234567" e-posta "testhasta@example.com" ile zorunlu hasta bilgilerini doldurur
    And kullanıcı hasta kaydını kaydeder
    Then hasta kaydı başarıyla tamamlanmış olmalıdır

  @patientRegistration @negative
  Scenario: Cinsiyet seçilmeden yeni hasta kaydı yapılamamalıdır
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    And kullanıcı TC "12345678901" ad "TESTAD" soyad "TESTSOYAD" doğum tarihi "01.01.1990" cinsiyet "" telefon "5551234567" e-posta "testhasta@example.com" ile zorunlu hasta bilgilerini doldurur
    And kullanıcı hasta kaydını kaydeder
    Then "Cinsiyet zorunludur" uyarı mesajı görüntülenmiş olmalıdır

  @patientRegistration @negative
  Scenario: Geçersiz e-posta formatında hasta kaydı yapılamamalıdır
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    And kullanıcı TC "12345678902" ad "TESTAD" soyad "TESTSOYAD" doğum tarihi "01.01.1990" cinsiyet "Kadın" telefon "5551234567" e-posta "yanlisformat" ile zorunlu hasta bilgilerini doldurur
    And kullanıcı hasta kaydını kaydeder
    Then e-posta alanı için tarayıcı validasyon uyarısı görünmelidir


  @patientRegistration @negative
  Scenario: Aynı T.C. kimlik numarası ile ikinci kez hasta kaydı yapılamamalıdır
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    And kullanıcı TC "12345678902" ad "ILKKAYIT" soyad "TEST" doğum tarihi "01.01.1990" cinsiyet "Kadın" telefon "5551234567" e-posta "ilk@example.com" ile zorunlu hasta bilgilerini doldurur
    And kullanıcı hasta kaydını kaydeder
    Then "kimlik numarasına sahip bir hasta var" validasyon mesajı görüntülenmiş olmalıdır


  Scenario: Geçersiz doğum tarihi ile hasta kaydı yapılamamalıdır
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    When kullanıcı yeni hasta ekleme formunu açar
    And kullanıcı TC "12345678901" ad "TESTAD" soyad "TESTSOYAD" doğum tarihi "32.12.0002" cinsiyet "Kadın" telefon "5551234567" e-posta "gecerli@mail.com" ile zorunlu hasta bilgilerini doldurur
    And kullanıcı hasta kaydını kaydeder
    Then "Lütfen geçerli bir doğum tarihi girin" validasyon mesajı görüntülenmiş olmalıdır

  Scenario: Hasta listesinde sayfa değiştirilerek sonuçlar gezilebilmelidir
    Given kullanıcı Hasta Kabul modülüne gider
    And Hasta Arama ekranı görüntülenmiş olmalıdır
    And kullanıcı hasta listesinde 2. sayfaya geçer
    Then aktif sayfa numarası 2 olmalıdır







