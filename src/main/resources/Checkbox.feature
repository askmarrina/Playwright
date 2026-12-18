
Feature: Checkbox

  Scenario: REQ-C1 - Oznacenie checkboxu
    Given Uzivatel je na stranke checkboxov
    When Uzivatel oznaci hlavny checkbox
    Then Hlavny checkbox je oznaceny

  Scenario: REQ-C2 - Oznacenie a odznacenie podriadenych checkboxov
    Given Uzivatel je na stranke checkboxov
    When Uzivatel oznaci vsetky podriadene checkboxy
    Then Hlavny checkbox je oznaceny
    When Uzivatel odznaci prvy podriadeny checkbox
    Then Hlavny checkbox nie je oznaceny

  Scenario: REQ-C3 - Oznacenie a odznacenie vsetkych checkboxov cez hlavny checkbox
    Given Uzivatel je na stranke checkboxov
    When Uzivatel oznaci hlavny checkbox
    Then Vsetky podriadene checkboxy su oznacene
    When Uzivatel odznaci hlavny checkbox
    Then Podriadene checkboxy nie su oznacene
