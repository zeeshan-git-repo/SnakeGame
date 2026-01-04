package com.snakegame.service;

import com.snakegame.model.Direction;
import com.snakegame.model.Game;
import com.snakegame.model.GameState;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

@Service
public class GameService {
    private final ConcurrentHashMap<String, Game> games = new ConcurrentHashMap<>();
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(10);

    public String createGame() {
        String gameId = generateGameId();
        Game game = new Game();
        games.put(gameId, game);
        
        // Start game loop
        scheduler.scheduleAtFixedRate(() -> {
            Game currentGame = games.get(gameId);
            if (currentGame != null && currentGame.getState() == GameState.PLAYING) {
                currentGame.update();
            } else if (currentGame != null && currentGame.getState() == GameState.GAME_OVER) {
                // Clean up finished games after 5 minutes
                scheduler.schedule(() -> games.remove(gameId), 5, TimeUnit.MINUTES);
            }
        }, 0, 50, TimeUnit.MILLISECONDS); // Run every 50ms for smooth updates
        
        return gameId;
    }

    public Game getGame(String gameId) {
        return games.get(gameId);
    }

    public void startGame(String gameId) {
        Game game = games.get(gameId);
        if (game != null) {
            game.startGame();
        }
    }

    public void pauseGame(String gameId) {
        Game game = games.get(gameId);
        if (game != null) {
            game.pauseGame();
        }
    }

    public void resetGame(String gameId) {
        Game game = games.get(gameId);
        if (game != null) {
            game.resetGame();
        }
    }

    public void changeDirection(String gameId, Direction direction) {
        Game game = games.get(gameId);
        if (game != null) {
            game.changeDirection(direction);
        }
    }

    private String generateGameId() {
        return "game_" + System.currentTimeMillis() + "_" + (int)(Math.random() * 1000);
    }

    public void removeGame(String gameId) {
        games.remove(gameId);
    }
}
