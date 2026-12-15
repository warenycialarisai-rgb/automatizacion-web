package lippia.web.constants;

public class HomeConstants {
    public static final String INPUT_CHECKIN = "xpath://label[@for='checkin']/following-sibling::div//input";
    public static final String INPUT_CHECKOUT = "xpath://label[@for='checkout']/following-sibling::div//input";
    public static final String BUTTON_CHECK_AVAILABILITY = "xpath://div/button[text()='Check Availability']";
    public static final String TITULO_SECCION_ROOMS = "xpath://*[contains(text(),'Our Rooms')]";
    public static final String BUTTON_BOOK_NOW = "xpath://*[@id='rooms']//div[contains(@class,'room-card')][.//*[normalize-space()='%s']]//a[normalize-space()='Book now']";
    public static final String BUTTON_ADMIN = "xpath://a[normalize-space()='Admin']";
    public static final String POPUP_CALENDARIO = "xpath://div[contains(@class,'react-datepicker-popper')]";
}
