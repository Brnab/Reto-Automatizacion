package demoblaze;

import com.intuit.karate.junit5.Karate;

/**
 * Runner específico para las pruebas de Signup API
 *
 * Uso:
 *   - Gradle: ./gradlew test --tests "demoblaze.SignupRunner"
 *   - IDE: Click derecho en la clase → Run
 */
public class SignupRunner {

    @Karate.Test
    Karate testSignupFeature() {
        // Ejecuta SOLO signup.feature y todos sus escenarios
        return Karate.run("auth/signup").relativeTo(getClass());
    }
}

