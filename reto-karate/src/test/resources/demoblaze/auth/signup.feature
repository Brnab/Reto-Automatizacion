Feature: Signup API Tests - DemoBlaze

Background:
  * url 'https://api.demoblaze.com'
  * def timeStamp = Java.type('java.lang.System').currentTimeMillis()

Scenario: Register a new user with valid unique username
  * def username = 'testuser_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  # Signup exitosa devuelve 200 OK con body vacío
  And print 'New user created:', username
  And print 'Response:', response

Scenario: Attempt to register duplicate user
  * def username = 'testuser_duplicate_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  # First registration
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  And print 'First signup successful for:', username
  
  # Attempt duplicate (same username)
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  # Esperamos error cuando el usuario ya existe
  And match response contains { errorMessage: '#string' }
  And print 'Duplicate registration error:', response
