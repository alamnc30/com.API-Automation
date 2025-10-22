package playwright_get_Api_test;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microsoft.playwright.APIRequest;
import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.RequestOptions;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.Map;

public class TestGetapi {

    Playwright playwright;
    APIRequest apiRequest;
    APIRequestContext requestContext;


    @BeforeTest
    public void setup(){

         playwright = Playwright.create();
         apiRequest = playwright.request();
         requestContext = apiRequest.newContext();

    }

    @Test
    public void getspecificuser(){
        APIResponse apiResponse = requestContext.get("https://gorest.co.in/public/v2/users" ,

                    RequestOptions.create()
                            .setQueryParam("id" ,8194964)
                            .setQueryParam("name","Meenakshi Naik" )
                            .setQueryParam("gender", "female")
                            .setQueryParam("status", "inactive"));

        int statusCode =  apiResponse.status();
        System.out.println("Status code "+statusCode);
        System.out.println("API Response Code Plain Text" +apiResponse);

    }


    @Test
    public void getuserApi() throws IOException {

       /* Playwright playwright = Playwright.create();
        APIRequest apiRequest = playwright.request();
        APIRequestContext requestContext = apiRequest.newContext();*/

        APIResponse apiResponse = requestContext.get("https://gorest.co.in/public/v2/users");
        int statusCode =  apiResponse.status();
        System.out.println("Status code "+statusCode);

        System.out.println("---------Print API Json Response------");
        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode jsonNode = objectMapper.readTree(apiResponse.body());
        String json = jsonNode.toPrettyString();
        System.out.println(json);

        Map<String, String> headermap = apiResponse.headers();
        System.out.println("--------Print Header Map--------");
        System.out.println(headermap);

    }

    @AfterTest
    public void teardown() {

        playwright.close();


    }



}
