package org.akotau.factories;

import org.akotau.constants.SystemConstants;
import org.akotau.enums.Gender;
import org.akotau.enums.Role;
import org.akotau.rest.dto.request.PlayerCreateRequestDto;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;

public class PlayerFactory {
    private final RandomUtils rnd = RandomUtils.secure();
    private final RandomStringUtils rndString = RandomStringUtils.secure();

    public PlayerCreateRequestDto getValidUserCreateRequestDto() {
        return getValidPlayerCreateRequestDto(Role.user);
    }

    public PlayerCreateRequestDto getValidPlayerCreateRequestDto(Role role) {
        var player = new PlayerCreateRequestDto();
        player.setRole(role.name());
        player.setAge(rnd.randomInt(SystemConstants.USER_AGE_MIN, SystemConstants.USER_AGE_MAX + 1)); // +1 because of 'exclusive'
        player.setGender(getRandomGender());
        player.setLogin(getUniqueLogin());
        player.setScreenName(getUniqueScreenName());
        player.setPassword(getValidPassword());
        return player;
    }

    public String getRandomGender() {
        return rnd.randomBoolean() ? Gender.male.name() : Gender.female.name();
    }

    public String getUniqueLogin() {
        return String.format("%s-%s", SystemConstants.AUTOMATION_USERS_LOGIN_PREFIX,
                rndString.nextAlphanumeric(6));
    }

    public String getUniqueScreenName() {
        return String.format("%s-%s", SystemConstants.AUTOMATION_USERS_SCREEN_NAME_PREFIX,
                rndString.nextAlphanumeric(6));
    }

    public String getValidPassword() {
        return rndString.nextAlphanumeric(
                rnd.randomInt(SystemConstants.PASSWORD_LENGTH_MIN, SystemConstants.PASSWORD_LENGTH_MAX + 1));
    }

    public int getValidAge() {
        return rnd.randomInt(SystemConstants.USER_AGE_MIN, SystemConstants.USER_AGE_MAX + 1);
    }

    public String getOppositeRoleBetweenAdminAndUser(String initialRole) {
        return initialRole.equalsIgnoreCase(Role.user.name()) ? Role.admin.name() : Role.user.name();
    }
}
