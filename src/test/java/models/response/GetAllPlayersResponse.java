package models.response;

import models.PlayerDTO;

import java.util.List;

public class GetAllPlayersResponse {

    private List<PlayerDTO> players;

    public List<PlayerDTO> getPlayers() {
        return players;
    }
}
