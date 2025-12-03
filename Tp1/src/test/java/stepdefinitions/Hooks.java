package stepdefinitions;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;

import ExtentReport.ExtentManager;
import base.TestBase;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    // Rendre l'instance statique pour qu'elle soit accessible dans les Step Definitions
    public static ExtentTest _scenario;

    @Before
    public void setUp(Scenario scenario) {
        // Initialisation du rapport Extent : création du nœud de scénario
        _scenario = ExtentManager.getInstance().createTest(scenario.getName());

        // Initialisation du WebDriver
        TestBase.setUp();
    }

    @After
    public void tearDown(Scenario scenario) {
        // Logique de capture d'écran et d'échec dans le rapport
        if (scenario.isFailed()) {
            String scenarioName = scenario.getName().replaceAll(" ", "_");
            TestBase testBase = new TestBase();

            // Capture d'écran et obtention du chemin du fichier absolu
            String absoluteScreenshotPath = testBase.captureScreenshot(scenarioName);

            // Convertir le chemin absolu en chemin relatif pour le rapport HTML
            String relativeScreenshotPath = "screenshots/" + new java.io.File(absoluteScreenshotPath).getName();

            // Marquer le test comme ÉCHOUÉ dans le rapport Extent et y attacher la capture d'écran
            try {
                _scenario.fail("Test ÉCHOUÉ",
                        MediaEntityBuilder.createScreenCaptureFromPath(relativeScreenshotPath).build());
            } catch (Exception e) {
                // En cas d'erreur de capture
                _scenario.log(Status.FAIL, "Erreur lors de l'attachement de la capture d'écran : " + e.getMessage());
            }
        } else {
            // Marquer le test comme RÉUSSI si aucune exception n'a été levée dans le scénario
            _scenario.pass("Test RÉUSSI");
        }

        // Finaliser l'écriture des logs dans le fichier de rapport
        ExtentManager.getInstance().flush();

        // Fermeture du navigateur
        TestBase.tearDown();
    }
}
