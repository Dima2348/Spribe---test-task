package models.response;

import models.PlayerDTO;

public class CreatePlayerResponse extends PlayerDTO {
    private String login;
    private String role;
    private String password;

    public String getLogin() { return login; }
    public String getRole() { return role; }
    public String getPassword() { return password; }
}
