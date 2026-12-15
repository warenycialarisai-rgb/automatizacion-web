package lippia.web.constants;

public class ReservationConstants {
    public static final String INPUT_FIRSTNAME = "xpath://input[contains(@class, 'room-firstname')]";
    public static final String INPUT_LASTNAME = "xpath://input[contains(@class, 'room-lastname')]";
    public static final String INPUT_PHONE = "xpath://input[contains(@class, 'room-phone')]";
    public static final String INPUT_EMAIL = "xpath://input[contains(@class, 'room-email')]";
    public static final String BUTTON_RESERVE_NOW = "xpath://form//button[normalize-space()='%s']";
    public static final String MENSAJE_RESERVA_CONFIRMED = "xpath://h2[contains(normalize-space(),'%s')]";
    public static final String FECHA_RESERVA_CONFIRMED = "xpath://div[contains(@class, 'booking-card')]//p[contains(@class, 'text-center')]/strong";
    public static final String TITULO_HABITACION = "xpath://h1[contains(@class, 'fw-bold')][contains(normalize-space(), '%s Room')]";

}
