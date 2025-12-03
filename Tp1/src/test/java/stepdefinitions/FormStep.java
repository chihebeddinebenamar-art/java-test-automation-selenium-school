package stepdefinitions;

import base.TestBase;
import io.cucumber.java.en.*;
import org.example.pages.FormPage;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class FormStep extends TestBase {

    private FormPage formPage;

    @Given("the user is on the form page")
    public void user_is_on_form_page() {
        formPage = new FormPage(getDriver(), getWait());
        formPage.openFormPage("https://www.selenium.dev/selenium/web/web-form.html");
    }

    @When("the user fills out the form with valid data")
    public void user_fills_out_form_with_valid_data() {
        formPage.enterText("Chiheb");
        formPage.enterPassword("chiheb123");
        formPage.enterTextarea("Ceci est un test automatisé.");
        formPage.checkCheckbox();
        formPage.selectRadio();
    }

    @When("the user submits the form")
    public void user_submits_the_form() {
        formPage.clickSubmitButton();
    }

    @Then("a confirmation message should be displayed")
    public void confirmation_message_should_be_displayed() {
        String confirmation = formPage.getConfirmationMessage();
        System.out.println("Message affiché après soumission : " + confirmation);
        assertTrue(confirmation.contains("Form submitted"), "Le message attendu n'est pas affiché !");
    }
}
