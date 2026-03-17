package org.akotau.rest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.akotau.rest.dto.request.PlayerCreateRequestDto;

import static io.restassured.RestAssured.given;

public class PlayerRestClient {

    private final String baseUrl;

    public PlayerRestClient(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    private RequestSpecification getReqSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setAccept(ContentType.JSON)
                //.log(LogDetail.ALL)
                .build();
    }

    public Response create(String editorLogin, PlayerCreateRequestDto playerCreateDto) {
        return given()
                .when()
                .get("/api/films")
                .then()
                .spec(getRespSpec()).extract().response();
    }

}
