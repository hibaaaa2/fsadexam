package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class OrderController
{
    @Autowired
    OrderRepository repo;

    @PostMapping("/addorder")
    public Order addOrder(@RequestBody Order o)
    {
        return repo.save(o);
    }

    @GetMapping("/getorders")
    public List<Order> getOrders()
    {
        return repo.findAll();
    }
}