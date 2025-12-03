package stepdefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.LoginPage;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class LoginStep extends TestBase {
    private LoginPage loginPage;


    public LoginStep() {
        // NOTE: getDriver() est statique dans TestBase, il peut être utilisé directement si TestBase est bien instancié.
        // Cependant, l'appel à getDriver() doit se faire APRÈS l'initialisation dans Hooks/@Before.
        // Si vous initialisez LoginStep dans le constructeur, assurez-vous que getDriver() ne retourne pas null.
        // Par précaution, nous initialiserons la page dans chaque méthode si nécessaire, mais ici nous le gardons dans le constructeur.
        // **Assurez-vous que l'initialisation du driver dans Hooks/@Before est terminée avant l'exécution des Steps.**
        // Pour les besoins de ce TP, nous supposons que le driver est prêt.
        // this.loginPage = new LoginPage(getDriver());
    }


    @Given("the user is on the login page")
    public void userIsOnLoginPage() {
        try {
            // Nous devons réinitialiser la page ici, car LoginStep est instancié AVANT @Before (où le driver est créé).
            this.loginPage = new LoginPage(getDriver());
            loginPage.openLoginPage("https://the-internet.herokuapp.com/login");
            Hooks._scenario.log(Status.PASS, "L'utilisateur est sur la page de connexion: https://the-internet.herokuapp.com/login");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Échec de l'ouverture de la page de connexion: " + e.getMessage());
            throw e; // Relance l'exception pour marquer le scénario comme Failed
        }
    }


    @When("the user enters a username as {string}")
    public void userEntersUsername(String username) {
        try {
            loginPage.enterUsername(username);
            Hooks._scenario.log(Status.PASS, "L'utilisateur a entré le nom d'utilisateur: **" + username + "**");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Échec de l'entrée du nom d'utilisateur: " + e.getMessage());
            throw e;
        }
    }


    @When("the user enters a password as {string}")
    public void userEntersPassword(String password) {
        try {
            // Il est courant de ne pas logger le mot de passe pour des raisons de sécurité, ou d'utiliser un placeholder.
            loginPage.enterPassword(password);
            Hooks._scenario.log(Status.PASS, "L'utilisateur a entré le mot de passe (masqué dans le log)");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Échec de l'entrée du mot de passe: " + e.getMessage());
            throw e;
        }
    }


    @When("clicks on the login button")
    public void userClicksLoginButton() {
        try {
            loginPage.clickLoginButton();
            Hooks._scenario.log(Status.PASS, "L'utilisateur a cliqué sur le bouton de connexion.");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Échec du clic sur le bouton de connexion: " + e.getMessage());
            throw e;
        }
    }


    @Then("the user should see a success message")
    public void userShouldSeeSuccessMessage() {
        String message;
        try {
            message = loginPage.getSuccessMessage();
            assertTrue(message.contains("You logged into a secure area!"),
                    "❌ Le message de succès attendu n’est pas affiché ! Le message actuel est: " + message);
            Hooks._scenario.log(Status.PASS, "Vérification de succès: Message affiché : **" + message + "**");
        } catch (AssertionError e) {
            Hooks._scenario.log(Status.FAIL, "Vérification ÉCHOUÉE: Le message de succès attendu n'est pas apparu. " + e.getMessage());
            throw e;

        }
    }

    @Then("the user should see an error message")
    public void userShouldSeeErrorMessage() {
        String message;
        try {
            message = loginPage.getErrorMessage();
            assertTrue(message.contains("Your username is invalid!"),
                    "❌ Le message d'erreur attendu n’est pas affiché ! Le message actuel est: " + message);
            Hooks._scenario.log(Status.PASS, "Vérification d'erreur: Message affiché : **" + message + "**");
        } catch (AssertionError e) {
            Hooks._scenario.log(Status.FAIL, "Vérification ÉCHOUÉE: Le message d'erreur attendu n'est pas apparu. " + e.getMessage());
            throw e;
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Vérification ÉCHOUÉE (exception): Échec de la récupération du message d'erreur. " + e.getMessage());
            throw e;
        }
    }
}
