package com.jad.model;

import java.awt.*;

public interface IModel {

    int getHeight();

    int getWidth();

    Tile getTileAt(int x, int y);

    void moveAll();

    Point getLightCyclePosition();

    void setWallAt(Point lightCyclePosition);

    void turnLightCycle(int turnDirection);
}
