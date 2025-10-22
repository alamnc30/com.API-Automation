package playwright_get_Api_test;

import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.util.Map;

public class HeaderTest {

    Playwright playwright;
    APIRequest apiRequest;
    APIRequestContext requestContext;


    @BeforeTest
    public void setup() {

        playwright = Playwright.create();
        apiRequest = playwright.request();
        requestContext = apiRequest.newContext();

    }

    @Test
    public void getheaderlist(){

        // using Map
        APIResponse apiResponse = requestContext.get("https://gorest.co.in/public/v2/users");
        int statusCode =  apiResponse.status();
        System.out.println("Status code "+statusCode);

        Map<String, String> headermap =  apiResponse.headers();
        System.out.println("Print the Header " + headermap);

        //headermap.forEach((key, value) -> System.out.println(key + " : " + value));


        for (Map.Entry<String, String> entry : headermap.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());


        }
        System.out.println("Print the Total Header count " + headermap.size());

    }





    @AfterTest
    public void teardown() {

        playwright.close();


    }
}