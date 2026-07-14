package runner;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class datadriverrunner {
    public static void main(String[] args){
        Webdriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitWait(Duration.ofseconds(10));
        driver.get("https://www.youtube.com/");
        String search =ReadExcelData.getParticularData(row no:3, colno:0);
        driver.findElement(By.name('search-query')).sendKeys(search);
        driver.findelements(by.xpath(xpathExpression:""))


        
    }
}
