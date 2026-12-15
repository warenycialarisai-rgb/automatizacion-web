@regression @admin @shadymeadows
Feature: login en la app Shady Meadows
#Como administrador,
#quiero iniciar sesión en el panel,
#para gestionar las reservas del alojamiento

  @login @smoke
  Scenario: iniciar sesion como administrador
    Given el usuario ingreso a la página principal de Shady Meadows
    When hace clic en Admin
    And el usuario ingresa username y password
    And hace clic en Login
    Then es redirigido al panel de rooms
