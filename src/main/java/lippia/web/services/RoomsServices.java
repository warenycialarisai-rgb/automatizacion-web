package lippia.web.services;

import com.crowdar.core.actions.ActionManager;
import org.openqa.selenium.TimeoutException;
import lippia.web.constants.RoomsConstants;
import org.testng.Assert;

public class RoomsServices extends ActionManager {

    public static void validarPanelRooms() {
        waitVisibility(RoomsConstants.TITULO_ROOMS);
    }

    public static void verificarReserva() {
        String nombre = ReservationServices.nombreReserva;
        String apellido = ReservationServices.apellidoReserva;
        String checkIn = ReservationServices.formatearFecha(HomeServices.checkinIngresado);
        String checkOut = ReservationServices.formatearFecha(HomeServices.checkoutIngresado);
        try {
            waitVisibility(RoomsConstants.FILA_RESERVA, nombre, apellido, checkIn, checkOut);
        } catch (TimeoutException e) {
            Assert.fail("No se encontró la reserva " + nombre + " " + apellido
                    + " (" + checkIn + " a " + checkOut + ") en el panel");
        }
    }

    public static void clicRooms(String rooms) {
        click(RoomsConstants.TIPO_ROOMS, rooms);
    }

    public static void limpiarReserva() {
        String nombre = ReservationServices.nombreReserva;
        String apellido = ReservationServices.apellidoReserva;
        String checkIn = ReservationServices.formatearFecha(HomeServices.checkinIngresado);
        String checkOut = ReservationServices.formatearFecha(HomeServices.checkoutIngresado);
        // si no hay nada que borrar no lanza error ni tapa el fallo original
        if (!getElements(RoomsConstants.DELETE_BOOKING_POR_DATOS, nombre, apellido, checkIn, checkOut).isEmpty()) {
            click(RoomsConstants.DELETE_BOOKING_POR_DATOS, nombre, apellido, checkIn, checkOut);
            waitInvisibility(RoomsConstants.DELETE_BOOKING_POR_DATOS, nombre, apellido, checkIn, checkOut);
        }
    }

    public static void verificarReservaYLimpiar() {
        try {
            verificarReserva();
        } finally {
            limpiarReserva();
        }
    }

    public static void eliminarReserva() {
        String nombre = ReservationServices.nombreReserva;
        String apellido = ReservationServices.apellidoReserva;
        String checkIn = ReservationServices.formatearFecha(HomeServices.checkinIngresado);
        String checkOut = ReservationServices.formatearFecha(HomeServices.checkoutIngresado);

        click(RoomsConstants.DELETE_BOOKING_POR_DATOS, nombre, apellido, checkIn, checkOut);
        waitInvisibility(RoomsConstants.DELETE_BOOKING_POR_DATOS, nombre, apellido, checkIn, checkOut);
    }
}

