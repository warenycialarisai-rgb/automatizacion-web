package lippia.web.steps;
import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import lippia.web.services.ReservationServices;

public class ReservationSteps extends PageSteps {

    @And("ingresa Firstname {string}")
    public void ingresaFirstname(String nombre)  {
        ReservationServices.ingresarFirstname(nombre);
    }

    @And("ingresa Lastname {string}")
    public void ingresaLastname(String lastname) {
        ReservationServices.ingresarLastname(lastname);
    }

    @And("ingresa Email {string}")
    public void ingresaEmail(String email)  {
        ReservationServices.ingresarEmail(email);
    }

    @And("ingresa Phone {string}")
    public void ingresaPhone(String phone) {
        ReservationServices.ingresarPhone(phone);
    }

    @And("las fechas confirmadas coinciden con el check-in {string} y el check-out {string}")
    public void lasFechasConfirmadasCoincidenConElCheckInYElCheckOut(String checkin, String checkout) {
        ReservationServices.confirmarFechas(checkin, checkout);
    }

    @Then("se muestra el mensaje de {string}")
    public void seMuestraElMensajeDe(String mensaje)  {
        ReservationServices.confirmarMensaje(mensaje);
    }

    @And("se muestra la pagina de la habitacion {string}")
    public void seMuestraLaPaginaDeLaHabitacion(String titulo)  {
        ReservationServices.confirmarTitulo(titulo);
    }

    @And("hace clic en {string}")
    public void haceClicEnReserveNow(String nombre) {
        ReservationServices.clickReservar(nombre);
    }
}
