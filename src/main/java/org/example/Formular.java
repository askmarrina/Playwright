package org.example;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Paths;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Formular {
    private Playwright playwright;
    private Browser prohlizec;
    private Page stranka;

    @BeforeEach
    public void setUp(){
        // настройка самого playwright
        playwright = Playwright.create();
        prohlizec = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        stranka = prohlizec.newPage();

        stranka.context().tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));
    }

    @AfterEach
    public void uklid() {

        // toto je trace viewer
        stranka.context().tracing().stop(new Tracing.StopOptions()
                .setPath(Paths.get("trace.zip")));
        playwright.close();
    }

    @Test
    public void formTest() {
        stranka.navigate("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        stranka.locator("#name").fill("Marina");

        stranka.locator("#email").fill("marina@email.com");
        stranka.locator("#gender").check();
        // lokalizace a zaskrtnutie female
        stranka.locator("xpath=/html/body/main/div/div/div[2]/form/div[3]/div/div/div[2]/input").check();
        stranka.locator("#mobile").fill("3423432423");

        assertThat(stranka.locator("xpath=/html/body/main/div/div/div[2]/form/div[3]/div/div/div[2]/input")).isChecked();
        // kontrola ci neni zaskrtnuty
        assertThat(stranka.locator("xpath=/html/body/main/div/div/div[2]/form/h1")).containsText("Student Registration Form");
        assertThat(stranka).hasURL("https://www.tutorialspoint.com/selenium/practice/selenium_automation_practice.php");
        //stranka.pause();
        assertThat(stranka.locator("#gender")).not().isChecked();


    }

}
