import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import Models.Mobile;
import Pages.HomePage;
import Pages.SearchResultPage;
import Utilities.MobileUtility;

import java.time.Duration;
import java.util.List;

public class MainTestPage {
    public static void main(String[] args){
        WebDriver driver=new EdgeDriver();
        driver.navigate().to("https://www.flipkart.com");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        HomePage hp=new HomePage(driver);
        SearchResultPage srp=hp.clickSearchBox();

        List<Mobile> mobiles = srp.getAllMobiles();
        System.out.println("Total mobiles found: " + mobiles.size());

        System.out.println("\n--- Sorted by Price (Low to High) ---");
        MobileUtility.sortByPriceAscending(mobiles);
        for (Mobile mobile : mobiles) {
            System.out.println(mobile);
        }

        System.out.println("\n--- Sorted by Price (High to Low) ---");
        MobileUtility.sortByPriceDescending(mobiles);
        
        for (Mobile mobile : mobiles) {
            System.out.println(mobile);
        }

        driver.quit();
    }
}
