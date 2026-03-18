package org.akotau.rest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import org.akotau.helpers.JsonHelper;
import org.akotau.rest.dto.request.PlayerCreateRequestDto;
import org.akotau.rest.dto.request.PlayerDeleteRequestDto;
import org.akotau.rest.dto.request.PlayerGetByPlayerIdRequestDto;
import org.akotau.rest.dto.request.PlayerUpdateRequestDto;

import static io.restassured.RestAssured.given;

public class PlayerRestClient {
    private final String baseUrl;
    private final JsonHelper jsonHelper;

    public PlayerRestClient(String baseUrl) {
        this.baseUrl = baseUrl;
        this.jsonHelper = new JsonHelper();
    }

    private RequestSpecification getReqSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .addHeader("Content-Type", "application/json")
                .setAccept(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    private ResponseSpecification getRespSpec() {
        return new ResponseSpecBuilder()
                .log(LogDetail.ALL)
                .build();
    }

    public Response create(String editorLogin, PlayerCreateRequestDto player) {
        var endpoint = String.format("/player/create/%s", editorLogin);

        var request = given(getReqSpec())
                .queryParam("age", player.getAge())
                .queryParam("gender", player.getGender())
                .queryParam("login", player.getLogin())
                .queryParam("role", player.getRole())
                .queryParam("screenName", player.getScreenName());

        if (player.getPassword() != null) { // optional field according to swagger
            request.queryParam("password", player.getPassword());
        }

        return request.when().get(endpoint)
                .then()
                .spec(getRespSpec()).extract().response();
    }

    public Response delete(String editorLogin, long playerIdToDelete) {
        var deleteRequestDto = new PlayerDeleteRequestDto();
        deleteRequestDto.setPlayerId(playerIdToDelete);
        return delete(editorLogin, deleteRequestDto);
    }

    public Response delete(String editorLogin, PlayerDeleteRequestDto deleteDto) {
        var endpoint = String.format("/player/delete/%s", editorLogin);
        var body = jsonHelper.toJson(deleteDto);

        return given(getReqSpec())
                .when()
                .body(body)
                .delete(endpoint)
                .then()
                .spec(getRespSpec()).extract().response();
    }

    public Response update(String editorLogin, long playerIdToEdit, PlayerUpdateRequestDto updateDto) {
        var endpoint = String.format("/player/update/%s/%s", editorLogin, playerIdToEdit);
        var body = jsonHelper.toJson(updateDto);

        return given(getReqSpec())
                .when()
                .body(body)
                .patch(endpoint)
                .then()
                .spec(getRespSpec()).extract().response();
    }

    public Response getById(long id) {
        var getByIdRequestDto = new PlayerGetByPlayerIdRequestDto();
        getByIdRequestDto.setPlayerId(id);
        return getById(getByIdRequestDto);
    }

    public Response getById(PlayerGetByPlayerIdRequestDto getByIdDto) {
        var endpoint = "/player/get";
        var body = jsonHelper.toJson(getByIdDto);

        return given(getReqSpec())
                .when()
                .body(body)
                .post(endpoint)
                .then()
                .spec(getRespSpec()).extract().response();
    }

    public Response getAll() {
        var endpoint = "/player/get/all";

        return given(getReqSpec())
                .when()
                .get(endpoint)
                .then()
                .spec(getRespSpec()).extract().response();
    }
}
