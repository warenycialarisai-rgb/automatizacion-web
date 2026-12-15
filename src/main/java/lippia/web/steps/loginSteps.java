package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.And;
import lippia.web.services.LoginServices;

public class LoginSteps extends PageSteps {

    @And("hace clic en Login")
    public void haceClicEnLogin() {
        LoginServices.clickLogin();
    }

    @And("el usuario ingresa username y password")
    public void elUsuarioIngresaUsernameYPassword() {
        LoginServices.completarUsernamePassword();
    }
}
