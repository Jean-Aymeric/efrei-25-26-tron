package com.jad.view;

import com.jad.controller.IController;
import com.jad.controller.Order;
import com.jad.model.IModel;
import com.jad.model.Sprite;
import com.jad.model.Tile;
import com.jad.view.textwindow.TextWindow;
import com.jad.view.textwindow.TextWindowSettings;

import java.awt.event.KeyEvent;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;
import java.util.List;

public class View implements IView {
    static final int ZOOM_HEIGHT = 1;
    static final int ZOOM_WIDTH = 2;
    final IModel model;
    TextWindow textWindow;
    IController controller;
    private List<SimpleEntry<Order, Integer>> ordersKeys = new ArrayList<>();

    public View(IModel model) {
        this.model = model;

    }

    @Override
    public void setController(final IController controller) {
        this.controller = controller;
        List<Order> orders = controller.getOrders();
        for (Order order : orders) {
            switch (order.tag()) {
                case "exit" -> this.ordersKeys.add(new SimpleEntry<>(order, KeyEvent.VK_ESCAPE));
                case "left" -> this.ordersKeys.add(new SimpleEntry<>(order, KeyEvent.VK_Q));
                case "right" -> this.ordersKeys.add(new SimpleEntry<>(order, KeyEvent.VK_D));
            }
        }
        TextWindowSettings settings = new TextWindowSettings();
        settings.setScreenHeight(model.getHeight() * View.ZOOM_HEIGHT);
        settings.setScreenWidth(model.getWidth() * View.ZOOM_WIDTH);
        settings.setFontSize(12f);

        for (SimpleEntry<Order, Integer> orderKey : ordersKeys) {
            settings.addKeyboardListener(orderKey.getValue(), orderKey.getKey().tag());
        }
        this.textWindow = new TextWindow(settings);
    }

    @Override
    public void display() {
        this.textWindow.setVisible(true);
        Character[][] screen = this.buildScreen();
        StringBuilder sb = new StringBuilder();
        for (Character[] line : screen) {
            for (Character asset : line) {
                sb.append(asset);
            }
            sb.append(("\n"));
        }
        this.textWindow.display(sb.toString());
    }

    @Override
    public void handleInput() {
        for (SimpleEntry<Order, Integer> orderKey : ordersKeys) {
            if (this.textWindow.isOn(orderKey.getKey().tag())) this.controller.handleOrder(orderKey.getKey());
        }
    }

    @Override
    public void temp() {

//        settings.addKeyboardListener(KeyEvent.VK_M, "mouseCoordinateDisplay");
//        settings.addKeyboardListener(KeyEvent.VK_F, "changeForegroundColor");
//        settings.addKeyboardListener(KeyEvent.VK_B, "changeBackgroundColor");


        while (textWindow.isOff("exit")) {
            StringBuilder message = new StringBuilder("Press ESC to exit.\n");

            textWindow.display(message.toString());
        }
        textWindow.close();
    }

    @Override
    public void close() {
        this.textWindow.close();
    }

    private Character[][] buildScreen() {
        final Character[][] screen = new Character[this.model.getHeight() * View.ZOOM_HEIGHT][this.model.getWidth() * View.ZOOM_WIDTH];
        for (int row = 0; row < this.model.getHeight() * View.ZOOM_HEIGHT; row++) {
            for (int column = 0; column < this.model.getWidth() * View.ZOOM_WIDTH; column++) {
                screen[row][column] = Sprite.getAsset(Tile.EMPTY.getSprite());
            }
        }
        for (int row = this.model.getHeight() - 1; row >= 0; row--) {
            for (int column = 0; column < this.model.getWidth(); column++) {
                if (this.model.getTileAt(column, row).equals(Tile.WALL)) {
                    this.putSpriteOnScreenAt(Tile.WALL, screen, column, row);
                }
            }
        }
        return screen;
    }

    private void putSpriteOnScreenAt(final Tile tile, final Character[][] screen, final int x, final int y) {
        final int startHeight = (this.model.getHeight() - y - 1) * View.ZOOM_HEIGHT;
        final int startWidth = x * View.ZOOM_WIDTH;

        for (int zoomHeight = 0; zoomHeight < View.ZOOM_HEIGHT; zoomHeight++) {
            for (int zoomWidth = 0; zoomWidth < View.ZOOM_WIDTH; zoomWidth++) {
                screen[startHeight + zoomHeight][startWidth + zoomWidth] = Sprite.getAsset(tile.getSprite());
            }
        }
    }
}
