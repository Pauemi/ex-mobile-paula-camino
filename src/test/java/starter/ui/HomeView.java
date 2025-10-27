package starter.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class HomeView {
    public static Target USERNAME = Target.the("username").located(AppiumBy.accessibilityId("test-Username"));
    public static Target PASSWORD = Target.the("password").located(AppiumBy.accessibilityId("test-Password"));
    public static Target LOGIN_BUTTON = Target.the("login button").located(AppiumBy.accessibilityId("test-LOGIN"));
}
