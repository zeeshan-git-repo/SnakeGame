package com.snakegame;

import com.snakegame.model.Direction;
import com.snakegame.model.Game;
import com.snakegame.model.GameState;
import com.snakegame.model.Position;
import com.snakegame.model.Snake;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SnakeGameApplicationTests {

	@Test
	void contextLoads() {
	}

	@Test
	void testSnakeInitialization() {
		Snake snake = new Snake();
		assertEquals(3, snake.getLength());
		assertEquals(Direction.RIGHT, snake.getDirection());
		assertNotNull(snake.getHead());
	}

	@Test
	void testSnakeMovement() {
		Snake snake = new Snake();
		Position initialHead = snake.getHead();
		
		snake.move();
		snake.removeTail();
		
		Position newHead = snake.getHead();
		assertEquals(initialHead.getX() + 1, newHead.getX());
		assertEquals(initialHead.getY(), newHead.getY());
	}

	@Test
	void testDirectionChange() {
		Snake snake = new Snake();
		snake.setDirection(Direction.UP);
		assertEquals(Direction.UP, snake.getDirection());
		
		// Should not allow opposite direction
		snake.setDirection(Direction.DOWN);
		assertEquals(Direction.UP, snake.getDirection());
	}

	@Test
	void testGameInitialization() {
		Game game = new Game();
		assertEquals(GameState.WAITING, game.getState());
		assertEquals(0, game.getScore());
		assertEquals(1, game.getLevel());
		assertNotNull(game.getFood());
		assertNotNull(game.getSnake());
	}

	@Test
	void testGameStart() {
		Game game = new Game();
		game.startGame();
		assertEquals(GameState.PLAYING, game.getState());
	}

	@Test
	void testGameReset() {
		Game game = new Game();
		game.startGame();
		game.resetGame();
		
		assertEquals(GameState.WAITING, game.getState());
		assertEquals(0, game.getScore());
		assertEquals(1, game.getLevel());
	}

	@Test
	void testPositionEquality() {
		Position pos1 = new Position(5, 10);
		Position pos2 = new Position(5, 10);
		Position pos3 = new Position(10, 5);
		
		assertEquals(pos1, pos2);
		assertNotEquals(pos1, pos3);
	}

	@Test
	void testDirectionDeltas() {
		assertEquals(0, Direction.UP.getDeltaX());
		assertEquals(-1, Direction.UP.getDeltaY());
		
		assertEquals(0, Direction.DOWN.getDeltaX());
		assertEquals(1, Direction.DOWN.getDeltaY());
		
		assertEquals(-1, Direction.LEFT.getDeltaX());
		assertEquals(0, Direction.LEFT.getDeltaY());
		
		assertEquals(1, Direction.RIGHT.getDeltaX());
		assertEquals(0, Direction.RIGHT.getDeltaY());
	}

	@Test
	void testOppositeDirections() {
		assertEquals(Direction.DOWN, Direction.UP.getOpposite());
		assertEquals(Direction.UP, Direction.DOWN.getOpposite());
		assertEquals(Direction.RIGHT, Direction.LEFT.getOpposite());
		assertEquals(Direction.LEFT, Direction.RIGHT.getOpposite());
	}
}
