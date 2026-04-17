package demoblaze;

import com.intuit.karate.junit5.Karate;

public class DemoBlazeRunner {

    @Karate.Test
    Karate testAll() {
        // Ejecuta todos los .feature files recursivamente
        return Karate.run().relativeTo(getClass());
    }

    @Karate.Test
    Karate testSignup() {
        // Ejecuta solo signup.feature
        return Karate.run("auth/signup").relativeTo(getClass());
    }

    @Karate.Test
    Karate testLogin() {
        // Ejecuta solo login.feature
        return Karate.run("auth/login").relativeTo(getClass());
    }
}
