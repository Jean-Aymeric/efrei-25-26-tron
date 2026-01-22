package com.jad.model;

public enum Tile {
    EMPTY(new Sprite(' ')),
    WALL(new Sprite('█'));

    private final Sprite sprite;

    Tile(final Sprite sprite) {
        this.sprite = sprite;
    }

    public Sprite getSprite() {
        return this.sprite;
    }
}
