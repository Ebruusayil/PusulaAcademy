@StaffManagement
Feature:Kaynaklar modülü - Personel Yönetimi
  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer
    And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    And kullanıcı kontrol panelini görmelidir
    Given Kaynaklar modülüne girer

  Scenario: Yeni personel ekleme akışı
    Given Kullanıcı Personel Yönetimi sayfasına gider
    When Kullanıcı Yeni Ekle butonuna tıklar
    And Kullanıcı boş kaydet butonuna basar
    Then Zorunlu alan uyarıları görünmelidir
    When Kullanıcı Ad alanına "Derya" yazar
    And Kullanıcı Soyad alanına "Kaan" yazar
    And Kullanıcı Görünen Ad alanına "Prof. Dr. Derya KAAN" yazar
    And Kullanıcı Cinsiyet olarak "Erkek" seçer
    And Kullanıcı Doğum Tarihi alanına "01.01.1980" yazar
    And Kullanıcı Departmanlar olarak "Acil Servis" seçer
    When Kullanıcı Ana Departman olarak "Acil Servis" seçer
    When Kullanıcı Kulanıcı olarak "otomasyon" seçer
    And Kullanıcı personeli kaydeder
    Then Personel listede "Derya KAAN" olarak görünmelidir
    When Kullanıcı "Derya KAAN" kodlu kaydın düzenle menüsünü açar
    When Kullanıcı "Derya KAAN" kodlu kaydın düzenle menüsünden Pasif Et butonuna tıklar

  Scenario: Yeni pasif etme akışı
    Given Kullanıcı Personel Yönetimi sayfasına gider
    When Kullanıcı "DERYA KAAN" isimli personelin aksiyon menüsünü açar
    When Kullanıcı "DERYA KAAN" kodlu kaydın düzenle menüsünden Pasif Et butonuna tıklar
    And Açılan pencereden durum değişikliğine onay verilir
    When Kullanıcı arama alanına "Derya" yazar ve Enter'a basar
    Then Listede "Derya" ismi görünmelidir

  Scenario: Arama akışı
    Given Kullanıcı Personel Yönetimi sayfasına gider
    When Kullanıcı filtre butonuna tıklar
    And Temizle butonuna basar
    And Uygula butonuna basar
    When Kullanıcı filtre butonuna tıklar
    When Kullanıcı Ad alanına "Derya Kaan" yazar
    And Uygula butonuna basar
    Then Listede "Derya Kaan" ismi görünmelidir