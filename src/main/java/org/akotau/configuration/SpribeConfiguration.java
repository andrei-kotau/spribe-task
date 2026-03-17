package org.akotau.configuration;

import org.akotau.helpers.JsonHelper;
import org.akotau.helpers.ResourcesHelper;

public class SpribeConfiguration {
    private static volatile TestSettings testSettings;

    private static final String TEST_SETTINGS_KEY = "TEST_SETTINGS";

    private SpribeConfiguration() {
    }

    public synchronized static TestSettings getTestSettings() {
        if (testSettings == null) {
            var testSettingsFile = getEnvOrDefault(TEST_SETTINGS_KEY, "prod-test-settings.json");
            testSettings = new JsonHelper().to(TestSettings.class, new ResourcesHelper()
                    .readResourceFileAsString(testSettingsFile));

            overrideAnyTestSettingsWithEnvVariables(testSettings);
        }
        return testSettings;
    }

    private static void overrideAnyTestSettingsWithEnvVariables(TestSettings testSettings) {
        /*
         * For simplicity purposes I decide not to implement this method as it
         * is a bit out of scope of this task. But the approach here could be:
         * 1. Get each 'property name' of the testSettings object using java reflection api
         * 2. Find name of the property in environment variables, for example we run tests
         * using terminal: mvn clean test -DsuiteXmlFile=testng.xml -DbaseUrl=http://alternative-url.com/
         * 3. If found - then replace 'baseUrl' with 'alternative-url'
         * 4. This approach allows us to override ANY configuration property in runtime
         */
    }

    private static String getEnvOrDefault(String key, String defaultValue) {
        return System.getenv(key) != null ? System.getenv(key) : defaultValue;
    }
}
