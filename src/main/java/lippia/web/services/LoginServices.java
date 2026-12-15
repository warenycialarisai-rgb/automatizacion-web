package lippia.web.services;

import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.LoginConstants;

public class LoginServices extends ActionManager {

    public static void clickLogin() {
        click(LoginConstants.BUTTON_LOGIN);
    }

    public static void completarUsernamePassword() {
        setInput(LoginConstants.INPUT_USERNAME, PropertyManager.getProperty("username"));
        setInput(LoginConstants.INPUT_PASSWORD, PropertyManager.getProperty("password"));
    }
}
