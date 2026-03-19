package org.akotau.tests;

import org.akotau.constants.SystemConstants;
import org.akotau.configuration.SpribeConfiguration;
import org.akotau.configuration.TestSettings;
import org.akotau.factories.PlayerFactory;
import org.akotau.helpers.SimpleObjectsCompareHelper;
import org.akotau.mappers.PlayerMapper;
import org.akotau.rest.PlayerRestClient;
import org.akotau.steps.PlayerSteps;
import org.apache.commons.lang3.RandomStringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    /* Private */
    protected final Logger log = LoggerFactory.getLogger(BaseTest.class);

    /* Protected */
    protected TestSettings settings = SpribeConfiguration.getTestSettings();
    protected String superLogin = SystemConstants.MAIN_SUPERVISOR_LOGIN;

    protected PlayerRestClient playerClient = new PlayerRestClient(settings.getBaseUrl());
    protected RandomStringUtils randomString = RandomStringUtils.secure();
    protected PlayerSteps playerSteps = new PlayerSteps();
    protected PlayerFactory playerFactory = new PlayerFactory();
    protected PlayerMapper playerMapper = new PlayerMapper();
    protected SimpleObjectsCompareHelper comparator = new SimpleObjectsCompareHelper();

    @BeforeSuite
    public void beforeSuite() {
        log.info("Starting - beforeSuite..");
        playerSteps.verifyMainSupervisorExists();

        log.info("Finished - beforeSuite.");
    }

    @AfterSuite
    public void afterSuite() {
        log.info("Starting - afterSuite..");
        try {
            playerSteps.deleteAllPlayersByScreenNamePrefix(superLogin,
                    SystemConstants.AUTOMATION_USERS_SCREEN_NAME_PREFIX);
        } catch (Exception e) {
            log.error("Unable to cleanup users properly", e);
            // for example - ping someone in chat to run sql scripts manually
            // or, optionally - this also can be converted to a separate test,
            // so that it appears in allure reports
        }
        log.info("Finished - afterSuite.");
    }
}
