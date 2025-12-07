@finance
Feature:Tıbbi işlemler - Finans

Background:
Given kullanıcı giriş sayfasındadır
And giriş sayfası görüntülenmiş olmalıdır
And kullanıcı "Hacettepe" müşterisini seçer
And kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
And kullanıcı kontrol panelini görmelidir
When Kullanici Tibbi Islemler modulune tiklar
When Detayli filtre acilir temizlenir ve uygulanir
When Kullanici hasta arama alanina "EBRU SAYİL" yazar ve enter'a basar
Then Hasta Bilgileri alaninda "EBRU SAYİL" gorunur
When Detay butonuna tiklanir ve muayene ekrani acilir
  When Finans kartina gider

  Scenario: Finans Kart Fatura Ödeme 1
  When Servis öğesi bulunamadı kartına tıklanır
  And "Açlık Kan Şekeri" hizmeti aranır ve seçilir2
  Then "Açlık Kan Şekeri" hizmetinin listede olduğu görülür
  When Servis öğesi kaydet butonuna basılır
  Then Hizmet listesi görüntülenir

  Scenario: Finans Kart Tedavi ekleme
    Then Hizmet listesi görüntülenir
    When Tedavi plani artiya tiklar
    And Tedavi paketi olarak "Kasıma Özel 1" secilir
    And Tedavi plani cop butonuna tiklayarak silinir
    Then Tedavi plani tutari sifir dolar olmalidir
    And Tedavi paketi olarak "Kasıma Özel 1" secilir
    And Tedavi plani Kaydet butonuna basar

  Scenario: Finans Kart Fatura
    Then Hizmet listesi görüntülenir
    When Fatura satırındaki ekle butonuna tıklanır
    When Nakit ödeme yöntemi seçilir
    Then Fatura tutarı alınır
    When Fatura tutarının yarısı ödeme alanına girilir
    And Ödeme ekle butonuna basılır
    When Kredi Kartı ödeme yöntemi seçilir
    And Ödeme ekle butonuna basılır
    When Fatura Olustur butonuna tiklar

  Scenario: Finans Kart Tedavi planı fatura olşuturma
    Then Hizmet listesi görüntülenir
    When Tedavi Planlari ok butonuna tiklar
    When Tedavi plani "Kasıma Özel 1" icin uc nokta menusune tiklar
    And Acilan menude "Fatura Oluştur" secenegine tiklar
    When Nakit ödeme yöntemi seçilir
    Then Fatura tutarı alınır
    When Fatura tutarının yarısı ödeme alanına girilir
    And Ödeme ekle butonuna basılır
    When Kredi Kartı ödeme yöntemi seçilir
    And Ödeme ekle butonuna basılır
    When Fatura Olustur butonuna tiklar

  Scenario: Finans Kart Tedavi planında fatura oluşturulan kayıttan ödeme alma
    Then Hizmet listesi görüntülenir
    When Fatura ve Odeme ok butonuna tiklar
    When Hasta "EBRU SAYİL" icin fatura uc nokta menusune tiklar
    And Acilan menude Odeme Al secenegine tiklar
    When Nakit ödeme yöntemi seçilir
    Then Fatura tutarı alınır
    When Fatura tutarının yarısı ödeme alanına girilir
    And Ödeme ekle butonuna basılır
    When Kredi Kartı ödeme yöntemi seçilir
    And Ödeme ekle butonuna basılır
    When Ödeme Al butonuna tiklar
    Then Odeme durumu "Ödendi" olarak gorulmelidir

  Scenario: Finans Kart Tedavi planında fatura oluşturulan kayıttan iptal senaryosu
    Then Hizmet listesi görüntülenir
    When Fatura ve Odeme ok butonuna tiklar
    When Hasta "EBRU SAYİL" icin fatura uc nokta menusune tiklar
    And Acilan menude iptal secenegine tiklar
    And Iptal onayi verilir
    When Acilan iptal popupi kapatilir
    When Tedavi Planlari ok butonuna tiklar
    Then Tabloda odeme durumu "Ödenmedi" olarak gorulmelidir

  Scenario: Servis ogesi basariyla iptal edilir
    Then Hizmet listesi görüntülenir
    When Ilgili servis satirindaki uc nokta butonuna tiklar
    And Servis Ogesini Iptal Et secenegine tiklar
    And Iptal onayi verilir
    Then Servis ogesi basariyla iptal edilmelidir




