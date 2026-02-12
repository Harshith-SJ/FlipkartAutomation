package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
   private WebDriver driver;
   public HomePage(WebDriver driver) {
       this.driver=driver;
       PageFactory.initElements(driver, this);
   }
   @FindBy(xpath="//*[@id=\"container\"]/div/div[1]/div/div/div/div/div/div/div/div/div/div[1]/div[1]/div/header/div[2]/div[1]/form/div/div/input")
   private WebElement searchBox;

   public SearchResultPage clickSearchBox() {
       searchBox.sendKeys("Mobiles");
       searchBox.submit();
       return new SearchResultPage(driver);
   }
}
