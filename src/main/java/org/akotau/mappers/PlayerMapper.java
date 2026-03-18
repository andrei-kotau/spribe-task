package org.akotau.mappers;

import org.akotau.rest.dto.request.PlayerUpdateRequestDto;
import org.akotau.rest.dto.response.PlayerCreateResponseDto;

public class PlayerMapper {

    public PlayerUpdateRequestDto toPlayerUpdateRequestDto(PlayerCreateResponseDto playerCreateDto) {
        var playerUpdate = new PlayerUpdateRequestDto();
        playerUpdate.setAge(playerCreateDto.getAge());
        playerUpdate.setGender(playerCreateDto.getGender());
        playerUpdate.setLogin(playerCreateDto.getLogin());
        playerUpdate.setPassword(playerCreateDto.getPassword());
        playerUpdate.setRole(playerCreateDto.getRole());
        playerUpdate.setScreenName(playerCreateDto.getScreenName());
        return playerUpdate;
    }
}
