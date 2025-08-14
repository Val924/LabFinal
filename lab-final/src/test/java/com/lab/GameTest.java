package com.lab;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.params.ParameterizedTest;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class GameTest {
    
    @Test
    @Order(1)
    @DisplayName("Test Get Category")
    void testGetCategory() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        Assertions.assertEquals("Role Playing Game", game.getCategory());
    }
    @Test
    @Order(3)
    void testGetMaxPlayers() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        Assertions.assertEquals(6, game.getMaxPlayers());
    }

   @Order(2) 
   @Tag("regression")
    @ParameterizedTest
    @NullAndEmptySource
    void testGetMinPlayers(String minStr) {
        int min = 2; 
        try {
            if (minStr != null && !minStr.isEmpty()) {
                min = Integer.parseInt(minStr);
            }
        } catch (NumberFormatException e) {
           
        }
        Game game = new RolePlayingGame("Dungeons & Dragons", min, 6);
        Assertions.assertEquals(min, game.getMinPlayers());

    }
    @Order (4)
    @Test
    void testGetName() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        assert game.getName().equals("Dungeons & Dragons");
        assert game.getCategory().equals("Role Playing Game");
        assert game.getMaxPlayers() == 6;
        assert game.getMinPlayers() == 2;

    }
    @Order(6)
    @ParameterizedTest
    @CsvFileSource(resources = "/GameTest.csv", numLinesToSkip = 1)
    void testHasRoom() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        Assertions.assertTrue(game.hasRoom());
    }
    @Order(5)
    @Test
    @CsvFileSource(resources = "/GameTest.csv", numLinesToSkip = 1)
    void testIsValidPlayerCount() {
        Game game = new RolePlayingGame("Dungeons & Dragons", 2, 6);
        assert game.isValidPlayerCount(2);
        assert !game.isValidPlayerCount(1);
        assert !game.isValidPlayerCount(7);
    }
}
