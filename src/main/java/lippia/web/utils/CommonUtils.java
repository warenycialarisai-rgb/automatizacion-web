package lippia.web.utils;

import com.crowdar.driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class CommonUtils {
    public static void scrollAlCentro(WebElement elemento) {
        ((JavascriptExecutor) DriverManager.getDriverInstance()).executeScript(
                "arguments[0].scrollIntoView({block:'center', inline:'nearest', behavior:'instant'});",
                elemento);
    }
}
