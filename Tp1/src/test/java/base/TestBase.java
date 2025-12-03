package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;


public class TestBase {
    private static WebDriver driver;
    private static WebDriverWait wait;


    public static void setUp() {
        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }


    public static  void tearDown() {
        if (driver != null) {
            System.out.println(" Fermeture du navigateur après le test");
            driver.quit();
        }
    }
    public static WebDriver getDriver() {
        return driver;
    }


    public WebDriverWait getWait() {
        return wait;
    }

    public String captureScreenshot(String scenarioName) {
        // --- DEBUT DE LA MODIFICATION IMPORTANTE ---
        // 1. Assurez-vous que le driver est disponible avant de tenter la capture.
        WebDriver currentDriver = getDriver();

        if (currentDriver == null) {
            System.err.println("⚠ Capture impossible : Le WebDriver est null (non initialisé ou déjà fermé).");
            return "";
        }

        try {
            // 2. Utilisez le driver récupéré via la méthode statique
            TakesScreenshot ts = (TakesScreenshot) currentDriver;

            byte[] screenshot = ts.getScreenshotAs(OutputType.BYTES);


            File directory = new File("target/screenshots");
            if (!directory.exists()) {
                // Stocke le résultat de mkdirs() pour éviter l'avertissement IDE.
                boolean dirCreated = directory.mkdirs();
                if (!dirCreated) {
                    System.err.println("⚠ Impossible de créer le répertoire des captures d'écran.");
                }
            }


            String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());


            String fileName = scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_") + "_" + timestamp + ".png";
            File destinationFile = new File(directory, fileName);


            try (FileOutputStream fos = new FileOutputStream(destinationFile)) {
                fos.write(screenshot);
            }


            System.out.println(" Capture d’écran enregistrée : " + destinationFile.getAbsolutePath());

            return destinationFile.getAbsolutePath();

        } catch (IOException e) {
            System.err.println("Erreur lors de la capture d’écran (IO) : " + e.getMessage());
            return "";
        }

    }




}
