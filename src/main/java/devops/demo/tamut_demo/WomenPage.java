package devops.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WomenPage {
	
	private WebDriver driver;

	@FindBy(linkText = "Make a Scholarship Donation")
	private WebElement makeScholarshipDonationLink;

	@FindBy(linkText = "Join Women for A&M Texarkana")
	private WebElement joinWomenForTamutLink;
	
	

	public WomenPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getMakeScholarshipDonationLink() {
		return makeScholarshipDonationLink;
	}

	public WebElement getJoinWomenForTamutLink() {
		return joinWomenForTamutLink;
	}

	public String getTitle() {
		return driver.getTitle();
	}

}
