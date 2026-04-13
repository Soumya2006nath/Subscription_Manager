package com.submanager.submangerapp.service;

import com.submanager.submangerapp.entity.Subscription;
import com.submanager.submangerapp.repository.SubscriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class SubscriptionService {

    @Autowired
    private SubscriptionRepository repository;

    public Subscription save(Subscription sub) {
        return repository.save(sub);
    }

    public List<Subscription> getAll() {
        return repository.findAll();
    }
    public Subscription update(Long id, Subscription updatedSub) {
    Subscription existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Subscription not found"));

    existing.setName(updatedSub.getName());
    existing.setCost(updatedSub.getCost());
    existing.setBillingCycle(updatedSub.getBillingCycle());
    existing.setNextBillingDate(updatedSub.getNextBillingDate());
    existing.setCategory(updatedSub.getCategory());

    return repository.save(existing);
    }
    public void delete(Long id) {
    repository.deleteById(id);
    }
    public List<Subscription> getUpcomingSubscriptions() {
    LocalDate today = LocalDate.now();
    LocalDate futureDate = today.plusDays(3);

    return repository.findUpcomingSubscriptions(today, futureDate);
    }
    @Scheduled(fixedRate = 60000) // every day at 9 AM
    public void checkRenewals() {
    List<Subscription> upcoming = getUpcomingSubscriptions();

    for (Subscription sub : upcoming) {
        System.out.println(
    "🔔 " + sub.getName() +
    " will renew in " +
    ChronoUnit.DAYS.between(LocalDate.now(), sub.getNextBillingDate()) +
    " days"
);
    }
    }

}