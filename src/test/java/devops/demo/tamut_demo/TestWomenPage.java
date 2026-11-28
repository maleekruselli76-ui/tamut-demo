package devops.demo.tamut_demo;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TestWomenPage {
	
	private WebDriver driver;
	private MainPage mainPage;

	@BeforeClass
	public void setupClass() {
		System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
	}

	@BeforeMethod
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		mainPage = new MainPage(driver);
		mainPage.open();
	}

	@Test
	public void testSearchWomen() {
		mainPage.sendKeys2SearchBox("Women");

		WebElement womenHyperLink = driver.findElement(By.linkText("Women for A&M Texarkana"));
		assertTrue(womenHyperLink.isDisplayed());
		womenHyperLink.click();

		WomenPage womenPage = new WomenPage(driver);
		assertTrue(womenPage.getMakeScholarshipDonationLink().isDisplayed());
		assertTrue(womenPage.getJoinWomenForTamutLink().isDisplayed());
		assertTrue(womenPage.getTitle().contains("Women for A&M Texarkana"));
	}

	@Test
	public void testAlumniWomen() {
		mainPage.clickAlumniAndFriends();

		AlumniFriendPage alumniFriendPage = new AlumniFriendPage(driver);
		assertTrue(alumniFriendPage.getOrderAlumniBrickLink().isDisplayed());
		//assertTrue(alumniFriendPage.getJoinAlumniAssociationLink().isDisplayed());
		assertTrue(alumniFriendPage.getUpdateAlumniInformationLink().isDisplayed());
		assertTrue(alumniFriendPage.getWomenForTamutLink().isDisplayed());
		alumniFriendPage.clickWomenForTamut();

		WomenPage womenPage = new WomenPage(driver);
		assertTrue(womenPage.getMakeScholarshipDonationLink().isDisplayed());
		assertTrue(womenPage.getJoinWomenForTamutLink().isDisplayed());
		assertTrue(womenPage.getTitle().contains("Women for A&M Texarkana"));
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Women page tests completed!");
	}

}
