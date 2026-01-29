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
import java.util.HashMap;
import java.util.List;

public class View implements IView {
    static final int ZOOM_HEIGHT = 1;
    static final int ZOOM_WIDTH = 2;
    static final float FONT_SIZE = 12f;
    final IModel model;
    private final List<SimpleEntry<Order, Integer>> ordersKeys = new ArrayList<>();
    private final HashMap<Order, Boolean> ordersKeysState = new HashMap<>();
    TextWindow textWindow;
    IController controller;
    private boolean handleInputActive = false;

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
        settings.setScreenHeight(this.model.getHeight() * View.ZOOM_HEIGHT);
        settings.setScreenWidth(this.model.getWidth() * View.ZOOM_WIDTH);
        settings.setFontSize(View.FONT_SIZE);

        for (SimpleEntry<Order, Integer> orderKey : this.ordersKeys) {
            settings.addKeyboardListener(orderKey.getValue(), orderKey.getKey().tag());
            this.ordersKeysState.put(orderKey.getKey(), false);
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
        this.handleInputActive = true;
        new Thread(() -> {
            while (this.handleInputActive) {
                this.handleInputOneTime();
            }
        }).start();
    }

    private void handleInputOneTime() {
        for (SimpleEntry<Order, Integer> orderKey : this.ordersKeys) {
            if (this.textWindow.isOn(orderKey.getKey().tag())) {
                if (!this.ordersKeysState.get(orderKey.getKey())) {
                    this.ordersKeysState.put(orderKey.getKey(), true);
                    this.controller.handleOrder(orderKey.getKey());
                }
            } else {
                this.ordersKeysState.put(orderKey.getKey(), false);
            }
        }
    }

    @Override
    public void close() {
        this.textWindow.close();
    }

    @Override
    public void stopHandleInput() {
        this.handleInputActive = false;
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
