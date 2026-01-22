package com.jad.model;

import java.util.Random;

enum Direction {
    UP,
    RIGHT,
    DOWN,
    LEFT;

    public static Direction getRandom() {
        return Direction.values()[new Random().nextInt(Direction.values().length)];
    }

    public Direction getRight() {
        return (Direction.values()[(this.ordinal() + 1 + Direction.values().length) % Direction.values().length]);
    }

    public Direction getLeft() {
        return (Direction.values()[(this.ordinal() - 1 + Direction.values().length) % Direction.values().length]);
    }

}
