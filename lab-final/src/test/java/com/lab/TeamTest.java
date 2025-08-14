package com.lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

public class TeamTest {
    @Test
    @Tag("smoke")
    void testGetGame() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        Team team = new Team("Alice", game);
        assert team.getGame().getName().equals("Dungeons & Dragons");
        assert team.getGame().getCategory().equals("Role Playing Game");

    
    }
    @Tag("smoke")
    @ParameterizedTest
    @CsvFileSource(resources = "/TeamTest.csv", numLinesToSkip = 1)
    void testGetPlayer(String playerName, String gameName, String gameCategory) {
        Game game = new RolePlayingGame(gameName, 2, 6);
        Team team = new Team(playerName, game);
        assert team.getPlayer().equals(playerName);
        assert team.getGame().getName().equals(gameName);
        assert team.getGame().getCategory().equals(gameCategory);

    }
    @Tag("smoke")
    @ParameterizedTest
    @CsvFileSource(resources = "/BoardGame.csv", numLinesToSkip = 1)
    void testGetPlayerBoardGame(String playerName, String gameName, String gameCategory) {
        Game game = new BoardGame(gameName, 2, 6);
        Team team = new Team(playerName, game);
        assert team.getPlayer().equals(playerName);
        assert team.getGame().getName().equals(gameName);
        assert team.getGame().getCategory().equals(gameCategory);

    }
}

