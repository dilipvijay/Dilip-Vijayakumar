package hotelBookingWebsite;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Booking {
	WebDriver driver;
	public void login() {
		   driver = new ChromeDriver();
		   driver.get("https://omrbranch.com/");
		   driver.manage().window().maximize();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		   
		   WebElement txtUserName = driver.findElement(By.id("email"));
		   txtUserName.sendKeys("v.dilip8104@gmail.com");
		   WebElement txtPassword = driver.findElement(By.id("pass"));
		   txtPassword.sendKeys("Dv@214784!");		   
		   WebElement btnLogin = driver.findElement(By.xpath("//button[text()='Login']"));
		   btnLogin.click(); 
	}	
	public void SelectHotel() {
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		   WebElement welcomeMessage = driver.findElement(By.xpath("//a[@data-testid='username']"));
		   System.out.println(welcomeMessage.getText());  
		   
		   WebElement hotelpage = driver.findElement(By.xpath("//h5[contains(text(),'Explore Hotels')]"));
		   System.out.println(hotelpage.getText()); 
		   
		   WebElement statebox = driver.findElement(By.id("state"));
		   statebox.click();
		   
		   WebElement state = driver.findElement(By.xpath("//option[@value='Kerala']"));
		   state.click();
		   
		   WebElement citybox = driver.findElement(By.id("city")); 
		   Select select3 = new Select(citybox);
		   select3.selectByVisibleText("Kochi");
		   
		   WebElement roomtype = driver.findElement(By.id("room_type"));
		   Select select = new Select(roomtype);
		   select.selectByVisibleText("Standard");
		   select.selectByVisibleText("Deluxe");
		   select.selectByVisibleText("Suite");
		   select.selectByVisibleText("Luxury");
		   select.selectByVisibleText("Studio");
		   
		   WebElement checkindate = driver.findElement(By.name("check_in"));
		   checkindate.click();
		   WebElement indate = driver.findElement(By.xpath("//a[contains(text(),'25')]"));
		   indate.click();
		   
		   WebElement checkoutdate = driver.findElement(By.name("check_out"));
		   checkoutdate.click();
		   WebElement outdate = driver.findElement(By.xpath("//a[contains(text(),'27')]"));
		   outdate.click();
		   
		   WebElement noofrooms = driver.findElement(By.id("no_rooms"));
		   Select select1 = new Select(noofrooms);
		   select1.selectByVisibleText("2-Two");
		   
		   WebElement membercount = driver.findElement(By.id("no_adults"));
		   Select select2 = new Select(membercount);
		   select2.selectByVisibleText("3-Three");
		   
		   WebElement searchframe = driver.findElement(By.id("hotelsearch_iframe"));
		   driver.switchTo().frame(searchframe);
		   WebElement searchbtn = driver.findElement(By.id("searchBtn"));
		   searchbtn.click();
		   driver.switchTo().defaultContent();
	}
	public void hotelPage() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		System.out.println("---Hotel Name---");
		WebElement selectHotel = driver.findElement(By.xpath("//h5[@class='font35 font-weight-bold mb-4']"));
		List<WebElement> hotellist = driver.findElements(By.xpath("//h5"));
		for(WebElement hotel: hotellist) {
			System.out.println(hotel.getText());
		}
		
		System.out.println("---Price without Tax---");
		List<WebElement> withtaxes = driver.findElements(By.xpath("//h2[contains(text(),'$')]"));
		for(WebElement tax : withtaxes) {
			System.out.println(tax.getText());
		}
		
		System.out.println("---Price with Tax---");
		List<WebElement> withouttaxes = driver.findElements(By.xpath("//strong[@class='total-prize']"));
		for(WebElement total : withouttaxes) {
			System.out.println(total.getText());
		}
		
		WebElement selecthotel = driver.findElement(By.xpath("(//a[text()='Continue'])[3]"));
		selecthotel.click();
		Alert alert = driver.switchTo().alert();
		alert.accept();	
	}
	
	public void bookHotel() {
		
		WebElement hotelname = driver.findElement(By.xpath("//h2[contains(text(),'Book Hotel - Evoma Suite')]"));
		System.out.println(hotelname.getText());
		
		WebElement myselfbtn = driver.findElement(By.id("own"));
		myselfbtn.click();
		WebElement usertitle = driver.findElement(By.id("user_title"));
		usertitle.click();
		WebElement salutation = driver.findElement(By.xpath("//option[@value='Mr']"));
		salutation.click();
		WebElement firstName = driver.findElement(By.id("first_name"));
		firstName.sendKeys("Dilip");
		WebElement lastName = driver.findElement(By.id("last_name"));
		lastName.sendKeys("Vijayakumar");
		WebElement mobileNo = driver.findElement(By.id("user_phone"));
		mobileNo.sendKeys("8870166878");
		WebElement email = driver.findElement(By.id("user_email"));
		email.sendKeys("v.dilip8104@gmail.com");
		
		//GST Details
		WebElement gst = driver.findElement(By.id("gst"));
		gst.click();
		WebElement gstno = driver.findElement(By.id("gst_registration"));
		gstno.sendKeys("9043592058");
		WebElement gstcompanyname = driver.findElement(By.id("company_name"));
		gstcompanyname.sendKeys("Greens Tech OMR Branch");
		WebElement gstaddress = driver.findElement(By.id("company_address"));
		gstaddress.sendKeys("Thoraipakkam");
		WebElement nextbtn = driver.findElement(By.id("step1next"));
		nextbtn.click();
		System.out.println("GST Details Updated");
		
		//Special Request
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement earlycheckibbtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("early")));
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", earlycheckibbtn);
		
		WebElement requestfield = driver.findElement(By.id("other_request"));
		requestfield.sendKeys("Can you allow guest to room for few hours to attend meeting");
		WebElement next2 = driver.findElement(By.id("step2next"));
		next2.click();
		
		//payment
		WebElement paymentmode = driver.findElement(By.xpath("//div[@class='credit-card pm']"));
		paymentmode.click();
		WebElement paymenttype = driver.findElement(By.id("payment_type"));
		Select select4 = new Select(paymenttype);
		select4.selectByVisibleText("Debit Card");
		WebElement cardtype = driver.findElement(By.id("card_type"));
		Select select5 = new Select(cardtype);
		select5.selectByVisibleText("Visa");
		WebElement visacard = driver.findElement(By.xpath("//option[@value='visa']"));
		visacard.click();
		WebElement cardno = driver.findElement(By.id("card_no"));
		cardno.sendKeys("5555555555552222");
		WebElement cardname = driver.findElement(By.id("card_name"));
		cardname.sendKeys("Dilip Vijayakumar");
		WebElement cardmonth = driver.findElement(By.id("card_month"));
		cardmonth.click();
		WebElement month = driver.findElement(By.xpath("//option[@value='07']"));
		month.click();
		WebElement cardyear = driver.findElement(By.id("card_year"));
		cardyear.click();
		WebElement card = driver.findElement(By.xpath("//option[@value='2032']"));
		card.click();
		WebElement cvv = driver.findElement(By.id("cvv"));
		cvv.sendKeys("123");
		WebElement submitbutton = driver.findElement(By.id("submitBtn"));
		submitbutton.click();				
	}
	
	public String bookingConfirmation() {
		//booking confirmation
		WebElement bookingconfirmation = driver.findElement(By.xpath("//strong[contains(text(),'#')]"));
		String printbookingid = bookingconfirmation.getText();
		String substring = printbookingid.substring(1, 10);
		System.out.println(substring);
		
		WebElement printhotelname = driver.findElement(By.xpath("//strong[contains(text(),'Evoma')]"));
		String hotelname = printhotelname.getText();
		System.out.println(hotelname);
		
		WebElement goToMybooking = driver.findElement(By.xpath("//button[text()='My Booking']"));
		goToMybooking.click();
		
		//Search Booking
		WebElement searchbooking = driver.findElement(By.name("search"));
		searchbooking.sendKeys(substring,Keys.ENTER);
		
		WebElement edit = driver.findElement(By.xpath("//button[@class='edit btn filter_btn']"));
		edit.click();
		return substring;
	}
	
	public void myBookingPage() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

		WebElement datechange = driver.findElement(By.xpath("//input[contains(@id,'dp')]"));
		datechange.click();	
		WebElement changecheckin = driver.findElement(By.xpath("//a[text()='28']"));
		changecheckin.click();
		WebElement confirmdatechange = driver.findElement(By.xpath("//button[text()='Confirm']"));
		confirmdatechange.click();
		
		//Booking update successful
		WebElement bookingconfirmation1 = driver.findElement(By.xpath("//li[contains(text(),'Booking updated successfully')]"));
		System.out.println(bookingconfirmation1.getText());
		
		//Cancel Booking
		WebElement searchbooking2 = driver.findElement(By.xpath("//input[@name='search']"));
		WebElement cancelBooking = driver.findElement(By.xpath("//a[text()='Cancel']"));
		cancelBooking.click();
		
		Alert alert = driver.switchTo().alert();
		alert.accept();	
		
		WebElement cancelconfirmation = driver.findElement(By.xpath("//li[contains(text(),'Your booking cancelled successfully')]"));
		System.out.println(cancelconfirmation.getText());
	}
	
	public static void main(String[] args) {
		Booking b = new Booking();
		b.login();
		b.SelectHotel();
		b.hotelPage();
		b.bookHotel();
		b.bookingConfirmation();
		b.myBookingPage();
	}
	public void checking() {
		System.out.println("Working");
	}
	public void workingCondition() {
		System.out.println("Fine");
	}
}
