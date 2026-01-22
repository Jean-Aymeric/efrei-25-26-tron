package com.jad.controller;

import java.util.List;

public interface IController {
    List<Order> getOrders();

    void proceed();

    void handleOrder(Order order);
}
