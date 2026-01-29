package com.jad.controller;

import com.jad.model.IModel;
import com.jad.view.IView;

import java.util.ArrayList;
import java.util.List;

public class Controller implements IController {
    private final IModel model;
    private final IView view;
    private final ArrayList<Order> orders;
    private boolean running = false;

    public Controller(final IModel model, final IView view) {
        this.model = model;
        this.view = view;
        this.orders = new ArrayList<>();
        this.orders.add(new Order("exit"));
        this.orders.add(new Order("left"));
        this.orders.add(new Order("right"));
        this.view.setController(this);
    }

    @Override
    public List<Order> getOrders() {
        return new ArrayList<>(this.orders);
    }

    @Override
    public void proceed() {
        this.running = true;

        this.view.handleInput();
        while (this.running) {
            this.view.display();
            this.model.moveAll();
            this.model.setWallAt(this.model.getLightCyclePosition());
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                this.running = false;
            }

        }
        this.view.stopHandleInput();
        this.view.close();
    }

    @Override
    public void handleOrder(Order order) {
        switch (order.tag()) {
            case "exit" -> this.running = false;
            case "left" -> this.model.turnLightCycle(1);
            case "right" -> this.model.turnLightCycle(2);
        }
    }

}
