package starter.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import starter.ui.Inventory;

public class CatalogItemsCount implements Question {
    @Override
    public Integer answeredBy(Actor actor) {
        return Inventory.LIST_ITEM.resolveAllFor(actor).size();
    }

    public static Question<Integer> value() { return new CatalogItemsCount();}
}