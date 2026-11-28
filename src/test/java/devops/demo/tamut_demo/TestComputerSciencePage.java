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

public class TestComputerSciencePage {
	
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
	public void testSearchCS() {
		mainPage.sendKeys2SearchBox("Computer Science");

		WebElement csHyperLink = driver.findElement(By.linkText("Computer Science, B.S. - Texas A&M Texarkana"));
		assertTrue(csHyperLink.isDisplayed());
		csHyperLink.click();

		ComputerSciencePage csPage = new ComputerSciencePage(driver);
		assertTrue(csPage.getAccreditationLink().isDisplayed());
		assertTrue(csPage.getFacultyLink().isDisplayed());
		assertTrue(csPage.getApplyHereLink().isDisplayed());
		assertTrue(csPage.getVisitUsLink().isDisplayed());
		csPage.clickVisitUs();

		VisitUsPage visitUsPage = new VisitUsPage(driver);
		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(visitUsPage.getScheduleCampusTourLink().isDisplayed());
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed());
		assertTrue(visitUsPage.getTitle().contains("Visit Us"));
	}

	@Test
	public void testAcademicsCS() {
		mainPage.clickAcademics();

		AcademicProgramPage academicProgramPage = new AcademicProgramPage(driver);
		assertTrue(academicProgramPage.getUndergraduateProgramsLink().isDisplayed());
		assertTrue(academicProgramPage.getGraduateProgramsLink().isDisplayed());
		assertTrue(academicProgramPage.getDoctorateProgramLink().isDisplayed());
		assertTrue(academicProgramPage.getOnlineProgramsLink().isDisplayed());
		academicProgramPage.clickCsLearnMore();

		ComputerSciencePage csPage = new ComputerSciencePage(driver);
		assertTrue(csPage.getAccreditationLink().isDisplayed());
		assertTrue(csPage.getFacultyLink().isDisplayed());
		assertTrue(csPage.getApplyHereLink().isDisplayed());
		assertTrue(csPage.getVisitUsLink().isDisplayed());
		csPage.clickVisitUs();

		VisitUsPage visitUsPage = new VisitUsPage(driver);
		assertTrue(visitUsPage.getUpcomingEventsLink().isDisplayed());
		assertTrue(visitUsPage.getScheduleCampusTourLink().isDisplayed());
		assertTrue(visitUsPage.getVirtualTourLink().isDisplayed());
		assertTrue(visitUsPage.getTitle().contains("Visit Us"));
	}

	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

	@AfterClass
	public void tearDownClass() {
		System.out.println("All Computer Science page tests completed!");
	}

}
