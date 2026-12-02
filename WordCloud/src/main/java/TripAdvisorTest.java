import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
public class TripAdvisorTest {
   public static void main(String[] args) {
       // Specify the path to the Microsoft Edge WebDriver executable
       System.setProperty("webdriver.edge.driver", "C:\\Users\\manisha.singh\\Downloads\\edgedriver_win64_new\\msedgedriver.exe");
       // Instantiate EdgeDriver
       WebDriver driver = (WebDriver) new EdgeDriver();
       // Open TripAdvisor website
       driver.get("https://www.wikipedia.org/");
       // Optional: Maximize the browser window
       driver.manage().window().maximize();
       // Optional: Wait for a few seconds before closing the browser
       try {
           Thread.sleep(5000000); // Wait for 5 seconds
       } catch (InterruptedException e) {
           e.printStackTrace();
       }
       // Close the browser
      // driver.quit();
   }
}
