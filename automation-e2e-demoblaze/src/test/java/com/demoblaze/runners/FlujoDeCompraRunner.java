package com.demoblaze.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.demoblaze.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        plugin = {
                "pretty",
                "json:build/cucumber-reports/cucumber.json",
                "html:build/cucumber-reports/cucumber.html"
        },
        monochrome = true,
        dryRun = false,
        tags = "not @opcional"
)
public class FlujoDeCompraRunner {
}
