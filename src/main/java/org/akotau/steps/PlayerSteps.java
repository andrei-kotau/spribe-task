package org.akotau.steps;

import io.restassured.response.Response;
import org.akotau.configuration.SpribeConfiguration;
import org.akotau.helpers.SimpleObjectsCompareHelper;
import org.akotau.rest.PlayerRestClient;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.rest.dto.response.PlayerGetAllResponseDto;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.testng.Assert;

import java.util.Set;

import static org.akotau.constants.TestMessages.*;
import static org.akotau.constants.TestMessages.loginCannotBeNull;

public class PlayerSteps {
    private final PlayerRestClient playerClient;
    private final SimpleObjectsCompareHelper comparator;

    public PlayerSteps() {
        var baseUrl = SpribeConfiguration.getTestSettings().getBaseUrl();
        playerClient = new PlayerRestClient(baseUrl);
        comparator = new SimpleObjectsCompareHelper();
    }

    public PlayerCreateResponseDto verifyPositivePlayerCreateResponse(Response createResponse) {
        Assert.assertEquals(createResponse.statusCode(), 200, responseStatusCodeInvalid);

        var createdDto = createResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        return createdDto;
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


}
