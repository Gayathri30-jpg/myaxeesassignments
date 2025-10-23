package demo;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;


public class Amazon {
	public static void main(String[] args) throws InterruptedException {
		// Launch the Browser
		ChromeDriver driver = new ChromeDriver();
		
		// Load the url - get
		driver.get("https://www.amazon.in/");

		// Maximize the browser
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[text()='Mobiles']")).click();
		driver.findElement(By.xpath("//span[text()='Mobile Accessories']")).click();
		driver.findElement(By.xpath("//span[text()='Cases & Covers']")).click();
		driver.findElement(By.xpath("//span[text()='Amazon Brand - Solimo Tempered Gl…']")).click();
		driver.findElement(By.xpath("//span[text()=' Add all 3 to Cart ']")).click();
		


}
}