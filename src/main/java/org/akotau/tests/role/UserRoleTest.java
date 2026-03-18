package org.akotau.tests.role;

import org.akotau.enums.Role;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.akotau.constants.TestMessages.responseStatusCodeInvalid;

public class UserRoleTest extends BaseRoleTest {

    /*
     * userCannotCreateAnotherPlayer -> userCannotCreateAdmin
     *                               -> userCannotCreateSupervisor
     *                               -> userCannotCreateUser
     *
     * userUpdatesSelf
     * userCannotUpdateAdmin
     * userCannotUpdateSupervisor
     *
     * userCannotDeleteAdmin
     * userCannotDeleteSupervisor
     * userCannotDeleteAnotherUser
     * userCannotDeleteSelf
     */

    private PlayerCreateResponseDto mainUser;

    @BeforeClass
    public void beforeClass() {
        mainUser = playerSteps.createValidUser(superLogin);
    }

    @Test(dataProvider = "allRolesDataProvider")
    public void userCannotCreateAnotherPlayer(Role role) {
        log.info("User shouldn't be able to CREATE another player in '{}' role", role.name());
        var playerToCreate = playerFactory.getValidUserCreateRequestDto();
        playerToCreate.setRole(role.name());

        var createAdminResponse = playerClient.create(mainUser.getLogin(), playerToCreate);
        Assert.assertEquals(createAdminResponse.statusCode(), 403, responseStatusCodeInvalid);
    }

//    @Test(dataProvider = "allRolesDataProvider")
//    public void userCannotDeleteAnotherPlayer(Role role) {
//        log.info("User shouldn't be able to DELETE another player in '{}' role", role.name());
//        var playerToCreate = playerFactory.getValidUserCreateRequestDto();
//        playerToCreate.setRole(role.name());
//
//        log.info("Creating player with {} role", role);
//        var createdPlayer = playerClient.create(superLogin, playerToCreate);
//
//        log.info("Creating player with {} role", role);
//        var createAdminResponse = playerClient.delete(, createdPlayer);
//        Assert.assertEquals(createAdminResponse.statusCode(), 403, responseStatusCodeInvalid);
//    }
}
