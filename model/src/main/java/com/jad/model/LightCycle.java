package com.jad.model;

import java.awt.*;
import java.util.Random;

class LightCycle {
    private final Grid grid;
    private Point position;
    private Direction direction;

    public LightCycle(final Grid grid) {
        this.grid = grid;
        final Random random = new Random();
        this.position = new Point(random.nextInt(grid.getWidth()), random.nextInt(grid.getHeight()));
        this.direction = Direction.getRandom();
    }

    public void turnLeft() {
        this.direction = this.direction.getLeft();
    }


    public void turnRight() {
        this.direction = this.direction.getRight();
    }

    public void move() {
        switch (this.direction) {
            case UP -> this.position.y++;
            case RIGHT -> this.position.x++;
            case DOWN -> this.position.y--;
            case LEFT -> this.position.x--;
        }
        this.toFrame();
    }

    private void toFrame() {
        this.position = this.grid.toFrame(this.position);
    }

    public Point getPosition() {
        return this.position;
    }
}
