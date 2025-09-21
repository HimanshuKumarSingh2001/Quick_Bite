package com.example.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entities.Orders;
import com.example.demo.entities.User;
import com.example.demo.services.OrderServices;
import com.example.demo.repositories.OrderRepository;


@Controller
public class OrderController {

    @Autowired
    private OrderRepository orderRepository;

    @PutMapping("/{id}/status")
    public Orders updateStatus(@PathVariable Integer id, @RequestParam String status) {
        Orders order = orderRepository.findById(id).orElseThrow();
        order.setStatus(status);
        return orderRepository.save(order);
    }

}
