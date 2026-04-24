Feature: Login API Tests - DemoBlaze

Background:
  * url 'https://api.demoblaze.com'
  * def timeStamp = Java.type('java.lang.System').currentTimeMillis()

Scenario: Successful login with valid credentials
  * print '⏩ Ejecutando escenario: Login exitoso con credenciales válidas'
  * def username = 'testuser_' + timeStamp
  * def password = 'password123'
  
  # Primero registrar un nuevo usuario
  * def signupPayload = { username: '#(username)', password: '#(password)' }
  Given path '/signup'
  And request signupPayload
  When method POST
  Then status 200
  And print 'Usuario creado para login:', username
  
  # Ahora hacer login con el usuario recién creado
  * def loginPayload = { username: '#(username)', password: '#(password)' }
  Given path '/login'
  And request loginPayload
  When method POST
  Then status 200
  # Login exitoso podría devolver userId o token, o estar vacío
  And print 'Login exitoso para usuario:', username
  And print 'Respuesta login:', response

Scenario: Failed login with incorrect password
  * print '⏩ Ejecutando escenario: Login fallido con password incorrecto'
  * def username = 'testuser_' + timeStamp
  * def correctPassword = 'password123'
  * def wrongPassword = 'WRONGPASSWORD123'
  
  # Primero registrar un usuario
  * def signupPayload = { username: '#(username)', password: '#(correctPassword)' }
  Given path '/signup'
  And request signupPayload
  When method POST
  Then status 200
  And print 'Usuario creado para prueba de password incorrecto:', username
  
  # Intentar login con password incorrecto
  * def loginPayload = { username: '#(username)', password: '#(wrongPassword)' }
  Given path '/login'
  And request loginPayload
  When method POST
  Then status 200
  # Login fallido devuelve errorMessage
  And match response.errorMessage == 'Wrong password.'
  And print 'Login bloqueado por password incorrecto'

Scenario: Login with non-existent user
  * print '⏩ Ejecutando escenario: Login con usuario inexistente'
  * def username = 'nonexistent_user_' + timeStamp
  * def password = 'password123'
  * def payload = { username: '#(username)', password: '#(password)' }
  
  Given path '/login'
  And request payload
  When method POST
  Then status 200
  # Usuario inexistente devuelve un error
  And match response contains { errorMessage: '#string' }
  And print 'Login bloqueado para usuario inexistente, error:', response
