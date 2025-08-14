package com.lab;

public class Team {
    private String player;
    private Game game;

    public Team(String player, Game game) {
        this.player = player;
        this.game = game;

    
    }

    public String getPlayer() {
        return player;
    }

    public Game getGame() {
        return game;
    }

    public void showTeam() {
        System.out.println("Jugador: " + player + " asignado a: " + game.getName() + " (" + game.getCategory() + ")");
    
    }
}

