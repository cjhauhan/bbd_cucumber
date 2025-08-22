Feature: Register user

Scenario:  User is able to register to application
Given  user is on registration page
When user provides "manoj" as firstname
And user provides "kumar" as sencondname
And user provide "mumbai" as city
When user register 
Then user is successfully registered
