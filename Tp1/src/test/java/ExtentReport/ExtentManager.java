package ExtentReport;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class ExtentManager {

    private static ExtentReports extent;

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            // 1. Initialisation du rapporteur (où le rapport sera généré)
            ExtentSparkReporter reporter = new ExtentSparkReporter("target/ExtentReport.html");

            // 2. Configuration du rapporteur
            reporter.config().setTheme(Theme.DARK);
            reporter.config().setDocumentTitle("Test Report");

            // 3. Création de l'objet ExtentReports
            extent = new ExtentReports();

            // 4. Attachement du rapporteur à l'objet ExtentReports
            extent.attachReporter(reporter);
        }
        return extent;
    }
}
