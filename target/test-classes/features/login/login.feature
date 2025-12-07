@login
Feature: Login işlemleri

  Background:
    Given kullanıcı giriş sayfasındadır
    And giriş sayfası görüntülenmiş olmalıdır
    And kullanıcı "Hacettepe" müşterisini seçer

  @smoke
  Scenario: Müşteri seçerek başarılı giriş
    When kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "Test123*" ile giriş yapar
    Then kullanıcı kontrol panelini görmelidir

  @regression @negative
  Scenario: Boş bilgilerle giriş yapılamamalı
    When kullanıcı boş bilgilerle giriş yapmaya çalışır
    Then kullanıcı adı ve şifre için uyarı mesajları görünmelidir

  @regression @negative
  Scenario: Hatalı şifre ile giriş yapılamamalı
    When kullanıcı kullanıcı adı olarak "Test" ve şifre olarak "YANLIS_SIFRE" ile giriş yapar
    Then giriş hatası mesajı görünmelidir
