package starter.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class Inventory {
    public static Target PRODUCTS_TITLE =Target.the("titulo de productos")
            .located(By.xpath("//android.widget.TextView[@text='PRODUCTS']"));
    public static Target ADD_CART_BUTTON = Target.the("boton de agregar al carrito")
            .located(new By.ByLinkText("ADD TO CART"));
    public static Target LIST_ITEM =Target.the("product title in tile")
            .located(AppiumBy.androidUIAutomator(
                    "new UiSelector().description(\"test-Item title\")"
            ));

}