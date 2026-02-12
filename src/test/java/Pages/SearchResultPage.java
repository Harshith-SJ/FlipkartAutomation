package Pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Models.Mobile;


public class SearchResultPage {
   private WebDriver driver;
    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

     By productCards = By.className("jIjQ8S");
    By productName = By.className("RG5Slk");
    By productPrice = By.className("hZ3P6w");
    By featureItems = By.className("DTBslk");

 public List<Mobile> getAllMobiles() {
        List<WebElement> cards = driver.findElements(productCards);
        List<Mobile> mobiles = new ArrayList<>();

           for (WebElement card : cards) {
            try {
                String name = card.findElement(productName).getText();
                String price = card.findElement(productPrice).getText();

                List<WebElement> features = card.findElements(featureItems);

                String ram = "N/A", rom = "N/A", battery = "N/A";
                String display = "N/A", camera = "N/A";
                String processor = "N/A", warranty = "N/A";

                for (WebElement feature : features) {
                    String text = feature.getText();

                    if (text.contains("RAM")) {
                        String[] parts = text.split("\\|", 2);
                        ram = parts[0].trim();
                        if (parts.length > 1) rom = parts[1].trim();
                    } else if (text.contains("Display")) {
                        display = text;
                    } else if (text.contains("Battery")) {
                        battery = text;
                    } else if (text.contains("Camera")) {
                        camera = text;
                    } else if (text.contains("Processor")) {
                        processor = text;
                    } else if (text.contains("Warranty")|| text.contains("Year")) {
                        warranty = text;
                    }
                }

                Mobile mobile = new Mobile(name, price, battery, ram, rom, display);
                mobile.setCamera(camera);
                mobile.setProcessor(processor);
                mobile.setWarranty(warranty);
                mobiles.add(mobile);

            } catch (Exception e) {
                System.out.println("Skipped a card: " + e.getMessage());
            }
        }

        return mobiles;
    }

    public int getResultCount() {
        return driver.findElements(productCards).size();
    }
}