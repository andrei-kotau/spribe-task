package org.akotau.steps;

import io.restassured.response.Response;
import org.akotau.configuration.SpribeConfiguration;
import org.akotau.constants.SystemConstants;
import org.akotau.enums.Role;
import org.akotau.factories.PlayerFactory;
import org.akotau.helpers.SimpleObjectsCompareHelper;
import org.akotau.rest.PlayerRestClient;
import org.akotau.rest.dto.request.PlayerUpdateRequestDto;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.rest.dto.response.PlayerGetAllResponseDto;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.akotau.rest.dto.response.PlayerUpdateResponseDto;
import org.apache.commons.lang3.StringUtils;
import org.aspectj.bridge.Constants;
import org.testng.Assert;

import java.util.Set;

import static org.akotau.constants.TestMessages.*;
import static org.akotau.constants.TestMessages.loginCannotBeNull;

public class PlayerSteps {
    private final PlayerRestClient playerClient;
    private final SimpleObjectsCompareHelper comparator;
    private final PlayerFactory playerFactory;

    public PlayerSteps() {
        var baseUrl = SpribeConfiguration.getTestSettings().getBaseUrl();
        playerClient = new PlayerRestClient(baseUrl);
        comparator = new SimpleObjectsCompareHelper();
        playerFactory = new PlayerFactory();
    }

    public PlayerCreateResponseDto createValidUser(String editorLogin) {
        return createValidPlayer(editorLogin, Role.user);
    }

    public PlayerCreateResponseDto createValidPlayer(String editorLogin, Role role) {
        var userDto = playerFactory.getValidPlayerCreateRequestDto(role);
        var createResponse = playerClient.create(editorLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 200, responseStatusCodeInvalid);

        var createdUser = createResponse.as(PlayerCreateResponseDto.class);
        createdUser.setAge(userDto.getAge());
        createdUser.setGender(userDto.getGender());
        createdUser.setPassword(userDto.getPassword());
        createdUser.setRole(userDto.getRole());
        createdUser.setScreenName(userDto.getScreenName());

        return createdUser;
    }

    public PlayerUpdateResponseDto verifyPlayerUpdatedSuccessfully(PlayerUpdateRequestDto submittedRequestDto,
                                                                   Response updateResponse,
                                                                   Set<String> ignoredFields) {
        Assert.assertEquals(updateResponse.statusCode(), 200, responseStatusCodeInvalid);

        var updateResponseDto = updateResponse.as(PlayerUpdateResponseDto.class);
        Assert.assertTrue(comparator.compare(submittedRequestDto, updateResponseDto, ignoredFields),
                fieldsMismatchFound);

        return updateResponseDto;
    }

    public PlayerCreateResponseDto verifyPlayerCreatedSuccessfully(Response createResponse) {
        Assert.assertEquals(createResponse.statusCode(), 200, responseStatusCodeInvalid);

        var createdDto = createResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        return createdDto;
    }

    public void verifyPlayerDoesntExist(long playerId) {
        var getUserByIdResponse = playerClient.getById(playerId);
        Assert.assertEquals(getUserByIdResponse.statusCode(), 200, responseStatusCodeInvalid);
        Assert.assertTrue(StringUtils.isEmpty(getUserByIdResponse.body().asString()), responseBodyShouldBeEmpty);
    }

    public void getPlayerByIdAndCompareWithExpected(long playerId, Object expected, Set<String> ignoreFields) {
        var getUserByIdResponse = playerClient.getById(playerId);
        Assert.assertEquals(getUserByIdResponse.statusCode(), 200, responseStatusCodeInvalid);

        var getUserByIdDto = getUserByIdResponse.as(PlayerGetByPlayerIdResponseDto.class);
        Assert.assertTrue(comparator.compare(expected, getUserByIdDto, ignoreFields), fieldsMismatchFound);
    }

    public void deleteAllPlayersByScreenNamePrefix(String editorLogin, String screenNamePrefix) {
        var allPlayers = playerClient.getAll().as(PlayerGetAllResponseDto.class);
        if (allPlayers.getPlayers() != null) {
            for (var player : allPlayers.getPlayers()) {
                if (player.getScreenName() != null && player.getScreenName().startsWith(screenNamePrefix)) {
                    playerClient.delete(editorLogin, player.getId());
                }
            }
        }
    }

    public void verifyMainSupervisorExists() {
        var mainSupervisorResponse = playerClient.getById(1);
        Assert.assertEquals(mainSupervisorResponse.statusCode(), 200, responseStatusCodeInvalid);

        var mainSupervisor = mainSupervisorResponse.as(PlayerGetByPlayerIdResponseDto.class);
        Assert.assertEquals(mainSupervisor.getRole(), Role.supervisor.name(), invalidRole);
        Assert.assertEquals(mainSupervisor.getLogin(), SystemConstants.MAIN_SUPERVISOR_LOGIN);
    }

}
