package org.akotau.tests.crud;


import org.akotau.constants.SystemConstants;
import org.akotau.rest.dto.response.PlayerGetByPlayerIdResponseDto;
import org.akotau.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Set;

import static org.akotau.constants.TestMessages.passwordNotChanged;
import static org.akotau.constants.TestMessages.responseStatusCodeInvalid;

public class UpdatePlayerTest extends BaseTest {
    /*
     * updateAge
     * updateLogin
     * updateScreenName
     * updateRole
     * updatePassword
     * cannotUpdateUserWithNegativeAge
     * cannotUpdateUserWithAgeLessThan16
     * cannotUpdateUserWithAgeMoreThan60
     * cannotUpdateUserWithPasswordLessThan7Letters
     * cannotUpdateUserWithPasswordMoreThan15Letters
     * cannotUpdateUserWithPasswordAsNumbersOnly
     * cannotUpdateUserWithPasswordAsLettersOnly
     * cannotUpdateUserWithPasswordContainsNonLatinLetters
     * cannotUpdateUserWithInvalidRole
     * cannotUpdateUserWithInvalidGender
     */

    private final Set<String> updateIgnoredFields = Set.of("id", "password");

    @Test
    public void updateAge() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setAge(playerFactory.getValidAge());

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);
    }

    @Test
    public void updateLogin() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setLogin(playerFactory.getUniqueLogin());

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);
    }

    @Test
    public void updateScreenName() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setScreenName(playerFactory.getUniqueScreenName());

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);
    }

    @Test
    public void updateRole() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setRole(playerFactory.getOppositeRoleBetweenAdminAndUser(updateUserRequestDto.getRole()));

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);
    }

    @Test
    public void updatePassword() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var newPassword = playerFactory.getValidPassword();
        updateUserRequestDto.setPassword(newPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        playerSteps.verifyPlayerUpdatedSuccessfully(updateUserRequestDto, updateResponse, updateIgnoredFields);

        var userFetchedById = playerClient.getById(createdUser.getId()).as(PlayerGetByPlayerIdResponseDto.class);
        Assert.assertEquals(userFetchedById.getPassword(), newPassword, passwordNotChanged);
    }

    @Test
    public void cannotUpdateUserWithNegativeAge() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setAge(-1);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithAgeLessThan16() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setAge(SystemConstants.USER_AGE_MIN - 1);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithAgeMoreThan60() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        updateUserRequestDto.setAge(SystemConstants.USER_AGE_MAX + 1);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithPasswordLessThan7Letters() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidPassword = randomString.nextAlphanumeric(SystemConstants.PASSWORD_LENGTH_MIN - 1);
        updateUserRequestDto.setPassword(invalidPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithPasswordMoreThan15Letters() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidPassword = randomString.nextAlphanumeric(SystemConstants.PASSWORD_LENGTH_MAX + 1);
        updateUserRequestDto.setPassword(invalidPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithPasswordAsNumbersOnly() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidPassword = randomString.nextNumeric(SystemConstants.PASSWORD_LENGTH_MIN + 1);
        updateUserRequestDto.setPassword(invalidPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithPasswordAsLettersOnly() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidPassword = randomString.nextAlphabetic(SystemConstants.PASSWORD_LENGTH_MIN + 1);
        updateUserRequestDto.setPassword(invalidPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithPasswordContainsNonLatinLetters() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidPassword = randomString.nextAlphanumeric(SystemConstants.PASSWORD_LENGTH_MIN) + "фыва";
        updateUserRequestDto.setPassword(invalidPassword);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

    @Test
    public void cannotUpdateUserWithInvalidGender() {
        var createdUser = playerSteps.createValidUser(superLogin);

        var updateUserRequestDto = playerMapper.toPlayerUpdateRequestDto(createdUser);
        var invalidGender = "invalidGender";
        updateUserRequestDto.setGender(invalidGender);

        var updateResponse = playerClient.update(superLogin, createdUser.getId(), updateUserRequestDto);
        Assert.assertEquals(updateResponse.statusCode(), 400, responseStatusCodeInvalid);
    }

}
