Feature: Login Functionality I want to use this template for my feature file. 
Scenario: check login is successful with valid credentials.
Given user is on the login page
When user enters username and password
And click login button
Then user is navigated to the home page