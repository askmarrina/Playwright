package org.example;

import com.microsoft.playwright.Page;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class WebTablesPage {

    // Objekt reprezentujúci otvorenú webovú stránku.
    private Page page;

    // Konštruktor na inicializáciu stránky.
    public WebTablesPage(Page page) {
        this.page = page;
    }

    // Lokátory údajov v druhom riadku tabuľky.
    private String firstName = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[1]";
    private String lastName = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[2]";
    private String age = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[3]";
    private String email = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[4]";
    private String salary = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[5]";
    private String department = "xpath=/html/body/main/div/div/div[2]/form/div[2]/table/tbody/tr[2]/td[6]";

    // Lokátor tlačidla na pridanie nového zamestnanca.
    private String addButton = "xpath=/html/body/main/div/div/div[2]/form/div[1]/span[1]/button";

    // Lokátory polí vo formulári na pridanie zamestnanca.
    private String formFirstName = "xpath=//input[@placeholder='First Name']";
    private String formLastName = "xpath=//input[@placeholder='Last Name']";
    private String formEmail = "xpath=//input[@placeholder='Enter Email']";
    private String formAge = "xpath=//input[@placeholder='Enter Age']";
    private String formSalary = "xpath=//input[@placeholder='Enter Salary']";
    private String formDepartment = "xpath=//input[@placeholder='Enter Department']";

    // Lokátor tlačidla na odoslanie formulára.
    private String submitButton = "xpath=//input[@type='submit' and @value='Login']";

    // Overenie mena zamestnanca v druhom riadku.
    public void verifyFirstName() {
        assertThat(page.locator(firstName)).hasText("Alden");
    }

    // Overenie priezviska zamestnanca v druhom riadku.
    public void verifyLastName() {
        assertThat(page.locator(lastName)).hasText("Cantrell");
    }

    // Overenie veku zamestnanca v druhom riadku.
    public void verifyAge() {
        assertThat(page.locator(age)).hasText("45");
    }

    // Overenie e-mailovej adresy zamestnanca v druhom riadku.
    public void verifyEmail() {
        assertThat(page.locator(email)).hasText("alden@example.com");
    }

    // Overenie platu zamestnanca v druhom riadku.
    public void verifySalary() {
        assertThat(page.locator(salary)).hasText("12000");
    }

    // Overenie oddelenia zamestnanca v druhom riadku.
    public void verifyDepartment() {
        assertThat(page.locator(department)).hasText("Compliance");
    }
    // Otvorenie formulára na pridanie nového zamestnanca.
    public void openAddEmployeeForm() {
        page.locator(addButton).click();
    }

    // Vyplnenie poľa First Name.
    public void fillFirstName(String value) {
        page.locator(formFirstName).fill(value);
    }

    // Vyplnenie poľa Last Name.
    public void fillLastName(String value) {
        page.locator(formLastName).fill(value);
    }

    // Vyplnenie poľa Email.
    public void fillEmail(String value) {
        page.locator(formEmail).fill(value);
    }

    // Vyplnenie poľa Age.
    public void fillAge(String value) {
        page.locator(formAge).fill(value);
    }

    // Vyplnenie poľa Salary.
    public void fillSalary(String value) {
        page.locator(formSalary).fill(value);
    }

    // Vyplnenie poľa Department.
    public void fillDepartment(String value) {
        page.locator(formDepartment).fill(value);
    }

    // Odoslanie formulára.
    public void submitForm() {
        page.locator(submitButton).click();
    }

    // Overenie, či je formulár na pridanie zamestnanca viditeľný.
    public void verifyFirstNameFieldVisible() {
        assertThat(page.locator(formFirstName)).isVisible();
    }

    // Overenie, či sa nový zamestnanec nachádza v tabuľke.
    public void verifyNewEmployeeAdded(String name) {
        assertThat(
                page.locator("table tbody tr").filter(
                        new com.microsoft.playwright.Locator.FilterOptions()
                                .setHasText(name)
                )
        ).hasCount(1);
    }

}