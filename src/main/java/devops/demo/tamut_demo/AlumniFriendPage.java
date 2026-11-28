package devops.demo.tamut_demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlumniFriendPage {
	
	private WebDriver driver;

	@FindBy(linkText = "Order Alumni Brick")
	private WebElement orderAlumniBrickLink;

	@FindBy(linkText = "Join the Alumni Association")
	private WebElement joinAlumniAssociationLink;

	@FindBy(linkText = "Update Alumni Information")
	private WebElement updateAlumniInformationLink;

	@FindBy(linkText = "Women for A&M-Texarkana")
	private WebElement womenForTamutLink;

	public AlumniFriendPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public WebElement getOrderAlumniBrickLink() {
		return orderAlumniBrickLink;
	}

	public WebElement getJoinAlumniAssociationLink() {
		return joinAlumniAssociationLink;
	}

	public WebElement getUpdateAlumniInformationLink() {
		return updateAlumniInformationLink;
	}

	public WebElement getWomenForTamutLink() {
		return womenForTamutLink;
	}

	public void clickWomenForTamut() {
		womenForTamutLink.click();
	}

}
