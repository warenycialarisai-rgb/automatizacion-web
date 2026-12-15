@regression @reservation @shadymeadows
Feature: probar el flujo de una reserva en shady meadows

#HU4
#Como visitante,
#quiero reservar una habitación completando mis datos,
#para asegurar mi estadía

  Background:
    Given el usuario ingreso a la página principal de Shady Meadows

  @smoke @e2e @HU4 @reservaExitosa
  Scenario: Crear una reserva exitosa
    When el usuario ingresa Check-in "24/12/2026"
    And el usuario ingresa Check-out "25/12/2026"
    And hace clic en Check Availability
    And el usuario es redirigido a "Our Rooms"
    And hace clic en Book Now sobre la habitacion "Single"
    And se muestra la pagina de la habitacion "Single"
    And hace clic en "Reserve Now"
    And ingresa Firstname "PedroQA"
    And ingresa Lastname "apellidoQA"
    And ingresa Email "PedroQA@gmail.com"
    And ingresa Phone "11223344555"
    And hace clic en "Reserve Now"
    Then se muestra el mensaje de "Booking Confirmed"
    And las fechas confirmadas coinciden con el check-in "24/12/2026" y el check-out "25/12/2026"
    And la reserva queda registrada en el panel de administracion




