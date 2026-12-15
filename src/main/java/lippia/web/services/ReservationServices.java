package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.ReservationConstants;
import lippia.web.utils.CommonUtils;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

public class ReservationServices extends ActionManager {


    public static String nombreReserva;
    public static String apellidoReserva;

    public static void clickReservar(String nombre) {
        WebElement boton = waitVisibility(ReservationConstants.BUTTON_RESERVE_NOW, nombre);
        CommonUtils.scrollAlCentro(boton);
        waitClickable(ReservationConstants.BUTTON_RESERVE_NOW, nombre);
        click(ReservationConstants.BUTTON_RESERVE_NOW, nombre);
    }

    public static void ingresarFirstname(String nombre){
        WebElement input = waitVisibility(ReservationConstants.INPUT_FIRSTNAME);
        CommonUtils.scrollAlCentro(input);
        setInput(ReservationConstants.INPUT_FIRSTNAME, nombre);
        nombreReserva = nombre;
    }

    public static void ingresarLastname(String lastname)  {
        setInput(ReservationConstants.INPUT_LASTNAME, lastname);
        apellidoReserva = lastname;
    }

    public static void ingresarEmail(String email) {
        setInput(ReservationConstants.INPUT_EMAIL,email);
    }

    public static void ingresarPhone(String phone)  {
        setInput(ReservationConstants.INPUT_PHONE,phone);
    }

    public static String formatearFecha(String fecha) {
        String[] partes = fecha.split("/");
        // partes[0] = día, partes[1] = mes, partes[2] = año
        return partes[2] + "-" + partes[1] + "-" + partes[0];
    }

    public static void confirmarFechas(String checkin, String checkout) {
        String checkinIso = formatearFecha(checkin);
        String checkoutIso = formatearFecha(checkout);
        String rangoEsperado = checkinIso + " - " + checkoutIso;
        String rangoActual = getText(ReservationConstants.FECHA_RESERVA_CONFIRMED);
        Assert.assertEquals(rangoActual, rangoEsperado);
    }

    public static void confirmarMensaje(String mensaje) {
        WebElement confirmacion = waitVisibility(ReservationConstants.MENSAJE_RESERVA_CONFIRMED, mensaje);
        CommonUtils.scrollAlCentro(confirmacion);
        Assert.assertTrue(confirmacion.isDisplayed());
    }

    public static void confirmarTitulo(String titulo){
        waitPresence(ReservationConstants.TITULO_HABITACION, titulo);
    }



}
