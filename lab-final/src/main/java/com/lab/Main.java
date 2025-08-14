package com.lab;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        List<Game> allTheGames = new ArrayList<>(List.of(
                new RolePlayingGame("Dungeons and Dragons", 3, 5),
                new RolePlayingGame("Magic: The Gathering", 2, 4),
                new BoardGame("Catan", 3, 4),
                new BoardGame("Carcassonne", 2, 5)
        ));


        Map<Game, List<Team>> asignation = new HashMap<>();

        for (Game game : allTheGames) {
            asignation.put(game, new ArrayList<>());
        }

        List<String> players = new ArrayList<>();

        boolean continuar = true;
        while (continuar) {
            System.out.print("Ingresa el nombre del jugador (o escribe 'salir' para terminar): ");
            String namePlayer = scanner.nextLine().trim();

            if (namePlayer.equalsIgnoreCase("salir")) {
                continuar = false;
                break;
            }

            players.add(namePlayer);
        }

        for (String player : players) {
            System.out.println("\n" + player + ", selecciona tu juego preferido de la siguiente lista:");

            for (int i = 0; i < allTheGames.size(); i++) {
                Game game = allTheGames.get(i);
                int playersAssigned = asignation.get(game).size();
                System.out.printf("%d. %s (%s)  %d/%d jugadores\n",
                        i + 1, game.getName(), game.getCategory(), playersAssigned, game.getMaxPlayers());
            }

            System.out.print("Selecciona el número de tu juego preferido: ");
            int selectGame = scanner.nextInt();
            scanner.nextLine(); 

            if (selectGame < 1 || selectGame > allTheGames.size()) {
                System.out.println("Selección inválida.");
                continue;
            }

            Game gameSelected = allTheGames.get(selectGame - 1);
            List<Team> teamsAssigned = asignation.get(gameSelected);

            if (teamsAssigned.size() >= gameSelected.getMaxPlayers()) {
                System.out.println("El juego " + gameSelected.getName() + " ya está lleno. No puedes unirte.");
                continue;
            }

            Team equipo = new Team(player, gameSelected);
            teamsAssigned.add(equipo);
            System.out.println("Ok " + player + " ha sido asignado al juego: " + gameSelected.getName());
        }

        System.out.println("\n===== RESUMEN FINAL DE JUGADORES Y JUEGOS =====");
        for (Game juego : allTheGames) {
            List<Team> equipos = asignation.get(juego);
            System.out.printf("\nJuego: %s (%s)\n", juego.getName(), juego.getCategory());
            System.out.println("Jugadores asignados (" + equipos.size() + "/" + juego.getMaxPlayers() + "):");

            for (Team e : equipos) {
                e.showTeam();
            }

            if (equipos.size() >= juego.getMinPlayers()) {
                System.out.println("Este juego puede comenzar.");
            } else {
                System.out.println("No se alcanzó el mínimo de jugadores. No puede comenzar.");
                scanner.close();
            }
        }
    }
}

