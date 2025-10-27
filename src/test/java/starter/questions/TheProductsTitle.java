package starter.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import starter.ui.Inventory;

public class TheProductsTitle implements Question {
    @Override
    public Object answeredBy(Actor actor) {
        return Inventory.PRODUCTS_TITLE.resolveFor(actor).getText();
    }
    public static Question<String> value(){
        return new TheProductsTitle();
    }
}
