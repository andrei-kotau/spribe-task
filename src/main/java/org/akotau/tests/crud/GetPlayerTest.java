package org.akotau.tests.crud;

import org.akotau.constants.SystemConstants;
import org.akotau.rest.dto.request.PlayerUpdateRequestDto;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.rest.dto.response.PlayerGetAllResponseDto;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.akotau.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Set;

import static org.akotau.constants.TestMessages.createdPlayerNotFound;
import static org.akotau.constants.TestMessages.responseStatusCodeInvalid;

public class GetPlayerTest extends BaseTest {
    /*
     * createUserAndGetById
     * createXUsersAndVerifyThemInGetAll
     *
     * Possible negative scenarios (not implemented):
     * getUserByNegativeId
     * getUserByLargeId
     */

    @Test
    public void createUserAndGetById() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var userFetchedByIdResponse = playerClient.getById(createdUser.getId());
        Assert.assertEquals(userFetchedByIdResponse.statusCode(), 200, responseStatusCodeInvalid);

        var userFetchedById = userFetchedByIdResponse.as(PlayerGetByPlayerIdResponseDto.class);
        Assert.assertTrue(comparator.compare(createdUser, userFetchedById));
    }

    @Test
    public void createXUsersAndVerifyThemInGetAll() {
        var usersTotalToGenerate = 3;
        var createdUsersList = new ArrayList<PlayerCreateResponseDto>();

        for (int i = 0; i < usersTotalToGenerate; i++) {
            createdUsersList.add(playerSteps.createValidUser(superLogin));
        }
        Assert.assertEquals(createdUsersList.size(), usersTotalToGenerate, String.format("Expected %s users to be created", usersTotalToGenerate));

        var allPlayersResponse = playerClient.getAll();
        Assert.assertEquals(allPlayersResponse.statusCode(), 200, responseStatusCodeInvalid);

        var allPlayers = allPlayersResponse.as(PlayerGetAllResponseDto.class);
        Assert.assertNotNull(allPlayers);
        Assert.assertNotNull(allPlayers.getPlayers());
        Assert.assertFalse(allPlayers.getPlayers().isEmpty());

        var ignoreFields = Set.of("login", "password", "role"); // TODO: remove 'role' a bit later (bug described in readme.md)
        for (var createdUser : createdUsersList) {
            var targetUser = allPlayers.getPlayers().stream()
                    .filter(x -> x.getId() == createdUser.getId()).findAny();
            Assert.assertTrue(targetUser.isPresent(), createdPlayerNotFound);
            Assert.assertTrue(comparator.compare(createdUser, targetUser.get(), ignoreFields));
        }
    }
}
