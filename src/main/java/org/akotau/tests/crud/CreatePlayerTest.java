package org.akotau.tests.crud;

import org.akotau.constants.SystemConstants;
import org.akotau.enums.Gender;
import org.akotau.factories.PlayerFactory;
import org.akotau.helpers.SimpleObjectsCompareHelper;
import org.akotau.rest.PlayerRestClient;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.akotau.steps.PlayerSteps;
import org.akotau.tests.BaseTest;
import org.apache.commons.lang3.RandomStringUtils;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Set;

import static org.akotau.constants.TestMessages.*;

/*
 * createUserWithMaleGender
 * createUserWithFemaleGender
 * cannotCreateUserWithInvalidGender
 * cannotCreateUserWithInvalidRole
 * cannotCreateUserWithAgeLessThan16
 * cannotCreateUserWithAgeMoreThan60
 * cannotCreateUserWithNegativeAge
 * cannotCreateTwoUsersWithSameScreenName
 * cannotCreateTwoUsersWithSameLogin
 * cannotCreateUserWithPasswordAsNumbersOnly
 * cannotCreateUserWithPasswordAsLettersOnly
 * cannotCreateUserWithPasswordContainsNonLatinLetters
 * cannotCreateUserWithPasswordLessThan7Letters
 * cannotCreateUserWithPasswordMoreThan15Letters
 */
public class CreatePlayerTest extends BaseTest {

    private final PlayerSteps playerSteps = new PlayerSteps();
    private final PlayerRestClient playerClient = new PlayerRestClient(settings.getBaseUrl());
    private final PlayerFactory playerFactory = new PlayerFactory();
    private final RandomStringUtils randomString = RandomStringUtils.secure();
    private final SimpleObjectsCompareHelper comparator = new SimpleObjectsCompareHelper();

    @Test
    public void createUserWithMaleGender() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setGender(Gender.male.name());

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 200, responseStatusCodeInvalid);

        var createdDto = createResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        playerSteps.getPlayerByIdAndCompareWithExpected(createdDto.getId(), userDto, Set.of("id"));
    }

    @Test
    public void createUserWithFemaleGender() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setGender(Gender.female.name());

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 200, responseStatusCodeInvalid);

        var createdDto = createResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        playerSteps.getPlayerByIdAndCompareWithExpected(createdDto.getId(), userDto, Set.of("id"));
    }

    @Test
    public void cannotCreateUserWithInvalidGender() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setGender("transgender");

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithInvalidRole() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setRole("superuser");

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithAgeLessThan16() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setAge(15);

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithAgeMoreThan60() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setAge(61);

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithNegativeAge() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setAge(-1);

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateTwoUsersWithSameScreenName() {
        var sameScreenName = playerFactory.getUniqueScreenName();

        var user1Dto = playerFactory.getValidUserCreateRequestDto();
        user1Dto.setScreenName(sameScreenName);

        var user2Dto = playerFactory.getValidUserCreateRequestDto();
        user2Dto.setScreenName(sameScreenName);

        var user1CreateResponse = playerClient.create(superLogin, user1Dto);
        Assert.assertEquals(user1CreateResponse.statusCode(), 200, responseStatusCodeInvalid);
        var createdDto = user1CreateResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        var user2CreateResponse = playerClient.create(superLogin, user2Dto);
        Assert.assertEquals(user2CreateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateTwoUsersWithSameLogin() {
        var sameLogin = playerFactory.getUniqueLogin();

        var user1Dto = playerFactory.getValidUserCreateRequestDto();
        user1Dto.setLogin(sameLogin);

        var user2Dto = playerFactory.getValidUserCreateRequestDto();
        user2Dto.setLogin(sameLogin);

        var user1CreateResponse = playerClient.create(superLogin, user1Dto);
        Assert.assertEquals(user1CreateResponse.statusCode(), 200, responseStatusCodeInvalid);
        var createdDto = user1CreateResponse.as(PlayerCreateResponseDto.class);
        Assert.assertNotNull(createdDto.getId(), idCannotBeNull);
        Assert.assertNotNull(createdDto.getLogin(), loginCannotBeNull);

        var user2CreateResponse = playerClient.create(superLogin, user2Dto);
        Assert.assertEquals(user2CreateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithPasswordAsNumbersOnly() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setPassword(randomString.nextNumeric(SystemConstants.PASSWORD_LENGTH_MIN,
                SystemConstants.PASSWORD_LENGTH_MAX));

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithPasswordAsLettersOnly() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setPassword(randomString.nextAlphabetic(SystemConstants.PASSWORD_LENGTH_MIN,
                SystemConstants.PASSWORD_LENGTH_MAX));

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithPasswordContainsNonLatinLetters() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        var nonLatinPassword =
                randomString.nextAlphanumeric(SystemConstants.PASSWORD_LENGTH_MIN) + "фыва";
        userDto.setPassword(nonLatinPassword);

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithPasswordLessThan7Letters() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setPassword(randomString.nextAlphabetic(6));

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotCreateUserWithPasswordMoreThan15Letters() {
        var userDto = playerFactory.getValidUserCreateRequestDto();
        userDto.setPassword(randomString.nextAlphabetic(16));

        var createResponse = playerClient.create(superLogin, userDto);
        Assert.assertEquals(createResponse.statusCode(), 400, responseStatusCodeInvalid);
    }
}
