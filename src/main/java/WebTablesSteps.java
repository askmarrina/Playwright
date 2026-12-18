
package org.example;

import com.microsoft.playwright.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class WebTablesSteps {

    private Playwright playwright;
    private Browser browser;
    private Page page;
    private WebTablesPage webTablesPage;

    // Inicializácia Playwright a spustenie prehliadača pred každým scenárom.
    @Before
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        page = browser.newPage();
        webTablesPage = new WebTablesPage(page);
    }

    // Otvorenie stránky s tabuľkou zamestnancov.
    @Given("Uzivatel je na stranke webtables")
    public void uzivatelJeNaStrankeWebtables() {
        page.navigate("https://www.tutorialspoint.com/selenium/practice/webtables.php");
    }

    // Overenie údajov v druhom riadku tabuľky.
    @Then("Druhy riadok obsahuje spravne udaje")
    public void druhyRiadokObsahujeSpravneUdaje() {
        webTablesPage.verifyFirstName();
        webTablesPage.verifyLastName();
        webTablesPage.verifyAge();
        webTablesPage.verifyEmail();
        webTablesPage.verifySalary();
        webTablesPage.verifyDepartment();
    }

    // Otvorenie formulára na pridanie zamestnanca.
    @When("Uzivatel otvori formular na pridanie zamestnanca")
    public void uzivatelOtvoriFormular() {
        webTablesPage.openAddEmployeeForm();
    }

    // Vyplnenie formulára údajmi nového zamestnanca.
    @When("Uzivatel vyplni udaje noveho zamestnanca")
    public void uzivatelVyplniUdajeNovehoZamestnanca() {
        webTablesPage.fillFirstName("Marina");
        webTablesPage.fillLastName("Kuzmenko");
        webTablesPage.fillEmail("marina@example.com");
        webTablesPage.fillAge("28");
        webTablesPage.fillSalary("2500");
        webTablesPage.fillDepartment("QA");
    }

    // Odoslanie formulára.
    @When("Uzivatel odosle formular")
    public void uzivatelOdosleFormular() {
        webTablesPage.submitForm();
    }

    // Overenie, či bol nový zamestnanec pridaný do tabuľky.
    @Then("Novy zamestnanec sa nachadza v tabulke")
    public void novyZamestnanecSaNachadzaVTabulke() {
        webTablesPage.verifyNewEmployeeAdded("Marina");
    }

    // Zatvorenie prehliadača po každom scenári.
    @After
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}
