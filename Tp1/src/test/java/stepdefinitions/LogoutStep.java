package stepdefinitions;

import base.TestBase;
import com.aventstack.extentreports.Status;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pages.LogoutPage;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class LogoutStep extends TestBase {
    private LogoutPage logoutPage;


    public LogoutStep() {
        // NOTE: getDriver() est statique dans TestBase, il peut être utilisé directement si TestBase est bien instancié.
        // Cependant, l'appel à getDriver() doit se faire APRÈS l'initialisation dans Hooks/@Before.
        // Si vous initialisez LogoutStep dans le constructeur, assurez-vous que getDriver() ne retourne pas null.
        // Par précaution, nous initialiserons la page dans chaque méthode si nécessaire, mais ici nous le gardons dans le constructeur.
        // **Assurez-vous que l'initialisation du driver dans Hooks/@Before est terminée avant l'exécution des Steps.**
        // Pour les besoins de ce TP, nous supposons que le driver est prêt.
        // this.logoutPage = new LogoutPage(getDriver());
    }


    @When("the user clicks on the logout button")
    public void userClicksLogoutButton() {
        try {
            // Le login est déjà fait dans le Background, on initialise logoutPage et on clique
            this.logoutPage = new LogoutPage(getDriver());
            logoutPage.clickLogoutButton();
            Hooks._scenario.log(Status.PASS, "L'utilisateur a cliqué sur le bouton de déconnexion.");
        } catch (Exception e) {
            Hooks._scenario.log(Status.FAIL, "Échec du clic sur le bouton de déconnexion: " + e.getMessage());
            throw e;
        }
    }

    @Then("the user should see a successful logout message")
    public void userShouldSeeSuccessfulLogoutMessage() {
        String message;
        try {
            message = logoutPage.getSuccessMessage();
            assertTrue(message.contains("You logged out of the secure area!"),
                    "❌ Le message de succès de déconnexion attendu n'est pas affiché ! Le message actuel est: " + message);
            Hooks._scenario.log(Status.PASS, "Vérification de succès: Message affiché : **" + message + "**");
        } catch (AssertionError e) {
            Hooks._scenario.log(Status.FAIL, "Vérification ÉCHOUÉE: Le message de succès de déconnexion attendu n'est pas apparu. " + e.getMessage());
            throw e;
        }
    }
}

