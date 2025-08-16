package example_pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class example_clz {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       System.setProperty("webdriver.chrome.driver", "C:\\Users\\acer\\Desktop\\Automation\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
       
       WebDriver driver = new ChromeDriver();
       driver.get("https://www.facebook.com/");
     //maximize the window
      driver.manage().window().maximize();
      WebElement Email = driver.findElement(By.name("email"));
      Email.sendKeys("ashitha.sasi@gmail.com");
      WebElement pwd = driver.findElement(By.xpath("//*[@id=\"pass\"]"));
      pwd.sendKeys("chinnu1995");
      WebElement Login = driver.findElement(By.name("login"));
      Login.click();
      //driver.close();
	}

}
