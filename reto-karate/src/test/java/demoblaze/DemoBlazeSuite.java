package demoblaze;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses(DemoBlazeRunner.class)
public class DemoBlazeSuite {
    // JUnit 5 Suite para ejecutar todas las pruebas Karate
}
