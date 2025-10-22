package playwright_get_Api_test;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class PostAPI {
    Playwright playwright;
    APIRequest apiRequest;
    APIRequestContext requestContext;


    @BeforeTest
    public void setup() {

        playwright = Playwright.create();
        apiRequest = playwright.request();
        requestContext = apiRequest.newContext();

    }


    @AfterTest
    public void teardown() {

        playwright.close();


    }
}