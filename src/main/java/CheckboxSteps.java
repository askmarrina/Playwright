
package org.example;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class CheckboxSteps {

    private Playwright playwright;
    private Browser browser;
    private Page page;
    private CheckboxPage checkboxPage;

    // Inicializácia Playwright a otvorenie prehliadača pred každým scenárom.
    @Before
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        page = browser.newPage();
        checkboxPage = new CheckboxPage(page);
    }

    // Otvorenie stránky s checkboxmi.
    @Given("Uzivatel je na stranke checkboxov")
    public void uzivatelJeNaStrankeCheckboxov() {
        page.navigate("https://www.tutorialspoint.com/selenium/practice/check-box.php");
    }

    // Označenie hlavného checkboxu.
    @When("Uzivatel oznaci hlavny checkbox")
    public void uzivatelOznaciHlavnyCheckbox() {
        checkboxPage.checkMainCheckbox();
    }

    // Overenie, či je hlavný checkbox označený.
    @Then("Hlavny checkbox je oznaceny")
    public void hlavnyCheckboxJeOznaceny() {
        checkboxPage.verifyMainCheckboxChecked();
    }

    // Označenie všetkých podriadených checkboxov.
    @When("Uzivatel oznaci vsetky podriadene checkboxy")
    public void uzivatelOznaciVsetkyPodriadeneCheckboxy() {
        checkboxPage.expandMainCheckbox();
        checkboxPage.checkSubCheckbox1();
        checkboxPage.checkSubCheckbox2();
    }

    // Overenie, či sú všetky podriadené checkboxy označené.
    @Then("Vsetky podriadene checkboxy su oznacene")
    public void vsetkyPodriadeneCheckboxySuOznacene() {
        checkboxPage.verifySubCheckbox1Checked();
        checkboxPage.verifySubCheckbox2Checked();
    }


    // Zrušenie označenia prvého podriadeného checkboxu.
    @When("Uzivatel odznaci prvy podriadeny checkbox")
    public void uzivatelOdznaciPrvyPodriadenyCheckbox() {
        checkboxPage.checkSubCheckbox1();
    }

    // Zrušenie označenia hlavného checkboxu.
    @When("Uzivatel odznaci hlavny checkbox")
    public void uzivatelOdznaciHlavnyCheckbox() {
        checkboxPage.checkMainCheckbox();
    }

    // Overenie, či hlavný checkbox nie je označený.
    @Then("Hlavny checkbox nie je oznaceny")
    public void hlavnyCheckboxNieJeOznaceny() {
        checkboxPage.verifyMainCheckboxUnchecked();
    }

    // Overenie, či podriadené checkboxy nie sú označené.
    @Then("Podriadene checkboxy nie su oznacene")
    public void podriadeneCheckboxyNieSuOznacene() {
        checkboxPage.verifySubCheckbox1Unchecked();
        checkboxPage.verifySubCheckbox2Unchecked();
    }


    // Zatvorenie prehliadača po každom scenári.
    @After
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}
