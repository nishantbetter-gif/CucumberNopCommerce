Feature: Login Functionaity with Valid Credentials


Background:
	Given user Launch Chrome browser
	When user open url "http://localhost:5001/"


Scenario: Successful Login with Valid Credentials

	And click on Log in
	And user enters email as "test@gmail.com" and password as "Test@12345"
	Then user click on Log Out
	Then close browser
	

	
Scenario Outline:
: Successful Login Test with Mulitple Credentials

	And click on Log in
	And user enters email as "<email>" and password as "<password>"
	Then user click on Log Out
	Then close browser

	
Examples:
|email|password|
|test@gmail.com|Test@12345|
|test1@gmail.com|Test@123451|
|testn@gmail.com|Test@12346|