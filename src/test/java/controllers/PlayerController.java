package controllers;

import io.restassured.response.Response;
import models.request.PlayerIdRequest;
import models.request.UpdatePlayerRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

public class PlayerController extends BaseController {
    private static final Logger log =
            LoggerFactory.getLogger(PlayerController.class);

    private static final String GET_ALL = "/player/get/all";
    private static final String GET_BY_ID = "/player/get";
    private static final String CREATE_PLAYER = "/player/create/{editor}";
    private static final String DELETE_PLAYER = "/player/delete/{editor}";
    private static final String UPDATE_PLAYER = "player/update/{editor}/{id}";

    public Response getAllPlayers() {
        log.info("GET {}", GET_ALL);

        return request()
                .when()
                .get(GET_ALL);
    }

    public Response createPlayer(String editor, Map<String, Object> queryParams) {
        log.info("GET {} editor={} params={}", CREATE_PLAYER, editor, queryParams);

        return request()
                .pathParam("editor", editor)
                .queryParams(queryParams)
                .when()
                .get(CREATE_PLAYER);
    }

    public Response deletePlayer(String editor, Map<String, Object> body) {
        log.info("DELETE {} editor={} body={}", DELETE_PLAYER, editor, body);

        return request()
                .pathParam("editor", editor)
                .contentType("application/json")
                .body(body)
                .when()
                .delete(DELETE_PLAYER);
    }

    public Response getPlayerById(PlayerIdRequest body) {
        log.info("POST {} body={}", GET_BY_ID, body);

        return request()
                .contentType("application/json")
                .body(body)
                .when()
                .post(GET_BY_ID);
    }

    public Response updatePlayer(
            String editor,
            Integer playerId,
            UpdatePlayerRequest body
    ) {
        log.info(
                "PATCH {} editor={} id={} body={}",
                UPDATE_PLAYER,
                editor,
                playerId,
                body
        );

        return request()
                .pathParam("editor", editor)
                .pathParam("id", playerId)
                .contentType("application/json")
                .body(body)
                .when()
                .patch(UPDATE_PLAYER);
    }
}