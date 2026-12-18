package org.example;

import com.microsoft.playwright.Page;
import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class CheckboxPage {
    // Objekt reprezentujúci otvorenú webovú stránku.
    private Page page;
    // Konštruktor na inicializáciu stránky.
    public CheckboxPage(Page page) {
        this.page = page;
    }
    // Lokátory jednotlivých checkboxov.
    private String mainCheckbox = "xpath=/html/body/main/div/div/div[2]/div/ul/li[1]/input";
    private String subCheckbox1 = "xpath=/html/body/main/div/div/div[2]/div/ul/li[1]/ul/li[1]/input";
    private String subCheckbox2 = "xpath=/html/body/main/div/div/div[2]/div/ul/li[1]/ul/li[2]/input";
    // Lokátor tlačidla na rozbalenie skupiny checkboxov.
    private String expandMainCheckbox = "xpath=/html/body/main/div/div/div[2]/div/ul/li[1]/span[1]";
    // Rozbalenie skupiny Main Level 1.
    public void expandMainCheckbox() {
        page.locator(expandMainCheckbox).click();
    }
    // Zaškrtnutie hlavného checkboxu.
    public void checkMainCheckbox() {
        page.locator(mainCheckbox).evaluate("element => element.click()");
    }

    // Zaškrtnutie prvého podriadeného checkboxu.
    public void checkSubCheckbox1() {
        page.locator(subCheckbox1).evaluate("element => element.click()");
    }

    // Zaškrtnutie druhého podriadeného checkboxu.
    public void checkSubCheckbox2() {
        page.locator(subCheckbox2).evaluate("element => element.click()");
    }
    // Overenie, či je hlavný checkbox zaškrtnutý.
    public void verifyMainCheckboxChecked() {
        assertThat(page.locator(mainCheckbox)).isChecked();
    }

    // Overenie, či prvý podriadený checkbox nie je zaškrtnutý.
    public void verifySubCheckbox1Unchecked() {
        assertThat(page.locator(subCheckbox1)).not().isChecked();
    }

    // Overenie, či je prvý podriadený checkbox zaškrtnutý.
    public void verifySubCheckbox1Checked() {
        assertThat(page.locator(subCheckbox1)).isChecked();
    }

    // Overenie, či je druhý podriadený checkbox zaškrtnutý.
    public void verifySubCheckbox2Checked() {
        assertThat(page.locator(subCheckbox2)).isChecked();
    }

    // Overenie, či druhý podriadený checkbox nie je zaškrtnutý.
    public void verifySubCheckbox2Unchecked() {
        assertThat(page.locator(subCheckbox2)).not().isChecked();
    }

    // Overenie, či hlavný checkbox nie je zaškrtnutý.
    public void verifyMainCheckboxUnchecked() {
        assertThat(page.locator(mainCheckbox)).not().isChecked();
    }
}
