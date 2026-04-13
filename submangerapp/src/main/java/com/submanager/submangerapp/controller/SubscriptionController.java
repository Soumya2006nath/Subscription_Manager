package com.submanager.submangerapp.controller;

import com.submanager.submangerapp.entity.Subscription;
import com.submanager.submangerapp.service.SubscriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
@CrossOrigin
public class SubscriptionController {

    @Autowired
    private SubscriptionService service;

    @PostMapping
    public Subscription addSubscription(@RequestBody Subscription sub) {
        return service.save(sub);
    }

    @GetMapping
    public List<Subscription> getAll() {
        return service.getAll();
    }
    @PutMapping("/{id}")
    public Subscription updateSubscription(@PathVariable Long id,
                                       @RequestBody Subscription sub) {
    return service.update(id, sub);
    }   
    @DeleteMapping("/{id}")
    public String deleteSubscription(@PathVariable Long id) {
    service.delete(id);
    return "Deleted successfully";
    }
    @GetMapping("/upcoming")
    public List<Subscription> getUpcoming() {
    return service.getUpcomingSubscriptions();
    }
}
