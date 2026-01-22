package com.jad.model;

public record Sprite(char asset) {
    public static char getAsset(final Sprite sprite) {
        return sprite.asset();
    }
}
