package com.jad.model;

import java.awt.*;

public interface IModel {
    Tile getTileAt(Point position);

    int getHeight();

    int getWidth();

    Tile getTileAt(int x, int y);

    Sprite getSpriteAt(int column, int row);

    void moveAll();

    Point getLightCyclePosition();

    void setWallAt(Point lightCyclePosition);

    void turnLightCycle(int turnDirection);
}
