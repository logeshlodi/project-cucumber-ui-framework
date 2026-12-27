package io.github.logeshlodi.cucumberui.runner;

import org.junit.platform.suite.api.ConfigurationParametersResource;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

/**
 * Runs every feature under src/test/resources/features on the JUnit Platform. Glue, plugins and
 * tags come from cucumber.properties and the Maven profiles; Surefire picks this class up through
 * the "*Runner.java" include in pom.xml.
 */
@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParametersResource("cucumber.properties")
public class CucumberRunner {
}
