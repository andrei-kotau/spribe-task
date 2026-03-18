package org.akotau.tests.crud;

import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.akotau.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

import static org.akotau.constants.TestMessages.responseStatusCodeInvalid;

public class GetPlayerTest extends BaseTest {
    /*
     * createUserAndGetById
     * getUserByNegativeId
     * getUserByLargeId
     * createFiveUsersAndVerifyThemInGetAll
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
    public void createFiveUsersAndVerifyThemInGetAll() {
        var usersTotalToGenerate = 5;
        var createdUsersList = new ArrayList<PlayerCreateResponseDto>();

        for (int i = 0; i < usersTotalToGenerate; i++) {
            createdUsersList.add(playerSteps.createValidUser(superLogin));
        }
        Assert.assertEquals(createdUsersList.size(), usersTotalToGenerate, String.format("Expected %s users to be created", usersTotalToGenerate));


        var userFetchedByIdResponse = playerClient.getById(createdUser.getId());
        Assert.assertEquals(userFetchedByIdResponse.statusCode(), 200, responseStatusCodeInvalid);

        var userFetchedById = userFetchedByIdResponse.as(PlayerGetByPlayerIdResponseDto.class);
        Assert.assertTrue(comparator.compare(createdUser, userFetchedById));
    }
}
