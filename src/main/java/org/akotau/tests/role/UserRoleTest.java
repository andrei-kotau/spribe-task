package org.akotau.tests.role;

import org.akotau.enums.Role;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Set;

import static org.akotau.constants.TestMessages.responseStatusCodeInvalid;

public class UserRoleTest extends BaseRoleTest {

    /*
     * userCannotDeleteSelf
     *
     * userCannotCreateAnotherPlayer -> userCannotCreateAdmin
     *                               -> userCannotCreateSupervisor
     *                               -> userCannotCreateUser
     *
     * userCannotDeleteOtherPlayers -> userCannotDeleteAdmin
     *                                 userCannotDeleteAnotherUser
     *
     * Not implemented in scope of test task, but valid:
     * userCannotDeleteSupervisor
     * userCannotUpdateSupervisor
     * userUpdatesSelf
     * userCannotUpdateAdmin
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

    @Test(dataProvider = "userAndAdminDataProvider")
    public void userCannotDeleteOtherPlayers(Role role) {
        log.info("Player with 'user' role should not be able to delete player with '{}' role", role.name());

        var createdPlayer = playerSteps.createValidPlayer(superLogin, role);
        playerSteps.getPlayerByIdAndCompareWithExpected(createdPlayer.getId(), createdPlayer, Set.of("id"));

        var deleteResponse = playerClient.delete(mainUser.getLogin(), createdPlayer.getId());
        Assert.assertEquals(deleteResponse.statusCode(), 403);
        playerSteps.getPlayerByIdAndCompareWithExpected(createdPlayer.getId(), createdPlayer, Set.of("id"));
    }

    @Test
    public void userCannotDeleteSelf() {
        log.info("Player with 'user' role should not be able to delete itself");

        var user = playerSteps.createValidPlayer(superLogin, Role.user);
        playerSteps.getPlayerByIdAndCompareWithExpected(user.getId(), user, Set.of("id"));

        var deleteResponse = playerClient.delete(user.getLogin(), user.getId());
        Assert.assertEquals(deleteResponse.statusCode(), 403);
        playerSteps.getPlayerByIdAndCompareWithExpected(user.getId(), user, Set.of("id"));
    }
}
