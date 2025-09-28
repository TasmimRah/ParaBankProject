Feature: Registration and Login Functionality testing 
Description : As a ParaBank user, User should Register and Login with valid credentials, 
so that user Can use the browser
#Background:

@positive @TC01
Scenario Outline: As a Parabank user, I want to Regester an account with valid credentials,
so that I can use the website successfully
Given Open the browser
And pass the URL "<URL>"
When Click on Register button in homepage
And Enter First Name in the First Name field "<FirstName>"
And Enter Last Name in the Last Name field "<LastName>"
And Enter address in the address field "<Address>"
And Enter City in the City  field "<City>"
And Enter State in the State  field "<State>"
And Enter Zip Code in the Zip code  field "<ZipCode>"
And Enter Phone Number in the Phone Number  field "<Number>"
And Enter  Social security number in the SSN  field "<SSN>"
And Enter User Name in the User name field "<UserName>"
And Enter Password in the Password field "<password>"
And Confirm Password in the confirm field "<password>"
And Click on Register button
Then Validate that Register  is successful
Examples:
|URL                                                |FirstName|LastName|Address      |City     |State   |ZipCode|Number  |SSN|UserName|password|
|https://parabank.parasoft.com/parabank/register.htm|Tasmim   |Rahman  |123 w park st|Deer Park|New york|11729  |12345678|123|Tasmim12|12345   |

@TC02 @Positive
Scenario Outline: As a ParaBank user, I want to login with valid credential,
so that I can use the website
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|Tasmim12|12345   |
 @TC03 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with invalid credential,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|Tasmim123|123456   |
@TC04 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with invalid username and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|Tasmim123|12345  |

@TC05 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with invalid password and valid username,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password |
|https://parabank.parasoft.com/parabank/register.htm|Tasmim12|123456   |
@TC06 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with null username and valid password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|        |12345   |

@TC07 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with null password and valid username,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|Tasmim12|        |

@TC08 @Negative
Scenario Outline: As a BlazeMeter user, I want to login with null email and null password,
so that I can find the error
Given Open the browser
And pass the URL "<URL>"
When Enter username in the username field "<UserName>"
And  Enter password in the password field "<Password>"
And click on login button
Then Validate that login is not successful
Examples:
|URL                                                |UserName|Password|
|https://parabank.parasoft.com/parabank/register.htm|        |        |






