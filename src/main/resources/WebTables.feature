
Feature: WebTables

  Scenario: REQ-C4 - Overenie udajov v druhom riadku tabulky
    Given Uzivatel je na stranke webtables
    Then Druhy riadok obsahuje spravne udaje

  Scenario: REQ-C5 - Pridanie noveho zamestnanca
    Given Uzivatel je na stranke webtables
    When Uzivatel otvori formular na pridanie zamestnanca
    And Uzivatel vyplni udaje noveho zamestnanca
    And Uzivatel odosle formular
    Then Novy zamestnanec sa nachadza v tabulke
