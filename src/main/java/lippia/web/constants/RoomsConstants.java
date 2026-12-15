package lippia.web.constants;

public class RoomsConstants {
    public static final String TITULO_ROOMS = "xpath://p[normalize-space()='Room #']";
    public static final String TIPO_ROOMS = "xpath://p[@id='type%s']";
    public static final String FILA_RESERVA = "xpath://div[contains(@class,'detail') and contains(@class,'booking-')][.//p[normalize-space()='%s']][.//p[normalize-space()='%s']][.//p[normalize-space()='%s']][.//p[normalize-space()='%s']]";
    public static final String DELETE_BOOKING_POR_DATOS =
            "xpath://div[contains(@class,'booking-')]" +
                    "[.//p[normalize-space()='%s']]" +
                    "[.//p[normalize-space()='%s']]" +
                    "[.//p[normalize-space()='%s']]" +
                    "[.//p[normalize-space()='%s']]" +
                    "//span[contains(@class,'bookingDelete')]";
}
