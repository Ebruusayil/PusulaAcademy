@appointments
Feature:Randevu modülü - Randevular

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    When Kullanıcı Randevu modülüne gider
    Then Randevu modülü açılmalıdır
    When Filtre paneli açılır
    When Randevu ekranında Departman olarak "Dahiliye" seçer
    And doktor filtresi temizlenir
    And doktor olarak "DERYA KAAN" seçilir ve filtre uygulanır
    When Filtreleme işlemi kabul edilir

  Scenario: Randevu filtresinden şube, departman ve kaynak seçerek sonuçları listeleme
    When Uygun bir zaman dilimine tıklanır
    When Hasta arama alanına "Deneme" yazar
    And Hasta listesinden "AHMET DENEME" seçer
    When Randevu tarih alanına dünden bir gün önceki tarih girilir
    Then "Geçmiş tarih seçilemez" uyarı mesajı görüntülenmelidir

  Scenario: Randevu Notu ekleyerek randevu oluşturma
    When Uygun bir zaman dilimine tıklanır
    When Hasta arama alanına "Deneme" yazar
    And Hasta listesinden "AHMET DENEME" seçer
    When randevu tarihi bugün ve saat en yakın olarak girilir
    When Randevu notu alanına "Hasta yaşlı" yazılır
    And Kaydet butonuna tıklanır
    When "AHMET DENEME" Randevu Kartına tıklanılır
    When Hasta kartında geldi sayısı alınır
    And Check-in butonuna tıklanır
    Then Geldi sayısının arttığı görülür
    And admission tiklanir
    And hasta kabul kaydedilir
    And Finans kart butonuna tıklanır
    Given Randevu sayfası yüklendi

  Scenario: Randevu filtresinden şube, departman ve kaynak seçerek sonuçları2 listeleme
    When Uygun bir zaman dilimine tıklanır
    When Etkinlik tabina tiklanir
    And Aciklama alanina "Seminer" yazilir
    And Etkinlik Kaydet butonuna tiklanir
    Then "Seminer" Randevu Kartına tıklanılır
    When Etkinlik silinir ve onaylanir





