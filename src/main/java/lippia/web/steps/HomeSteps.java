package lippia.web.steps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.HomeServices;

public class HomeSteps {

    @Given("^el usuario ingreso a la página principal de Shady Meadows$")
    public void home()  {
        HomeServices.navegarWeb();
    }

    @When("el usuario ingresa Check-in {string}")
    public void elUsuarioIngresaCheckIn(String checkin)  {
        HomeServices.ingresarCheckin(checkin);
    }

    @And("el usuario ingresa Check-out {string}")
    public void elUsuarioIngresaCheckOut(String checkout)  {
        HomeServices.ingresarCheckout(checkout);
    }


    @Then("el usuario es redirigido a {string}")
    public void elUsuarioEsRedirigidoA(String rooms)  {
        HomeServices.seccionRooms(rooms);
    }

    @When("hace clic en Book Now sobre la habitacion {string}")
    public void haceClicEnBookNowSobreLaHabitacion(String habitacion)  {
        HomeServices.clickBookNow(habitacion);
    }

    @And("hace clic en Check Availability")
    public void haceClicEnCheckAvailability()  {
        HomeServices.clickCheckAvailability();
    }

    @When("hace clic en Admin")
    public void haceClicEnAdmin() {
        HomeServices.clickBttonAdmin();
    }
}
