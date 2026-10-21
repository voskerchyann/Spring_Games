package org.example.qnnutyanproekt_spring_xaxer.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Game2 {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;
    private String password;
    private int winCount;

    public Game2(Long id, String login, String password, int winCount) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.winCount = winCount;
    }

    public Game2(String login, String password, int winCount) {
        this.login = login;
        this.password = password;
        this.winCount = winCount;
    }

    public Game2() {

    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getWinCount() {
        return winCount;
    }

    public void setWinCount(int winCount) {
        this.winCount = winCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Game2{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", password='" + password + '\'' +
                ", winCount=" + winCount +
                '}';
    }
}
