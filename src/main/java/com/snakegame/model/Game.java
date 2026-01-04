package com.snakegame.model;

import java.util.Random;

public class Game {
    private static final int BOARD_WIDTH = 20;
    private static final int BOARD_HEIGHT = 20;
    
    private Snake snake;
    private Position food;
    private GameState state;
    private int score;
    private int level;
    private long lastMoveTime;
    private int gameSpeed; // milliseconds between moves
    private Random random;

    public Game() {
        this.snake = new Snake();
        this.state = GameState.WAITING;
        this.score = 0;
        this.level = 1;
        this.gameSpeed = 300; // Start with 300ms between moves
        this.random = new Random();
        this.lastMoveTime = System.currentTimeMillis();
        generateFood();
    }

    public void startGame() {
        this.state = GameState.PLAYING;
        this.lastMoveTime = System.currentTimeMillis();
    }

    public void pauseGame() {
        if (state == GameState.PLAYING) {
            this.state = GameState.PAUSED;
        } else if (state == GameState.PAUSED) {
            this.state = GameState.PLAYING;
            this.lastMoveTime = System.currentTimeMillis();
        }
    }

    public void resetGame() {
        this.snake = new Snake();
        this.state = GameState.WAITING;
        this.score = 0;
        this.level = 1;
        this.gameSpeed = 300;
        this.lastMoveTime = System.currentTimeMillis();
        generateFood();
    }

    public boolean update() {
        if (state != GameState.PLAYING) {
            return false;
        }

        long currentTime = System.currentTimeMillis();
        if (currentTime - lastMoveTime < gameSpeed) {
            return false;
        }

        lastMoveTime = currentTime;
        
        // Move snake
        snake.move();
        
        // Check wall collision
        Position head = snake.getHead();
        if (head.getX() < 0 || head.getX() >= BOARD_WIDTH || 
            head.getY() < 0 || head.getY() >= BOARD_HEIGHT) {
            gameOver();
            return true;
        }
        
        // Check self collision
        if (snake.checkSelfCollision()) {
            gameOver();
            return true;
        }
        
        // Check food collision
        if (head.equals(food)) {
            eatFood();
        } else {
            snake.removeTail();
        }
        
        return true;
    }

    private void eatFood() {
        snake.grow();
        score += 10;
        
        // Increase level and speed every 50 points
        if (score % 50 == 0) {
            level++;
            gameSpeed = Math.max(100, gameSpeed - 20); // Minimum 100ms between moves
        }
        
        generateFood();
    }

    private void generateFood() {
        do {
            food = new Position(
                random.nextInt(BOARD_WIDTH),
                random.nextInt(BOARD_HEIGHT)
            );
        } while (snake.getBody().contains(food));
    }

    private void gameOver() {
        this.state = GameState.GAME_OVER;
    }

    public void changeDirection(Direction direction) {
        if (state == GameState.PLAYING) {
            snake.setDirection(direction);
        }
    }

    // Getters
    public Snake getSnake() { return snake; }
    public Position getFood() { return food; }
    public GameState getState() { return state; }
    public int getScore() { return score; }
    public int getLevel() { return level; }
    public static int getBoardWidth() { return BOARD_WIDTH; }
    public static int getBoardHeight() { return BOARD_HEIGHT; }
    public int getGameSpeed() { return gameSpeed; }
}
