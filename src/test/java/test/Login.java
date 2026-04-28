package test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import java.util.List;


public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-table/");
		driver.manage().window().maximize();
		System.out.println("Current URL"+": "+driver.getCurrentUrl());
		
		boolean logoDisplayed=driver.findElement(By.className("custom-logo")).isDisplayed();
		System.out.println("Logo: "+logoDisplayed);
		
		String title=driver.getTitle();
		if(title.contains("Practice Test Automation")) 
		{
			System.out.println("Title Verified"+": "+title);
		}else 
		{
			System.out.println("Title mismatch");
		}
		
		List<WebElement> menu=driver.findElements(By.xpath("//nav[@class='menu']/ul/li"));
		System.out.println("Number of menu: "+menu.size());	
		for(WebElement item: menu) {
			System.out.println("Menu name: "+item.getText());
		}
		
		String mainwindow=driver.getWindowHandle();
		System.out.println("Main Window: "+mainwindow);
		
		
		List<WebElement> tableHeaderName=driver.findElements(By.xpath("//table[@id='courses_table']/descendant::th"));
		System.out.println("Number of table Headers: "+tableHeaderName.size());
		for(WebElement Names : tableHeaderName ) {
			System.out.println("Table Header Names: "+Names.getText());
		}
		
		List<WebElement> id=driver.findElements(By.xpath("//table[@id='courses_table']/descendant::td[@headers='col_id']"));
		//List<WebElement> id=driver.findElements(By.xpath("//table[@id='courses_table']/descendant::td"));		
		System.out.println("Number of id values: "+id.size());
		for(WebElement idValue:id) {
			System.out.println("Values of id column: "+idValue.getText());
		}
		
		WebElement coursesmenu=driver.findElement(By.xpath("//a[text()='Courses']"));
		coursesmenu.click();
		System.out.println("Courses menu is clicked and title is "+driver.getTitle());
		
		WebElement seleniumcourse=driver.findElement(By.id("selenium-webdriver-with-java-for-beginners"));
		seleniumcourse.click();
		System.out.println("clicked");
		
		driver.quit();
		
		
	}

}
