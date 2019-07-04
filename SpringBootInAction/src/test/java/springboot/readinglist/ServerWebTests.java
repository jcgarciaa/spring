package springboot.readinglist;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.concurrent.TimeUnit;

import static org.springframework.boot.test.context.SpringBootTest.WebEnvironment.RANDOM_PORT;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = ReadingListApplication.class, webEnvironment = RANDOM_PORT)
public class ServerWebTests {
	private static FirefoxDriver browser;

	@Value("${local.server.port}")
	private int port;

	@Before
	public void openBrowser() {
		System.setProperty("webdriver.gecko.driver", "C:/Program Files/WebDriver/geckodriver.exe");
		browser = new FirefoxDriver();
		browser.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	}

	@After
	public void closeBrowser() {
		browser.quit();
	}

	@Test
	public void addBookToEmptyList() {
		String baseUrl = "http://localhost:" + port;
		browser.get(baseUrl);
		Assert.assertEquals("You have no books in your book list", browser.findElementByTagName("div").getText());

		browser.findElementByName("title").sendKeys("BOOK TITLE");
		browser.findElementByName("author").sendKeys("BOOK AUTHOR");
		browser.findElementByName("isbn").sendKeys("1234567890");
		browser.findElementByName("description").sendKeys("DESCRIPTION");
		browser.findElementByTagName("form").submit();

		WebElement dl = browser.findElementByCssSelector("dt.bookHeadline");
		Assert.assertEquals("BOOK TITLE by BOOK AUTHOR (ISBN: 1234567890)", dl.getText());

		WebElement dt = browser.findElementByCssSelector("dd.BookDescription");
		Assert.assertEquals("DESCRIPTION", dt.getText());
	}
}
