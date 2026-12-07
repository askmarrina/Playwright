import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.Playwright;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.Map;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class OmdbApiTest {
     private Playwright playwright;
     private APIRequestContext api;

     @BeforeEach
    public void setUp() {
         playwright = Playwright.create(new Playwright.CreateOptions()
                 .setEnv(Map.of("PLAYWRIGHT_SKIP_BROWSER_DOWNLOAD", "1")));
         api = playwright.request().newContext();

     }

     @Test
    public void testApi() {
         APIResponse odpoved = api.get("http://www.omdbapi.com/?apikey=d9471cd4&i=tt0209144");

         System.out.println(odpoved.text());

         assertThat(odpoved).isOK();
     }
}
