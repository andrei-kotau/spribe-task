package org.akotau.tests.role;

import org.akotau.enums.Role;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Set;

public class SupervisorRoleTest extends BaseRoleTest {
    /*
     * supervisorCreatesUser (covered in CreatePlayerTest)
     * supervisorCreatesAdmin
     * supervisorUpdatesAdmin
     * supervisorUpdatesUser (covered in CreatePlayerTest)
     * supervisorDeletesOtherPlayers    -> supervisorDeletesUser
     *                                  -> supervisorDeletesAdmin
     *
     * Not implemented in scope of test task, but valid:
     * supervisorCannotDeleteAnotherSupervisor
     * supervisorCannotDeleteSelf
     * supervisorCreatesSupervisor
     * supervisorUpdatesSelf
     */

    private final Set<String> updateIgnoredFields = Set.of("id", "password");

    @Test(dataProvider = "userAndAdminDataProvider")
    public void supervisorDeletesOtherPlayers(Role role) {
        log.info("Supervisor should be able to delete player with '{}' role", role.name());

        var createdPlayer = playerSteps.createValidPlayer(superLogin, role);
        playerSteps.getPlayerByIdAndCompareWithExpected(createdPlayer.getId(), createdPlayer, Set.of("id"));

        var deleteResponse = playerClient.delete(superLogin, createdPlayer.getId());
        Assert.assertEquals(deleteResponse.statusCode(), 204);

        playerSteps.verifyPlayerDoesntExist(createdPlayer.getId());
    }

    @Test
    public void supervisorCreatesAdmin() {
        log.info("Supervisor should be able to create 'admin' player");

        var createdAdminDto = playerSteps.createValidPlayer(superLogin, Role.admin);
        playerSteps.getPlayerByIdAndCompareWithExpected(createdAdminDto.getId(), createdAdminDto, Set.of("id"));
    }

    @Test
    public void supervisorUpdatesAdmin() {
        log.info("Supervisor should be able to update 'admin' player");

        var createdAdminDto = playerSteps.createValidPlayer(superLogin, Role.admin);
        playerSteps.getPlayerByIdAndCompareWithExpected(createdAdminDto.getId(), createdAdminDto, Set.of("id"));

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdAdminDto);
        updateUserRequestDto.setAge(playerFactory.getValidAge());

        var updateResponse = playerClient.update(superLogin, createdAdminDto.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);
    }
}
