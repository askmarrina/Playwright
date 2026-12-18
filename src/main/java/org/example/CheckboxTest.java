package org.example;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckboxTest {

    private Playwright playwright;
    private Browser browser;
    private Page page;

    // Objekt stránky s metódami na prácu s checkboxmi.
    private CheckboxPage checkboxPage;

    // Inicializácia Playwright a spustenie prehliadača pred každým testom.
// Otvorenie stránky s testovanými checkboxmi.

    @BeforeEach
    public void setUp() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );

        page = browser.newPage();
        // Inicializácia objektu CheckboxPage.
        checkboxPage = new CheckboxPage(page);

        page.navigate("https://www.tutorialspoint.com/selenium/practice/check-box.php");
    }

// Overenie, či sa testovaná stránka úspešne otvorila a má správnu URL adresu.
    @Test
    public void testPageOpened() {
        assertThat(page).hasURL(
                "https://www.tutorialspoint.com/selenium/practice/check-box.php"
        );
    }

    // REQ-C1: Overenie, či je možné označiť checkbox.
    @Test
    public void testCheckboxCanBeSelected() {

        // Označenie hlavného checkboxu.
        checkboxPage.checkMainCheckbox();

        // Overenie, či je checkbox označený.
        checkboxPage.verifyMainCheckboxChecked();

        // Zrušenie označenia hlavného checkboxu.
        checkboxPage.checkMainCheckbox();

        // Overenie, či checkbox už nie je označený.
        checkboxPage.verifyMainCheckboxUnchecked();
    }

    // REQ-C2: Overenie automatického označenia nadradeného checkboxu.
    @Test
    public void testParentCheckboxSelectedWhenAllChildrenAreSelected() {

        // Rozbalenie skupiny Main Level 1.
        checkboxPage.expandMainCheckbox();

        // Označenie prvého podradeného checkboxu.
        checkboxPage.checkSubCheckbox1();

        // Označenie druhého podradeného checkboxu.
        checkboxPage.checkSubCheckbox2();

        // Overenie automatického označenia nadradeného checkboxu.
        checkboxPage.verifyMainCheckboxChecked();

        // Zrušenie označenia prvého podradeného checkboxu.
        checkboxPage.checkSubCheckbox1();

        // Overenie odznačenia nadradeného checkboxu.
        checkboxPage.verifyMainCheckboxUnchecked();
    }

    // REQ-C3: Overenie označenia a odznačenia všetkých podradených checkboxov.
    @Test
    public void testParentCheckboxControlsAllChildren() {

        // Rozbalenie skupiny Main Level 1.
        checkboxPage.expandMainCheckbox();

        // Označenie hlavného checkboxu.
        checkboxPage.checkMainCheckbox();

        // Overenie označenia prvého podradeného checkboxu.
        checkboxPage.verifySubCheckbox1Checked();

        // Overenie označenia druhého podradeného checkboxu.
        checkboxPage.verifySubCheckbox2Checked();

        // Zrušenie označenia hlavného checkboxu.
        checkboxPage.checkMainCheckbox();

        // Overenie odznačenia prvého podradeného checkboxu.
        checkboxPage.verifySubCheckbox1Unchecked();

        // Overenie odznačenia druhého podradeného checkboxu.
        checkboxPage.verifySubCheckbox2Unchecked();
    }

// Zatvorenie prehliadača a uvoľnenie zdrojov po každom teste.

    @AfterEach
    public void tearDown() {
        browser.close();
        playwright.close();
    }

}

