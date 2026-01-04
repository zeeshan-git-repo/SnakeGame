package com.snakegame.model;

import java.util.ArrayList;
import java.util.List;

public class Snake {
    private List<Position> body;
    private Direction direction;

    public Snake() {
        this.body = new ArrayList<>();
        // Initialize snake with 3 segments in the middle of a 20x20 grid
        this.body.add(new Position(10, 10));
        this.body.add(new Position(9, 10));
        this.body.add(new Position(8, 10));
        this.direction = Direction.RIGHT;
    }

    public void move() {
        Position head = body.get(0);
        Position newHead = new Position(
            head.getX() + direction.getDeltaX(),
            head.getY() + direction.getDeltaY()
        );
        body.add(0, newHead);
    }

    public void grow() {
        // Don't remove the tail when growing
    }

    public void removeTail() {
        if (!body.isEmpty()) {
            body.remove(body.size() - 1);
        }
    }

    public Position getHead() {
        return body.isEmpty() ? null : body.get(0);
    }

    public boolean checkSelfCollision() {
        Position head = getHead();
        if (head == null) return false;
        
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        return false;
    }

    public void setDirection(Direction newDirection) {
        // Prevent the snake from going backwards
        if (newDirection != this.direction.getOpposite()) {
            this.direction = newDirection;
        }
    }

    public List<Position> getBody() {
        return new ArrayList<>(body);
    }

    public Direction getDirection() {
        return direction;
    }

    public int getLength() {
        return body.size();
    }
}
