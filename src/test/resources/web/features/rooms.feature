@admin @rooms @regression @shadymeadows
Feature: Gestionar reservas desde el panel de administración
  #Como administrador,
  #quiero ver y eliminar las reservas de cada habitación,
  #para mantener el control de la ocupación

  Background:
    Given el usuario ingreso a la página principal de Shady Meadows

  @verificarReserva
  Scenario: verificar que la reserva aparece en panel Rooms del administrador
    And se realizo una reserva con checkin "26/12/2026" y checkout "27/12/2026"
    And el administrador se logueo
    When hace clic en la habitacion "Single"
    Then visualiza los datos de la reserva


  @deleteReservation
  Scenario: eliminar reserva
    And se realizo una reserva con checkin "27/12/2026" y checkout "28/12/2026"
    And el administrador se logueo
    When hace clic en la habitacion "Single"
    Then elimina la reserva del cliente


