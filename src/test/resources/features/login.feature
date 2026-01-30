Feature: OrangeHRM Login

Scenario Outline: Login attempts
   Given I am on the OrangeHRM login page
   When I login to OrangeHRM with username "<user>" and password "<pass>"
   Then I should see the result

Examples:
   | user       | pass        |
   | Admin      | admin123    |
   | Admin      | wrongpass   |
   | wrong_user | admin123    |