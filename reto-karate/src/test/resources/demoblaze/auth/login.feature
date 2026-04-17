Feature: Login API Tests - DemoBlaze

Background:
  * url 'https://api.demoblaze.com'
  * def timeStamp = Java.type('java.lang.System').currentTimeMillis()

Scenario: Successful login with valid credentials
  * def username = 'testuser_1726'
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  Given path '/login'
  And request payload
  When method POST
  Then status 200
  # Login exitoso podría devolver userId o token, o estar vacío
  And print 'Login response:', response

Scenario: Failed login with incorrect password
  * def username = 'testuser_1726'
  * def wrongPassword = 'WRONGPASSWORD123'
  * def payload = { username: '#(username)', password: '#(wrongPassword)' }
  
  Given path '/login'
  And request payload
  When method POST
  Then status 200
  # Login fallido devuelve errorMessage
  And match response.errorMessage == 'Wrong password.'
  And print 'Login blocked with wrong password'

Scenario: Login with non-existent user
  * def username = 'nonexistent_user_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  Given path '/login'
  And request payload
  When method POST
  Then status 200
  # Usuario inexistente devuelve un error
  And match response contains { errorMessage: '#string' }
  And print 'Login blocked for non-existent user, error:', response
