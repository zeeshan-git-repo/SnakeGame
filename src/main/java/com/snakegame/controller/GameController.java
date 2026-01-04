package com.snakegame.controller;

import com.snakegame.model.Direction;
import com.snakegame.model.Game;
import com.snakegame.service.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/game")
@CrossOrigin(origins = "*")
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping("/create")
    public ResponseEntity<Map<String, String>> createGame() {
        String gameId = gameService.createGame();
        Map<String, String> response = new HashMap<>();
        response.put("gameId", gameId);
        response.put("message", "Game created successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{gameId}")
    public ResponseEntity<Game> getGame(@PathVariable String gameId) {
        Game game = gameService.getGame(gameId);
        if (game != null) {
            return ResponseEntity.ok(game);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{gameId}/start")
    public ResponseEntity<Map<String, String>> startGame(@PathVariable String gameId) {
        gameService.startGame(gameId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Game started");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{gameId}/pause")
    public ResponseEntity<Map<String, String>> pauseGame(@PathVariable String gameId) {
        gameService.pauseGame(gameId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Game paused/resumed");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{gameId}/reset")
    public ResponseEntity<Map<String, String>> resetGame(@PathVariable String gameId) {
        gameService.resetGame(gameId);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Game reset");
        return ResponseEntity.ok(response);
    }

    @PostMapping("/{gameId}/direction")
    public ResponseEntity<Map<String, String>> changeDirection(
            @PathVariable String gameId,
            @RequestBody Map<String, String> request) {
        
        try {
            Direction direction = Direction.valueOf(request.get("direction").toUpperCase());
            gameService.changeDirection(gameId, direction);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Direction changed to " + direction);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            Map<String, String> response = new HashMap<>();
            response.put("error", "Invalid direction");
            return ResponseEntity.badRequest().body(response);
        }
    }
}
