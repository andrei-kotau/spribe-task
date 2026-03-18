package org.akotau.tests;

import org.akotau.constants.SystemConstants;
import org.akotau.configuration.SpribeConfiguration;
import org.akotau.configuration.TestSettings;
import org.akotau.steps.PlayerSteps;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterSuite;

public class BaseTest {
    /* Private */
    private final Logger log = LoggerFactory.getLogger(BaseTest.class);
    private final PlayerSteps playerSteps = new PlayerSteps();

    /* Protected */
    protected final TestSettings settings = SpribeConfiguration.getTestSettings();
    protected final String superLogin = SystemConstants.MAIN_SUPERVISOR_LOGIN;

    public void suiteSetUp() {
        log.info("Starting - suiteSetUp..");
        // todo: ensure user with mainSupervisorLogin exists
        log.info("Finished - suiteSetUp.");
    }

    @AfterSuite
    public void suiteTearDown() {
        log.info("Starting - suiteTearDown..");
        // todo: uncomment on final commit
//        try {
//            playerSteps.deleteAllPlayersByScreenNamePrefix(superLogin,
//                    Constants.AUTOMATION_USERS_SCREEN_NAME_PREFIX);
//        } catch (Exception e) {
//            log.error("Unable to cleanup users properly", e);
//        }
        log.info("Finished - suiteTearDown.");
    }
}
