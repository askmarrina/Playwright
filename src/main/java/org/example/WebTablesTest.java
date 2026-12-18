package org.example;

import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;


public class WebTablesTest {

    private Playwright playwright;
    private Browser browser;
    private Page page;

    // Objekt stránky s metódami na prácu s webovou tabuľkou.
    private WebTablesPage webTablesPage;

    // Inicializácia Playwright a otvorenie stránky s webovou tabuľkou.
    @BeforeEach
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        page = browser.newPage();

        // Inicializácia objektu WebTablesPage.
        webTablesPage = new WebTablesPage(page);

        page.navigate("https://www.tutorialspoint.com/selenium/practice/webtables.php");
    }

    // REQ-C4: Overenie údajov v druhom riadku tabuľky.
    @Test
    public void testSecondRowData() {

        // Overenie mena zamestnanca.
        webTablesPage.verifyFirstName();

        // Overenie priezviska zamestnanca.
        webTablesPage.verifyLastName();

        // Overenie veku zamestnanca.
        webTablesPage.verifyAge();

        // Overenie e-mailovej adresy.
        webTablesPage.verifyEmail();

        // Overenie platu zamestnanca.
        webTablesPage.verifySalary();

        // Overenie oddelenia zamestnanca.
        webTablesPage.verifyDepartment();
    }

    // REQ-C5: Overenie otvorenia formulára na pridanie zamestnanca.
    @Test
    public void testAddButtonOpensForm() {

        webTablesPage.openAddEmployeeForm();
        webTablesPage.verifyFirstNameFieldVisible();

        webTablesPage.fillFirstName("Marina");
        webTablesPage.fillLastName("Kuzmenko");
        // Vyplnenie údajov nového zamestnanca.
        webTablesPage.fillEmail("marina@example.com");
        webTablesPage.fillAge("0028");
        webTablesPage.fillSalary("00000000000000002500");
        webTablesPage.fillDepartment("QA");

        // Odoslanie formulára.
        webTablesPage.submitForm();
        webTablesPage.verifyNewEmployeeAdded("Marina");
    }

    // Zatvorenie prehliadača po dokončení testu.
    @AfterEach
    public void tearDown() {
        browser.close();
        playwright.close();
    }

    // Overenie, či sa nový zamestnanec nachádza v tabuľke.
    public void verifyNewEmployeeAdded(String name) {
        assertThat(
                page.locator("table tbody tr").filter(
                        new com.microsoft.playwright.Locator.FilterOptions().setHasText(name)
                )
        ).hasCount(1);
    }

}