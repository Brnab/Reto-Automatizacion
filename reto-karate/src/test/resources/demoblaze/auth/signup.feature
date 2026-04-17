Feature: Signup API Tests - DemoBlaze

Background:
  * url 'https://api.demoblaze.com'
  * def timeStamp = Java.type('java.lang.System').currentTimeMillis()

Scenario: Register a new user with valid unique username
  * print '⏩ Ejecutando escenario: Registrar un nuevo usuario con username único válido'
  * def username = 'testuser_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  # Signup exitosa devuelve 200 OK con body vacío
  And print 'Nuevo usuario creado:', username
  And print 'Respuesta:', response

Scenario: Attempt to register duplicate user
  * print '⏩ Ejecutando escenario: Intentar registrar usuario duplicado'
  * def username = 'testuser_duplicate_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  # Primer registro
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  And print 'Primer registro exitoso para:', username
  
  # Intento duplicado (mismo username)
  Given path '/signup'
  And request payload
  When method POST
  Then status 200
  # Esperamos error cuando el usuario ya existe
  And match response contains { errorMessage: '#string' }
  And print 'Error de registro duplicado:', response
