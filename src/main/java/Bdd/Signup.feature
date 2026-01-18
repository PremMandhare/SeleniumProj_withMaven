Feature: to test Singup form of facebook

Scenario: to automate and perform smoke testing of signup form

Given user is on sign up page of facebook
When user will enter <firstname> in firstname field
And user will enter <surname> in surname field
When user will select <day>,<month>,<year> DOB field
And  user will click on <gender> field
When user will enter <mobileno> or email in mobile number or email address field
And user will enter <password> in new password field
Then user will click on signup button

Examples:

|firstname|surname|day|month|year|gender|mobileno|password|
|abcd|xyz|12|Feb|1997|Male|9282828|abcd@123|
|Prem|Patil|15|Mar|2000|Female|939393|xyz@23|
