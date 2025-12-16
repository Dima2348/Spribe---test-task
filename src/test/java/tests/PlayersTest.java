package tests;

import base.BaseTest;
import builder.PlayerRequestBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import controllers.PlayerController;
import io.qameta.allure.*;
import io.restassured.response.Response;
import models.request.PlayerIdRequest;
import models.request.UpdatePlayerRequest;
import models.response.CreatePlayerResponse;
import models.response.ErrorResponse;
import models.response.GetAllPlayersResponse;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Epic("API")
@Feature("Player Controller")
@Story("Get All Players")
public class PlayersTest extends BaseTest {

    private final PlayerController playerController = new PlayerController();
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Get all players returns players with required fields")
    public void shouldReturnAllPlayersWithRequiredFields() {
        GetAllPlayersResponse body =
                playerController.getAllPlayers()
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(GetAllPlayersResponse.class);


        Assert.assertTrue(
                body.getPlayers().stream().allMatch(player ->
                        player.getId() != null &&
                                player.getScreenName() != null &&
                                player.getGender() != null &&
                                player.getAge() != null
                )
        );
    }


    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "[BUG] Create player returns all required fields")
    public void shouldCreatePlayerWithAllRequiredFields() {
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();
        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        Assert.assertEquals(createResponse.getLogin(), requestData.get("login"));
        Assert.assertEquals(createResponse.getRole(), requestData.get("role"));
        Assert.assertEquals(createResponse.getPassword(), requestData.get("password"));
        Assert.assertEquals(createResponse.getScreenName(), requestData.get("screenName"));
        Assert.assertEquals(createResponse.getGender(), requestData.get("gender"));
        Assert.assertEquals(createResponse.getId(), requestData.get("id"));
        Assert.assertEquals(createResponse.getAge(), requestData.get("age"));

        playerController.deletePlayer("user", Map.of("playerId", createResponse.getId()))
                .then()
                .statusCode(204);
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Delete player by valid id")
    public void shouldDeletePlayerSuccessfully() {
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();

        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        playerController.deletePlayer("user", Map.of("playerId", createResponse.getId()))
                .then()
                .statusCode(204);;

    }


    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Delete player with invalid editor returns 400")
    public void shouldReturnBadRequestWhenDeletingPlayerWithInvalidEditor() {
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();

        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        ErrorResponse error =
                playerController.deletePlayer("user",  Map.of("playerId", createResponse.getLogin()))
                        .then()
                        .statusCode(400)
                        .extract()
                        .as(ErrorResponse.class);

        Assert.assertEquals(error.getError(), "Bad Request");
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Get player by valid id")
    public void shouldReturnPlayerById() {
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();

        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        CreatePlayerResponse getPlayerIdResponse =
                playerController.getPlayerById(new PlayerIdRequest(createResponse.getId()))
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        Assert.assertEquals(getPlayerIdResponse.getAge(), createResponse.getAge());
        Assert.assertEquals(getPlayerIdResponse.getLogin(), createResponse.getLogin());
        Assert.assertEquals(getPlayerIdResponse.getPassword(), createResponse.getPassword());
        Assert.assertEquals(getPlayerIdResponse.getGender(), createResponse.getGender());
        Assert.assertEquals(getPlayerIdResponse.getScreenName(), createResponse.getScreenName());
        Assert.assertEquals(getPlayerIdResponse.getRole(), createResponse.getRole());
        Assert.assertEquals(getPlayerIdResponse.getId(), createResponse.getId());

        playerController.deletePlayer("user", Map.of("playerId", createResponse.getId()))
                .then()
                .statusCode(204);
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Get player by invalid id returns empty response")
    public void shouldReturnEmptyResponseWhenPlayerIdIsInvalid() {
        Integer invalidId = invalidPlayerId();
        Response response =
                playerController.getPlayerById(new PlayerIdRequest(invalidId))
                        .then()
                        .statusCode(200)
                        .extract()
                        .response();

        Assert.assertTrue(response.getBody().asString().isBlank());
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Update player password with valid editor")
    public void shouldUpdatePlayerPasswordSuccessfully() {
        Integer invalidId = invalidPlayerId();
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();
        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        UpdatePlayerRequest updateRequest = new UpdatePlayerRequest();
        updateRequest.setLogin(createResponse.getLogin());
        updateRequest.setPassword(String.valueOf(invalidId));
        updateRequest.setGender(createResponse.getGender());
        updateRequest.setRole(createResponse.getRole());
        updateRequest.setAge(createResponse.getAge());

        playerController.updatePlayer("supervisor", createResponse.getId(), updateRequest)
                .then()
                .statusCode(200)
                .extract()
                .as(CreatePlayerResponse.class);

        CreatePlayerResponse getPlayerIdResponse =
                playerController.getPlayerById(new PlayerIdRequest(createResponse.getId()))
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        Assert.assertEquals(getPlayerIdResponse.getAge(), createResponse.getAge());
        Assert.assertEquals(getPlayerIdResponse.getLogin(), createResponse.getLogin());
        Assert.assertEquals(getPlayerIdResponse.getPassword(), createResponse.getPassword());
        Assert.assertEquals(getPlayerIdResponse.getGender(), createResponse.getGender());
        Assert.assertEquals(getPlayerIdResponse.getScreenName(), createResponse.getScreenName());
        Assert.assertEquals(getPlayerIdResponse.getRole(), createResponse.getRole());
        Assert.assertEquals(getPlayerIdResponse.getId(), createResponse.getId());


        playerController.deletePlayer("user", Map.of("playerId", createResponse.getId()))
                .then()
                .statusCode(204);;
    }

    @Severity(SeverityLevel.CRITICAL)
    @Test(description = "Update player with invalid editor returns 403")
    public void shouldReturnForbiddenWhenUpdatingPlayerWithInvalidEditor() {
        Integer invalidId = invalidPlayerId();
        PlayerRequestBuilder builder = new PlayerRequestBuilder();
        Map<String, Object> requestData = builder.build();
        CreatePlayerResponse createResponse =
                playerController.createPlayer("supervisor", requestData)
                        .then()
                        .statusCode(200)
                        .extract()
                        .as(CreatePlayerResponse.class);

        UpdatePlayerRequest updateRequest = new UpdatePlayerRequest();
        updateRequest.setLogin(createResponse.getLogin());
        updateRequest.setPassword(String.valueOf(invalidId));
        updateRequest.setGender(createResponse.getGender());
        updateRequest.setRole(createResponse.getRole());
        updateRequest.setAge(createResponse.getAge());

        playerController.updatePlayer("test", createResponse.getId(), updateRequest)
                .then()
                .statusCode(403);
    }


    public static Integer invalidPlayerId() {
        return ThreadLocalRandom.current()
                .nextInt(1_000_000_000, Integer.MAX_VALUE);
    }
}
