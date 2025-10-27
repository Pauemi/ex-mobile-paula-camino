package starter.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.thucydides.core.annotations.Managed;
import org.openqa.selenium.WebDriver;
import starter.questions.CatalogItemsCount;
import starter.questions.TheProductsTitle;
import starter.task.Login;
import starter.ui.Inventory;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.hamcrest.core.IsEqual.equalTo;

public class LogInStepDefinitions {


    //@Managed(driver = "Appium")
    //public WebDriver hisMobileDevice;
    @Managed (driver = "appium")
    WebDriver herMobile;
    @Before
    public void set_the_stage() {

        OnStage.setTheStage(new OnlineCast());
        OnStage.theActorCalled("Emilia").can(BrowseTheWeb.with(herMobile));
    }


    @Given("the app is opened")
    public void theAppIsOpened() {

    }
    @When("she logs in with valid demo credentials")
    public void sheLogsInWithValidDemoCredentials() {
        theActorInTheSpotlight().attemptsTo(
                new Login()
        );
    }

    @Then("the title should be 'PRODUCTS'")
    public void theTitleShouldBe() {
        String expectedTitle = "PRODUCTS";
        theActorInTheSpotlight().should(
                seeThat("the expected Title",
                        TheProductsTitle.value(),
                        equalTo(expectedTitle)
                )
        );
    }

    @Then("should be at least one item")
    public void shouldBeAtLeastOneItem(){
        theActorInTheSpotlight().should(
                seeThat("the number of items in the catalog",
                        CatalogItemsCount.value(),
                        greaterThanOrEqualTo(1)
                )
        );
    }

}
