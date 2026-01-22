package com.jad.model;

import java.awt.*;

public class Model implements IModel {
    private final Grid grid;
    private final LightCycle lightCycle1;

    public Model() {
        this.grid = new Grid(40, 100);
        this.lightCycle1 = new LightCycle(this.grid);
    }

    @Override
    public Tile getTileAt(final Point position) {
        return this.grid.getTileAt(position);
    }


    @Override
    public int getHeight() {
        return this.grid.getHeight();
    }

    @Override
    public int getWidth() {
        return this.grid.getWidth();
    }

    @Override
    public Tile getTileAt(final int x, final int y) {
        return this.getTileAt(new Point(x, y));
    }

    @Override
    public Sprite getSpriteAt(final int column, final int row) {
        return this.getTileAt(column, row).getSprite();
    }

    @Override
    public void moveAll() {
        this.lightCycle1.move();
    }

    @Override
    public Point getLightCyclePosition() {
        return this.lightCycle1.getPosition();
    }

    @Override
    public void setWallAt(final Point position) {
        this.grid.setWallAt(position);
    }

    @Override
    public void turnLightCycle(final int turnDirection) {
        switch (turnDirection) {
            case 0 -> {
            }
            case 1 -> this.lightCycle1.turnLeft();
            case 2 -> this.lightCycle1.turnRight();
        }
    }
}
