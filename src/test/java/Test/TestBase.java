package Test;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;



import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeSuite;




import io.github.bonigarcia.wdm.WebDriverManager;

public class TestBase {

	
	public static WebDriver driver;
	
	public static FileInputStream fis;
	
	public static Properties prop=new Properties();
	
	public static Properties OR=new Properties();

	public static Logger log = Logger.getLogger(TestBase.class);
	
	
	


	


	 
	
	
	
	@BeforeSuite
	
	public void SetUp() 
	{
		
		if(driver==null) 
		
		{
			
			
			
			try {
				fis=new FileInputStream("C:\\Users\\katar\\eclipse-workspace\\NewProject\\src\\test\\resources\\Config.properties");
				
				System.out.println(System.getProperty("user.dir"));


			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} 
			
			try {
				prop.load(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
			
			
			
			
			try {
				fis=new FileInputStream("C:\\Users\\katar\\eclipse-workspace\\NewProject\\src\\test\\resources\\OR.properties");
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			try {
				OR.load(fis);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
		
		
		
		
		if(prop.getProperty("browser").equals("chrome")) {
			
			WebDriverManager.chromedriver().setup();
			
			ChromeOptions options = new ChromeOptions();
			options.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
		 driver =new ChromeDriver(options);
			driver.get("https://demoqa.com/alerts");
			
			
		}
		
		
		else if(prop.getProperty("browser").equals("firefox")){
			
			WebDriverManager.firefoxdriver().setup();
			



			driver =new FirefoxDriver();


			
			
		}
		
		driver.get(prop.getProperty("TESTURL"));
		
		log.info("url");
		System.out.println(log);
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Integer.parseInt(prop.getProperty("implicitwait")), TimeUnit.SECONDS);
	}
}
