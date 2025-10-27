package starter.task;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.*;
import starter.ui.HomeView;

public class Login implements Task {
    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                SendKeys.of("standard_user").into(HomeView.USERNAME),
                SendKeys.of("standard_user").into(HomeView.PASSWORD),
                Click.on(HomeView.LOGIN_BUTTON)
        );
    }
}
