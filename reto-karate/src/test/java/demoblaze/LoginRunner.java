package demoblaze;

import com.intuit.karate.junit5.Karate;

/**
 * Runner específico para las pruebas de Login API
 *
 * Uso:
 *   - Gradle: ./gradlew test --tests "demoblaze.LoginRunner"
 *   - IDE: Click derecho en la clase → Run
 */
public class LoginRunner {

    @Karate.Test
    Karate testLoginFeature() {
        // Ejecuta SOLO login.feature y todos sus escenarios
        return Karate.run("auth/login").relativeTo(getClass());
    }
}

