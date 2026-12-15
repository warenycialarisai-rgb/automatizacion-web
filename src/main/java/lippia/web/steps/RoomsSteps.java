package lippia.web.steps;
import io.cucumber.java.en.And;
import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.HomeServices;
import lippia.web.services.LoginServices;
import lippia.web.services.ReservationServices;
import lippia.web.services.RoomsServices;


public class RoomsSteps extends PageSteps {

    @Then("es redirigido al panel de rooms")
    public void esRedirigidoAlPanelDeRooms() {
        RoomsServices.validarPanelRooms();
    }


    @And("la reserva queda registrada en el panel de administracion")
    public void laReservaQuedaRegistradaEnElPanelDeAdministracion() {
        HomeServices.clickBttonAdmin();
        LoginServices.completarUsernamePassword();
        LoginServices.clickLogin();
        RoomsServices.clicRooms("Single");
        RoomsServices.verificarReservaYLimpiar();
    }


    @Then("visualiza los datos de la reserva")
    public void visualizaLosDatosDeLaReserva() {
        RoomsServices.verificarReservaYLimpiar();

    }

    @Then("elimina la reserva del cliente")
    public void eliminaLaReservaDelCliente() {
        RoomsServices.eliminarReserva();


    }
    @When("el administrador se logueo")
    public void elAdministradorSeLogueo() {
        HomeServices.clickBttonAdmin();
        LoginServices.completarUsernamePassword();
        LoginServices.clickLogin();
        RoomsServices.validarPanelRooms();
    }

    @When("hace clic en la habitacion {string}")
    public void haceClicEnLaHabitacion(String rooms) {
        RoomsServices.clicRooms(rooms);
    }


    @And("se realizo una reserva con checkin {string} y checkout {string}")
    public void seRealizoUnaReservaConCheckinYCheckout(String checkin, String checkout)  {
        HomeServices.ingresarCheckin(checkin);
        HomeServices.ingresarCheckout(checkout);
        HomeServices.clickCheckAvailability();
        HomeServices.clickBookNow("Single");
        ReservationServices.clickReservar("Reserve Now");
        ReservationServices.ingresarFirstname("test_roomsAdmin");
        ReservationServices.ingresarLastname("test_Admin");
        ReservationServices.ingresarEmail("test_Admin@gmail.com");
        ReservationServices.ingresarPhone("11223344555");
        ReservationServices.clickReservar("Reserve Now");
    }
}
