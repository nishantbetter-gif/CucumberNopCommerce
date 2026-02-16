 Feature: Registration Functionality


Background:
	Given user Launch Chrome browser
	When user open url "http://localhost:5001/"



Scenario Outline:
: Successful Login with Valid Credentials

	Then click on Register Button
	Then Select gender "<gender>" 
	And Enter First Name "<First Name>" and Last Name "<Last Name>" and Email
	And Enter Company Name "<Company Name>"
	And Enter Password and Confirm Password	
	And Click Enter
	Then Registration completion message is verified
	
	Examples:
|gender|First Name|Last Name|Company Name|
|male|Andry|Trye|ATLANTIC|
|female|Toby|Hall|PACIFIC|
|female|Martha|Putt|INDIAN|
|male|Jacob|John|EURASIA|
