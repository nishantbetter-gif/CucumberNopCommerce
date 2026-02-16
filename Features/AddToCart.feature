Feature: Add to Cart Feature
	Verify Product is added to Cart

Background:
	Given user Launch Chrome browser
	When user open url "http://localhost:5001/"


Scenario Outline:
: Successful Adding Product to Cart

	And click on Log in
	And user enters email as "selenium2026@gmail.com" and password as "Marquee2025"
	Then Add "<Product>" to cart
	And Cancel the "The product has been added to your shopping cart" prompt
	Then Click on Shopping Cart
	And Verify the Product is added
	Then close browser
	
Examples:
|Product|
|HTC smartphone|
	
Scenario:
: Successful Adding Product to Cart

	And click on Log in
	And user enters email as "selenium2026@gmail.com" and password as "Marquee2025"
	Then Add "Apple MacBook Pro" to cart
	Then Click on Add To Cart
	And Cancel the "The product has been added to your shopping cart" prompt
	Then Click on Shopping Cart
	And Verify the Product is added
	Then close browser