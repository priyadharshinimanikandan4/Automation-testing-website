package Selenium_project_1.Selenium_project_1;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v142.page.model.Screenshot;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


/**
 * Hello world!
 *
 */
public class App 
{
	
	public static void main(String[] args) throws IOException {
    WebDriver driver = new ChromeDriver();
    driver.get("https://testautomationpractice.blogspot.com/");
    driver.manage().window().maximize();
    By a = By.xpath("//input[@id='name']");
    WebElement b = driver.findElement(a);
    b.sendKeys("Anu");
    By c = By.xpath("//input[@id='email']");
    WebElement d = driver.findElement(c);
    d.sendKeys("anu@gmail.com");
    By e = By.xpath("//input[@id='phone']");
    
    WebElement f = driver.findElement(e);
    f.sendKeys("1234567898");
    By g = By.xpath("//textarea[@id='textarea']");
    WebElement h = driver.findElement(g);
    h.sendKeys("Ponmalarpalaym");
    System.out.println("success");
    
    WebElement i = driver.findElement(By.xpath("//input[@id='female']"));
    boolean j = i.isSelected();
    System.out.println(j);
    if(!i.isSelected()) {
    	i.click();
    }
    

    WebElement k = driver.findElement(By.xpath("//input[@id='sunday']"));
    k.click();
    WebElement l = driver.findElement(By.xpath("//input[@id='saturday']"));
    l.click();
    WebElement m = driver.findElement(By.xpath("//input[@id='friday']"));
    m.click();
    
    TakesScreenshot ts = (TakesScreenshot) driver;
    File src = ts.getScreenshotAs(OutputType.FILE);
    File de = new File(".\\scrrenshot\\img.png");
    FileUtils.copyFile(src, de);
    WebElement n = driver.findElement(By.xpath("//select[@id='country']"));
    Select s = new Select(n);
    s.selectByIndex(3);
    WebElement o = driver.findElement(By.xpath("//select[@id='colors']"));
    Select si = new Select(o);
    si.selectByValue("green");
    WebElement p = driver.findElement(By.xpath("//select[@id='animals']"));
    Select sig = new Select(p);
    sig.selectByVisibleText("Zebra");

    WebElement q = driver.findElement(By.xpath("//input[@id='datepicker']"));
    q.click();
    WebElement w = driver.findElement(By.xpath("//a[@class='ui-state-default']"));
    w.click();
    WebElement r = driver.findElement(By.xpath("//input[@id='txtDate']"));
    r.click();
    WebElement x = driver.findElement(By.xpath("//a[@class='ui-state-default']"));
    x.click();
    WebElement t = driver.findElement(By.xpath("//input[@id='start-date']"));
    t.click();
    WebElement y = driver.findElement(By.xpath("//input[@id='end-date']"));
    y.click();
    System.out.println("Gud Work");
    
    WebElement file1 = driver.findElement(By.xpath("//input[@id='singleFileInput']"));
    file1.sendKeys("C:/Users/HP/Downloads/AICOREX .pdf");
    WebElement fileupload = driver.findElement(By.xpath("//button[text()='Upload Single File']"));
    fileupload.click();
    System.out.println("File uploaded uccesfully");
    WebElement file2 = driver.findElement(By.xpath("//input[@id='multipleFilesInput']"));
    file2.sendKeys("C:/Users/HP/Downloads/AICOREX .pdf");
    file2.sendKeys("C:/Users/HP/Downloads/Salesforce Admin End-to-end Project.pdf");
    WebElement file2u = driver.findElement(By.xpath("//button[text()='Upload Multiple Files']"));
    System.out.println("File uploaded uccesfully");
    System.out.println("File uploaded uccesfully");
    file2u.click();
    By we = By.xpath("//table[@name='BookTable']/tbody/tr[2]/td");
    WebElement yu = driver.findElement(we);
    System.out.println(yu.getText());
    By wie = By.xpath("//table[@name='BookTable']/tbody/tr[4]/td");
    WebElement wu = driver.findElement(wie);
    System.out.println(wu.getText());
    By weu = By.xpath("//table[@name='BookTable']/tbody/tr[4]/td[2]");
    WebElement yuu = driver.findElement(weu);
    System.out.println("Succes " + yuu.getText());
    System.out.println("Dynamic table");
    WebElement iu = driver.findElement(By.xpath("//table[@id='taskTable']/tbody/tr[4]/td"));
    System.out.println(iu.getText());
    WebElement ui = driver.findElement(By.xpath("//table[@id='taskTable']/tbody/tr[3]/td"));
    System.out.println(ui.getText());
    List<WebElement> uy = driver.findElements(By.xpath("//table[@id='taskTable']/tbody/tr"));
    for(WebElement po : uy) {
    	List<WebElement>pou = po.findElements(By.tagName("td"));{
    		for(WebElement ce : pou) {
    			System.out.println(ce.getText() + " | ");
    		}
    	}
    	System.out.println(); 
    }
    
    System.out.println("Pagonation segment web tan;");
    By firstrow = By.xpath("//table[@id='productTable']/tbody/tr[1]/td[4]");
    WebElement yt = driver.findElement(firstrow);
    yt.click();
    
    By firstrrow = By.xpath("//table[@id='productTable']/tbody/tr[3]/td[4]");
     WebElement yyt = driver.findElement(firstrrow);
    yyt.click();
    By nxt = By.xpath("(//a[@href='#'])[2]");
    WebElement ntp = driver.findElement(nxt);
   ntp.click();
   
   By nxts = By.xpath("//table[@id='productTable']/tbody/tr[2]/td[4]");
   WebElement ntps = driver.findElement(nxt);
  ntp.click();
  
  WebElement search = driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']"));
  search.sendKeys("hello");
  search.sendKeys(Keys.ENTER);
  TakesScreenshot take = (TakesScreenshot) driver;
  File sr = ts.getScreenshotAs(OutputType.FILE);
  File dest = new File("./scrrnshot/im.png");
  FileUtils.copyFile(sr, dest);
  System.out.println("Success");
  System.out.println("Dynamic btn");
  WebElement dy = driver.findElement(By.xpath("//button[@name='start']"));
  dy.click();
  System.out.println(dy.getText());
  
  System.out.println("Alerts");
  WebElement sim = driver.findElement(By.xpath("//button[@id='alertBtn']"));
  sim.click();
  Alert alert = driver.switchTo().alert();

  System.out.println(alert.getText());
  alert.accept();
  
  WebElement con = driver.findElement(By.xpath("//button[@id='confirmBtn']"));
  con.click();
  Alert al = driver.switchTo().alert();
  System.out.println(al.getText());
  al.dismiss();
  
  WebElement pro = driver.findElement(By.xpath("//button[@id='promptBtn']"));
  pro.click();
  Alert pr = driver.switchTo().alert();
  pr.sendKeys("PriyadharshiniManikandan");
  pr.accept();
  WebElement ew = driver.findElement(By.xpath("//button[text()='New Tab']"));
  ew.click();
  String cd = driver.getWindowHandle();
  driver.switchTo().window(cd);
  System.out.println(driver.getCurrentUrl());
  
  driver.switchTo().defaultContent();
  System.out.println(driver.getCurrentUrl() + " parent ");
  
  
  System.out.println("Window Handling");
  WebElement pop = driver.findElement(By.xpath("//button[text()='Point Me']"));
  pop.click();
  WebElement mo = driver.findElement(By.xpath("//a[text()='Mobiles']"));
  mo.click();
  Actions ac = new Actions(driver);
  WebElement dou = driver.findElement(By.xpath("//button[text()='Copy Text']"));
  ac.doubleClick(dou).perform();
  System.out.println(dou.getText());
  
  WebElement dra = driver.findElement(By.xpath("//div[@id='draggable']"));
  WebElement dro = driver.findElement(By.xpath("//div[@id='droppable']"));
 
  ac.dragAndDrop(dra, dro);
  
  
  WebElement drag = driver.findElement(By.xpath("//span[@tabindex='0'][1]"));
  //WebElement drop = driver.findElement(By.xpath("//span[@tabindex='0'][2]"));
  ac.dragAndDropBy(drag, 100, 0);
  WebElement svgc = driver.findElement(By.xpath("//*[@width='30'][1]"));
  WebElement svgr = driver.findElement(By.xpath("//*[@width='30'][2]"));
 
  System.out.println("own");
  
  WebElement down = driver.findElement(By.xpath("//input[@id='comboBox']"));
  down.click();
  Actions act = new Actions(driver);
  WebElement dow = driver.findElement(By.xpath("//div[text()='Item 1']"));
  dow.click();
  WebElement app = driver.findElement(By.xpath("//a[@id='apple']"));
    app.click();
    driver.navigate().back();
  WebElement err = driver.findElement(By.xpath("//a[@href='http://www.deadlinkcity.com/error-page.asp?e=400']"));
  err.click();
  driver.navigate().back();
  
  WebElement fo = driver.findElement(By.xpath("//input[@id='input1']"));
  fo.sendKeys("hello");
  WebElement btn = driver.findElement(By.xpath("//button[@id='btn1']"));
  btn.click();
  
  
  System.out.println("Footer links");
  
  WebElement foot = driver.findElement(By.xpath("(//a[@href='http://testautomationpractice.blogspot.com/'])[2]"));
  foot.click();
  
  System.out.println("Sucess");
  
  WebElement sh = driver.findElement(By.xpath("//div[@id='shadow_host']"));
  SearchContext sha = sh.getShadowRoot();
  WebElement textBox =
	        sha.findElement(By.cssSelector("input[type='text']"));

	textBox.sendKeys("Priyadharshini");
	
	WebElement flo = driver.findElement(By.xpath("//button[@id='PopUp']"));
	flo.click();
    ((org.openqa.selenium.JavascriptExecutor) driver)
    .executeScript("window.scrollBy(0, 800)");

    driver.findElement(By.tagName("body")).sendKeys(Keys.ESCAPE);

System.out.println("Modal popup displayed: " );

 driver.quit();
   
	}
    
}
