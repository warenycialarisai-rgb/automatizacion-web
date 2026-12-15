package lippia.web.services;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import com.crowdar.core.actions.WebActionManager;
import lippia.web.constants.HomeConstants;
import lippia.web.utils.CommonUtils;
import org.openqa.selenium.*;
import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class HomeServices extends ActionManager {

    public static String checkinIngresado;
    public static String checkoutIngresado;

    public static void navegarWeb() {
        navigateTo(PropertyManager.getProperty("web.base.url"));

    }
    private static void escribirFecha(String locator, String fecha) {
        WebElement input = waitPresence(locator);
        input.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        input.sendKeys(Keys.BACK_SPACE);
        input.sendKeys(fecha);
        input.sendKeys(Keys.TAB);
    }

    public static void ingresarCheckin(String checkin)  {
        escribirFecha(HomeConstants.INPUT_CHECKIN, checkin);
        checkinIngresado = checkin;
    }

    public static void ingresarCheckout(String checkout) {
        escribirFecha(HomeConstants.INPUT_CHECKOUT, checkout);
         checkoutIngresado = checkout;
    }

    public static void clickCheckAvailability(){
        waitInvisibility(HomeConstants.POPUP_CALENDARIO);
        WebElement boton = waitClickable(HomeConstants.BUTTON_CHECK_AVAILABILITY);
        CommonUtils.scrollAlCentro(boton);
        WebActionManager.click(HomeConstants.BUTTON_CHECK_AVAILABILITY, false);
    }

    public static void seccionRooms(String rooms)  {
        isPresent(HomeConstants.TITULO_SECCION_ROOMS,rooms);
        waitVisibility(HomeConstants.TITULO_SECCION_ROOMS,rooms);
    }

    public static void clickBookNow(String habitacion) {
       WebElement boton = waitVisibility(HomeConstants.BUTTON_BOOK_NOW, habitacion);
        CommonUtils.scrollAlCentro(boton);
        WebActionManager.click(HomeConstants.BUTTON_BOOK_NOW, false, habitacion);
    }


    public static void clickBttonAdmin() {
     click(HomeConstants.BUTTON_ADMIN);
    }
}
