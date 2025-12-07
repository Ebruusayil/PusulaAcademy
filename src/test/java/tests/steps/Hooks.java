package tests.steps;

import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import tests.utilities.DriverFactory;

public class Hooks {

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
