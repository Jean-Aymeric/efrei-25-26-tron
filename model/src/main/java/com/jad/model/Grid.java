package com.jad.model;

import java.awt.*;

class Grid {
    static final int MIN_HEIGHT = 10;
    static final int MIN_WIDTH = 10;
    private final Dimension dimension;
    private final Tile[][] tiles;

    public Grid(final int height, final int width) {
        this.dimension = new Dimension(Math.max(Grid.MIN_WIDTH, width), Math.max(Grid.MIN_HEIGHT, height));
        this.tiles = new Tile[this.dimension.height][this.dimension.width];
        for (int row = 0; row < this.getHeight(); row++) {
            for (int column = 0; column < this.getWidth(); column++) {
                this.tiles[row][column] = Tile.EMPTY;
            }
        }
    }

    public int getHeight() {
        return this.dimension.height;
    }

    public int getWidth() {
        return this.dimension.width;
    }

    public Tile getTileAt(final Point position) {
        final Point positionFramed = this.toFrame(position);
        return this.tiles[positionFramed.y][positionFramed.x];
    }

    public Point toFrame(final Point position) {
        return new Point(((position.x % this.getWidth()) + this.getWidth()) % this.getWidth(),
                         ((position.y % this.getHeight()) + this.getHeight()) % this.getHeight());
    }

    public void setWallAt(final Point position) {
        final Point positionFramed = this.toFrame(position);
        this.tiles[positionFramed.y][positionFramed.x] = Tile.WALL;
    }
}
