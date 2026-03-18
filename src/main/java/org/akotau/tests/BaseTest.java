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

    public void suiteSetUp() {
        log.info("Starting - suiteSetUp..");
        // todo: ensure user with mainSupervisorLogin exists
        log.info("Finished - suiteSetUp.");
    }

    @AfterSuite
    public void suiteTearDown() {
//        log.info("Starting - suiteTearDown..");
//        // todo: uncomment on final commit
//        try {
//            playerSteps.deleteAllPlayersByScreenNamePrefix(superLogin,
//                    SystemConstants.AUTOMATION_USERS_SCREEN_NAME_PREFIX);
//        } catch (Exception e) {
//            log.error("Unable to cleanup users properly", e);
//        }
//        log.info("Finished - suiteTearDown.");
    }
}
