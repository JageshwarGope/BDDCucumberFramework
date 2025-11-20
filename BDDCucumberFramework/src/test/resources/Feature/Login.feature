Feature: Login Application feature

Scenario: User Login Scenario
  Given User is on Application Home Page
  When Application Page Title is FREE CRM
  Then User enters username and password
  And User clicks on Login Button
  Then User navigate to user Profile page
