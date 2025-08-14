package com.lab;

import java.util.*;

abstract class Game {
    protected String name;
    protected int minPlayers;
    protected int maxPlayers;
    protected List<String> playersAssigned = new ArrayList<>();
    protected List<String> teamsAssigned = new ArrayList<>();

    public Game(String name, int minPlayers, int maxPlayers) {
        this.name = name;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
        this.maxPlayers = maxPlayers;
        this.playersAssigned = new ArrayList<>();
        this.teamsAssigned = new ArrayList<>();
    }

    public boolean hasRoom() {
        return maxPlayers > playersAssigned.size();
    }

    public boolean isValidPlayerCount(int count) {
        return count >= minPlayers && count <= maxPlayers;
    }

    public String getName() {
        return name;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }

    public int getMinPlayers() {
        return minPlayers;
    }

    public abstract String getCategory();
}

class RolePlayingGame extends Game {
    public RolePlayingGame(String name, int min, int max) {
        super(name, min, max);
    }

    @Override
    public String getCategory() {
        return "Role Playing Game";
    }
}

class BoardGame extends Game {
    public BoardGame(String name, int min, int max) {
        super(name, min, max);
    }

    @Override
    public String getCategory() {
        return "Board Game";
    }
}









